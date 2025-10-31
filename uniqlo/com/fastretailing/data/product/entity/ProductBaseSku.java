package com.fastretailing.data.product.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBaseSku.kt */
@Metadata
/* loaded from: classes.dex */
public class ProductBaseSku {

    @b("alterationGroupId")
    private final String alterationGroupId;

    @b("color")
    private final ProductColor color;

    @b("displayAvailable")
    private final boolean displayAvailable;

    @b("isFavorite")
    private boolean isFavorite;

    @b("l2Id")
    private final String l2Id;

    @b("pld")
    private final ProductPld pld;

    @b("salesAvailable")
    private final boolean salesAvailable;

    @b("size")
    private final ProductSize size;

    @b("skuCode")
    private final String skuCode;

    public ProductBaseSku(String str, String str2, String str3, ProductColor productColor, ProductSize productSize, ProductPld productPld, boolean z10, boolean z11, boolean z12) {
        this.l2Id = str;
        this.alterationGroupId = str2;
        this.skuCode = str3;
        this.color = productColor;
        this.size = productSize;
        this.pld = productPld;
        this.salesAvailable = z10;
        this.displayAvailable = z11;
        this.isFavorite = z12;
    }

    public final String getAlterationGroupId() {
        return this.alterationGroupId;
    }

    public final ProductColor getColor() {
        return this.color;
    }

    public final boolean getDisplayAvailable() {
        return this.displayAvailable;
    }

    public final String getL2Id() {
        return this.l2Id;
    }

    public final ProductPld getPld() {
        return this.pld;
    }

    public final boolean getSalesAvailable() {
        return this.salesAvailable;
    }

    public final ProductSize getSize() {
        return this.size;
    }

    public final String getSkuCode() {
        return this.skuCode;
    }

    public final boolean isFavorite() {
        return this.isFavorite;
    }

    public final void setFavorite(boolean z10) {
        this.isFavorite = z10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductBaseSku(l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", alterationGroupId=");
        sb2.append(this.alterationGroupId);
        sb2.append(", skuCode=");
        sb2.append(this.skuCode);
        sb2.append(", color=");
        sb2.append(this.color);
        sb2.append(", size=");
        sb2.append(this.size);
        sb2.append(", pld=");
        sb2.append(this.pld);
        sb2.append(", salesAvailable=");
        sb2.append(this.salesAvailable);
        sb2.append(", displayAvailable=");
        sb2.append(this.displayAvailable);
        sb2.append(", isFavorite=");
        return f.l(sb2, this.isFavorite, ')');
    }
}
