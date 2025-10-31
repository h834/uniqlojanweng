package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionGeo.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionGeo {

    @b("stockStatus")
    private final int stockStatus;

    @b("storeId")
    private final int storeId;

    @b("storeName")
    private final String storeName;

    public CollectionGeo(int i10, String str, int i11) {
        this.storeId = i10;
        this.storeName = str;
        this.stockStatus = i11;
    }

    public static /* synthetic */ CollectionGeo copy$default(CollectionGeo collectionGeo, int i10, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = collectionGeo.storeId;
        }
        if ((i12 & 2) != 0) {
            str = collectionGeo.storeName;
        }
        if ((i12 & 4) != 0) {
            i11 = collectionGeo.stockStatus;
        }
        return collectionGeo.copy(i10, str, i11);
    }

    public final int component1() {
        return this.storeId;
    }

    public final String component2() {
        return this.storeName;
    }

    public final int component3() {
        return this.stockStatus;
    }

    @NotNull
    public final CollectionGeo copy(int i10, String str, int i11) {
        return new CollectionGeo(i10, str, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionGeo)) {
            return false;
        }
        CollectionGeo collectionGeo = (CollectionGeo) obj;
        if (this.storeId == collectionGeo.storeId && Intrinsics.a(this.storeName, collectionGeo.storeName) && this.stockStatus == collectionGeo.stockStatus) {
            return true;
        }
        return false;
    }

    public final int getStockStatus() {
        return this.stockStatus;
    }

    public final int getStoreId() {
        return this.storeId;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.storeId) * 31;
        String str = this.storeName;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Integer.hashCode(this.stockStatus) + ((hashCode2 + hashCode) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionGeo(storeId=");
        sb2.append(this.storeId);
        sb2.append(", storeName=");
        sb2.append(this.storeName);
        sb2.append(", stockStatus=");
        return androidx.activity.b.g(sb2, this.stockStatus, ')');
    }
}
