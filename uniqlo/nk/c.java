package nk;

import a0.f;
import a2.p;
import ag.x;
import gk.r;
import gk.s;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.g0;

/* compiled from: FavoriteProductsBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {
    public final boolean A;
    public final boolean B;
    public final String C;
    public final Boolean D;
    public final String E;
    public final String F;
    public final Integer G;
    public final boolean H;
    public final Float I;
    public final String J;
    public final String K;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24485a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final s f24486b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f24487c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f24488d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f24489e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f24490f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24491g;

    @NotNull
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final float f24492i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final r f24493j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f24494k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f24495l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f24496m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f24497n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f24498o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final String f24499p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f24500q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final String f24501r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f24502s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final String f24503t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f24504v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final List<g0> f24505w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f24506x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f24507y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f24508z;

    public c(@NotNull String productId, @NotNull s productType, @NotNull String l1Id, @NotNull String repL2Id, @NotNull String l2Id, @NotNull String imageUrl, String str, @NotNull String currency, float f10, @NotNull r onlineStockStatus, @NotNull String colorCode, @NotNull String colorDisplayCode, @NotNull String color, @NotNull String sizeDisplayCode, @NotNull String sizeCode, @NotNull String size, boolean z10, @NotNull String pldDisplayCode, @NotNull String pldCode, @NotNull String pld, boolean z11, @NotNull Map<String, String> chips, @NotNull List<g0> flags, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, String str2, Boolean bool, String str3, String str4, Integer num, boolean z17, Float f11, String str5, String str6) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(repL2Id, "repL2Id");
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(onlineStockStatus, "onlineStockStatus");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        Intrinsics.checkNotNullParameter(colorDisplayCode, "colorDisplayCode");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(sizeDisplayCode, "sizeDisplayCode");
        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(pldDisplayCode, "pldDisplayCode");
        Intrinsics.checkNotNullParameter(pldCode, "pldCode");
        Intrinsics.checkNotNullParameter(pld, "pld");
        Intrinsics.checkNotNullParameter(chips, "chips");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.f24485a = productId;
        this.f24486b = productType;
        this.f24487c = l1Id;
        this.f24488d = repL2Id;
        this.f24489e = l2Id;
        this.f24490f = imageUrl;
        this.f24491g = str;
        this.h = currency;
        this.f24492i = f10;
        this.f24493j = onlineStockStatus;
        this.f24494k = colorCode;
        this.f24495l = colorDisplayCode;
        this.f24496m = color;
        this.f24497n = sizeDisplayCode;
        this.f24498o = sizeCode;
        this.f24499p = size;
        this.f24500q = z10;
        this.f24501r = pldDisplayCode;
        this.f24502s = pldCode;
        this.f24503t = pld;
        this.u = z11;
        this.f24504v = chips;
        this.f24505w = flags;
        this.f24506x = z12;
        this.f24507y = z13;
        this.f24508z = z14;
        this.A = z15;
        this.B = z16;
        this.C = str2;
        this.D = bool;
        this.E = str3;
        this.F = str4;
        this.G = num;
        this.H = z17;
        this.I = f11;
        this.J = str5;
        this.K = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f24485a, cVar.f24485a) && this.f24486b == cVar.f24486b && Intrinsics.a(this.f24487c, cVar.f24487c) && Intrinsics.a(this.f24488d, cVar.f24488d) && Intrinsics.a(this.f24489e, cVar.f24489e) && Intrinsics.a(this.f24490f, cVar.f24490f) && Intrinsics.a(this.f24491g, cVar.f24491g) && Intrinsics.a(this.h, cVar.h) && Float.compare(this.f24492i, cVar.f24492i) == 0 && this.f24493j == cVar.f24493j && Intrinsics.a(this.f24494k, cVar.f24494k) && Intrinsics.a(this.f24495l, cVar.f24495l) && Intrinsics.a(this.f24496m, cVar.f24496m) && Intrinsics.a(this.f24497n, cVar.f24497n) && Intrinsics.a(this.f24498o, cVar.f24498o) && Intrinsics.a(this.f24499p, cVar.f24499p) && this.f24500q == cVar.f24500q && Intrinsics.a(this.f24501r, cVar.f24501r) && Intrinsics.a(this.f24502s, cVar.f24502s) && Intrinsics.a(this.f24503t, cVar.f24503t) && this.u == cVar.u && Intrinsics.a(this.f24504v, cVar.f24504v) && Intrinsics.a(this.f24505w, cVar.f24505w) && this.f24506x == cVar.f24506x && this.f24507y == cVar.f24507y && this.f24508z == cVar.f24508z && this.A == cVar.A && this.B == cVar.B && Intrinsics.a(this.C, cVar.C) && Intrinsics.a(this.D, cVar.D) && Intrinsics.a(this.E, cVar.E) && Intrinsics.a(this.F, cVar.F) && Intrinsics.a(this.G, cVar.G) && this.H == cVar.H && Intrinsics.a(this.I, cVar.I) && Intrinsics.a(this.J, cVar.J) && Intrinsics.a(this.K, cVar.K)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int d5 = a0.a.d(this.f24490f, a0.a.d(this.f24489e, a0.a.d(this.f24488d, a0.a.d(this.f24487c, (this.f24486b.hashCode() + (this.f24485a.hashCode() * 31)) * 31, 31), 31), 31), 31);
        int i10 = 0;
        String str = this.f24491g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d10 = f.d(this.B, f.d(this.A, f.d(this.f24508z, f.d(this.f24507y, f.d(this.f24506x, p.c(this.f24505w, (this.f24504v.hashCode() + f.d(this.u, a0.a.d(this.f24503t, a0.a.d(this.f24502s, a0.a.d(this.f24501r, f.d(this.f24500q, a0.a.d(this.f24499p, a0.a.d(this.f24498o, a0.a.d(this.f24497n, a0.a.d(this.f24496m, a0.a.d(this.f24495l, a0.a.d(this.f24494k, (this.f24493j.hashCode() + x.b(this.f24492i, a0.a.d(this.h, (d5 + hashCode) * 31, 31), 31)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31);
        String str2 = this.C;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (d10 + hashCode2) * 31;
        Boolean bool = this.D;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str3 = this.E;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str4 = this.F;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        Integer num = this.G;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int d11 = f.d(this.H, (i14 + hashCode6) * 31, 31);
        Float f10 = this.I;
        if (f10 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = f10.hashCode();
        }
        int i15 = (d11 + hashCode7) * 31;
        String str5 = this.J;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str6 = this.K;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteProductItemBusinessModel(productId=");
        sb2.append(this.f24485a);
        sb2.append(", productType=");
        sb2.append(this.f24486b);
        sb2.append(", l1Id=");
        sb2.append(this.f24487c);
        sb2.append(", repL2Id=");
        sb2.append(this.f24488d);
        sb2.append(", l2Id=");
        sb2.append(this.f24489e);
        sb2.append(", imageUrl=");
        sb2.append(this.f24490f);
        sb2.append(", name=");
        sb2.append(this.f24491g);
        sb2.append(", currency=");
        sb2.append(this.h);
        sb2.append(", price=");
        sb2.append(this.f24492i);
        sb2.append(", onlineStockStatus=");
        sb2.append(this.f24493j);
        sb2.append(", colorCode=");
        sb2.append(this.f24494k);
        sb2.append(", colorDisplayCode=");
        sb2.append(this.f24495l);
        sb2.append(", color=");
        sb2.append(this.f24496m);
        sb2.append(", sizeDisplayCode=");
        sb2.append(this.f24497n);
        sb2.append(", sizeCode=");
        sb2.append(this.f24498o);
        sb2.append(", size=");
        sb2.append(this.f24499p);
        sb2.append(", sizeHidden=");
        sb2.append(this.f24500q);
        sb2.append(", pldDisplayCode=");
        sb2.append(this.f24501r);
        sb2.append(", pldCode=");
        sb2.append(this.f24502s);
        sb2.append(", pld=");
        sb2.append(this.f24503t);
        sb2.append(", pldHidden=");
        sb2.append(this.u);
        sb2.append(", chips=");
        sb2.append(this.f24504v);
        sb2.append(", flags=");
        sb2.append(this.f24505w);
        sb2.append(", displayAvailable=");
        sb2.append(this.f24506x);
        sb2.append(", salesAvailable=");
        sb2.append(this.f24507y);
        sb2.append(", isSelectedColorFavorite=");
        sb2.append(this.f24508z);
        sb2.append(", discount=");
        sb2.append(this.A);
        sb2.append(", isRepresentative=");
        sb2.append(this.B);
        sb2.append(", alterationGroupId=");
        sb2.append(this.C);
        sb2.append(", backInStockAvailable=");
        sb2.append(this.D);
        sb2.append(", genderName=");
        sb2.append(this.E);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.F);
        sb2.append(", sortIndex=");
        sb2.append(this.G);
        sb2.append(", isV2=");
        sb2.append(this.H);
        sb2.append(", dualPrice=");
        sb2.append(this.I);
        sb2.append(", dualPriceCurrency=");
        sb2.append(this.J);
        sb2.append(", arrivalDescription=");
        return a0.a.n(sb2, this.K, ")");
    }
}
