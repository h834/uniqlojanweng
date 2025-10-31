package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Product.kt */
@Metadata
/* loaded from: classes.dex */
public final class Product {

    @b("result")
    private final ProductResult result;

    @b("status")
    private final String status;

    public Product(String str, ProductResult productResult) {
        this.status = str;
        this.result = productResult;
    }

    public static /* synthetic */ Product copy$default(Product product, String str, ProductResult productResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = product.status;
        }
        if ((i10 & 2) != 0) {
            productResult = product.result;
        }
        return product.copy(str, productResult);
    }

    public final String component1() {
        return this.status;
    }

    public final ProductResult component2() {
        return this.result;
    }

    @NotNull
    public final Product copy(String str, ProductResult productResult) {
        return new Product(str, productResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Product)) {
            return false;
        }
        Product product = (Product) obj;
        if (Intrinsics.a(this.status, product.status) && Intrinsics.a(this.result, product.result)) {
            return true;
        }
        return false;
    }

    public final ProductResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        ProductResult productResult = this.result;
        if (productResult != null) {
            i10 = productResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "Product(status=" + this.status + ", result=" + this.result + ')';
    }
}
