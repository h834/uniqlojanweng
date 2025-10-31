package com.fastretailing.data.product.entity;

import java.util.List;
import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPickup.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPickup {

    @b("result")
    private final Map<String, List<ProductPickupResult>> result;

    @b("status")
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public ProductPickup(String str, Map<String, ? extends List<ProductPickupResult>> map) {
        this.status = str;
        this.result = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductPickup copy$default(ProductPickup productPickup, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productPickup.status;
        }
        if ((i10 & 2) != 0) {
            map = productPickup.result;
        }
        return productPickup.copy(str, map);
    }

    public final String component1() {
        return this.status;
    }

    public final Map<String, List<ProductPickupResult>> component2() {
        return this.result;
    }

    @NotNull
    public final ProductPickup copy(String str, Map<String, ? extends List<ProductPickupResult>> map) {
        return new ProductPickup(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPickup)) {
            return false;
        }
        ProductPickup productPickup = (ProductPickup) obj;
        if (Intrinsics.a(this.status, productPickup.status) && Intrinsics.a(this.result, productPickup.result)) {
            return true;
        }
        return false;
    }

    public final Map<String, List<ProductPickupResult>> getResult() {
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
        Map<String, List<ProductPickupResult>> map = this.result;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductPickup(status=" + this.status + ", result=" + this.result + ')';
    }
}
