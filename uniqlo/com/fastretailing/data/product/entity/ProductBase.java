package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBase.kt */
@Metadata
/* loaded from: classes.dex */
public abstract class ProductBase {

    @b("colors")
    private final List<ProductColor> colors;

    @b("displayAvailable")
    private final boolean displayAvailable;

    @b("genderName")
    private final String genderName;

    @b("l1Id")
    private final String l1Id;

    @b("listImages")
    private final ProductListImage listImages;

    @b("name")
    private final String name;

    @b("plds")
    private final List<ProductPld> plds;

    @b("priceGroupSequence")
    private final String priceGroupSequence;

    @b("productId")
    private final String productId;

    @b("repColorDisplayCode")
    private final String repColorDisplayCode;

    @b("repSku")
    private final ProductBaseSku repSku;

    @b("salesAvailable")
    private final boolean salesAvailable;

    @b("sizes")
    private final List<ProductSize> sizes;

    @b("topCategories")
    private final List<String> topCategories;

    public ProductBase(String str, String str2, String str3, String str4, String str5, List<String> list, String str6, ProductBaseSku productBaseSku, ProductListImage productListImage, List<ProductColor> list2, boolean z10, boolean z11, List<ProductSize> list3, List<ProductPld> list4) {
        this.productId = str;
        this.priceGroupSequence = str2;
        this.l1Id = str3;
        this.name = str4;
        this.genderName = str5;
        this.topCategories = list;
        this.repColorDisplayCode = str6;
        this.repSku = productBaseSku;
        this.listImages = productListImage;
        this.colors = list2;
        this.salesAvailable = z10;
        this.displayAvailable = z11;
        this.sizes = list3;
        this.plds = list4;
    }

    public final List<ProductColor> getColors() {
        return this.colors;
    }

    public final boolean getDisplayAvailable() {
        return this.displayAvailable;
    }

    public final String getGenderName() {
        return this.genderName;
    }

    public final String getL1Id() {
        return this.l1Id;
    }

    public final ProductListImage getListImages() {
        return this.listImages;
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

    public final String getProductId() {
        return this.productId;
    }

    public final String getRepColorDisplayCode() {
        return this.repColorDisplayCode;
    }

    public final ProductBaseSku getRepSku() {
        return this.repSku;
    }

    public final boolean getSalesAvailable() {
        return this.salesAvailable;
    }

    public final List<ProductSize> getSizes() {
        return this.sizes;
    }

    public final List<String> getTopCategories() {
        return this.topCategories;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductBase(productId=");
        sb2.append(this.productId);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.priceGroupSequence);
        sb2.append(", l1Id=");
        sb2.append(this.l1Id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", genderName=");
        sb2.append(this.genderName);
        sb2.append(", topCategories=");
        sb2.append(this.topCategories);
        sb2.append(", repColorDisplayCode=");
        sb2.append(this.repColorDisplayCode);
        sb2.append(", repSku=");
        sb2.append(this.repSku);
        sb2.append(", listImages=");
        sb2.append(this.listImages);
        sb2.append(", colors=");
        sb2.append(this.colors);
        sb2.append(", salesAvailable=");
        sb2.append(this.salesAvailable);
        sb2.append(", displayAvailable=");
        sb2.append(this.displayAvailable);
        sb2.append(", sizes=");
        sb2.append(this.sizes);
        sb2.append(", plds=");
        return x.j(sb2, this.plds, ')');
    }
}
