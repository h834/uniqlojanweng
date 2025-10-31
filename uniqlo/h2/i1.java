package h2;

/* compiled from: SeekParameters.java */
/* loaded from: classes.dex */
public final class i1 {

    /* renamed from: c, reason: collision with root package name */
    public static final i1 f15326c;

    /* renamed from: a, reason: collision with root package name */
    public final long f15327a;

    /* renamed from: b, reason: collision with root package name */
    public final long f15328b;

    static {
        i1 i1Var = new i1(0L, 0L);
        new i1(Long.MAX_VALUE, Long.MAX_VALUE);
        new i1(Long.MAX_VALUE, 0L);
        new i1(0L, Long.MAX_VALUE);
        f15326c = i1Var;
    }

    public i1(long j10, long j11) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        ac.g.c(j11 >= 0);
        this.f15327a = j10;
        this.f15328b = j11;
    }

    public final long a(long j10, long j11, long j12) {
        boolean z10;
        long j13 = this.f15327a;
        long j14 = this.f15328b;
        if (j13 == 0 && j14 == 0) {
            return j10;
        }
        int i10 = d2.y.f11361a;
        long j15 = j10 - j13;
        if (((j13 ^ j10) & (j10 ^ j15)) < 0) {
            j15 = Long.MIN_VALUE;
        }
        long j16 = j10 + j14;
        if (((j14 ^ j16) & (j10 ^ j16)) < 0) {
            j16 = Long.MAX_VALUE;
        }
        boolean z11 = true;
        if (j15 <= j11 && j11 <= j16) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (j15 > j12 || j12 > j16) {
            z11 = false;
        }
        if (z10 && z11) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (z10) {
            return j11;
        }
        if (z11) {
            return j12;
        }
        return j15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i1.class != obj.getClass()) {
            return false;
        }
        i1 i1Var = (i1) obj;
        if (this.f15327a == i1Var.f15327a && this.f15328b == i1Var.f15328b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f15327a) * 31) + ((int) this.f15328b);
    }
}
