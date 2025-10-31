package xl;

import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductTag;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class t1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36121a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36122b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36123c;

    /* renamed from: d, reason: collision with root package name */
    public final String f36124d;

    /* renamed from: e, reason: collision with root package name */
    public final ProductListImage f36125e;

    /* renamed from: f, reason: collision with root package name */
    public final List<ProductColor> f36126f;

    /* renamed from: g, reason: collision with root package name */
    public final String f36127g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final SalesPriceSummary f36128i;

    /* renamed from: j, reason: collision with root package name */
    public final List<ProductSize> f36129j;

    /* renamed from: k, reason: collision with root package name */
    public final String f36130k;

    /* renamed from: l, reason: collision with root package name */
    public final List<g0> f36131l;

    /* renamed from: m, reason: collision with root package name */
    public final List<ProductTag> f36132m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f36133n = false;

    public t1(String str, String str2, String str3, String str4, ProductListImage productListImage, ArrayList arrayList, String str5, String str6, SalesPriceSummary salesPriceSummary, ArrayList arrayList2, String str7, ArrayList arrayList3, ArrayList arrayList4) {
        this.f36121a = str;
        this.f36122b = str2;
        this.f36123c = str3;
        this.f36124d = str4;
        this.f36125e = productListImage;
        this.f36126f = arrayList;
        this.f36127g = str5;
        this.h = str6;
        this.f36128i = salesPriceSummary;
        this.f36129j = arrayList2;
        this.f36130k = str7;
        this.f36131l = arrayList3;
        this.f36132m = arrayList4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        if (Intrinsics.a(this.f36121a, t1Var.f36121a) && Intrinsics.a(this.f36122b, t1Var.f36122b) && Intrinsics.a(this.f36123c, t1Var.f36123c) && Intrinsics.a(this.f36124d, t1Var.f36124d) && Intrinsics.a(this.f36125e, t1Var.f36125e) && Intrinsics.a(this.f36126f, t1Var.f36126f) && Intrinsics.a(this.f36127g, t1Var.f36127g) && Intrinsics.a(this.h, t1Var.h) && Intrinsics.a(this.f36128i, t1Var.f36128i) && Intrinsics.a(this.f36129j, t1Var.f36129j) && Intrinsics.a(this.f36130k, t1Var.f36130k) && Intrinsics.a(this.f36131l, t1Var.f36131l) && Intrinsics.a(this.f36132m, t1Var.f36132m) && this.f36133n == t1Var.f36133n) {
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
        int i10 = 0;
        String str = this.f36121a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f36122b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f36123c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f36124d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        ProductListImage productListImage = this.f36125e;
        if (productListImage == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = productListImage.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<ProductColor> list = this.f36126f;
        if (list == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.f36127g;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str6 = this.h;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        SalesPriceSummary salesPriceSummary = this.f36128i;
        if (salesPriceSummary == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = salesPriceSummary.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        List<ProductSize> list2 = this.f36129j;
        if (list2 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list2.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str7 = this.f36130k;
        if (str7 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str7.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        List<g0> list3 = this.f36131l;
        if (list3 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = list3.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        List<ProductTag> list4 = this.f36132m;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return Boolean.hashCode(this.f36133n) + ((i22 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "ViewingProductBusinessModel(productId=" + this.f36121a + ", l2Id=" + this.f36122b + ", l1Id=" + this.f36123c + ", productImage=" + this.f36124d + ", images=" + this.f36125e + ", colorChip=" + this.f36126f + ", repColorCode=" + this.f36127g + ", gender=" + this.h + ", price=" + this.f36128i + ", sizes=" + this.f36129j + ", productName=" + this.f36130k + ", flags=" + this.f36131l + ", tags=" + this.f36132m + ", isFavorite=" + this.f36133n + ")";
    }
}
