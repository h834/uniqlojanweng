package a3;

/* compiled from: Projection.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final a f183a;

    /* renamed from: b, reason: collision with root package name */
    public final a f184b;

    /* renamed from: c, reason: collision with root package name */
    public final int f185c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f186d;

    /* compiled from: Projection.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final b[] f187a;

        public a(b... bVarArr) {
            this.f187a = bVarArr;
        }
    }

    /* compiled from: Projection.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f188a;

        /* renamed from: b, reason: collision with root package name */
        public final int f189b;

        /* renamed from: c, reason: collision with root package name */
        public final float[] f190c;

        /* renamed from: d, reason: collision with root package name */
        public final float[] f191d;

        public b(int i10, float[] fArr, float[] fArr2, int i11) {
            boolean z10;
            this.f188a = i10;
            if (fArr.length * 2 == fArr2.length * 3) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.c(z10);
            this.f190c = fArr;
            this.f191d = fArr2;
            this.f189b = i11;
        }
    }

    public e() {
        throw null;
    }

    public e(a aVar, a aVar2, int i10) {
        this.f183a = aVar;
        this.f184b = aVar2;
        this.f185c = i10;
        this.f186d = aVar == aVar2;
    }
}
