package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BodyGramProductInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class BodyGramProductInfo {

    @b("productId")
    private final ProductInfo productId;

    public BodyGramProductInfo(ProductInfo productInfo) {
        this.productId = productInfo;
    }

    public static /* synthetic */ BodyGramProductInfo copy$default(BodyGramProductInfo bodyGramProductInfo, ProductInfo productInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            productInfo = bodyGramProductInfo.productId;
        }
        return bodyGramProductInfo.copy(productInfo);
    }

    public final ProductInfo component1() {
        return this.productId;
    }

    @NotNull
    public final BodyGramProductInfo copy(ProductInfo productInfo) {
        return new BodyGramProductInfo(productInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof BodyGramProductInfo) && Intrinsics.a(this.productId, ((BodyGramProductInfo) obj).productId)) {
            return true;
        }
        return false;
    }

    public final ProductInfo getProductId() {
        return this.productId;
    }

    public int hashCode() {
        ProductInfo productInfo = this.productId;
        if (productInfo == null) {
            return 0;
        }
        return productInfo.hashCode();
    }

    @NotNull
    public String toString() {
        return "BodyGramProductInfo(productId=" + this.productId + ')';
    }
}
