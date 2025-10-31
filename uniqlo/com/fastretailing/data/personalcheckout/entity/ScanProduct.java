package com.fastretailing.data.personalcheckout.entity;

import a0.a;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScanProduct.kt */
@Metadata
/* loaded from: classes.dex */
public final class ScanProduct {
    private final List<ProductColor> colors;

    @NotNull
    private final String communicationCode;

    @NotNull
    private final String epc;
    private final String genderName;
    private final String imageUrl;

    @NotNull
    private final String imsL2Id;

    @NotNull
    private final String l1Id;
    private final String l2Id;

    @NotNull
    private final String l3Id;
    private final String name;
    private final List<ProductPld> plds;
    private final Double price;
    private final String priceGroupSequence;

    @NotNull
    private final String productId;
    private final ProductColor repColor;
    private final String repColorDisplayCode;
    private final String repL2Id;
    private final ProductPld repPld;
    private final ProductSize repSize;
    private final List<ProductSize> sizes;

    public ScanProduct(@NotNull String productId, @NotNull String l1Id, String str, @NotNull String l3Id, String str2, ProductSize productSize, ProductPld productPld, ProductColor productColor, @NotNull String imsL2Id, @NotNull String communicationCode, @NotNull String epc, String str3, String str4, String str5, String str6, List<ProductColor> list, List<ProductSize> list2, List<ProductPld> list3, String str7, Double d5) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(epc, "epc");
        this.productId = productId;
        this.l1Id = l1Id;
        this.l2Id = str;
        this.l3Id = l3Id;
        this.repL2Id = str2;
        this.repSize = productSize;
        this.repPld = productPld;
        this.repColor = productColor;
        this.imsL2Id = imsL2Id;
        this.communicationCode = communicationCode;
        this.epc = epc;
        this.name = str3;
        this.genderName = str4;
        this.repColorDisplayCode = str5;
        this.imageUrl = str6;
        this.colors = list;
        this.sizes = list2;
        this.plds = list3;
        this.priceGroupSequence = str7;
        this.price = d5;
    }

    @NotNull
    public final String component1() {
        return this.productId;
    }

    @NotNull
    public final String component10() {
        return this.communicationCode;
    }

    @NotNull
    public final String component11() {
        return this.epc;
    }

    public final String component12() {
        return this.name;
    }

    public final String component13() {
        return this.genderName;
    }

    public final String component14() {
        return this.repColorDisplayCode;
    }

    public final String component15() {
        return this.imageUrl;
    }

    public final List<ProductColor> component16() {
        return this.colors;
    }

    public final List<ProductSize> component17() {
        return this.sizes;
    }

    public final List<ProductPld> component18() {
        return this.plds;
    }

    public final String component19() {
        return this.priceGroupSequence;
    }

    @NotNull
    public final String component2() {
        return this.l1Id;
    }

    public final Double component20() {
        return this.price;
    }

    public final String component3() {
        return this.l2Id;
    }

    @NotNull
    public final String component4() {
        return this.l3Id;
    }

    public final String component5() {
        return this.repL2Id;
    }

    public final ProductSize component6() {
        return this.repSize;
    }

    public final ProductPld component7() {
        return this.repPld;
    }

    public final ProductColor component8() {
        return this.repColor;
    }

    @NotNull
    public final String component9() {
        return this.imsL2Id;
    }

    @NotNull
    public final ScanProduct copy(@NotNull String productId, @NotNull String l1Id, String str, @NotNull String l3Id, String str2, ProductSize productSize, ProductPld productPld, ProductColor productColor, @NotNull String imsL2Id, @NotNull String communicationCode, @NotNull String epc, String str3, String str4, String str5, String str6, List<ProductColor> list, List<ProductSize> list2, List<ProductPld> list3, String str7, Double d5) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(epc, "epc");
        return new ScanProduct(productId, l1Id, str, l3Id, str2, productSize, productPld, productColor, imsL2Id, communicationCode, epc, str3, str4, str5, str6, list, list2, list3, str7, d5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanProduct)) {
            return false;
        }
        ScanProduct scanProduct = (ScanProduct) obj;
        if (Intrinsics.a(this.productId, scanProduct.productId) && Intrinsics.a(this.l1Id, scanProduct.l1Id) && Intrinsics.a(this.l2Id, scanProduct.l2Id) && Intrinsics.a(this.l3Id, scanProduct.l3Id) && Intrinsics.a(this.repL2Id, scanProduct.repL2Id) && Intrinsics.a(this.repSize, scanProduct.repSize) && Intrinsics.a(this.repPld, scanProduct.repPld) && Intrinsics.a(this.repColor, scanProduct.repColor) && Intrinsics.a(this.imsL2Id, scanProduct.imsL2Id) && Intrinsics.a(this.communicationCode, scanProduct.communicationCode) && Intrinsics.a(this.epc, scanProduct.epc) && Intrinsics.a(this.name, scanProduct.name) && Intrinsics.a(this.genderName, scanProduct.genderName) && Intrinsics.a(this.repColorDisplayCode, scanProduct.repColorDisplayCode) && Intrinsics.a(this.imageUrl, scanProduct.imageUrl) && Intrinsics.a(this.colors, scanProduct.colors) && Intrinsics.a(this.sizes, scanProduct.sizes) && Intrinsics.a(this.plds, scanProduct.plds) && Intrinsics.a(this.priceGroupSequence, scanProduct.priceGroupSequence) && Intrinsics.a(this.price, scanProduct.price)) {
            return true;
        }
        return false;
    }

    public final List<ProductColor> getColors() {
        return this.colors;
    }

    @NotNull
    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    @NotNull
    public final String getEpc() {
        return this.epc;
    }

    public final String getGenderName() {
        return this.genderName;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getImsL2Id() {
        return this.imsL2Id;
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

    public final Double getPrice() {
        return this.price;
    }

    public final String getPriceGroupSequence() {
        return this.priceGroupSequence;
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
        int hashCode13;
        int d5 = a.d(this.l1Id, this.productId.hashCode() * 31, 31);
        String str = this.l2Id;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d10 = a.d(this.l3Id, (d5 + hashCode) * 31, 31);
        String str2 = this.repL2Id;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (d10 + hashCode2) * 31;
        ProductSize productSize = this.repSize;
        if (productSize == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = productSize.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        ProductPld productPld = this.repPld;
        if (productPld == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = productPld.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        ProductColor productColor = this.repColor;
        if (productColor == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = productColor.hashCode();
        }
        int d11 = a.d(this.epc, a.d(this.communicationCode, a.d(this.imsL2Id, (i13 + hashCode5) * 31, 31), 31), 31);
        String str3 = this.name;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i14 = (d11 + hashCode6) * 31;
        String str4 = this.genderName;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i15 = (i14 + hashCode7) * 31;
        String str5 = this.repColorDisplayCode;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str6 = this.imageUrl;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        List<ProductColor> list = this.colors;
        if (list == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list.hashCode();
        }
        int i18 = (i17 + hashCode10) * 31;
        List<ProductSize> list2 = this.sizes;
        if (list2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = list2.hashCode();
        }
        int i19 = (i18 + hashCode11) * 31;
        List<ProductPld> list3 = this.plds;
        if (list3 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = list3.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        String str7 = this.priceGroupSequence;
        if (str7 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str7.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        Double d12 = this.price;
        if (d12 != null) {
            i10 = d12.hashCode();
        }
        return i21 + i10;
    }

    @NotNull
    public String toString() {
        return "ScanProduct(productId=" + this.productId + ", l1Id=" + this.l1Id + ", l2Id=" + this.l2Id + ", l3Id=" + this.l3Id + ", repL2Id=" + this.repL2Id + ", repSize=" + this.repSize + ", repPld=" + this.repPld + ", repColor=" + this.repColor + ", imsL2Id=" + this.imsL2Id + ", communicationCode=" + this.communicationCode + ", epc=" + this.epc + ", name=" + this.name + ", genderName=" + this.genderName + ", repColorDisplayCode=" + this.repColorDisplayCode + ", imageUrl=" + this.imageUrl + ", colors=" + this.colors + ", sizes=" + this.sizes + ", plds=" + this.plds + ", priceGroupSequence=" + this.priceGroupSequence + ", price=" + this.price + ')';
    }
}
