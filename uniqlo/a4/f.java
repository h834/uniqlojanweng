package a4;

import android.text.Layout;

/* compiled from: TtmlStyle.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public String f291a;

    /* renamed from: b, reason: collision with root package name */
    public int f292b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f293c;

    /* renamed from: d, reason: collision with root package name */
    public int f294d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f295e;

    /* renamed from: k, reason: collision with root package name */
    public float f300k;

    /* renamed from: l, reason: collision with root package name */
    public String f301l;

    /* renamed from: o, reason: collision with root package name */
    public Layout.Alignment f304o;

    /* renamed from: p, reason: collision with root package name */
    public Layout.Alignment f305p;

    /* renamed from: r, reason: collision with root package name */
    public b f307r;

    /* renamed from: f, reason: collision with root package name */
    public int f296f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f297g = -1;
    public int h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f298i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f299j = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f302m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f303n = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f306q = -1;

    /* renamed from: s, reason: collision with root package name */
    public float f308s = Float.MAX_VALUE;

    public final void a(f fVar) {
        int i10;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (fVar != null) {
            if (!this.f293c && fVar.f293c) {
                this.f292b = fVar.f292b;
                this.f293c = true;
            }
            if (this.h == -1) {
                this.h = fVar.h;
            }
            if (this.f298i == -1) {
                this.f298i = fVar.f298i;
            }
            if (this.f291a == null && (str = fVar.f291a) != null) {
                this.f291a = str;
            }
            if (this.f296f == -1) {
                this.f296f = fVar.f296f;
            }
            if (this.f297g == -1) {
                this.f297g = fVar.f297g;
            }
            if (this.f303n == -1) {
                this.f303n = fVar.f303n;
            }
            if (this.f304o == null && (alignment2 = fVar.f304o) != null) {
                this.f304o = alignment2;
            }
            if (this.f305p == null && (alignment = fVar.f305p) != null) {
                this.f305p = alignment;
            }
            if (this.f306q == -1) {
                this.f306q = fVar.f306q;
            }
            if (this.f299j == -1) {
                this.f299j = fVar.f299j;
                this.f300k = fVar.f300k;
            }
            if (this.f307r == null) {
                this.f307r = fVar.f307r;
            }
            if (this.f308s == Float.MAX_VALUE) {
                this.f308s = fVar.f308s;
            }
            if (!this.f295e && fVar.f295e) {
                this.f294d = fVar.f294d;
                this.f295e = true;
            }
            if (this.f302m == -1 && (i10 = fVar.f302m) != -1) {
                this.f302m = i10;
            }
        }
    }
}
