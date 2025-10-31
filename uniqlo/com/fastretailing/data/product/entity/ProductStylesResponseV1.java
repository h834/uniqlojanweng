package com.fastretailing.data.product.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylesResponseV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductStylesResponseV1 implements SPABFFResponse {

    @b("result")
    @NotNull
    private final ProductStyleResultV1 result;

    @b("status")
    private final String status;

    public ProductStylesResponseV1(String str, @NotNull ProductStyleResultV1 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = str;
        this.result = result;
    }

    public static /* synthetic */ ProductStylesResponseV1 copy$default(ProductStylesResponseV1 productStylesResponseV1, String str, ProductStyleResultV1 productStyleResultV1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productStylesResponseV1.status;
        }
        if ((i10 & 2) != 0) {
            productStyleResultV1 = productStylesResponseV1.result;
        }
        return productStylesResponseV1.copy(str, productStyleResultV1);
    }

    public final String component1() {
        return this.status;
    }

    @NotNull
    public final ProductStyleResultV1 component2() {
        return this.result;
    }

    @NotNull
    public final ProductStylesResponseV1 copy(String str, @NotNull ProductStyleResultV1 result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new ProductStylesResponseV1(str, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductStylesResponseV1)) {
            return false;
        }
        ProductStylesResponseV1 productStylesResponseV1 = (ProductStylesResponseV1) obj;
        if (Intrinsics.a(this.status, productStylesResponseV1.status) && Intrinsics.a(this.result, productStylesResponseV1.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final ProductStyleResultV1 getResult() {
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
        return "ProductStylesResponseV1(status=" + this.status + ", result=" + this.result + ')';
    }
}
