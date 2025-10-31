package com.fastretailing.data.product.entity.local;

import ag.x;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductRepresentative;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.SimilarProductColor;
import com.fastretailing.data.product.entity.SimilarProductTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductItemCache.kt */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final List<SimilarProductColor> f8138a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8139b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final ProductListImageSpa f8140c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8141d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8142e;

    /* renamed from: f, reason: collision with root package name */
    public final List<ProductPld> f8143f;

    /* renamed from: g, reason: collision with root package name */
    public final SalesPriceSummary f8144g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f8145i;

    /* renamed from: j, reason: collision with root package name */
    public final String f8146j;

    /* renamed from: k, reason: collision with root package name */
    public final ProductRating f8147k;

    /* renamed from: l, reason: collision with root package name */
    public final ProductRepresentative f8148l;

    /* renamed from: m, reason: collision with root package name */
    public final String f8149m;

    /* renamed from: n, reason: collision with root package name */
    public final List<ProductSize> f8150n;

    /* renamed from: o, reason: collision with root package name */
    public final List<ProductFlag> f8151o;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f8152p;

    /* renamed from: q, reason: collision with root package name */
    public final List<SimilarProductTag> f8153q;

    public n(List list, String str, @NotNull ProductListImageSpa images, String str2, String str3, List list2, SalesPriceSummary salesPriceSummary, String str4, String str5, String str6, ProductRating productRating, ProductRepresentative productRepresentative, String str7, ArrayList arrayList, ArrayList arrayList2, Boolean bool, List list3) {
        Intrinsics.checkNotNullParameter(images, "images");
        this.f8138a = list;
        this.f8139b = str;
        this.f8140c = images;
        this.f8141d = str2;
        this.f8142e = str3;
        this.f8143f = list2;
        this.f8144g = salesPriceSummary;
        this.h = str4;
        this.f8145i = str5;
        this.f8146j = str6;
        this.f8147k = productRating;
        this.f8148l = productRepresentative;
        this.f8149m = str7;
        this.f8150n = arrayList;
        this.f8151o = arrayList2;
        this.f8152p = bool;
        this.f8153q = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (Intrinsics.a(this.f8138a, nVar.f8138a) && Intrinsics.a(this.f8139b, nVar.f8139b) && Intrinsics.a(this.f8140c, nVar.f8140c) && Intrinsics.a(this.f8141d, nVar.f8141d) && Intrinsics.a(this.f8142e, nVar.f8142e) && Intrinsics.a(this.f8143f, nVar.f8143f) && Intrinsics.a(this.f8144g, nVar.f8144g) && Intrinsics.a(this.h, nVar.h) && Intrinsics.a(this.f8145i, nVar.f8145i) && Intrinsics.a(this.f8146j, nVar.f8146j) && Intrinsics.a(this.f8147k, nVar.f8147k) && Intrinsics.a(this.f8148l, nVar.f8148l) && Intrinsics.a(this.f8149m, nVar.f8149m) && Intrinsics.a(this.f8150n, nVar.f8150n) && Intrinsics.a(this.f8151o, nVar.f8151o) && Intrinsics.a(this.f8152p, nVar.f8152p) && Intrinsics.a(this.f8153q, nVar.f8153q)) {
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
        int i10 = 0;
        List<SimilarProductColor> list = this.f8138a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f8139b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int hashCode16 = (this.f8140c.hashCode() + ((i11 + hashCode2) * 31)) * 31;
        String str2 = this.f8141d;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i12 = (hashCode16 + hashCode3) * 31;
        String str3 = this.f8142e;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        List<ProductPld> list2 = this.f8143f;
        if (list2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list2.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        SalesPriceSummary salesPriceSummary = this.f8144g;
        if (salesPriceSummary == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = salesPriceSummary.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        String str4 = this.h;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        String str5 = this.f8145i;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        String str6 = this.f8146j;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i18 = (i17 + hashCode9) * 31;
        ProductRating productRating = this.f8147k;
        if (productRating == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = productRating.hashCode();
        }
        int i19 = (i18 + hashCode10) * 31;
        ProductRepresentative productRepresentative = this.f8148l;
        if (productRepresentative == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = productRepresentative.hashCode();
        }
        int i20 = (i19 + hashCode11) * 31;
        String str7 = this.f8149m;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i21 = (i20 + hashCode12) * 31;
        List<ProductSize> list3 = this.f8150n;
        if (list3 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = list3.hashCode();
        }
        int i22 = (i21 + hashCode13) * 31;
        List<ProductFlag> list4 = this.f8151o;
        if (list4 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = list4.hashCode();
        }
        int i23 = (i22 + hashCode14) * 31;
        Boolean bool = this.f8152p;
        if (bool == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = bool.hashCode();
        }
        int i24 = (i23 + hashCode15) * 31;
        List<SimilarProductTag> list5 = this.f8153q;
        if (list5 != null) {
            i10 = list5.hashCode();
        }
        return i24 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimilarProductItemCache(colors=");
        sb2.append(this.f8138a);
        sb2.append(", genderCategory=");
        sb2.append(this.f8139b);
        sb2.append(", images=");
        sb2.append(this.f8140c);
        sb2.append(", l1Id=");
        sb2.append(this.f8141d);
        sb2.append(", name=");
        sb2.append(this.f8142e);
        sb2.append(", plds=");
        sb2.append(this.f8143f);
        sb2.append(", prices=");
        sb2.append(this.f8144g);
        sb2.append(", productId=");
        sb2.append(this.h);
        sb2.append(", productType=");
        sb2.append(this.f8145i);
        sb2.append(", priceGroup=");
        sb2.append(this.f8146j);
        sb2.append(", rating=");
        sb2.append(this.f8147k);
        sb2.append(", representative=");
        sb2.append(this.f8148l);
        sb2.append(", promotionText=");
        sb2.append(this.f8149m);
        sb2.append(", sizes=");
        sb2.append(this.f8150n);
        sb2.append(", flags=");
        sb2.append(this.f8151o);
        sb2.append(", storeStockOnly=");
        sb2.append(this.f8152p);
        sb2.append(", tags=");
        return x.j(sb2, this.f8153q, ')');
    }
}
