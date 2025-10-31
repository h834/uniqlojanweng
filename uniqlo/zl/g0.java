package zl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class g0 extends f0 {
    public final String A;
    public final Float B;
    public final String C;
    public final Boolean D;
    public h1.n E;
    public final boolean F;

    @NotNull
    public final String G;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f38611a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f38612b;

    /* renamed from: c, reason: collision with root package name */
    public final float f38613c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f38614d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f38615e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f38616f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f38617i;

    /* renamed from: p, reason: collision with root package name */
    public final String f38618p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final List<String> f38619q;

    /* renamed from: r, reason: collision with root package name */
    public final int f38620r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f38621s;

    /* renamed from: t, reason: collision with root package name */
    public final float f38622t;
    public final String u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f38623v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final String f38624w;

    /* renamed from: x, reason: collision with root package name */
    public final List<xl.g0> f38625x;

    /* renamed from: y, reason: collision with root package name */
    public final String f38626y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f38627z;

    public g0(@NotNull String name, @NotNull String currency, float f10, boolean z10, @NotNull String imageUrl, @NotNull String productId, @NotNull String l1Id, String str, @NotNull List<String> colorChip, int i10, @NotNull String rateCountText, float f11, String str2, @NotNull String repColorDisplayCode, @NotNull String repColorCode, List<xl.g0> list, String str3, boolean z11, String str4, Float f12, String str5, Boolean bool) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorChip, "colorChip");
        Intrinsics.checkNotNullParameter(rateCountText, "rateCountText");
        Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
        Intrinsics.checkNotNullParameter(repColorCode, "repColorCode");
        this.f38611a = name;
        this.f38612b = currency;
        this.f38613c = f10;
        this.f38614d = z10;
        this.f38615e = imageUrl;
        this.f38616f = productId;
        this.f38617i = l1Id;
        this.f38618p = str;
        this.f38619q = colorChip;
        this.f38620r = i10;
        this.f38621s = rateCountText;
        this.f38622t = f11;
        String str6 = str2;
        this.u = str6;
        this.f38623v = repColorDisplayCode;
        this.f38624w = repColorCode;
        this.f38625x = list;
        String str7 = str3;
        this.f38626y = str7;
        this.f38627z = z11;
        this.A = str4;
        this.B = f12;
        this.C = str5;
        this.D = bool;
        this.F = lj.o0.f(str3) || lj.o0.f(str2);
        String[] elements = new String[2];
        elements[0] = lj.o0.f(str2) ? str6 : null;
        elements[1] = lj.o0.f(str3) ? str7 : null;
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.G = zr.z.z(zr.m.h(elements), ", ", null, null, null, 62);
    }

    public static g0 a(g0 g0Var, boolean z10) {
        String name = g0Var.f38611a;
        String currency = g0Var.f38612b;
        float f10 = g0Var.f38613c;
        boolean z11 = g0Var.f38614d;
        String imageUrl = g0Var.f38615e;
        String productId = g0Var.f38616f;
        String l1Id = g0Var.f38617i;
        String str = g0Var.f38618p;
        List<String> colorChip = g0Var.f38619q;
        int i10 = g0Var.f38620r;
        String rateCountText = g0Var.f38621s;
        float f11 = g0Var.f38622t;
        String str2 = g0Var.u;
        String repColorDisplayCode = g0Var.f38623v;
        String repColorCode = g0Var.f38624w;
        List<xl.g0> list = g0Var.f38625x;
        String str3 = g0Var.f38626y;
        String str4 = g0Var.A;
        Float f12 = g0Var.B;
        String str5 = g0Var.C;
        Boolean bool = g0Var.D;
        g0Var.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorChip, "colorChip");
        Intrinsics.checkNotNullParameter(rateCountText, "rateCountText");
        Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
        Intrinsics.checkNotNullParameter(repColorCode, "repColorCode");
        return new g0(name, currency, f10, z11, imageUrl, productId, l1Id, str, colorChip, i10, rateCountText, f11, str2, repColorDisplayCode, repColorCode, list, str3, z10, str4, f12, str5, bool);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (Intrinsics.a(this.f38611a, g0Var.f38611a) && Intrinsics.a(this.f38612b, g0Var.f38612b) && Float.compare(this.f38613c, g0Var.f38613c) == 0 && this.f38614d == g0Var.f38614d && Intrinsics.a(this.f38615e, g0Var.f38615e) && Intrinsics.a(this.f38616f, g0Var.f38616f) && Intrinsics.a(this.f38617i, g0Var.f38617i) && Intrinsics.a(this.f38618p, g0Var.f38618p) && Intrinsics.a(this.f38619q, g0Var.f38619q) && this.f38620r == g0Var.f38620r && Intrinsics.a(this.f38621s, g0Var.f38621s) && Float.compare(this.f38622t, g0Var.f38622t) == 0 && Intrinsics.a(this.u, g0Var.u) && Intrinsics.a(this.f38623v, g0Var.f38623v) && Intrinsics.a(this.f38624w, g0Var.f38624w) && Intrinsics.a(this.f38625x, g0Var.f38625x) && Intrinsics.a(this.f38626y, g0Var.f38626y) && this.f38627z == g0Var.f38627z && Intrinsics.a(this.A, g0Var.A) && Intrinsics.a(this.B, g0Var.B) && Intrinsics.a(this.C, g0Var.C) && Intrinsics.a(this.D, g0Var.D)) {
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
        int d5 = a0.a.d(this.f38617i, a0.a.d(this.f38616f, a0.a.d(this.f38615e, a0.f.d(this.f38614d, ag.x.b(this.f38613c, a0.a.d(this.f38612b, this.f38611a.hashCode() * 31, 31), 31), 31), 31), 31), 31);
        int i10 = 0;
        String str = this.f38618p;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int b9 = ag.x.b(this.f38622t, a0.a.d(this.f38621s, ag.x.c(this.f38620r, a2.p.c(this.f38619q, (d5 + hashCode) * 31, 31), 31), 31), 31);
        String str2 = this.u;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int d10 = a0.a.d(this.f38624w, a0.a.d(this.f38623v, (b9 + hashCode2) * 31, 31), 31);
        List<xl.g0> list = this.f38625x;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int i11 = (d10 + hashCode3) * 31;
        String str3 = this.f38626y;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int d11 = a0.f.d(this.f38627z, (i11 + hashCode4) * 31, 31);
        String str4 = this.A;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i12 = (d11 + hashCode5) * 31;
        Float f10 = this.B;
        if (f10 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = f10.hashCode();
        }
        int i13 = (i12 + hashCode6) * 31;
        String str5 = this.C;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i14 = (i13 + hashCode7) * 31;
        Boolean bool = this.D;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductItem(name=" + this.f38611a + ", currency=" + this.f38612b + ", price=" + this.f38613c + ", discounted=" + this.f38614d + ", imageUrl=" + this.f38615e + ", productId=" + this.f38616f + ", l1Id=" + this.f38617i + ", repL2Id=" + this.f38618p + ", colorChip=" + this.f38619q + ", rateCount=" + this.f38620r + ", rateCountText=" + this.f38621s + ", rateAverage=" + this.f38622t + ", gender=" + this.u + ", repColorDisplayCode=" + this.f38623v + ", repColorCode=" + this.f38624w + ", flags=" + this.f38625x + ", sizeRange=" + this.f38626y + ", isFavorite=" + this.f38627z + ", priceGroupSequence=" + this.A + ", dualPrice=" + this.B + ", dualPriceCurrency=" + this.C + ", storeStockOnly=" + this.D + ")";
    }
}
