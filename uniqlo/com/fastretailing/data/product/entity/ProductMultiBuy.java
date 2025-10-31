package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductMultiBuy.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductMultiBuy {

    @b("description")
    private final String description;

    @b("listPageUrl")
    private final String listPageUrl;

    @b("promoId")
    private final String promoId;

    public ProductMultiBuy(String str, String str2, String str3) {
        this.promoId = str;
        this.listPageUrl = str2;
        this.description = str3;
    }

    public static /* synthetic */ ProductMultiBuy copy$default(ProductMultiBuy productMultiBuy, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productMultiBuy.promoId;
        }
        if ((i10 & 2) != 0) {
            str2 = productMultiBuy.listPageUrl;
        }
        if ((i10 & 4) != 0) {
            str3 = productMultiBuy.description;
        }
        return productMultiBuy.copy(str, str2, str3);
    }

    public final String component1() {
        return this.promoId;
    }

    public final String component2() {
        return this.listPageUrl;
    }

    public final String component3() {
        return this.description;
    }

    @NotNull
    public final ProductMultiBuy copy(String str, String str2, String str3) {
        return new ProductMultiBuy(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMultiBuy)) {
            return false;
        }
        ProductMultiBuy productMultiBuy = (ProductMultiBuy) obj;
        if (Intrinsics.a(this.promoId, productMultiBuy.promoId) && Intrinsics.a(this.listPageUrl, productMultiBuy.listPageUrl) && Intrinsics.a(this.description, productMultiBuy.description)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getListPageUrl() {
        return this.listPageUrl;
    }

    public final String getPromoId() {
        return this.promoId;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.promoId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.listPageUrl;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.description;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductMultiBuy(promoId=");
        sb2.append(this.promoId);
        sb2.append(", listPageUrl=");
        sb2.append(this.listPageUrl);
        sb2.append(", description=");
        return androidx.activity.b.h(sb2, this.description, ')');
    }
}
