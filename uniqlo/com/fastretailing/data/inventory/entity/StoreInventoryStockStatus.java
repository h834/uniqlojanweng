package com.fastretailing.data.inventory.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventoryStockStatus.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreInventoryStockStatus {

    @b("stockStatus")
    private final Integer stockStatus;

    @b("storeInvPurchaseAvailable")
    private final boolean storeInvPurchaseAvailable;

    public StoreInventoryStockStatus(boolean z10, Integer num) {
        this.storeInvPurchaseAvailable = z10;
        this.stockStatus = num;
    }

    public static /* synthetic */ StoreInventoryStockStatus copy$default(StoreInventoryStockStatus storeInventoryStockStatus, boolean z10, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = storeInventoryStockStatus.storeInvPurchaseAvailable;
        }
        if ((i10 & 2) != 0) {
            num = storeInventoryStockStatus.stockStatus;
        }
        return storeInventoryStockStatus.copy(z10, num);
    }

    public final boolean component1() {
        return this.storeInvPurchaseAvailable;
    }

    public final Integer component2() {
        return this.stockStatus;
    }

    @NotNull
    public final StoreInventoryStockStatus copy(boolean z10, Integer num) {
        return new StoreInventoryStockStatus(z10, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreInventoryStockStatus)) {
            return false;
        }
        StoreInventoryStockStatus storeInventoryStockStatus = (StoreInventoryStockStatus) obj;
        if (this.storeInvPurchaseAvailable == storeInventoryStockStatus.storeInvPurchaseAvailable && Intrinsics.a(this.stockStatus, storeInventoryStockStatus.stockStatus)) {
            return true;
        }
        return false;
    }

    public final Integer getStockStatus() {
        return this.stockStatus;
    }

    public final boolean getStoreInvPurchaseAvailable() {
        return this.storeInvPurchaseAvailable;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Boolean.hashCode(this.storeInvPurchaseAvailable) * 31;
        Integer num = this.stockStatus;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreInventoryStockStatus(storeInvPurchaseAvailable=");
        sb2.append(this.storeInvPurchaseAvailable);
        sb2.append(", stockStatus=");
        return a.m(sb2, this.stockStatus, ')');
    }
}
