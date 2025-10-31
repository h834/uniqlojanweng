package am;

import a2.p;
import ag.x;
import h1.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.g0;

/* compiled from: ProductListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f1209a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1210b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1211c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1212d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1213e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f1214f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f1215g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<String> f1216i;

    /* renamed from: j, reason: collision with root package name */
    public final String f1217j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f1218k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f1219l;

    /* renamed from: m, reason: collision with root package name */
    public final List<g0> f1220m;

    /* renamed from: n, reason: collision with root package name */
    public final List<i> f1221n;

    /* renamed from: o, reason: collision with root package name */
    public final Float f1222o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f1223p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f1224q;

    /* renamed from: r, reason: collision with root package name */
    public final String f1225r;

    /* renamed from: s, reason: collision with root package name */
    public final Float f1226s;

    /* renamed from: t, reason: collision with root package name */
    public final String f1227t;
    public final Boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final List<d> f1228v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final n f1229w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final String f1230x;

    public c(String str, float f10, boolean z10, String str2, String str3, @NotNull String productId, @NotNull String l1id, String str4, @NotNull ArrayList colorChip, String str5, @NotNull String repColorDisplayCode, @NotNull String repColorCode, ArrayList arrayList, ArrayList arrayList2, Float f11, Integer num, boolean z11, String str6, Float f12, String str7, Boolean bool, ArrayList arrayList3) {
        String num2;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1id, "l1id");
        Intrinsics.checkNotNullParameter(colorChip, "colorChip");
        Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
        Intrinsics.checkNotNullParameter(repColorCode, "repColorCode");
        this.f1209a = str;
        this.f1210b = f10;
        this.f1211c = z10;
        this.f1212d = str2;
        this.f1213e = str3;
        this.f1214f = productId;
        this.f1215g = l1id;
        this.h = str4;
        this.f1216i = colorChip;
        this.f1217j = str5;
        this.f1218k = repColorDisplayCode;
        this.f1219l = repColorCode;
        this.f1220m = arrayList;
        this.f1221n = arrayList2;
        this.f1222o = f11;
        this.f1223p = num;
        this.f1224q = z11;
        this.f1225r = str6;
        this.f1226s = f12;
        this.f1227t = str7;
        this.u = bool;
        this.f1228v = arrayList3;
        this.f1229w = new n(z11);
        if (num == null) {
            num2 = "0";
        } else {
            num2 = num.intValue() > 999 ? "999+" : num.toString();
        }
        this.f1230x = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f1209a, cVar.f1209a) && Float.compare(this.f1210b, cVar.f1210b) == 0 && this.f1211c == cVar.f1211c && Intrinsics.a(this.f1212d, cVar.f1212d) && Intrinsics.a(this.f1213e, cVar.f1213e) && Intrinsics.a(this.f1214f, cVar.f1214f) && Intrinsics.a(this.f1215g, cVar.f1215g) && Intrinsics.a(this.h, cVar.h) && Intrinsics.a(this.f1216i, cVar.f1216i) && Intrinsics.a(this.f1217j, cVar.f1217j) && Intrinsics.a(this.f1218k, cVar.f1218k) && Intrinsics.a(this.f1219l, cVar.f1219l) && Intrinsics.a(this.f1220m, cVar.f1220m) && Intrinsics.a(this.f1221n, cVar.f1221n) && Intrinsics.a(this.f1222o, cVar.f1222o) && Intrinsics.a(this.f1223p, cVar.f1223p) && this.f1224q == cVar.f1224q && Intrinsics.a(this.f1225r, cVar.f1225r) && Intrinsics.a(this.f1226s, cVar.f1226s) && Intrinsics.a(this.f1227t, cVar.f1227t) && Intrinsics.a(this.u, cVar.u) && Intrinsics.a(this.f1228v, cVar.f1228v)) {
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
        int i10 = 0;
        String str = this.f1209a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.f.d(this.f1211c, x.b(this.f1210b, hashCode * 31, 31), 31);
        String str2 = this.f1212d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        String str3 = this.f1213e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int d10 = a0.a.d(this.f1215g, a0.a.d(this.f1214f, (i11 + hashCode3) * 31, 31), 31);
        String str4 = this.h;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int c10 = p.c(this.f1216i, (d10 + hashCode4) * 31, 31);
        String str5 = this.f1217j;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int d11 = a0.a.d(this.f1219l, a0.a.d(this.f1218k, (c10 + hashCode5) * 31, 31), 31);
        List<g0> list = this.f1220m;
        if (list == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list.hashCode();
        }
        int i12 = (d11 + hashCode6) * 31;
        List<i> list2 = this.f1221n;
        if (list2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list2.hashCode();
        }
        int i13 = (i12 + hashCode7) * 31;
        Float f10 = this.f1222o;
        if (f10 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = f10.hashCode();
        }
        int i14 = (i13 + hashCode8) * 31;
        Integer num = this.f1223p;
        if (num == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num.hashCode();
        }
        int d12 = a0.f.d(this.f1224q, (i14 + hashCode9) * 31, 31);
        String str6 = this.f1225r;
        if (str6 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str6.hashCode();
        }
        int i15 = (d12 + hashCode10) * 31;
        Float f11 = this.f1226s;
        if (f11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = f11.hashCode();
        }
        int i16 = (i15 + hashCode11) * 31;
        String str7 = this.f1227t;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i17 = (i16 + hashCode12) * 31;
        Boolean bool = this.u;
        if (bool == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = bool.hashCode();
        }
        int i18 = (i17 + hashCode13) * 31;
        List<d> list3 = this.f1228v;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i18 + i10;
    }

    @NotNull
    public final String toString() {
        boolean z10 = this.f1224q;
        StringBuilder sb2 = new StringBuilder("Item(name=");
        sb2.append(this.f1209a);
        sb2.append(", price=");
        sb2.append(this.f1210b);
        sb2.append(", discounted=");
        sb2.append(this.f1211c);
        sb2.append(", currency=");
        sb2.append(this.f1212d);
        sb2.append(", imageUrl=");
        sb2.append(this.f1213e);
        sb2.append(", productId=");
        sb2.append(this.f1214f);
        sb2.append(", l1id=");
        sb2.append(this.f1215g);
        sb2.append(", repL2Id=");
        sb2.append(this.h);
        sb2.append(", colorChip=");
        sb2.append(this.f1216i);
        sb2.append(", gender=");
        sb2.append(this.f1217j);
        sb2.append(", repColorDisplayCode=");
        sb2.append(this.f1218k);
        sb2.append(", repColorCode=");
        sb2.append(this.f1219l);
        sb2.append(", flags=");
        sb2.append(this.f1220m);
        sb2.append(", sizes=");
        sb2.append(this.f1221n);
        sb2.append(", rateAverage=");
        sb2.append(this.f1222o);
        sb2.append(", rateCount=");
        sb2.append(this.f1223p);
        sb2.append(", isFavorite=");
        sb2.append(z10);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.f1225r);
        sb2.append(", dualPrice=");
        sb2.append(this.f1226s);
        sb2.append(", dualPriceCurrency=");
        sb2.append(this.f1227t);
        sb2.append(", storeStockOnly=");
        sb2.append(this.u);
        sb2.append(", pld=");
        return androidx.activity.b.i(sb2, this.f1228v, ")");
    }
}
