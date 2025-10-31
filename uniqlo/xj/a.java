package xj;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;

/* compiled from: BarcodeReaderBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35749a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f35750b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35751c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35752d;

    /* renamed from: e, reason: collision with root package name */
    public final w0 f35753e;

    /* renamed from: f, reason: collision with root package name */
    public final s0 f35754f;

    /* renamed from: g, reason: collision with root package name */
    public final d0 f35755g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f35756i;

    /* renamed from: j, reason: collision with root package name */
    public final String f35757j;

    /* renamed from: k, reason: collision with root package name */
    public final List<d0> f35758k;

    /* renamed from: l, reason: collision with root package name */
    public final List<w0> f35759l;

    /* renamed from: m, reason: collision with root package name */
    public final List<s0> f35760m;

    /* renamed from: n, reason: collision with root package name */
    public final String f35761n;

    /* renamed from: o, reason: collision with root package name */
    public final Double f35762o;

    public a(@NotNull String productId, @NotNull String l1Id, String str, String str2, w0 w0Var, s0 s0Var, d0 d0Var, String str3, String str4, String str5, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str6, Double d5) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        this.f35749a = productId;
        this.f35750b = l1Id;
        this.f35751c = str;
        this.f35752d = str2;
        this.f35753e = w0Var;
        this.f35754f = s0Var;
        this.f35755g = d0Var;
        this.h = str3;
        this.f35756i = str4;
        this.f35757j = str5;
        this.f35758k = arrayList;
        this.f35759l = arrayList2;
        this.f35760m = arrayList3;
        this.f35761n = str6;
        this.f35762o = d5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f35749a, aVar.f35749a) && Intrinsics.a(this.f35750b, aVar.f35750b) && Intrinsics.a(this.f35751c, aVar.f35751c) && Intrinsics.a(this.f35752d, aVar.f35752d) && Intrinsics.a(this.f35753e, aVar.f35753e) && Intrinsics.a(this.f35754f, aVar.f35754f) && Intrinsics.a(this.f35755g, aVar.f35755g) && Intrinsics.a(this.h, aVar.h) && Intrinsics.a(this.f35756i, aVar.f35756i) && Intrinsics.a(this.f35757j, aVar.f35757j) && Intrinsics.a(this.f35758k, aVar.f35758k) && Intrinsics.a(this.f35759l, aVar.f35759l) && Intrinsics.a(this.f35760m, aVar.f35760m) && Intrinsics.a(this.f35761n, aVar.f35761n) && Intrinsics.a(this.f35762o, aVar.f35762o)) {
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
        int d5 = a0.a.d(this.f35750b, this.f35749a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f35751c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f35752d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        w0 w0Var = this.f35753e;
        if (w0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = w0Var.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        s0 s0Var = this.f35754f;
        if (s0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = s0Var.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        d0 d0Var = this.f35755g;
        if (d0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = d0Var.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.h;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str4 = this.f35756i;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.f35757j;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        List<d0> list = this.f35758k;
        if (list == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        List<w0> list2 = this.f35759l;
        if (list2 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list2.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        List<s0> list3 = this.f35760m;
        if (list3 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = list3.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str6 = this.f35761n;
        if (str6 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str6.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Double d10 = this.f35762o;
        if (d10 != null) {
            i10 = d10.hashCode();
        }
        return i22 + i10;
    }

    @NotNull
    public final String toString() {
        return "BarcodeReaderBusinessModel(productId=" + this.f35749a + ", l1Id=" + this.f35750b + ", l2Id=" + this.f35751c + ", repL2Id=" + this.f35752d + ", repSize=" + this.f35753e + ", repPld=" + this.f35754f + ", repColor=" + this.f35755g + ", name=" + this.h + ", repColorDisplayCode=" + this.f35756i + ", imageUrl=" + this.f35757j + ", colors=" + this.f35758k + ", sizes=" + this.f35759l + ", plds=" + this.f35760m + ", priceGroupSequence=" + this.f35761n + ", price=" + this.f35762o + ")";
    }
}
