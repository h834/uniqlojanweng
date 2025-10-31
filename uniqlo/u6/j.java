package u6;

/* compiled from: DownsampleStrategy.java */
/* loaded from: classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final e f32177a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f32178b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f32179c;

    /* renamed from: d, reason: collision with root package name */
    public static final f f32180d;

    /* renamed from: e, reason: collision with root package name */
    public static final d f32181e;

    /* renamed from: f, reason: collision with root package name */
    public static final k6.f<j> f32182f;

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f32183g;

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public static class a extends j {
        @Override // u6.j
        public final g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // u6.j
        public final float b(int i10, int i11, int i12, int i13) {
            if (Math.min(i11 / i13, i10 / i12) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r1);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public static class b extends j {
        @Override // u6.j
        public final g a(int i10, int i11, int i12, int i13) {
            return g.MEMORY;
        }

        @Override // u6.j
        public final float b(int i10, int i11, int i12, int i13) {
            int ceil = (int) Math.ceil(Math.max(i11 / i13, i10 / i12));
            int i14 = 1;
            if (Math.max(1, Integer.highestOneBit(ceil)) >= ceil) {
                i14 = 0;
            }
            return 1.0f / (r2 << i14);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public static class c extends j {
        @Override // u6.j
        public final g a(int i10, int i11, int i12, int i13) {
            if (b(i10, i11, i12, i13) == 1.0f) {
                return g.QUALITY;
            }
            return j.f32177a.a(i10, i11, i12, i13);
        }

        @Override // u6.j
        public final float b(int i10, int i11, int i12, int i13) {
            return Math.min(1.0f, j.f32177a.b(i10, i11, i12, i13));
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public static class d extends j {
        @Override // u6.j
        public final g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // u6.j
        public final float b(int i10, int i11, int i12, int i13) {
            return Math.max(i12 / i10, i13 / i11);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public static class e extends j {
        @Override // u6.j
        public final g a(int i10, int i11, int i12, int i13) {
            if (j.f32183g) {
                return g.QUALITY;
            }
            return g.MEMORY;
        }

        @Override // u6.j
        public final float b(int i10, int i11, int i12, int i13) {
            if (j.f32183g) {
                return Math.min(i12 / i10, i13 / i11);
            }
            if (Math.max(i11 / i13, i10 / i12) == 0) {
                return 1.0f;
            }
            return 1.0f / Integer.highestOneBit(r2);
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public static class f extends j {
        @Override // u6.j
        public final g a(int i10, int i11, int i12, int i13) {
            return g.QUALITY;
        }

        @Override // u6.j
        public final float b(int i10, int i11, int i12, int i13) {
            return 1.0f;
        }
    }

    /* compiled from: DownsampleStrategy.java */
    /* loaded from: classes.dex */
    public enum g {
        MEMORY,
        QUALITY
    }

    static {
        new a();
        new b();
        f32177a = new e();
        f32178b = new c();
        d dVar = new d();
        f32179c = dVar;
        f32180d = new f();
        f32181e = dVar;
        f32182f = k6.f.a(dVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f32183g = true;
    }

    public abstract g a(int i10, int i11, int i12, int i13);

    public abstract float b(int i10, int i11, int i12, int i13);
}
