package com.fastretailing.data.inventory.entity;

import a0.f;
import com.fastretailing.data.search.entity.StockStatus;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventoryStockStatusV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreInventoryStockStatusV2 {

    @b("stockStatus")
    @NotNull
    private final StockStatus stockStatus;

    @b("storePurchaseFlag")
    private final boolean storePurchaseFlag;

    public StoreInventoryStockStatusV2(@NotNull StockStatus stockStatus, boolean z10) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        this.stockStatus = stockStatus;
        this.storePurchaseFlag = z10;
    }

    public static /* synthetic */ StoreInventoryStockStatusV2 copy$default(StoreInventoryStockStatusV2 storeInventoryStockStatusV2, StockStatus stockStatus, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            stockStatus = storeInventoryStockStatusV2.stockStatus;
        }
        if ((i10 & 2) != 0) {
            z10 = storeInventoryStockStatusV2.storePurchaseFlag;
        }
        return storeInventoryStockStatusV2.copy(stockStatus, z10);
    }

    @NotNull
    public final StockStatus component1() {
        return this.stockStatus;
    }

    public final boolean component2() {
        return this.storePurchaseFlag;
    }

    @NotNull
    public final StoreInventoryStockStatusV2 copy(@NotNull StockStatus stockStatus, boolean z10) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        return new StoreInventoryStockStatusV2(stockStatus, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreInventoryStockStatusV2)) {
            return false;
        }
        StoreInventoryStockStatusV2 storeInventoryStockStatusV2 = (StoreInventoryStockStatusV2) obj;
        if (this.stockStatus == storeInventoryStockStatusV2.stockStatus && this.storePurchaseFlag == storeInventoryStockStatusV2.storePurchaseFlag) {
            return true;
        }
        return false;
    }

    @NotNull
    public final StockStatus getStockStatus() {
        return this.stockStatus;
    }

    public final boolean getStorePurchaseFlag() {
        return this.storePurchaseFlag;
    }

    public int hashCode() {
        return Boolean.hashCode(this.storePurchaseFlag) + (this.stockStatus.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreInventoryStockStatusV2(stockStatus=");
        sb2.append(this.stockStatus);
        sb2.append(", storePurchaseFlag=");
        return f.l(sb2, this.storePurchaseFlag, ')');
    }
}
