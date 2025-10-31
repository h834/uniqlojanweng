package y9;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.lifecycle.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkObserver.kt */
/* loaded from: classes.dex */
public final class f implements androidx.lifecycle.d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f36735a;

    /* renamed from: b, reason: collision with root package name */
    public final tr.a<Boolean> f36736b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f36737c;

    /* compiled from: NetworkObserver.kt */
    /* loaded from: classes.dex */
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onAvailable(network);
            vt.a.f33658a.a("NetworkCallback network called from onAvailable ", new Object[0]);
            f fVar = f.this;
            tr.a<Boolean> aVar = fVar.f36736b;
            if (aVar != null) {
                aVar.c(Boolean.valueOf(l9.f.a(fVar.f36735a)));
            } else {
                Intrinsics.k("networkStream");
                throw null;
            }
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            super.onLost(network);
            vt.a.f33658a.a("NetworkCallback called from onLost", new Object[0]);
            f fVar = f.this;
            tr.a<Boolean> aVar = fVar.f36736b;
            if (aVar != null) {
                aVar.c(Boolean.valueOf(l9.f.a(fVar.f36735a)));
            } else {
                Intrinsics.k("networkStream");
                throw null;
            }
        }
    }

    public f(@NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Object systemService = applicationContext.getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        this.f36735a = connectivityManager;
        this.f36737c = new a();
        tr.a<Boolean> E = tr.a.E(Boolean.valueOf(l9.f.b(connectivityManager)));
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f36736b = E;
    }

    @Override // androidx.lifecycle.d
    public final void c(@NotNull r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        ConnectivityManager connectivityManager = this.f36735a;
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        a networkCallback = this.f36737c;
        Intrinsics.checkNotNullParameter(networkCallback, "networkCallback");
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).addTransportType(0).build(), networkCallback);
    }

    @Override // androidx.lifecycle.d
    public final void n(@NotNull r owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.f36735a.unregisterNetworkCallback(this.f36737c);
    }
}
