package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionModelProduct.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionModelProduct {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f8005id;

    @b("priceGroups")
    @NotNull
    private final String priceGroup;

    public CollectionModelProduct(String str, @NotNull String priceGroup) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        this.f8005id = str;
        this.priceGroup = priceGroup;
    }

    public static /* synthetic */ CollectionModelProduct copy$default(CollectionModelProduct collectionModelProduct, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = collectionModelProduct.f8005id;
        }
        if ((i10 & 2) != 0) {
            str2 = collectionModelProduct.priceGroup;
        }
        return collectionModelProduct.copy(str, str2);
    }

    public final String component1() {
        return this.f8005id;
    }

    @NotNull
    public final String component2() {
        return this.priceGroup;
    }

    @NotNull
    public final CollectionModelProduct copy(String str, @NotNull String priceGroup) {
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        return new CollectionModelProduct(str, priceGroup);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionModelProduct)) {
            return false;
        }
        CollectionModelProduct collectionModelProduct = (CollectionModelProduct) obj;
        if (Intrinsics.a(this.f8005id, collectionModelProduct.f8005id) && Intrinsics.a(this.priceGroup, collectionModelProduct.priceGroup)) {
            return true;
        }
        return false;
    }

    public final String getId() {
        return this.f8005id;
    }

    @NotNull
    public final String getPriceGroup() {
        return this.priceGroup;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f8005id;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.priceGroup.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionModelProduct(id=");
        sb2.append(this.f8005id);
        sb2.append(", priceGroup=");
        return androidx.activity.b.h(sb2, this.priceGroup, ')');
    }
}
