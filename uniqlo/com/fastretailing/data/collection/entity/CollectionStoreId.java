package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionStoreId.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStoreId {

    @b("stockStatus")
    private final int stockStatus;

    @b("storeName")
    @NotNull
    private final String storeName;

    public CollectionStoreId(int i10, @NotNull String storeName) {
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        this.stockStatus = i10;
        this.storeName = storeName;
    }

    public static /* synthetic */ CollectionStoreId copy$default(CollectionStoreId collectionStoreId, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = collectionStoreId.stockStatus;
        }
        if ((i11 & 2) != 0) {
            str = collectionStoreId.storeName;
        }
        return collectionStoreId.copy(i10, str);
    }

    public final int component1() {
        return this.stockStatus;
    }

    @NotNull
    public final String component2() {
        return this.storeName;
    }

    @NotNull
    public final CollectionStoreId copy(int i10, @NotNull String storeName) {
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        return new CollectionStoreId(i10, storeName);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionStoreId)) {
            return false;
        }
        CollectionStoreId collectionStoreId = (CollectionStoreId) obj;
        if (this.stockStatus == collectionStoreId.stockStatus && Intrinsics.a(this.storeName, collectionStoreId.storeName)) {
            return true;
        }
        return false;
    }

    public final int getStockStatus() {
        return this.stockStatus;
    }

    @NotNull
    public final String getStoreName() {
        return this.storeName;
    }

    public int hashCode() {
        return this.storeName.hashCode() + (Integer.hashCode(this.stockStatus) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionStoreId(stockStatus=");
        sb2.append(this.stockStatus);
        sb2.append(", storeName=");
        return androidx.activity.b.h(sb2, this.storeName, ')');
    }
}
