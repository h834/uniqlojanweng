package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class t0 extends o {

    @NotNull
    public final r A;

    /* renamed from: a, reason: collision with root package name */
    public final String f13215a;

    /* renamed from: b, reason: collision with root package name */
    public final List<o> f13216b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13217c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f13218d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13219e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13220f;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f13221i;

    /* renamed from: p, reason: collision with root package name */
    public final String f13222p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f13223q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f13224r;

    /* renamed from: s, reason: collision with root package name */
    public final String f13225s;

    /* renamed from: t, reason: collision with root package name */
    public final String f13226t;
    public final CmsContentVariantType u;

    /* renamed from: v, reason: collision with root package name */
    public final List<p0> f13227v;

    /* renamed from: w, reason: collision with root package name */
    public final Integer f13228w;

    /* renamed from: x, reason: collision with root package name */
    public final u f13229x;

    /* renamed from: y, reason: collision with root package name */
    public final String f13230y;

    /* renamed from: z, reason: collision with root package name */
    public final String f13231z;

    public t0(String str, List list, String str2, Integer num, String str3, String str4, Integer num2, String str5, Integer num3, Integer num4, String str6, String str7, CmsContentVariantType cmsContentVariantType, ArrayList arrayList, Integer num5, u uVar, String str8, String str9, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13215a = str;
        this.f13216b = list;
        this.f13217c = str2;
        this.f13218d = num;
        this.f13219e = str3;
        this.f13220f = str4;
        this.f13221i = num2;
        this.f13222p = str5;
        this.f13223q = num3;
        this.f13224r = num4;
        this.f13225s = str6;
        this.f13226t = str7;
        this.u = cmsContentVariantType;
        this.f13227v = arrayList;
        this.f13228w = num5;
        this.f13229x = uVar;
        this.f13230y = str8;
        this.f13231z = str9;
        this.A = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (Intrinsics.a(this.f13215a, t0Var.f13215a) && Intrinsics.a(this.f13216b, t0Var.f13216b) && Intrinsics.a(this.f13217c, t0Var.f13217c) && Intrinsics.a(this.f13218d, t0Var.f13218d) && Intrinsics.a(this.f13219e, t0Var.f13219e) && Intrinsics.a(this.f13220f, t0Var.f13220f) && Intrinsics.a(this.f13221i, t0Var.f13221i) && Intrinsics.a(this.f13222p, t0Var.f13222p) && Intrinsics.a(this.f13223q, t0Var.f13223q) && Intrinsics.a(this.f13224r, t0Var.f13224r) && Intrinsics.a(this.f13225s, t0Var.f13225s) && Intrinsics.a(this.f13226t, t0Var.f13226t) && this.u == t0Var.u && Intrinsics.a(this.f13227v, t0Var.f13227v) && Intrinsics.a(this.f13228w, t0Var.f13228w) && this.f13229x == t0Var.f13229x && Intrinsics.a(this.f13230y, t0Var.f13230y) && Intrinsics.a(this.f13231z, t0Var.f13231z) && Intrinsics.a(this.A, t0Var.A)) {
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
        String str = this.f13215a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<o> list = this.f13216b;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f13217c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num = this.f13218d;
        if (num == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.f13219e;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.f13220f;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num2 = this.f13221i;
        if (num2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num2.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.f13222p;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Integer num3 = this.f13223q;
        if (num3 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num3.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Integer num4 = this.f13224r;
        if (num4 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = num4.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str6 = this.f13225s;
        if (str6 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str6.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str7 = this.f13226t;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        CmsContentVariantType cmsContentVariantType = this.u;
        if (cmsContentVariantType == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = cmsContentVariantType.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        List<p0> list2 = this.f13227v;
        if (list2 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = list2.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Integer num5 = this.f13228w;
        if (num5 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = num5.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        u uVar = this.f13229x;
        if (uVar == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = uVar.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str8 = this.f13230y;
        if (str8 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str8.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        String str9 = this.f13231z;
        if (str9 != null) {
            i10 = str9.hashCode();
        }
        return this.A.hashCode() + ((i27 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "MediaBannerLayoutData(type=" + this.f13215a + ", children=" + this.f13216b + ", copyrightText=" + this.f13217c + ", copyrightTextColor=" + this.f13218d + ", description=" + this.f13219e + ", modelName=" + this.f13220f + ", modelNameColor=" + this.f13221i + ", priceLabel=" + this.f13222p + ", priceTextColor=" + this.f13223q + ", textColor=" + this.f13224r + ", priceText=" + this.f13225s + ", title=" + this.f13226t + ", variant=" + this.u + ", logoImages=" + this.f13227v + ", dualPriceOriginalTextColor=" + this.f13228w + ", dualPriceOriginalAlignment=" + this.f13229x + ", dualPriceOriginal=" + this.f13230y + ", productName=" + this.f13231z + ", contentCardER=" + this.A + ")";
    }
}
