package b3;

import b3.d0;

/* compiled from: BinarySearchSeeker.java */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final a f6444a;

    /* renamed from: b, reason: collision with root package name */
    public final f f6445b;

    /* renamed from: c, reason: collision with root package name */
    public c f6446c;

    /* renamed from: d, reason: collision with root package name */
    public final int f6447d;

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static class a implements d0 {

        /* renamed from: a, reason: collision with root package name */
        public final d f6448a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6449b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6450c = 0;

        /* renamed from: d, reason: collision with root package name */
        public final long f6451d;

        /* renamed from: e, reason: collision with root package name */
        public final long f6452e;

        /* renamed from: f, reason: collision with root package name */
        public final long f6453f;

        /* renamed from: g, reason: collision with root package name */
        public final long f6454g;

        public a(d dVar, long j10, long j11, long j12, long j13, long j14) {
            this.f6448a = dVar;
            this.f6449b = j10;
            this.f6451d = j11;
            this.f6452e = j12;
            this.f6453f = j13;
            this.f6454g = j14;
        }

        @Override // b3.d0
        public final boolean e() {
            return true;
        }

        @Override // b3.d0
        public final d0.a i(long j10) {
            e0 e0Var = new e0(j10, c.a(this.f6448a.e(j10), this.f6450c, this.f6451d, this.f6452e, this.f6453f, this.f6454g));
            return new d0.a(e0Var, e0Var);
        }

        @Override // b3.d0
        public final long j() {
            return this.f6449b;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final long f6455a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6456b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6457c;

        /* renamed from: d, reason: collision with root package name */
        public long f6458d;

        /* renamed from: e, reason: collision with root package name */
        public long f6459e;

        /* renamed from: f, reason: collision with root package name */
        public long f6460f;

        /* renamed from: g, reason: collision with root package name */
        public long f6461g;
        public long h;

        public c(long j10, long j11, long j12, long j13, long j14, long j15, long j16) {
            this.f6455a = j10;
            this.f6456b = j11;
            this.f6458d = j12;
            this.f6459e = j13;
            this.f6460f = j14;
            this.f6461g = j15;
            this.f6457c = j16;
            this.h = a(j11, j12, j13, j14, j15, j16);
        }

        public static long a(long j10, long j11, long j12, long j13, long j14, long j15) {
            if (j13 + 1 < j14 && j11 + 1 < j12) {
                long j16 = ((float) (j10 - j11)) * (((float) (j14 - j13)) / ((float) (j12 - j11)));
                return d2.y.i(((j16 + j13) - j15) - (j16 / 20), j13, j14 - 1);
            }
            return j13;
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public interface d {
        long e(long j10);
    }

    /* compiled from: BinarySearchSeeker.java */
    /* renamed from: b3.e$e, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0071e {

        /* renamed from: d, reason: collision with root package name */
        public static final C0071e f6462d = new C0071e(-9223372036854775807L, -3, -1);

        /* renamed from: a, reason: collision with root package name */
        public final int f6463a;

        /* renamed from: b, reason: collision with root package name */
        public final long f6464b;

        /* renamed from: c, reason: collision with root package name */
        public final long f6465c;

        public C0071e(long j10, int i10, long j11) {
            this.f6463a = i10;
            this.f6464b = j10;
            this.f6465c = j11;
        }

        public static C0071e a(long j10) {
            return new C0071e(-9223372036854775807L, 0, j10);
        }
    }

    public e(d dVar, f fVar, long j10, long j11, long j12, long j13, long j14, int i10) {
        this.f6445b = fVar;
        this.f6447d = i10;
        this.f6444a = new a(dVar, j10, j11, j12, j13, j14);
    }

    public static int b(o oVar, long j10, c0 c0Var) {
        if (j10 == oVar.getPosition()) {
            return 0;
        }
        c0Var.f6433a = j10;
        return 1;
    }

    public final int a(o oVar, c0 c0Var) {
        boolean z10;
        while (true) {
            c cVar = this.f6446c;
            ac.g.j(cVar);
            long j10 = cVar.f6460f;
            long j11 = cVar.f6461g;
            long j12 = cVar.h;
            long j13 = j11 - j10;
            long j14 = this.f6447d;
            f fVar = this.f6445b;
            if (j13 <= j14) {
                this.f6446c = null;
                fVar.b();
                return b(oVar, j10, c0Var);
            }
            long position = j12 - oVar.getPosition();
            if (position >= 0 && position <= 262144) {
                oVar.j((int) position);
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return b(oVar, j12, c0Var);
            }
            oVar.i();
            C0071e a10 = fVar.a(oVar, cVar.f6456b);
            int i10 = a10.f6463a;
            if (i10 != -3) {
                long j15 = a10.f6464b;
                long j16 = a10.f6465c;
                if (i10 != -2) {
                    if (i10 != -1) {
                        if (i10 == 0) {
                            long position2 = j16 - oVar.getPosition();
                            if (position2 >= 0 && position2 <= 262144) {
                                oVar.j((int) position2);
                            }
                            this.f6446c = null;
                            fVar.b();
                            return b(oVar, j16, c0Var);
                        }
                        throw new IllegalStateException("Invalid case");
                    }
                    cVar.f6459e = j15;
                    cVar.f6461g = j16;
                    cVar.h = c.a(cVar.f6456b, cVar.f6458d, j15, cVar.f6460f, j16, cVar.f6457c);
                } else {
                    cVar.f6458d = j15;
                    cVar.f6460f = j16;
                    cVar.h = c.a(cVar.f6456b, j15, cVar.f6459e, j16, cVar.f6461g, cVar.f6457c);
                }
            } else {
                this.f6446c = null;
                fVar.b();
                return b(oVar, j12, c0Var);
            }
        }
    }

    public final void c(long j10) {
        c cVar = this.f6446c;
        if (cVar != null && cVar.f6455a == j10) {
            return;
        }
        a aVar = this.f6444a;
        this.f6446c = new c(j10, aVar.f6448a.e(j10), aVar.f6450c, aVar.f6451d, aVar.f6452e, aVar.f6453f, aVar.f6454g);
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public interface f {
        C0071e a(o oVar, long j10);

        default void b() {
        }
    }

    /* compiled from: BinarySearchSeeker.java */
    /* loaded from: classes.dex */
    public static final class b implements d {
        @Override // b3.e.d
        public final long e(long j10) {
            return j10;
        }
    }
}
