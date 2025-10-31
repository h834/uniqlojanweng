package di;

/* compiled from: Version.java */
/* loaded from: classes2.dex */
public final class d {
    public static final d[] h = {new d(1, 10, 10, 8, 8, new b(5, new a(1, 3))), new d(2, 12, 12, 10, 10, new b(7, new a(1, 5))), new d(3, 14, 14, 12, 12, new b(10, new a(1, 8))), new d(4, 16, 16, 14, 14, new b(12, new a(1, 12))), new d(5, 18, 18, 16, 16, new b(14, new a(1, 18))), new d(6, 20, 20, 18, 18, new b(18, new a(1, 22))), new d(7, 22, 22, 20, 20, new b(20, new a(1, 30))), new d(8, 24, 24, 22, 22, new b(24, new a(1, 36))), new d(9, 26, 26, 24, 24, new b(28, new a(1, 44))), new d(10, 32, 32, 14, 14, new b(36, new a(1, 62))), new d(11, 36, 36, 16, 16, new b(42, new a(1, 86))), new d(12, 40, 40, 18, 18, new b(48, new a(1, 114))), new d(13, 44, 44, 20, 20, new b(56, new a(1, 144))), new d(14, 48, 48, 22, 22, new b(68, new a(1, 174))), new d(15, 52, 52, 24, 24, new b(42, new a(2, 102))), new d(16, 64, 64, 14, 14, new b(56, new a(2, 140))), new d(17, 72, 72, 16, 16, new b(36, new a(4, 92))), new d(18, 80, 80, 18, 18, new b(48, new a(4, 114))), new d(19, 88, 88, 20, 20, new b(56, new a(4, 144))), new d(20, 96, 96, 22, 22, new b(68, new a(4, 174))), new d(21, 104, 104, 24, 24, new b(56, new a(6, 136))), new d(22, 120, 120, 18, 18, new b(68, new a(6, 175))), new d(23, 132, 132, 20, 20, new b(62, new a(8, 163))), new d(24, 144, 144, 22, 22, new b(new a(8, 156), new a(2, 155))), new d(25, 8, 18, 6, 16, new b(7, new a(1, 5))), new d(26, 8, 32, 6, 14, new b(11, new a(1, 10))), new d(27, 12, 26, 10, 24, new b(14, new a(1, 16))), new d(28, 12, 36, 10, 16, new b(18, new a(1, 22))), new d(29, 16, 36, 14, 16, new b(24, new a(1, 32))), new d(30, 16, 48, 14, 22, new b(28, new a(1, 49)))};

    /* renamed from: a, reason: collision with root package name */
    public final int f11966a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11967b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11968c;

    /* renamed from: d, reason: collision with root package name */
    public final int f11969d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11970e;

    /* renamed from: f, reason: collision with root package name */
    public final b f11971f;

    /* renamed from: g, reason: collision with root package name */
    public final int f11972g;

    /* compiled from: Version.java */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f11973a;

        /* renamed from: b, reason: collision with root package name */
        public final int f11974b;

        public a(int i10, int i11) {
            this.f11973a = i10;
            this.f11974b = i11;
        }
    }

    public d(int i10, int i11, int i12, int i13, int i14, b bVar) {
        this.f11966a = i10;
        this.f11967b = i11;
        this.f11968c = i12;
        this.f11969d = i13;
        this.f11970e = i14;
        this.f11971f = bVar;
        int i15 = 0;
        for (a aVar : bVar.f11976b) {
            i15 += (aVar.f11974b + bVar.f11975a) * aVar.f11973a;
        }
        this.f11972g = i15;
    }

    public final String toString() {
        return String.valueOf(this.f11966a);
    }

    /* compiled from: Version.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f11975a;

        /* renamed from: b, reason: collision with root package name */
        public final a[] f11976b;

        public b(int i10, a aVar) {
            this.f11975a = i10;
            this.f11976b = new a[]{aVar};
        }

        public b(a aVar, a aVar2) {
            this.f11975a = 62;
            this.f11976b = new a[]{aVar, aVar2};
        }
    }
}
