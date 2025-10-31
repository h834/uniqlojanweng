package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRecommendationBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f36018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36019b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36020c;

    /* renamed from: d, reason: collision with root package name */
    public final Float f36021d;

    /* renamed from: e, reason: collision with root package name */
    public final String f36022e;

    /* renamed from: f, reason: collision with root package name */
    public final List<g0> f36023f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f36024g;
    public final Boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final List<String> f36025i;

    /* renamed from: j, reason: collision with root package name */
    public final String f36026j;

    /* renamed from: k, reason: collision with root package name */
    public final String f36027k;

    /* renamed from: l, reason: collision with root package name */
    public final String f36028l;

    /* renamed from: m, reason: collision with root package name */
    public final Float f36029m;

    /* renamed from: n, reason: collision with root package name */
    public final String f36030n;

    /* renamed from: o, reason: collision with root package name */
    public final String f36031o;

    /* renamed from: p, reason: collision with root package name */
    public final Float f36032p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f36033q;

    /* renamed from: r, reason: collision with root package name */
    public final List<am.i> f36034r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f36035s;

    /* renamed from: t, reason: collision with root package name */
    public final String f36036t;
    public h1.n u;

    public p(String str, String str2, String str3, Float f10, String str4, List<g0> list, Boolean bool, Boolean bool2, List<String> list2, String str5, String str6, String str7, Float f11, String str8, String str9, Float f12, Integer num, List<am.i> list3, @NotNull String sizeRange, String str10) {
        Intrinsics.checkNotNullParameter(sizeRange, "sizeRange");
        this.f36018a = str;
        this.f36019b = str2;
        this.f36020c = str3;
        this.f36021d = f10;
        this.f36022e = str4;
        this.f36023f = list;
        this.f36024g = bool;
        this.h = bool2;
        this.f36025i = list2;
        this.f36026j = str5;
        this.f36027k = str6;
        this.f36028l = str7;
        this.f36029m = f11;
        this.f36030n = str8;
        this.f36031o = str9;
        this.f36032p = f12;
        this.f36033q = num;
        this.f36034r = list3;
        this.f36035s = sizeRange;
        this.f36036t = str10;
    }

    public static p a(p pVar, Boolean bool) {
        String str = pVar.f36018a;
        String str2 = pVar.f36019b;
        String str3 = pVar.f36020c;
        Float f10 = pVar.f36021d;
        String str4 = pVar.f36022e;
        List<g0> list = pVar.f36023f;
        Boolean bool2 = pVar.f36024g;
        List<String> list2 = pVar.f36025i;
        String str5 = pVar.f36026j;
        String str6 = pVar.f36027k;
        String str7 = pVar.f36028l;
        Float f11 = pVar.f36029m;
        String str8 = pVar.f36030n;
        String str9 = pVar.f36031o;
        Float f12 = pVar.f36032p;
        Integer num = pVar.f36033q;
        List<am.i> list3 = pVar.f36034r;
        String sizeRange = pVar.f36035s;
        String str10 = pVar.f36036t;
        pVar.getClass();
        Intrinsics.checkNotNullParameter(sizeRange, "sizeRange");
        return new p(str, str2, str3, f10, str4, list, bool2, bool, list2, str5, str6, str7, f11, str8, str9, f12, num, list3, sizeRange, str10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (Intrinsics.a(this.f36018a, pVar.f36018a) && Intrinsics.a(this.f36019b, pVar.f36019b) && Intrinsics.a(this.f36020c, pVar.f36020c) && Intrinsics.a(this.f36021d, pVar.f36021d) && Intrinsics.a(this.f36022e, pVar.f36022e) && Intrinsics.a(this.f36023f, pVar.f36023f) && Intrinsics.a(this.f36024g, pVar.f36024g) && Intrinsics.a(this.h, pVar.h) && Intrinsics.a(this.f36025i, pVar.f36025i) && Intrinsics.a(this.f36026j, pVar.f36026j) && Intrinsics.a(this.f36027k, pVar.f36027k) && Intrinsics.a(this.f36028l, pVar.f36028l) && Intrinsics.a(this.f36029m, pVar.f36029m) && Intrinsics.a(this.f36030n, pVar.f36030n) && Intrinsics.a(this.f36031o, pVar.f36031o) && Intrinsics.a(this.f36032p, pVar.f36032p) && Intrinsics.a(this.f36033q, pVar.f36033q) && Intrinsics.a(this.f36034r, pVar.f36034r) && Intrinsics.a(this.f36035s, pVar.f36035s) && Intrinsics.a(this.f36036t, pVar.f36036t)) {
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
        int i10 = 0;
        String str = this.f36018a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f36019b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f36020c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Float f10 = this.f36021d;
        if (f10 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = f10.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f36022e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<g0> list = this.f36023f;
        if (list == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool = this.f36024g;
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
        List<String> list2 = this.f36025i;
        if (list2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str5 = this.f36026j;
        if (str5 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str5.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str6 = this.f36027k;
        if (str6 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str6.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str7 = this.f36028l;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Float f11 = this.f36029m;
        if (f11 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = f11.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str8 = this.f36030n;
        if (str8 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str8.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str9 = this.f36031o;
        if (str9 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str9.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Float f12 = this.f36032p;
        if (f12 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = f12.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        Integer num = this.f36033q;
        if (num == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = num.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        List<am.i> list3 = this.f36034r;
        if (list3 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = list3.hashCode();
        }
        int d5 = a0.a.d(this.f36035s, (i27 + hashCode18) * 31, 31);
        String str10 = this.f36036t;
        if (str10 != null) {
            i10 = str10.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Item(name=");
        sb2.append(this.f36018a);
        sb2.append(", mainImageUrl=");
        sb2.append(this.f36019b);
        sb2.append(", currency=");
        sb2.append(this.f36020c);
        sb2.append(", price=");
        sb2.append(this.f36021d);
        sb2.append(", productId=");
        sb2.append(this.f36022e);
        sb2.append(", flags=");
        sb2.append(this.f36023f);
        sb2.append(", discounted=");
        sb2.append(this.f36024g);
        sb2.append(", isFavorite=");
        sb2.append(this.h);
        sb2.append(", colorChip=");
        sb2.append(this.f36025i);
        sb2.append(", l1Id=");
        sb2.append(this.f36026j);
        sb2.append(", colorCode=");
        sb2.append(this.f36027k);
        sb2.append(", l2Id=");
        sb2.append(this.f36028l);
        sb2.append(", dualPrice=");
        sb2.append(this.f36029m);
        sb2.append(", dualPriceCurrency=");
        sb2.append(this.f36030n);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.f36031o);
        sb2.append(", rateAverage=");
        sb2.append(this.f36032p);
        sb2.append(", rateCount=");
        sb2.append(this.f36033q);
        sb2.append(", sizes=");
        sb2.append(this.f36034r);
        sb2.append(", sizeRange=");
        sb2.append(this.f36035s);
        sb2.append(", gender=");
        return a0.a.n(sb2, this.f36036t, ")");
    }
}
