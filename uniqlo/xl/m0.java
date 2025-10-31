package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductNextModelBusinessModel.kt */
/* loaded from: classes2.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35981a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35982b;

    /* renamed from: c, reason: collision with root package name */
    public final float f35983c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f35984d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f35985e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f35986f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f35987g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<String> f35988i;

    /* renamed from: j, reason: collision with root package name */
    public final int f35989j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f35990k;

    /* renamed from: l, reason: collision with root package name */
    public final float f35991l;

    /* renamed from: m, reason: collision with root package name */
    public final String f35992m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f35993n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f35994o;

    /* renamed from: p, reason: collision with root package name */
    public final List<g0> f35995p;

    /* renamed from: q, reason: collision with root package name */
    public final String f35996q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f35997r;

    /* renamed from: s, reason: collision with root package name */
    public final String f35998s;

    /* renamed from: t, reason: collision with root package name */
    public final Float f35999t;
    public final String u;

    /* renamed from: v, reason: collision with root package name */
    public final List<am.i> f36000v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final String f36001w;

    public m0(@NotNull String name, @NotNull String currency, float f10, boolean z10, @NotNull String imageUrl, @NotNull String productId, @NotNull String l1Id, String str, @NotNull List<String> colorChip, int i10, @NotNull String rateCountText, float f11, String str2, @NotNull String repColorDisplayCode, @NotNull String repColorCode, List<g0> list, String str3, boolean z11, String str4, Float f12, String str5, List<am.i> list2, @NotNull String sizesDisplayText) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorChip, "colorChip");
        Intrinsics.checkNotNullParameter(rateCountText, "rateCountText");
        Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
        Intrinsics.checkNotNullParameter(repColorCode, "repColorCode");
        Intrinsics.checkNotNullParameter(sizesDisplayText, "sizesDisplayText");
        this.f35981a = name;
        this.f35982b = currency;
        this.f35983c = f10;
        this.f35984d = z10;
        this.f35985e = imageUrl;
        this.f35986f = productId;
        this.f35987g = l1Id;
        this.h = str;
        this.f35988i = colorChip;
        this.f35989j = i10;
        this.f35990k = rateCountText;
        this.f35991l = f11;
        this.f35992m = str2;
        this.f35993n = repColorDisplayCode;
        this.f35994o = repColorCode;
        this.f35995p = list;
        this.f35996q = str3;
        this.f35997r = z11;
        this.f35998s = str4;
        this.f35999t = f12;
        this.u = str5;
        this.f36000v = list2;
        this.f36001w = sizesDisplayText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        if (Intrinsics.a(this.f35981a, m0Var.f35981a) && Intrinsics.a(this.f35982b, m0Var.f35982b) && Float.compare(this.f35983c, m0Var.f35983c) == 0 && this.f35984d == m0Var.f35984d && Intrinsics.a(this.f35985e, m0Var.f35985e) && Intrinsics.a(this.f35986f, m0Var.f35986f) && Intrinsics.a(this.f35987g, m0Var.f35987g) && Intrinsics.a(this.h, m0Var.h) && Intrinsics.a(this.f35988i, m0Var.f35988i) && this.f35989j == m0Var.f35989j && Intrinsics.a(this.f35990k, m0Var.f35990k) && Float.compare(this.f35991l, m0Var.f35991l) == 0 && Intrinsics.a(this.f35992m, m0Var.f35992m) && Intrinsics.a(this.f35993n, m0Var.f35993n) && Intrinsics.a(this.f35994o, m0Var.f35994o) && Intrinsics.a(this.f35995p, m0Var.f35995p) && Intrinsics.a(this.f35996q, m0Var.f35996q) && this.f35997r == m0Var.f35997r && Intrinsics.a(this.f35998s, m0Var.f35998s) && Intrinsics.a(this.f35999t, m0Var.f35999t) && Intrinsics.a(this.u, m0Var.u) && Intrinsics.a(this.f36000v, m0Var.f36000v) && Intrinsics.a(this.f36001w, m0Var.f36001w)) {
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
        int d5 = a0.a.d(this.f35987g, a0.a.d(this.f35986f, a0.a.d(this.f35985e, a0.f.d(this.f35984d, ag.x.b(this.f35983c, a0.a.d(this.f35982b, this.f35981a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        int i10 = 0;
        String str = this.h;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int b9 = ag.x.b(this.f35991l, a0.a.d(this.f35990k, ag.x.c(this.f35989j, a2.p.c(this.f35988i, (d5 + hashCode) * 31, 31), 31), 31), 31);
        String str2 = this.f35992m;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int d10 = a0.a.d(this.f35994o, a0.a.d(this.f35993n, (b9 + hashCode2) * 31, 31), 31);
        List<g0> list = this.f35995p;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int i11 = (d10 + hashCode3) * 31;
        String str3 = this.f35996q;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int d11 = a0.f.d(this.f35997r, (i11 + hashCode4) * 31, 31);
        String str4 = this.f35998s;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i12 = (d11 + hashCode5) * 31;
        Float f10 = this.f35999t;
        if (f10 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = f10.hashCode();
        }
        int i13 = (i12 + hashCode6) * 31;
        String str5 = this.u;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i14 = (i13 + hashCode7) * 31;
        List<am.i> list2 = this.f36000v;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return this.f36001w.hashCode() + ((i14 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductItem(name=");
        sb2.append(this.f35981a);
        sb2.append(", currency=");
        sb2.append(this.f35982b);
        sb2.append(", price=");
        sb2.append(this.f35983c);
        sb2.append(", discounted=");
        sb2.append(this.f35984d);
        sb2.append(", imageUrl=");
        sb2.append(this.f35985e);
        sb2.append(", productId=");
        sb2.append(this.f35986f);
        sb2.append(", l1Id=");
        sb2.append(this.f35987g);
        sb2.append(", repL2Id=");
        sb2.append(this.h);
        sb2.append(", colorChip=");
        sb2.append(this.f35988i);
        sb2.append(", rateCount=");
        sb2.append(this.f35989j);
        sb2.append(", rateCountText=");
        sb2.append(this.f35990k);
        sb2.append(", rateAverage=");
        sb2.append(this.f35991l);
        sb2.append(", gender=");
        sb2.append(this.f35992m);
        sb2.append(", repColorDisplayCode=");
        sb2.append(this.f35993n);
        sb2.append(", repColorCode=");
        sb2.append(this.f35994o);
        sb2.append(", flags=");
        sb2.append(this.f35995p);
        sb2.append(", sizeRange=");
        sb2.append(this.f35996q);
        sb2.append(", isFavorite=");
        sb2.append(this.f35997r);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.f35998s);
        sb2.append(", dualPrice=");
        sb2.append(this.f35999t);
        sb2.append(", dualPriceCurrency=");
        sb2.append(this.u);
        sb2.append(", sizes=");
        sb2.append(this.f36000v);
        sb2.append(", sizesDisplayText=");
        return a0.a.n(sb2, this.f36001w, ")");
    }
}
