package np;

import java.util.Arrays;
import java.util.Set;
import mp.l0;
import wd.h;

/* compiled from: RetryPolicy.java */
/* loaded from: classes2.dex */
public final class p2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f25208a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25209b;

    /* renamed from: c, reason: collision with root package name */
    public final long f25210c;

    /* renamed from: d, reason: collision with root package name */
    public final double f25211d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f25212e;

    /* renamed from: f, reason: collision with root package name */
    public final xd.x f25213f;

    public p2(int i10, long j10, long j11, double d5, Long l10, Set<l0.a> set) {
        this.f25208a = i10;
        this.f25209b = j10;
        this.f25210c = j11;
        this.f25211d = d5;
        this.f25212e = l10;
        this.f25213f = xd.x.r(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof p2)) {
            return false;
        }
        p2 p2Var = (p2) obj;
        if (this.f25208a != p2Var.f25208a || this.f25209b != p2Var.f25209b || this.f25210c != p2Var.f25210c || Double.compare(this.f25211d, p2Var.f25211d) != 0 || !a7.g.I(this.f25212e, p2Var.f25212e) || !a7.g.I(this.f25213f, p2Var.f25213f)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f25208a), Long.valueOf(this.f25209b), Long.valueOf(this.f25210c), Double.valueOf(this.f25211d), this.f25212e, this.f25213f});
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.d(String.valueOf(this.f25208a), "maxAttempts");
        c10.a(this.f25209b, "initialBackoffNanos");
        c10.a(this.f25210c, "maxBackoffNanos");
        c10.d(String.valueOf(this.f25211d), "backoffMultiplier");
        c10.b(this.f25212e, "perAttemptRecvTimeoutNanos");
        c10.b(this.f25213f, "retryableStatusCodes");
        return c10.toString();
    }
}
