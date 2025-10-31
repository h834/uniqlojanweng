package np;

import io.grpc.h;
import java.util.Arrays;

/* compiled from: PickSubchannelArgsImpl.java */
/* loaded from: classes2.dex */
public final class h2 extends h.g {

    /* renamed from: a, reason: collision with root package name */
    public final io.grpc.b f24905a;

    /* renamed from: b, reason: collision with root package name */
    public final mp.f0 f24906b;

    /* renamed from: c, reason: collision with root package name */
    public final mp.g0<?, ?> f24907c;

    public h2(mp.g0<?, ?> g0Var, mp.f0 f0Var, io.grpc.b bVar) {
        aj.t.t(g0Var, "method");
        this.f24907c = g0Var;
        aj.t.t(f0Var, "headers");
        this.f24906b = f0Var;
        aj.t.t(bVar, "callOptions");
        this.f24905a = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h2.class != obj.getClass()) {
            return false;
        }
        h2 h2Var = (h2) obj;
        if (a7.g.I(this.f24905a, h2Var.f24905a) && a7.g.I(this.f24906b, h2Var.f24906b) && a7.g.I(this.f24907c, h2Var.f24907c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24905a, this.f24906b, this.f24907c});
    }

    public final String toString() {
        return "[method=" + this.f24907c + " headers=" + this.f24906b + " callOptions=" + this.f24905a + "]";
    }
}
