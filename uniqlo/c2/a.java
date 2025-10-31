package c2;

import ac.g;
import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import d2.y;
import java.util.Arrays;

/* compiled from: Cue.java */
/* loaded from: classes.dex */
public final class a implements androidx.media3.common.d {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final a2.d R;

    /* renamed from: z, reason: collision with root package name */
    public static final a f7026z;

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f7027a;

    /* renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f7028b;

    /* renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f7029c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f7030d;

    /* renamed from: e, reason: collision with root package name */
    public final float f7031e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7032f;

    /* renamed from: i, reason: collision with root package name */
    public final int f7033i;

    /* renamed from: p, reason: collision with root package name */
    public final float f7034p;

    /* renamed from: q, reason: collision with root package name */
    public final int f7035q;

    /* renamed from: r, reason: collision with root package name */
    public final float f7036r;

    /* renamed from: s, reason: collision with root package name */
    public final float f7037s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7038t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final int f7039v;

    /* renamed from: w, reason: collision with root package name */
    public final float f7040w;

    /* renamed from: x, reason: collision with root package name */
    public final int f7041x;

    /* renamed from: y, reason: collision with root package name */
    public final float f7042y;

    static {
        C0081a c0081a = new C0081a();
        c0081a.f7043a = "";
        f7026z = c0081a.a();
        A = y.G(0);
        B = y.G(1);
        C = y.G(2);
        D = y.G(3);
        E = y.G(4);
        F = y.G(5);
        G = y.G(6);
        H = y.G(7);
        I = y.G(8);
        J = y.G(9);
        K = y.G(10);
        L = y.G(11);
        M = y.G(12);
        N = y.G(13);
        O = y.G(14);
        P = y.G(15);
        Q = y.G(16);
        R = new a2.d(5);
    }

    public a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i10, int i11, float f11, int i12, int i13, float f12, float f13, float f14, boolean z10, int i14, int i15, float f15) {
        boolean z11;
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            if (bitmap == null) {
                z11 = true;
            } else {
                z11 = false;
            }
            g.c(z11);
        }
        if (charSequence instanceof Spanned) {
            this.f7027a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f7027a = charSequence.toString();
        } else {
            this.f7027a = null;
        }
        this.f7028b = alignment;
        this.f7029c = alignment2;
        this.f7030d = bitmap;
        this.f7031e = f10;
        this.f7032f = i10;
        this.f7033i = i11;
        this.f7034p = f11;
        this.f7035q = i12;
        this.f7036r = f13;
        this.f7037s = f14;
        this.f7038t = z10;
        this.u = i14;
        this.f7039v = i13;
        this.f7040w = f12;
        this.f7041x = i15;
        this.f7042y = f15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (TextUtils.equals(this.f7027a, aVar.f7027a) && this.f7028b == aVar.f7028b && this.f7029c == aVar.f7029c) {
            Bitmap bitmap = aVar.f7030d;
            Bitmap bitmap2 = this.f7030d;
            if (bitmap2 != null ? !(bitmap == null || !bitmap2.sameAs(bitmap)) : bitmap == null) {
                if (this.f7031e == aVar.f7031e && this.f7032f == aVar.f7032f && this.f7033i == aVar.f7033i && this.f7034p == aVar.f7034p && this.f7035q == aVar.f7035q && this.f7036r == aVar.f7036r && this.f7037s == aVar.f7037s && this.f7038t == aVar.f7038t && this.u == aVar.u && this.f7039v == aVar.f7039v && this.f7040w == aVar.f7040w && this.f7041x == aVar.f7041x && this.f7042y == aVar.f7042y) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7027a, this.f7028b, this.f7029c, this.f7030d, Float.valueOf(this.f7031e), Integer.valueOf(this.f7032f), Integer.valueOf(this.f7033i), Float.valueOf(this.f7034p), Integer.valueOf(this.f7035q), Float.valueOf(this.f7036r), Float.valueOf(this.f7037s), Boolean.valueOf(this.f7038t), Integer.valueOf(this.u), Integer.valueOf(this.f7039v), Float.valueOf(this.f7040w), Integer.valueOf(this.f7041x), Float.valueOf(this.f7042y)});
    }

    /* compiled from: Cue.java */
    /* renamed from: c2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0081a {

        /* renamed from: a, reason: collision with root package name */
        public CharSequence f7043a;

        /* renamed from: b, reason: collision with root package name */
        public Bitmap f7044b;

        /* renamed from: c, reason: collision with root package name */
        public Layout.Alignment f7045c;

        /* renamed from: d, reason: collision with root package name */
        public Layout.Alignment f7046d;

        /* renamed from: e, reason: collision with root package name */
        public float f7047e;

        /* renamed from: f, reason: collision with root package name */
        public int f7048f;

        /* renamed from: g, reason: collision with root package name */
        public int f7049g;
        public float h;

        /* renamed from: i, reason: collision with root package name */
        public int f7050i;

        /* renamed from: j, reason: collision with root package name */
        public int f7051j;

        /* renamed from: k, reason: collision with root package name */
        public float f7052k;

        /* renamed from: l, reason: collision with root package name */
        public float f7053l;

        /* renamed from: m, reason: collision with root package name */
        public float f7054m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f7055n;

        /* renamed from: o, reason: collision with root package name */
        public int f7056o;

        /* renamed from: p, reason: collision with root package name */
        public int f7057p;

        /* renamed from: q, reason: collision with root package name */
        public float f7058q;

        public C0081a() {
            this.f7043a = null;
            this.f7044b = null;
            this.f7045c = null;
            this.f7046d = null;
            this.f7047e = -3.4028235E38f;
            this.f7048f = Integer.MIN_VALUE;
            this.f7049g = Integer.MIN_VALUE;
            this.h = -3.4028235E38f;
            this.f7050i = Integer.MIN_VALUE;
            this.f7051j = Integer.MIN_VALUE;
            this.f7052k = -3.4028235E38f;
            this.f7053l = -3.4028235E38f;
            this.f7054m = -3.4028235E38f;
            this.f7055n = false;
            this.f7056o = -16777216;
            this.f7057p = Integer.MIN_VALUE;
        }

        public final a a() {
            return new a(this.f7043a, this.f7045c, this.f7046d, this.f7044b, this.f7047e, this.f7048f, this.f7049g, this.h, this.f7050i, this.f7051j, this.f7052k, this.f7053l, this.f7054m, this.f7055n, this.f7056o, this.f7057p, this.f7058q);
        }

        public C0081a(a aVar) {
            this.f7043a = aVar.f7027a;
            this.f7044b = aVar.f7030d;
            this.f7045c = aVar.f7028b;
            this.f7046d = aVar.f7029c;
            this.f7047e = aVar.f7031e;
            this.f7048f = aVar.f7032f;
            this.f7049g = aVar.f7033i;
            this.h = aVar.f7034p;
            this.f7050i = aVar.f7035q;
            this.f7051j = aVar.f7039v;
            this.f7052k = aVar.f7040w;
            this.f7053l = aVar.f7036r;
            this.f7054m = aVar.f7037s;
            this.f7055n = aVar.f7038t;
            this.f7056o = aVar.u;
            this.f7057p = aVar.f7041x;
            this.f7058q = aVar.f7042y;
        }
    }
}
