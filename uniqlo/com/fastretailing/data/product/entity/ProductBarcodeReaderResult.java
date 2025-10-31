package com.fastretailing.data.product.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBarcodeReaderResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductBarcodeReaderResult extends ProductBase {

    @b("communicationCode")
    @NotNull
    private final String communicationCode;

    @b("flags")
    private final List<ProductFlag> flags;

    @b("imsL2Id")
    @NotNull
    private final String imsL2Id;

    @b("l2Id")
    private final String l2Id;

    @b("prices")
    private final SalesPriceSummary prices;

    @b("rating")
    private final ProductCommonRating rating;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductBarcodeReaderResult(SalesPriceSummary salesPriceSummary, List<ProductFlag> list, ProductCommonRating productCommonRating, String str, @NotNull String imsL2Id, @NotNull String communicationCode, String str2, String str3, String str4, String str5, String str6, List<String> list2, String str7, ProductBaseSku productBaseSku, ProductListImage productListImage, List<ProductColor> list3, boolean z10, boolean z11, List<ProductSize> list4, List<ProductPld> list5) {
        super(str2, str3, str4, str5, str6, list2, str7, productBaseSku, productListImage, list3, z10, z11, list4, list5);
        Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        this.prices = salesPriceSummary;
        this.flags = list;
        this.rating = productCommonRating;
        this.l2Id = str;
        this.imsL2Id = imsL2Id;
        this.communicationCode = communicationCode;
    }

    @NotNull
    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    public final List<ProductFlag> getFlags() {
        return this.flags;
    }

    @NotNull
    public final String getImsL2Id() {
        return this.imsL2Id;
    }

    public final String getL2Id() {
        return this.l2Id;
    }

    public final SalesPriceSummary getPrices() {
        return this.prices;
    }

    public final ProductCommonRating getRating() {
        return this.rating;
    }
}
