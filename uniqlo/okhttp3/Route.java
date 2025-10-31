package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Route.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Route {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Address f26159a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Proxy f26160b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final InetSocketAddress f26161c;

    public Route(@NotNull Address address, @NotNull Proxy proxy, @NotNull InetSocketAddress socketAddress) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(socketAddress, "socketAddress");
        this.f26159a = address;
        this.f26160b = proxy;
        this.f26161c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Route) {
            Route route = (Route) obj;
            if (Intrinsics.a(route.f26159a, this.f26159a) && Intrinsics.a(route.f26160b, this.f26160b) && Intrinsics.a(route.f26161c, this.f26161c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f26161c.hashCode() + ((this.f26160b.hashCode() + ((this.f26159a.hashCode() + 527) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "Route{" + this.f26161c + '}';
    }
}
