package xl;

import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductListImageSpa;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.SimilarProductTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f35912a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35913b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35914c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35915d;

    /* renamed from: e, reason: collision with root package name */
    public final String f35916e;

    /* renamed from: f, reason: collision with root package name */
    public final ProductListImageSpa f35917f;

    /* renamed from: g, reason: collision with root package name */
    public final List<ProductColor> f35918g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f35919i;

    /* renamed from: j, reason: collision with root package name */
    public final SalesPriceSummary f35920j;

    /* renamed from: k, reason: collision with root package name */
    public final List<ProductSize> f35921k;

    /* renamed from: l, reason: collision with root package name */
    public final String f35922l;

    /* renamed from: m, reason: collision with root package name */
    public final String f35923m;

    /* renamed from: n, reason: collision with root package name */
    public final List<g0> f35924n;

    /* renamed from: o, reason: collision with root package name */
    public final List<SimilarProductTag> f35925o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f35926p = false;

    public i1(String str, String str2, String str3, String str4, String str5, ProductListImageSpa productListImageSpa, ArrayList arrayList, String str6, String str7, SalesPriceSummary salesPriceSummary, ArrayList arrayList2, String str8, String str9, ArrayList arrayList3, List list) {
        this.f35912a = str;
        this.f35913b = str2;
        this.f35914c = str3;
        this.f35915d = str4;
        this.f35916e = str5;
        this.f35917f = productListImageSpa;
        this.f35918g = arrayList;
        this.h = str6;
        this.f35919i = str7;
        this.f35920j = salesPriceSummary;
        this.f35921k = arrayList2;
        this.f35922l = str8;
        this.f35923m = str9;
        this.f35924n = arrayList3;
        this.f35925o = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        if (Intrinsics.a(this.f35912a, i1Var.f35912a) && Intrinsics.a(this.f35913b, i1Var.f35913b) && Intrinsics.a(this.f35914c, i1Var.f35914c) && Intrinsics.a(this.f35915d, i1Var.f35915d) && Intrinsics.a(this.f35916e, i1Var.f35916e) && Intrinsics.a(this.f35917f, i1Var.f35917f) && Intrinsics.a(this.f35918g, i1Var.f35918g) && Intrinsics.a(this.h, i1Var.h) && Intrinsics.a(this.f35919i, i1Var.f35919i) && Intrinsics.a(this.f35920j, i1Var.f35920j) && Intrinsics.a(this.f35921k, i1Var.f35921k) && Intrinsics.a(this.f35922l, i1Var.f35922l) && Intrinsics.a(this.f35923m, i1Var.f35923m) && Intrinsics.a(this.f35924n, i1Var.f35924n) && Intrinsics.a(this.f35925o, i1Var.f35925o) && this.f35926p == i1Var.f35926p) {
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
        int i10 = 0;
        String str = this.f35912a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f35913b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f35914c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f35915d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f35916e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        ProductListImageSpa productListImageSpa = this.f35917f;
        if (productListImageSpa == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = productListImageSpa.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        List<ProductColor> list = this.f35918g;
        if (list == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str6 = this.h;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str7 = this.f35919i;
        if (str7 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str7.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        SalesPriceSummary salesPriceSummary = this.f35920j;
        if (salesPriceSummary == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = salesPriceSummary.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        List<ProductSize> list2 = this.f35921k;
        if (list2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = list2.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str8 = this.f35922l;
        if (str8 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str8.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str9 = this.f35923m;
        if (str9 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str9.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        List<g0> list3 = this.f35924n;
        if (list3 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = list3.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        List<SimilarProductTag> list4 = this.f35925o;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return Boolean.hashCode(this.f35926p) + ((i24 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "SimilarProductItem(productId=" + this.f35912a + ", priceGroup=" + this.f35913b + ", l1Id=" + this.f35914c + ", l2Id=" + this.f35915d + ", productImage=" + this.f35916e + ", images=" + this.f35917f + ", colorChip=" + this.f35918g + ", repColorCode=" + this.h + ", gender=" + this.f35919i + ", price=" + this.f35920j + ", sizes=" + this.f35921k + ", productName=" + this.f35922l + ", promotionText=" + this.f35923m + ", flags=" + this.f35924n + ", tags=" + this.f35925o + ", isFavorite=" + this.f35926p + ")";
    }
}
