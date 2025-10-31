package bi;

/* compiled from: GenericGF.java */
/* loaded from: classes2.dex */
public final class a {
    public static final a h = new a(4201, 4096, 1);

    /* renamed from: i, reason: collision with root package name */
    public static final a f6812i = new a(1033, 1024, 1);

    /* renamed from: j, reason: collision with root package name */
    public static final a f6813j;

    /* renamed from: k, reason: collision with root package name */
    public static final a f6814k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f6815l;

    /* renamed from: m, reason: collision with root package name */
    public static final a f6816m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f6817n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f6818o;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f6819a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6820b;

    /* renamed from: c, reason: collision with root package name */
    public final b f6821c;

    /* renamed from: d, reason: collision with root package name */
    public final b f6822d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6823e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6824f;

    /* renamed from: g, reason: collision with root package name */
    public final int f6825g;

    static {
        a aVar = new a(67, 64, 1);
        f6813j = aVar;
        f6814k = new a(19, 16, 1);
        f6815l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f6816m = aVar2;
        f6817n = aVar2;
        f6818o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f6824f = i10;
        this.f6823e = i11;
        this.f6825g = i12;
        this.f6819a = new int[i11];
        this.f6820b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f6819a[i14] = i13;
            i13 <<= 1;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f6820b[this.f6819a[i15]] = i15;
        }
        this.f6821c = new b(this, new int[]{0});
        this.f6822d = new b(this, new int[]{1});
    }

    public final b a(int i10, int i11) {
        if (i10 >= 0) {
            if (i11 == 0) {
                return this.f6821c;
            }
            int[] iArr = new int[i10 + 1];
            iArr[0] = i11;
            return new b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    public final int b(int i10) {
        if (i10 != 0) {
            return this.f6819a[(this.f6823e - this.f6820b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    public final int c(int i10, int i11) {
        if (i10 != 0 && i11 != 0) {
            int[] iArr = this.f6820b;
            return this.f6819a[(iArr[i10] + iArr[i11]) % (this.f6823e - 1)];
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f6824f));
        sb2.append(',');
        return androidx.activity.b.g(sb2, this.f6823e, ')');
    }
}
