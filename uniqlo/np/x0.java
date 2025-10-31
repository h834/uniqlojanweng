package np;

import java.util.Arrays;
import java.util.Set;
import mp.l0;
import wd.h;

/* compiled from: HedgingPolicy.java */
/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f25372a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25373b;

    /* renamed from: c, reason: collision with root package name */
    public final xd.x f25374c;

    public x0(int i10, long j10, Set<l0.a> set) {
        this.f25372a = i10;
        this.f25373b = j10;
        this.f25374c = xd.x.r(set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x0.class != obj.getClass()) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (this.f25372a == x0Var.f25372a && this.f25373b == x0Var.f25373b && a7.g.I(this.f25374c, x0Var.f25374c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f25372a), Long.valueOf(this.f25373b), this.f25374c});
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.d(String.valueOf(this.f25372a), "maxAttempts");
        c10.a(this.f25373b, "hedgingDelayNanos");
        c10.b(this.f25374c, "nonFatalStatusCodes");
        return c10.toString();
    }
}
