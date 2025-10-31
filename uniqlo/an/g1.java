package an;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import java.lang.ref.WeakReference;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkStateObserver.kt */
/* loaded from: classes2.dex */
public final class g1 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f1501a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f1502b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ WeakReference<Context> f1503c;

    public g1(ConnectivityManager connectivityManager, i1 i1Var, WeakReference<Context> weakReference) {
        this.f1501a = connectivityManager;
        this.f1502b = i1Var;
        this.f1503c = weakReference;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(@NotNull Network network) {
        i1 i1Var = this.f1502b;
        ConnectivityManager connectivityManager = this.f1501a;
        Intrinsics.checkNotNullParameter(network, "network");
        try {
            te.c.a().b("onAvailable() network: " + network + " connectivityManager: " + connectivityManager + " _state: " + i1Var.f1514a + " ");
            super.onAvailable(network);
            i1Var.f1514a.c(Boolean.valueOf(lj.i.h(connectivityManager)));
        } catch (Throwable th2) {
            te.c.a().c(th2);
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities networkCapabilities) {
        Intrinsics.checkNotNullParameter(network, "network");
        Intrinsics.checkNotNullParameter(networkCapabilities, "networkCapabilities");
        Context context = this.f1503c.get();
        if (context != null) {
            i1 i1Var = this.f1502b;
            i1Var.getClass();
            i1Var.d(i1.b(context));
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(@NotNull Network network) {
        Intrinsics.checkNotNullParameter(network, "network");
        super.onLost(network);
        i1 i1Var = this.f1502b;
        i1Var.f1514a.c(Boolean.FALSE);
        Context context = this.f1503c.get();
        if (context != null) {
            i1Var.getClass();
            new Timer().schedule(new h1(new WeakReference(context), i1Var), 100L);
        }
    }
}
