package sk;

import com.fastretailing.data.cms.entity.PriceSizeType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f1 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final c0 f30911a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30912b;

    /* renamed from: c, reason: collision with root package name */
    public final String f30913c;

    /* renamed from: d, reason: collision with root package name */
    public final String f30914d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f30915e;

    /* renamed from: f, reason: collision with root package name */
    public final String f30916f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f30917g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final Float f30918i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f30919j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f30920k;

    /* renamed from: l, reason: collision with root package name */
    public final String f30921l;

    /* renamed from: m, reason: collision with root package name */
    public final String f30922m;

    /* renamed from: n, reason: collision with root package name */
    public final String f30923n;

    /* renamed from: o, reason: collision with root package name */
    public final String f30924o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f30925p;

    /* renamed from: q, reason: collision with root package name */
    public final String f30926q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f30927r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f30928s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final PriceSizeType f30929t;

    public f1(@NotNull c0 layout, String str, String str2, String str3, Boolean bool, String str4, @NotNull String imageUrl, boolean z10, @NotNull String title, @NotNull String description, String str5, String str6, String str7, String str8, Integer num, String str9, Integer num2, @NotNull PriceSizeType priceSize) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(priceSize, "priceSize");
        this.f30911a = layout;
        this.f30912b = str;
        this.f30913c = str2;
        this.f30914d = str3;
        this.f30915e = bool;
        this.f30916f = str4;
        this.f30917g = imageUrl;
        this.h = z10;
        this.f30918i = null;
        this.f30919j = title;
        this.f30920k = description;
        this.f30921l = str5;
        this.f30922m = str6;
        this.f30923n = str7;
        this.f30924o = str8;
        this.f30925p = num;
        this.f30926q = str9;
        this.f30927r = num2;
        this.f30928s = false;
        this.f30929t = priceSize;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        if (this.f30911a == f1Var.f30911a && Intrinsics.a(this.f30912b, f1Var.f30912b) && Intrinsics.a(this.f30913c, f1Var.f30913c) && Intrinsics.a(this.f30914d, f1Var.f30914d) && Intrinsics.a(this.f30915e, f1Var.f30915e) && Intrinsics.a(this.f30916f, f1Var.f30916f) && Intrinsics.a(this.f30917g, f1Var.f30917g) && this.h == f1Var.h && Intrinsics.a(this.f30918i, f1Var.f30918i) && Intrinsics.a(this.f30919j, f1Var.f30919j) && Intrinsics.a(this.f30920k, f1Var.f30920k) && Intrinsics.a(this.f30921l, f1Var.f30921l) && Intrinsics.a(this.f30922m, f1Var.f30922m) && Intrinsics.a(this.f30923n, f1Var.f30923n) && Intrinsics.a(this.f30924o, f1Var.f30924o) && Intrinsics.a(this.f30925p, f1Var.f30925p) && Intrinsics.a(this.f30926q, f1Var.f30926q) && Intrinsics.a(this.f30927r, f1Var.f30927r) && this.f30928s == f1Var.f30928s && this.f30929t == f1Var.f30929t) {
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
        int hashCode13 = this.f30911a.hashCode() * 31;
        int i10 = 0;
        String str = this.f30912b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode13 + hashCode) * 31;
        String str2 = this.f30913c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f30914d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool = this.f30915e;
        if (bool == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f30916f;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int d5 = a0.f.d(this.h, a0.a.d(this.f30917g, (i14 + hashCode5) * 31, 31), 31);
        Float f10 = this.f30918i;
        if (f10 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = f10.hashCode();
        }
        int d10 = a0.a.d(this.f30920k, a0.a.d(this.f30919j, (d5 + hashCode6) * 31, 31), 31);
        String str5 = this.f30921l;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i15 = (d10 + hashCode7) * 31;
        String str6 = this.f30922m;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str7 = this.f30923n;
        if (str7 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str7.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        String str8 = this.f30924o;
        if (str8 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str8.hashCode();
        }
        int i18 = (i17 + hashCode10) * 31;
        Integer num = this.f30925p;
        if (num == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num.hashCode();
        }
        int i19 = (i18 + hashCode11) * 31;
        String str9 = this.f30926q;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        Integer num2 = this.f30927r;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return this.f30929t.hashCode() + a0.f.d(this.f30928s, (i20 + i10) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "NewImagePlusTextData(layout=" + this.f30911a + ", type=" + this.f30912b + ", head=" + this.f30913c + ", headColor=" + this.f30914d + ", displayViewItemButton=" + this.f30915e + ", viewItemButtonText=" + this.f30916f + ", imageUrl=" + this.f30917g + ", isFirstItem=" + this.h + ", imageRatio=" + this.f30918i + ", title=" + this.f30919j + ", description=" + this.f30920k + ", textWithProductPrice=" + this.f30921l + ", price=" + this.f30922m + ", textWithProductPriceSecond=" + this.f30923n + ", priceSecond=" + this.f30924o + ", priceColor=" + this.f30925p + ", flag=" + this.f30926q + ", flagColor=" + this.f30927r + ", showDivider=" + this.f30928s + ", priceSize=" + this.f30929t + ")";
    }
}
