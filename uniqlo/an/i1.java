package an;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkStateObserver.kt */
/* loaded from: classes2.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final tr.b<Boolean> f1514a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final hr.i f1515b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public dn.f f1516c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.a<dn.f> f1517d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final hr.i f1518e;

    public i1(@NotNull Application context) {
        ConnectivityManager connectivityManager;
        Intrinsics.checkNotNullParameter(context, "context");
        tr.b<Boolean> l10 = androidx.activity.b.l("create(...)");
        this.f1514a = l10;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        hr.i h = l10.h(3500L, timeUnit);
        Intrinsics.checkNotNullExpressionValue(h, "debounce(...)");
        this.f1515b = h;
        this.f1516c = b(context);
        tr.a<dn.f> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f1517d = D;
        hr.i h10 = D.h(100L, timeUnit);
        Intrinsics.checkNotNullExpressionValue(h10, "debounce(...)");
        this.f1518e = h10;
        WeakReference weakReference = new WeakReference(context);
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        if (connectivityManager != null) {
            d(a(connectivityManager));
            try {
                connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).addTransportType(0).build(), new g1(connectivityManager, this, weakReference));
            } catch (SecurityException e10) {
                vt.a.f33658a.b("occurred SecurityException when registerNetworkCallback: " + e10, new Object[0]);
                te.c.a().c(e10);
            }
        }
    }

    public static dn.f a(ConnectivityManager connectivityManager) {
        boolean z10;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        boolean z11 = false;
        if (networkCapabilities != null) {
            z10 = networkCapabilities.hasTransport(1);
        } else {
            z10 = false;
        }
        if (networkCapabilities != null) {
            z11 = networkCapabilities.hasTransport(0);
        }
        return new dn.f(z10, z11);
    }

    @NotNull
    public static dn.f b(@NotNull Context context) {
        ConnectivityManager connectivityManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        if (systemService instanceof ConnectivityManager) {
            connectivityManager = (ConnectivityManager) systemService;
        } else {
            connectivityManager = null;
        }
        if (connectivityManager != null) {
            return a(connectivityManager);
        }
        return new dn.f();
    }

    @NotNull
    public final hr.i c() {
        return this.f1518e;
    }

    public final void d(dn.f fVar) {
        if (!Intrinsics.a(this.f1516c, fVar)) {
            this.f1516c = fVar;
            this.f1517d.c(fVar);
        }
    }
}
