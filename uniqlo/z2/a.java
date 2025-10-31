package z2;

import java.util.Arrays;

/* compiled from: FixedFrameRateEstimator.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public boolean f37858c;

    /* renamed from: e, reason: collision with root package name */
    public int f37860e;

    /* renamed from: a, reason: collision with root package name */
    public C0542a f37856a = new C0542a();

    /* renamed from: b, reason: collision with root package name */
    public C0542a f37857b = new C0542a();

    /* renamed from: d, reason: collision with root package name */
    public long f37859d = -9223372036854775807L;

    /* compiled from: FixedFrameRateEstimator.java */
    /* renamed from: z2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0542a {

        /* renamed from: a, reason: collision with root package name */
        public long f37861a;

        /* renamed from: b, reason: collision with root package name */
        public long f37862b;

        /* renamed from: c, reason: collision with root package name */
        public long f37863c;

        /* renamed from: d, reason: collision with root package name */
        public long f37864d;

        /* renamed from: e, reason: collision with root package name */
        public long f37865e;

        /* renamed from: f, reason: collision with root package name */
        public long f37866f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean[] f37867g = new boolean[15];
        public int h;

        public final boolean a() {
            if (this.f37864d > 15 && this.h == 0) {
                return true;
            }
            return false;
        }

        public final void b(long j10) {
            long j11 = this.f37864d;
            if (j11 == 0) {
                this.f37861a = j10;
            } else if (j11 == 1) {
                long j12 = j10 - this.f37861a;
                this.f37862b = j12;
                this.f37866f = j12;
                this.f37865e = 1L;
            } else {
                long j13 = j10 - this.f37863c;
                int i10 = (int) (j11 % 15);
                long abs = Math.abs(j13 - this.f37862b);
                boolean[] zArr = this.f37867g;
                if (abs <= 1000000) {
                    this.f37865e++;
                    this.f37866f += j13;
                    if (zArr[i10]) {
                        zArr[i10] = false;
                        this.h--;
                    }
                } else if (!zArr[i10]) {
                    zArr[i10] = true;
                    this.h++;
                }
            }
            this.f37864d++;
            this.f37863c = j10;
        }

        public final void c() {
            this.f37864d = 0L;
            this.f37865e = 0L;
            this.f37866f = 0L;
            this.h = 0;
            Arrays.fill(this.f37867g, false);
        }
    }

    public final boolean a() {
        return this.f37856a.a();
    }
}
