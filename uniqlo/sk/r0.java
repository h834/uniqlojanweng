package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class r0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    public final i2 f31051a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31052b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31053c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31054d;

    /* renamed from: e, reason: collision with root package name */
    public final String f31055e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f31056f;

    /* renamed from: g, reason: collision with root package name */
    public final String f31057g;
    public final Integer h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f31058i;

    /* renamed from: j, reason: collision with root package name */
    public final String f31059j;

    /* renamed from: k, reason: collision with root package name */
    public final Integer f31060k;

    /* renamed from: l, reason: collision with root package name */
    public final String f31061l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f31062m;

    /* renamed from: n, reason: collision with root package name */
    public final List<k0> f31063n;

    /* renamed from: o, reason: collision with root package name */
    public final q0 f31064o;

    /* renamed from: p, reason: collision with root package name */
    public final m f31065p;

    /* renamed from: q, reason: collision with root package name */
    public final String f31066q;

    /* renamed from: r, reason: collision with root package name */
    public final n f31067r;

    public r0(i2 i2Var, String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, Integer num3, String str6, Integer num4, String str7, Integer num5, List<k0> list, q0 q0Var, m mVar, String str8, n nVar) {
        this.f31051a = i2Var;
        this.f31052b = str;
        this.f31053c = str2;
        this.f31054d = str3;
        this.f31055e = str4;
        this.f31056f = num;
        this.f31057g = str5;
        this.h = num2;
        this.f31058i = num3;
        this.f31059j = str6;
        this.f31060k = num4;
        this.f31061l = str7;
        this.f31062m = num5;
        this.f31063n = list;
        this.f31064o = q0Var;
        this.f31065p = mVar;
        this.f31066q = str8;
        this.f31067r = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        if (Intrinsics.a(this.f31051a, r0Var.f31051a) && Intrinsics.a(this.f31052b, r0Var.f31052b) && Intrinsics.a(this.f31053c, r0Var.f31053c) && Intrinsics.a(this.f31054d, r0Var.f31054d) && Intrinsics.a(this.f31055e, r0Var.f31055e) && Intrinsics.a(this.f31056f, r0Var.f31056f) && Intrinsics.a(this.f31057g, r0Var.f31057g) && Intrinsics.a(this.h, r0Var.h) && Intrinsics.a(this.f31058i, r0Var.f31058i) && Intrinsics.a(this.f31059j, r0Var.f31059j) && Intrinsics.a(this.f31060k, r0Var.f31060k) && Intrinsics.a(this.f31061l, r0Var.f31061l) && Intrinsics.a(this.f31062m, r0Var.f31062m) && Intrinsics.a(this.f31063n, r0Var.f31063n) && this.f31064o == r0Var.f31064o && Intrinsics.a(this.f31065p, r0Var.f31065p) && Intrinsics.a(this.f31066q, r0Var.f31066q) && this.f31067r == r0Var.f31067r) {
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
        int i10 = 0;
        i2 i2Var = this.f31051a;
        if (i2Var == null) {
            hashCode = 0;
        } else {
            hashCode = i2Var.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f31052b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f31053c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f31054d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f31055e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num = this.f31056f;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.f31057g;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Integer num2 = this.h;
        if (num2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = num2.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Integer num3 = this.f31058i;
        if (num3 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num3.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str6 = this.f31059j;
        if (str6 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str6.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Integer num4 = this.f31060k;
        if (num4 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num4.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str7 = this.f31061l;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Integer num5 = this.f31062m;
        if (num5 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = num5.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        List<k0> list = this.f31063n;
        if (list == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = list.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        q0 q0Var = this.f31064o;
        if (q0Var == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = q0Var.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        m mVar = this.f31065p;
        if (mVar == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = mVar.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str8 = this.f31066q;
        if (str8 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str8.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        n nVar = this.f31067r;
        if (nVar != null) {
            i10 = nVar.hashCode();
        }
        return i27 + i10;
    }

    @NotNull
    public final String toString() {
        return "MediaBannerErData(videoImageData=" + this.f31051a + ", title=" + this.f31052b + ", description=" + this.f31053c + ", price=" + this.f31054d + ", priceLabel=" + this.f31055e + ", priceColor=" + this.f31056f + ", dualPriceOriginal=" + this.f31057g + ", dualPriceColor=" + this.h + ", textColor=" + this.f31058i + ", modelName=" + this.f31059j + ", modelNameColor=" + this.f31060k + ", copyrightText=" + this.f31061l + ", copyrightTextColor=" + this.f31062m + ", logoImages=" + this.f31063n + ", variant=" + this.f31064o + ", destination=" + this.f31065p + ", productName=" + this.f31066q + ", dualPriceOriginalAlignment=" + this.f31067r + ")";
    }
}
