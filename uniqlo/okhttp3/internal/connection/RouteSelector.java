package okhttp3.internal.connection;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.o;

/* compiled from: RouteSelector.kt */
@Metadata
/* loaded from: classes2.dex */
public final class RouteSelector {

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public static final Companion f26341i = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Address f26342a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final RouteDatabase f26343b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Call f26344c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final EventListener f26345d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public List<? extends Proxy> f26346e;

    /* renamed from: f, reason: collision with root package name */
    public int f26347f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public List<? extends InetSocketAddress> f26348g;

    @NotNull
    public final ArrayList h;

    /* compiled from: RouteSelector.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }
    }

    /* compiled from: RouteSelector.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Selection {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final List<Route> f26349a;

        /* renamed from: b, reason: collision with root package name */
        public int f26350b;

        public Selection(@NotNull ArrayList routes) {
            Intrinsics.checkNotNullParameter(routes, "routes");
            this.f26349a = routes;
        }

        public final boolean a() {
            if (this.f26350b < this.f26349a.size()) {
                return true;
            }
            return false;
        }
    }

    public RouteSelector(@NotNull Address address, @NotNull RouteDatabase routeDatabase, @NotNull RealCall call, @NotNull EventListener eventListener) {
        boolean z10;
        List<Proxy> x10;
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f26342a = address;
        this.f26343b = routeDatabase;
        this.f26344c = call;
        this.f26345d = eventListener;
        b0 b0Var = b0.f39229a;
        this.f26346e = b0Var;
        this.f26348g = b0Var;
        this.h = new ArrayList();
        HttpUrl httpUrl = address.f25896i;
        eventListener.p(call, httpUrl);
        Proxy proxy = address.f25895g;
        if (proxy != null) {
            x10 = o.b(proxy);
        } else {
            URI g4 = httpUrl.g();
            if (g4.getHost() == null) {
                x10 = Util.k(Proxy.NO_PROXY);
            } else {
                List<Proxy> proxiesOrNull = address.h.select(g4);
                List<Proxy> list = proxiesOrNull;
                if (list != null && !list.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    x10 = Util.k(Proxy.NO_PROXY);
                } else {
                    Intrinsics.checkNotNullExpressionValue(proxiesOrNull, "proxiesOrNull");
                    x10 = Util.x(proxiesOrNull);
                }
            }
        }
        this.f26346e = x10;
        this.f26347f = 0;
        eventListener.o(call, httpUrl, x10);
    }

    public final boolean a() {
        boolean z10;
        if (this.f26347f < this.f26346e.size()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || (!this.h.isEmpty())) {
            return true;
        }
        return false;
    }
}
