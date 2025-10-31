package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2 {

    @b("alterations")
    private final L2Alterations alterations;

    @b("backInStockAvailable")
    private Boolean backInStockAvailable;

    @b("color")
    private final ProductColorSpa color;

    @b("communicationCode")
    private final String communicationCode;

    @b("flags")
    private final ProductFlags flags;

    @b("l2Id")
    private final String l2Id;

    @b("pld")
    private final ProductPldSpa pld;

    @b("prices")
    private SalesPriceSummarySpa prices;

    @b("sales")
    private final Boolean sales;

    @b("salesType")
    private final String salesType;

    @b("searchInStoresAvailable")
    private final Boolean searchInStoresAvailable;

    @b("size")
    private final ProductSizeSpa size;

    public L2(ProductColorSpa productColorSpa, String str, Boolean bool, ProductFlags productFlags, String str2, ProductSizeSpa productSizeSpa, ProductPldSpa productPldSpa, String str3, L2Alterations l2Alterations, SalesPriceSummarySpa salesPriceSummarySpa, Boolean bool2, Boolean bool3) {
        this.color = productColorSpa;
        this.communicationCode = str;
        this.sales = bool;
        this.flags = productFlags;
        this.l2Id = str2;
        this.size = productSizeSpa;
        this.pld = productPldSpa;
        this.salesType = str3;
        this.alterations = l2Alterations;
        this.prices = salesPriceSummarySpa;
        this.searchInStoresAvailable = bool2;
        this.backInStockAvailable = bool3;
    }

    public final ProductColorSpa component1() {
        return this.color;
    }

    public final SalesPriceSummarySpa component10() {
        return this.prices;
    }

    public final Boolean component11() {
        return this.searchInStoresAvailable;
    }

    public final Boolean component12() {
        return this.backInStockAvailable;
    }

    public final String component2() {
        return this.communicationCode;
    }

    public final Boolean component3() {
        return this.sales;
    }

    public final ProductFlags component4() {
        return this.flags;
    }

    public final String component5() {
        return this.l2Id;
    }

    public final ProductSizeSpa component6() {
        return this.size;
    }

    public final ProductPldSpa component7() {
        return this.pld;
    }

    public final String component8() {
        return this.salesType;
    }

    public final L2Alterations component9() {
        return this.alterations;
    }

    @NotNull
    public final L2 copy(ProductColorSpa productColorSpa, String str, Boolean bool, ProductFlags productFlags, String str2, ProductSizeSpa productSizeSpa, ProductPldSpa productPldSpa, String str3, L2Alterations l2Alterations, SalesPriceSummarySpa salesPriceSummarySpa, Boolean bool2, Boolean bool3) {
        return new L2(productColorSpa, str, bool, productFlags, str2, productSizeSpa, productPldSpa, str3, l2Alterations, salesPriceSummarySpa, bool2, bool3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2)) {
            return false;
        }
        L2 l22 = (L2) obj;
        if (Intrinsics.a(this.color, l22.color) && Intrinsics.a(this.communicationCode, l22.communicationCode) && Intrinsics.a(this.sales, l22.sales) && Intrinsics.a(this.flags, l22.flags) && Intrinsics.a(this.l2Id, l22.l2Id) && Intrinsics.a(this.size, l22.size) && Intrinsics.a(this.pld, l22.pld) && Intrinsics.a(this.salesType, l22.salesType) && Intrinsics.a(this.alterations, l22.alterations) && Intrinsics.a(this.prices, l22.prices) && Intrinsics.a(this.searchInStoresAvailable, l22.searchInStoresAvailable) && Intrinsics.a(this.backInStockAvailable, l22.backInStockAvailable)) {
            return true;
        }
        return false;
    }

    public final L2Alterations getAlterations() {
        return this.alterations;
    }

    public final Boolean getBackInStockAvailable() {
        return this.backInStockAvailable;
    }

    public final ProductColorSpa getColor() {
        return this.color;
    }

    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    public final ProductFlags getFlags() {
        return this.flags;
    }

    public final String getL2Id() {
        return this.l2Id;
    }

    public final ProductPldSpa getPld() {
        return this.pld;
    }

    public final SalesPriceSummarySpa getPrices() {
        return this.prices;
    }

    public final Boolean getSales() {
        return this.sales;
    }

    public final String getSalesType() {
        return this.salesType;
    }

    public final Boolean getSearchInStoresAvailable() {
        return this.searchInStoresAvailable;
    }

    public final ProductSizeSpa getSize() {
        return this.size;
    }

    public int hashCode() {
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
        ProductColorSpa productColorSpa = this.color;
        int i10 = 0;
        if (productColorSpa == null) {
            hashCode = 0;
        } else {
            hashCode = productColorSpa.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.communicationCode;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.sales;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        ProductFlags productFlags = this.flags;
        if (productFlags == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = productFlags.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.l2Id;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        ProductSizeSpa productSizeSpa = this.size;
        if (productSizeSpa == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = productSizeSpa.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        ProductPldSpa productPldSpa = this.pld;
        if (productPldSpa == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = productPldSpa.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str3 = this.salesType;
        if (str3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str3.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        L2Alterations l2Alterations = this.alterations;
        if (l2Alterations == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = l2Alterations.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        SalesPriceSummarySpa salesPriceSummarySpa = this.prices;
        if (salesPriceSummarySpa == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = salesPriceSummarySpa.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Boolean bool2 = this.searchInStoresAvailable;
        if (bool2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = bool2.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Boolean bool3 = this.backInStockAvailable;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i21 + i10;
    }

    public final void setBackInStockAvailable(Boolean bool) {
        this.backInStockAvailable = bool;
    }

    public final void setPrices(SalesPriceSummarySpa salesPriceSummarySpa) {
        this.prices = salesPriceSummarySpa;
    }

    @NotNull
    public String toString() {
        return "L2(color=" + this.color + ", communicationCode=" + this.communicationCode + ", sales=" + this.sales + ", flags=" + this.flags + ", l2Id=" + this.l2Id + ", size=" + this.size + ", pld=" + this.pld + ", salesType=" + this.salesType + ", alterations=" + this.alterations + ", prices=" + this.prices + ", searchInStoresAvailable=" + this.searchInStoresAvailable + ", backInStockAvailable=" + this.backInStockAvailable + ')';
    }
}
