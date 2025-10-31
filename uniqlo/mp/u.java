package mp;

import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import wd.h;

/* compiled from: HttpConnectProxiedSocketAddress.java */
/* loaded from: classes2.dex */
public final class u extends i0 {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f23592e = 0;

    /* renamed from: a, reason: collision with root package name */
    public final SocketAddress f23593a;

    /* renamed from: b, reason: collision with root package name */
    public final InetSocketAddress f23594b;

    /* renamed from: c, reason: collision with root package name */
    public final String f23595c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23596d;

    public u(SocketAddress socketAddress, InetSocketAddress inetSocketAddress, String str, String str2) {
        aj.t.t(socketAddress, "proxyAddress");
        aj.t.t(inetSocketAddress, "targetAddress");
        if (socketAddress instanceof InetSocketAddress) {
            aj.t.B(socketAddress, "The proxy address %s is not resolved", !((InetSocketAddress) socketAddress).isUnresolved());
        }
        this.f23593a = socketAddress;
        this.f23594b = inetSocketAddress;
        this.f23595c = str;
        this.f23596d = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (!a7.g.I(this.f23593a, uVar.f23593a) || !a7.g.I(this.f23594b, uVar.f23594b) || !a7.g.I(this.f23595c, uVar.f23595c) || !a7.g.I(this.f23596d, uVar.f23596d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f23593a, this.f23594b, this.f23595c, this.f23596d});
    }

    public final String toString() {
        boolean z10;
        h.a c10 = wd.h.c(this);
        c10.b(this.f23593a, "proxyAddr");
        c10.b(this.f23594b, "targetAddr");
        c10.b(this.f23595c, "username");
        if (this.f23596d != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        c10.c("hasPassword", z10);
        return c10.toString();
    }
}
