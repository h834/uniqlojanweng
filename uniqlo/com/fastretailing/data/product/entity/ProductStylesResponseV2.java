package com.fastretailing.data.product.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylesResponseV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStylesResponseV2 implements SPABFFResponse {

    @b("result")
    @NotNull
    private final ProductStyleResultV2 result;

    @b("status")
    private final String status;

    public ProductStylesResponseV2(String str, @NotNull ProductStyleResultV2 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = str;
        this.result = result;
    }

    public static /* synthetic */ ProductStylesResponseV2 copy$default(ProductStylesResponseV2 productStylesResponseV2, String str, ProductStyleResultV2 productStyleResultV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productStylesResponseV2.status;
        }
        if ((i10 & 2) != 0) {
            productStyleResultV2 = productStylesResponseV2.result;
        }
        return productStylesResponseV2.copy(str, productStyleResultV2);
    }

    public final String component1() {
        return this.status;
    }

    @NotNull
    public final ProductStyleResultV2 component2() {
        return this.result;
    }

    @NotNull
    public final ProductStylesResponseV2 copy(String str, @NotNull ProductStyleResultV2 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new ProductStylesResponseV2(str, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStylesResponseV2)) {
            return false;
        }
        ProductStylesResponseV2 productStylesResponseV2 = (ProductStylesResponseV2) obj;
        if (Intrinsics.a(this.status, productStylesResponseV2.status) && Intrinsics.a(this.result, productStylesResponseV2.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final ProductStyleResultV2 getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.result.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        return "ProductStylesResponseV2(status=" + this.status + ", result=" + this.result + ')';
    }
}
