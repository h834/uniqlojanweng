package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCollectionBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f35813a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35814b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35815c;

    /* renamed from: d, reason: collision with root package name */
    public final Float f35816d;

    /* renamed from: e, reason: collision with root package name */
    public final String f35817e;

    /* renamed from: f, reason: collision with root package name */
    public final List<g0> f35818f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f35819g;
    public Boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final List<String> f35820i;

    /* renamed from: j, reason: collision with root package name */
    public final String f35821j;

    /* renamed from: k, reason: collision with root package name */
    public final String f35822k;

    /* renamed from: l, reason: collision with root package name */
    public final String f35823l;

    /* renamed from: m, reason: collision with root package name */
    public final String f35824m;

    /* renamed from: n, reason: collision with root package name */
    public final Float f35825n;

    /* renamed from: o, reason: collision with root package name */
    public final String f35826o;

    /* renamed from: p, reason: collision with root package name */
    public final String f35827p;

    /* renamed from: q, reason: collision with root package name */
    public final String f35828q;

    /* renamed from: r, reason: collision with root package name */
    public final List<am.i> f35829r;

    /* renamed from: s, reason: collision with root package name */
    public final List<am.d> f35830s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final String f35831t;
    public final Integer u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f35832v;

    /* renamed from: w, reason: collision with root package name */
    public final Float f35833w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final h1.n f35834x;

    public b0(String str, String str2, String str3, Float f10, String str4, List<g0> list, Boolean bool, Boolean bool2, List<String> list2, String str5, String str6, String str7, String str8, Float f11, String str9, String str10, String str11, List<am.i> list3, List<am.d> list4, @NotNull String sizeRange, Integer num, @NotNull String rateCountText, Float f12) {
        Intrinsics.checkNotNullParameter(sizeRange, "sizeRange");
        Intrinsics.checkNotNullParameter(rateCountText, "rateCountText");
        this.f35813a = str;
        this.f35814b = str2;
        this.f35815c = str3;
        this.f35816d = f10;
        this.f35817e = str4;
        this.f35818f = list;
        this.f35819g = bool;
        this.h = bool2;
        this.f35820i = list2;
        this.f35821j = str5;
        this.f35822k = str6;
        this.f35823l = str7;
        this.f35824m = str8;
        this.f35825n = f11;
        this.f35826o = str9;
        this.f35827p = str10;
        this.f35828q = str11;
        this.f35829r = list3;
        this.f35830s = list4;
        this.f35831t = sizeRange;
        this.u = num;
        this.f35832v = rateCountText;
        this.f35833w = f12;
        this.f35834x = new h1.n(Intrinsics.a(bool2, Boolean.TRUE));
    }

    public static b0 a(b0 b0Var, Boolean bool, String str, int i10) {
        String str2;
        String str3;
        String str4;
        Float f10;
        String str5;
        List<g0> list;
        Boolean bool2;
        Boolean bool3;
        List<String> list2;
        String str6;
        String str7;
        String str8;
        String str9;
        Float f11;
        String str10;
        String str11;
        String str12;
        List<am.i> list3;
        List<am.d> list4;
        String sizeRange;
        Integer num;
        String rateCountText;
        Float f12 = null;
        if ((i10 & 1) != 0) {
            str2 = b0Var.f35813a;
        } else {
            str2 = null;
        }
        if ((i10 & 2) != 0) {
            str3 = b0Var.f35814b;
        } else {
            str3 = null;
        }
        if ((i10 & 4) != 0) {
            str4 = b0Var.f35815c;
        } else {
            str4 = null;
        }
        if ((i10 & 8) != 0) {
            f10 = b0Var.f35816d;
        } else {
            f10 = null;
        }
        if ((i10 & 16) != 0) {
            str5 = b0Var.f35817e;
        } else {
            str5 = null;
        }
        if ((i10 & 32) != 0) {
            list = b0Var.f35818f;
        } else {
            list = null;
        }
        if ((i10 & 64) != 0) {
            bool2 = b0Var.f35819g;
        } else {
            bool2 = null;
        }
        if ((i10 & 128) != 0) {
            bool3 = b0Var.h;
        } else {
            bool3 = bool;
        }
        if ((i10 & 256) != 0) {
            list2 = b0Var.f35820i;
        } else {
            list2 = null;
        }
        if ((i10 & 512) != 0) {
            str6 = b0Var.f35821j;
        } else {
            str6 = null;
        }
        if ((i10 & 1024) != 0) {
            str7 = b0Var.f35822k;
        } else {
            str7 = null;
        }
        if ((i10 & 2048) != 0) {
            str8 = b0Var.f35823l;
        } else {
            str8 = null;
        }
        if ((i10 & 4096) != 0) {
            str9 = b0Var.f35824m;
        } else {
            str9 = null;
        }
        if ((i10 & 8192) != 0) {
            f11 = b0Var.f35825n;
        } else {
            f11 = null;
        }
        if ((i10 & 16384) != 0) {
            str10 = b0Var.f35826o;
        } else {
            str10 = null;
        }
        if ((32768 & i10) != 0) {
            str11 = b0Var.f35827p;
        } else {
            str11 = str;
        }
        if ((65536 & i10) != 0) {
            str12 = b0Var.f35828q;
        } else {
            str12 = null;
        }
        if ((131072 & i10) != 0) {
            list3 = b0Var.f35829r;
        } else {
            list3 = null;
        }
        if ((262144 & i10) != 0) {
            list4 = b0Var.f35830s;
        } else {
            list4 = null;
        }
        if ((524288 & i10) != 0) {
            sizeRange = b0Var.f35831t;
        } else {
            sizeRange = null;
        }
        if ((1048576 & i10) != 0) {
            num = b0Var.u;
        } else {
            num = null;
        }
        if ((2097152 & i10) != 0) {
            rateCountText = b0Var.f35832v;
        } else {
            rateCountText = null;
        }
        if ((i10 & 4194304) != 0) {
            f12 = b0Var.f35833w;
        }
        Float f13 = f12;
        b0Var.getClass();
        Intrinsics.checkNotNullParameter(sizeRange, "sizeRange");
        Intrinsics.checkNotNullParameter(rateCountText, "rateCountText");
        return new b0(str2, str3, str4, f10, str5, list, bool2, bool3, list2, str6, str7, str8, str9, f11, str10, str11, str12, list3, list4, sizeRange, num, rateCountText, f13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (Intrinsics.a(this.f35813a, b0Var.f35813a) && Intrinsics.a(this.f35814b, b0Var.f35814b) && Intrinsics.a(this.f35815c, b0Var.f35815c) && Intrinsics.a(this.f35816d, b0Var.f35816d) && Intrinsics.a(this.f35817e, b0Var.f35817e) && Intrinsics.a(this.f35818f, b0Var.f35818f) && Intrinsics.a(this.f35819g, b0Var.f35819g) && Intrinsics.a(this.h, b0Var.h) && Intrinsics.a(this.f35820i, b0Var.f35820i) && Intrinsics.a(this.f35821j, b0Var.f35821j) && Intrinsics.a(this.f35822k, b0Var.f35822k) && Intrinsics.a(this.f35823l, b0Var.f35823l) && Intrinsics.a(this.f35824m, b0Var.f35824m) && Intrinsics.a(this.f35825n, b0Var.f35825n) && Intrinsics.a(this.f35826o, b0Var.f35826o) && Intrinsics.a(this.f35827p, b0Var.f35827p) && Intrinsics.a(this.f35828q, b0Var.f35828q) && Intrinsics.a(this.f35829r, b0Var.f35829r) && Intrinsics.a(this.f35830s, b0Var.f35830s) && Intrinsics.a(this.f35831t, b0Var.f35831t) && Intrinsics.a(this.u, b0Var.u) && Intrinsics.a(this.f35832v, b0Var.f35832v) && Intrinsics.a(this.f35833w, b0Var.f35833w)) {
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
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        int hashCode19;
        int hashCode20;
        int i10 = 0;
        String str = this.f35813a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f35814b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f35815c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Float f10 = this.f35816d;
        if (f10 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = f10.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f35817e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<g0> list = this.f35818f;
        if (list == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool = this.f35819g;
        if (bool == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = bool.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Boolean bool2 = this.h;
        if (bool2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool2.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        List<String> list2 = this.f35820i;
        if (list2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str5 = this.f35821j;
        if (str5 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str5.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str6 = this.f35822k;
        if (str6 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str6.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str7 = this.f35823l;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str8 = this.f35824m;
        if (str8 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str8.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        Float f11 = this.f35825n;
        if (f11 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = f11.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str9 = this.f35826o;
        if (str9 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str9.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str10 = this.f35827p;
        if (str10 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str10.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str11 = this.f35828q;
        if (str11 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str11.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        List<am.i> list3 = this.f35829r;
        if (list3 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = list3.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        List<am.d> list4 = this.f35830s;
        if (list4 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = list4.hashCode();
        }
        int d5 = a0.a.d(this.f35831t, (i28 + hashCode19) * 31, 31);
        Integer num = this.u;
        if (num == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = num.hashCode();
        }
        int d10 = a0.a.d(this.f35832v, (d5 + hashCode20) * 31, 31);
        Float f12 = this.f35833w;
        if (f12 != null) {
            i10 = f12.hashCode();
        }
        return d10 + i10;
    }

    @NotNull
    public final String toString() {
        return "ProductCollectionItem(name=" + this.f35813a + ", mainImageUrl=" + this.f35814b + ", currency=" + this.f35815c + ", price=" + this.f35816d + ", productId=" + this.f35817e + ", flags=" + this.f35818f + ", discount=" + this.f35819g + ", isFavorite=" + this.h + ", colorChip=" + this.f35820i + ", l1Id=" + this.f35821j + ", colorCode=" + this.f35822k + ", l2Id=" + this.f35823l + ", priceGroupSequence=" + this.f35824m + ", dualPrice=" + this.f35825n + ", dualPriceCurrency=" + this.f35826o + ", analyticsEventCategory=" + this.f35827p + ", genderName=" + this.f35828q + ", size=" + this.f35829r + ", pld=" + this.f35830s + ", sizeRange=" + this.f35831t + ", rateCount=" + this.u + ", rateCountText=" + this.f35832v + ", rateAverage=" + this.f35833w + ")";
    }

    public /* synthetic */ b0(String str, String str2, String str3, Float f10, String str4, List list, Boolean bool, Boolean bool2, List list2, String str5, String str6, String str7, String str8, Float f11, String str9, String str10, List list3, List list4, String str11, Integer num, String str12, Float f12, int i10) {
        this(str, str2, str3, f10, str4, (List<g0>) list, bool, bool2, (List<String>) list2, str5, str6, str7, str8, f11, str9, (String) null, (i10 & 65536) != 0 ? "" : str10, (List<am.i>) ((i10 & 131072) != 0 ? null : list3), (List<am.d>) ((i10 & 262144) != 0 ? null : list4), (i10 & 524288) != 0 ? "" : str11, (i10 & 1048576) != 0 ? 0 : num, (i10 & 2097152) != 0 ? "" : str12, f12);
    }
}
