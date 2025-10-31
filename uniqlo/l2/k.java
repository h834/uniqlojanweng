package l2;

import d2.y;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.List;

/* compiled from: SegmentBase.java */
/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public final i f22114a;

    /* renamed from: b, reason: collision with root package name */
    public final long f22115b;

    /* renamed from: c, reason: collision with root package name */
    public final long f22116c;

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static abstract class a extends k {

        /* renamed from: d, reason: collision with root package name */
        public final long f22117d;

        /* renamed from: e, reason: collision with root package name */
        public final long f22118e;

        /* renamed from: f, reason: collision with root package name */
        public final List<d> f22119f;

        /* renamed from: g, reason: collision with root package name */
        public final long f22120g;
        public final long h;

        /* renamed from: i, reason: collision with root package name */
        public final long f22121i;

        public a(i iVar, long j10, long j11, long j12, long j13, List<d> list, long j14, long j15, long j16) {
            super(iVar, j10, j11);
            this.f22117d = j12;
            this.f22118e = j13;
            this.f22119f = list;
            this.f22121i = j14;
            this.f22120g = j15;
            this.h = j16;
        }

        public final long b(long j10, long j11) {
            long d5 = d(j10);
            if (d5 != -1) {
                return d5;
            }
            return (int) (f((j11 - this.h) + this.f22121i, j10) - c(j10, j11));
        }

        public final long c(long j10, long j11) {
            long d5 = d(j10);
            long j12 = this.f22117d;
            if (d5 == -1) {
                long j13 = this.f22120g;
                if (j13 != -9223372036854775807L) {
                    return Math.max(j12, f((j11 - this.h) - j13, j10));
                }
            }
            return j12;
        }

        public abstract long d(long j10);

        public final long e(long j10, long j11) {
            long j12 = this.f22115b;
            long j13 = this.f22117d;
            List<d> list = this.f22119f;
            if (list != null) {
                return (list.get((int) (j10 - j13)).f22127b * 1000000) / j12;
            }
            long d5 = d(j11);
            if (d5 != -1 && j10 == (j13 + d5) - 1) {
                return j11 - g(j10);
            }
            return (this.f22118e * 1000000) / j12;
        }

        public final long f(long j10, long j11) {
            long d5 = d(j11);
            long j12 = this.f22117d;
            if (d5 == 0) {
                return j12;
            }
            if (this.f22119f == null) {
                long j13 = (j10 / ((this.f22118e * 1000000) / this.f22115b)) + j12;
                if (j13 >= j12) {
                    if (d5 == -1) {
                        return j13;
                    }
                    return Math.min(j13, (j12 + d5) - 1);
                }
                return j12;
            }
            long j14 = (d5 + j12) - 1;
            long j15 = j12;
            while (j15 <= j14) {
                long j16 = ((j14 - j15) / 2) + j15;
                long g4 = g(j16);
                if (g4 < j10) {
                    j15 = j16 + 1;
                } else if (g4 > j10) {
                    j14 = j16 - 1;
                } else {
                    return j16;
                }
            }
            if (j15 == j12) {
                return j15;
            }
            return j14;
        }

        public final long g(long j10) {
            long j11;
            long j12 = this.f22117d;
            List<d> list = this.f22119f;
            if (list != null) {
                j11 = list.get((int) (j10 - j12)).f22126a - this.f22116c;
            } else {
                j11 = (j10 - j12) * this.f22118e;
            }
            return y.Q(j11, 1000000L, this.f22115b);
        }

        public abstract i h(long j10, j jVar);

        public boolean i() {
            if (this.f22119f != null) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static final class b extends a {

        /* renamed from: j, reason: collision with root package name */
        public final List<i> f22122j;

        public b(i iVar, long j10, long j11, long j12, long j13, List<d> list, long j14, List<i> list2, long j15, long j16) {
            super(iVar, j10, j11, j12, j13, list, j14, j15, j16);
            this.f22122j = list2;
        }

        @Override // l2.k.a
        public final long d(long j10) {
            return this.f22122j.size();
        }

        @Override // l2.k.a
        public final i h(long j10, j jVar) {
            return this.f22122j.get((int) (j10 - this.f22117d));
        }

        @Override // l2.k.a
        public final boolean i() {
            return true;
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static final class c extends a {

        /* renamed from: j, reason: collision with root package name */
        public final n f22123j;

        /* renamed from: k, reason: collision with root package name */
        public final n f22124k;

        /* renamed from: l, reason: collision with root package name */
        public final long f22125l;

        public c(i iVar, long j10, long j11, long j12, long j13, long j14, List<d> list, long j15, n nVar, n nVar2, long j16, long j17) {
            super(iVar, j10, j11, j12, j14, list, j15, j16, j17);
            this.f22123j = nVar;
            this.f22124k = nVar2;
            this.f22125l = j13;
        }

        @Override // l2.k
        public final i a(j jVar) {
            n nVar = this.f22123j;
            if (nVar != null) {
                androidx.media3.common.i iVar = jVar.f22103a;
                return new i(0L, -1L, nVar.a(iVar.f3962a, 0L, 0L, iVar.f3969p));
            }
            return this.f22114a;
        }

        @Override // l2.k.a
        public final long d(long j10) {
            if (this.f22119f != null) {
                return r0.size();
            }
            long j11 = this.f22125l;
            if (j11 != -1) {
                return (j11 - this.f22117d) + 1;
            }
            if (j10 == -9223372036854775807L) {
                return -1L;
            }
            BigInteger multiply = BigInteger.valueOf(j10).multiply(BigInteger.valueOf(this.f22115b));
            BigInteger multiply2 = BigInteger.valueOf(this.f22118e).multiply(BigInteger.valueOf(1000000L));
            RoundingMode roundingMode = RoundingMode.CEILING;
            int i10 = zd.a.f38312a;
            return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
        }

        @Override // l2.k.a
        public final i h(long j10, j jVar) {
            long j11;
            long j12 = this.f22117d;
            List<d> list = this.f22119f;
            if (list != null) {
                j11 = list.get((int) (j10 - j12)).f22126a;
            } else {
                j11 = (j10 - j12) * this.f22118e;
            }
            long j13 = j11;
            n nVar = this.f22124k;
            androidx.media3.common.i iVar = jVar.f22103a;
            return new i(0L, -1L, nVar.a(iVar.f3962a, j10, j13, iVar.f3969p));
        }
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final long f22126a;

        /* renamed from: b, reason: collision with root package name */
        public final long f22127b;

        public d(long j10, long j11) {
            this.f22126a = j10;
            this.f22127b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f22126a == dVar.f22126a && this.f22127b == dVar.f22127b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (((int) this.f22126a) * 31) + ((int) this.f22127b);
        }
    }

    public k(i iVar, long j10, long j11) {
        this.f22114a = iVar;
        this.f22115b = j10;
        this.f22116c = j11;
    }

    public i a(j jVar) {
        return this.f22114a;
    }

    /* compiled from: SegmentBase.java */
    /* loaded from: classes.dex */
    public static class e extends k {

        /* renamed from: d, reason: collision with root package name */
        public final long f22128d;

        /* renamed from: e, reason: collision with root package name */
        public final long f22129e;

        public e(i iVar, long j10, long j11, long j12, long j13) {
            super(iVar, j10, j11);
            this.f22128d = j12;
            this.f22129e = j13;
        }

        public e() {
            this(null, 1L, 0L, 0L, 0L);
        }
    }
}
