package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBarcodeReader.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductBarcodeReader {

    @b("result")
    private final ProductBarcodeReaderResult result;

    @b("status")
    @NotNull
    private final String status;

    public ProductBarcodeReader(@NotNull String status, ProductBarcodeReaderResult productBarcodeReaderResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.result = productBarcodeReaderResult;
    }

    public static /* synthetic */ ProductBarcodeReader copy$default(ProductBarcodeReader productBarcodeReader, String str, ProductBarcodeReaderResult productBarcodeReaderResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productBarcodeReader.status;
        }
        if ((i10 & 2) != 0) {
            productBarcodeReaderResult = productBarcodeReader.result;
        }
        return productBarcodeReader.copy(str, productBarcodeReaderResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    public final ProductBarcodeReaderResult component2() {
        return this.result;
    }

    @NotNull
    public final ProductBarcodeReader copy(@NotNull String status, ProductBarcodeReaderResult productBarcodeReaderResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new ProductBarcodeReader(status, productBarcodeReaderResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductBarcodeReader)) {
            return false;
        }
        ProductBarcodeReader productBarcodeReader = (ProductBarcodeReader) obj;
        if (Intrinsics.a(this.status, productBarcodeReader.status) && Intrinsics.a(this.result, productBarcodeReader.result)) {
            return true;
        }
        return false;
    }

    public final ProductBarcodeReaderResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.status.hashCode() * 31;
        ProductBarcodeReaderResult productBarcodeReaderResult = this.result;
        if (productBarcodeReaderResult == null) {
            hashCode = 0;
        } else {
            hashCode = productBarcodeReaderResult.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "ProductBarcodeReader(status=" + this.status + ", result=" + this.result + ')';
    }
}
