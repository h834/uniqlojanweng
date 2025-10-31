package com.fastretailing.data.barcodereader.entity;

import a0.a;
import ag.x;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BarcodeHistory.kt */
@Metadata
/* loaded from: classes.dex */
public final class BarcodeHistory {

    @b("colors")
    private final List<ProductColor> colors;

    @b("imageUrl")
    private final String imageUrl;

    @b("l1Id")
    @NotNull
    private final String l1Id;

    @b("l2Id")
    private final String l2Id;

    @b("l3Id")
    @NotNull
    private final String l3Id;

    @b("name")
    private final String name;

    @b("plds")
    private final List<ProductPld> plds;

    @b("priceGroupSequence")
    private final String priceGroupSequence;

    @b("prices")
    private final Float prices;

    @b("productId")
    @NotNull
    private final String productId;

    @b("repColor")
    private final ProductColor repColor;

    @b("repColorDisplayCode")
    private final String repColorDisplayCode;

    @b("repL2Id")
    private final String repL2Id;

    @b("repPld")
    private final ProductPld repPld;

    @b("repSize")
    private final ProductSize repSize;

    @b("sizes")
    private final List<ProductSize> sizes;

    public BarcodeHistory(@NotNull String str, @NotNull String str2, String str3, String str4, ProductSize productSize, ProductPld productPld, ProductColor productColor, @NotNull String str5, String str6, String str7, String str8, List<ProductColor> list, List<ProductSize> list2, List<ProductPld> list3, String str9, Float f10) {
        x.l(str, "productId", str2, "l1Id", str5, "l3Id");
        this.productId = str;
        this.l1Id = str2;
        this.l2Id = str3;
        this.repL2Id = str4;
        this.repSize = productSize;
        this.repPld = productPld;
        this.repColor = productColor;
        this.l3Id = str5;
        this.name = str6;
        this.repColorDisplayCode = str7;
        this.imageUrl = str8;
        this.colors = list;
        this.sizes = list2;
        this.plds = list3;
        this.priceGroupSequence = str9;
        this.prices = f10;
    }

    public static /* synthetic */ BarcodeHistory copy$default(BarcodeHistory barcodeHistory, String str, String str2, String str3, String str4, ProductSize productSize, ProductPld productPld, ProductColor productColor, String str5, String str6, String str7, String str8, List list, List list2, List list3, String str9, Float f10, int i10, Object obj) {
        String str10;
        String str11;
        String str12;
        String str13;
        ProductSize productSize2;
        ProductPld productPld2;
        ProductColor productColor2;
        String str14;
        String str15;
        String str16;
        String str17;
        List list4;
        List list5;
        List list6;
        String str18;
        Float f11;
        if ((i10 & 1) != 0) {
            str10 = barcodeHistory.productId;
        } else {
            str10 = str;
        }
        if ((i10 & 2) != 0) {
            str11 = barcodeHistory.l1Id;
        } else {
            str11 = str2;
        }
        if ((i10 & 4) != 0) {
            str12 = barcodeHistory.l2Id;
        } else {
            str12 = str3;
        }
        if ((i10 & 8) != 0) {
            str13 = barcodeHistory.repL2Id;
        } else {
            str13 = str4;
        }
        if ((i10 & 16) != 0) {
            productSize2 = barcodeHistory.repSize;
        } else {
            productSize2 = productSize;
        }
        if ((i10 & 32) != 0) {
            productPld2 = barcodeHistory.repPld;
        } else {
            productPld2 = productPld;
        }
        if ((i10 & 64) != 0) {
            productColor2 = barcodeHistory.repColor;
        } else {
            productColor2 = productColor;
        }
        if ((i10 & 128) != 0) {
            str14 = barcodeHistory.l3Id;
        } else {
            str14 = str5;
        }
        if ((i10 & 256) != 0) {
            str15 = barcodeHistory.name;
        } else {
            str15 = str6;
        }
        if ((i10 & 512) != 0) {
            str16 = barcodeHistory.repColorDisplayCode;
        } else {
            str16 = str7;
        }
        if ((i10 & 1024) != 0) {
            str17 = barcodeHistory.imageUrl;
        } else {
            str17 = str8;
        }
        if ((i10 & 2048) != 0) {
            list4 = barcodeHistory.colors;
        } else {
            list4 = list;
        }
        if ((i10 & 4096) != 0) {
            list5 = barcodeHistory.sizes;
        } else {
            list5 = list2;
        }
        if ((i10 & 8192) != 0) {
            list6 = barcodeHistory.plds;
        } else {
            list6 = list3;
        }
        List list7 = list6;
        if ((i10 & 16384) != 0) {
            str18 = barcodeHistory.priceGroupSequence;
        } else {
            str18 = str9;
        }
        if ((i10 & 32768) != 0) {
            f11 = barcodeHistory.prices;
        } else {
            f11 = f10;
        }
        return barcodeHistory.copy(str10, str11, str12, str13, productSize2, productPld2, productColor2, str14, str15, str16, str17, list4, list5, list7, str18, f11);
    }

    @NotNull
    public final String component1() {
        return this.productId;
    }

    public final String component10() {
        return this.repColorDisplayCode;
    }

    public final String component11() {
        return this.imageUrl;
    }

    public final List<ProductColor> component12() {
        return this.colors;
    }

    public final List<ProductSize> component13() {
        return this.sizes;
    }

    public final List<ProductPld> component14() {
        return this.plds;
    }

    public final String component15() {
        return this.priceGroupSequence;
    }

    public final Float component16() {
        return this.prices;
    }

    @NotNull
    public final String component2() {
        return this.l1Id;
    }

    public final String component3() {
        return this.l2Id;
    }

    public final String component4() {
        return this.repL2Id;
    }

    public final ProductSize component5() {
        return this.repSize;
    }

    public final ProductPld component6() {
        return this.repPld;
    }

    public final ProductColor component7() {
        return this.repColor;
    }

    @NotNull
    public final String component8() {
        return this.l3Id;
    }

    public final String component9() {
        return this.name;
    }

    @NotNull
    public final BarcodeHistory copy(@NotNull String productId, @NotNull String l1Id, String str, String str2, ProductSize productSize, ProductPld productPld, ProductColor productColor, @NotNull String l3Id, String str3, String str4, String str5, List<ProductColor> list, List<ProductSize> list2, List<ProductPld> list3, String str6, Float f10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        return new BarcodeHistory(productId, l1Id, str, str2, productSize, productPld, productColor, l3Id, str3, str4, str5, list, list2, list3, str6, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BarcodeHistory)) {
            return false;
        }
        BarcodeHistory barcodeHistory = (BarcodeHistory) obj;
        if (Intrinsics.a(this.productId, barcodeHistory.productId) && Intrinsics.a(this.l1Id, barcodeHistory.l1Id) && Intrinsics.a(this.l2Id, barcodeHistory.l2Id) && Intrinsics.a(this.repL2Id, barcodeHistory.repL2Id) && Intrinsics.a(this.repSize, barcodeHistory.repSize) && Intrinsics.a(this.repPld, barcodeHistory.repPld) && Intrinsics.a(this.repColor, barcodeHistory.repColor) && Intrinsics.a(this.l3Id, barcodeHistory.l3Id) && Intrinsics.a(this.name, barcodeHistory.name) && Intrinsics.a(this.repColorDisplayCode, barcodeHistory.repColorDisplayCode) && Intrinsics.a(this.imageUrl, barcodeHistory.imageUrl) && Intrinsics.a(this.colors, barcodeHistory.colors) && Intrinsics.a(this.sizes, barcodeHistory.sizes) && Intrinsics.a(this.plds, barcodeHistory.plds) && Intrinsics.a(this.priceGroupSequence, barcodeHistory.priceGroupSequence) && Intrinsics.a(this.prices, barcodeHistory.prices)) {
            return true;
        }
        return false;
    }

    public final List<ProductColor> getColors() {
        return this.colors;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getL1Id() {
        return this.l1Id;
    }

    public final String getL2Id() {
        return this.l2Id;
    }

    @NotNull
    public final String getL3Id() {
        return this.l3Id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<ProductPld> getPlds() {
        return this.plds;
    }

    public final String getPriceGroupSequence() {
        return this.priceGroupSequence;
    }

    public final Float getPrices() {
        return this.prices;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final ProductColor getRepColor() {
        return this.repColor;
    }

    public final String getRepColorDisplayCode() {
        return this.repColorDisplayCode;
    }

    public final String getRepL2Id() {
        return this.repL2Id;
    }

    public final ProductPld getRepPld() {
        return this.repPld;
    }

    public final ProductSize getRepSize() {
        return this.repSize;
    }

    public final List<ProductSize> getSizes() {
        return this.sizes;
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
        int hashCode12;
        int d5 = a.d(this.l1Id, this.productId.hashCode() * 31, 31);
        String str = this.l2Id;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.repL2Id;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        ProductSize productSize = this.repSize;
        if (productSize == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = productSize.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        ProductPld productPld = this.repPld;
        if (productPld == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = productPld.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        ProductColor productColor = this.repColor;
        if (productColor == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = productColor.hashCode();
        }
        int d10 = a.d(this.l3Id, (i14 + hashCode5) * 31, 31);
        String str3 = this.name;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i15 = (d10 + hashCode6) * 31;
        String str4 = this.repColorDisplayCode;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        String str5 = this.imageUrl;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        List<ProductColor> list = this.colors;
        if (list == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list.hashCode();
        }
        int i18 = (i17 + hashCode9) * 31;
        List<ProductSize> list2 = this.sizes;
        if (list2 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list2.hashCode();
        }
        int i19 = (i18 + hashCode10) * 31;
        List<ProductPld> list3 = this.plds;
        if (list3 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = list3.hashCode();
        }
        int i20 = (i19 + hashCode11) * 31;
        String str6 = this.priceGroupSequence;
        if (str6 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str6.hashCode();
        }
        int i21 = (i20 + hashCode12) * 31;
        Float f10 = this.prices;
        if (f10 != null) {
            i10 = f10.hashCode();
        }
        return i21 + i10;
    }

    @NotNull
    public String toString() {
        return "BarcodeHistory(productId=" + this.productId + ", l1Id=" + this.l1Id + ", l2Id=" + this.l2Id + ", repL2Id=" + this.repL2Id + ", repSize=" + this.repSize + ", repPld=" + this.repPld + ", repColor=" + this.repColor + ", l3Id=" + this.l3Id + ", name=" + this.name + ", repColorDisplayCode=" + this.repColorDisplayCode + ", imageUrl=" + this.imageUrl + ", colors=" + this.colors + ", sizes=" + this.sizes + ", plds=" + this.plds + ", priceGroupSequence=" + this.priceGroupSequence + ", prices=" + this.prices + ')';
    }
}
