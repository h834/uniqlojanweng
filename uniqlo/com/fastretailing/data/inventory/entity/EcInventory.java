package com.fastretailing.data.inventory.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EcInventory.kt */
@Metadata
/* loaded from: classes.dex */
public final class EcInventory {

    @b("arrivalDescription")
    private final String arrivalDescription;

    @b("backInStock")
    private final boolean backInStock;

    @b("preOrderEffectiveTime")
    private final String preOrderEffectiveTime;

    @b("stockQuantity")
    private final int stockQuantity;

    @b("stockStatus")
    @NotNull
    private final InventoryStockStatus stockStatus;

    @b("transitStatus")
    private final String transitStatus;

    public EcInventory(int i10, @NotNull InventoryStockStatus stockStatus, String str, String str2, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        this.stockQuantity = i10;
        this.stockStatus = stockStatus;
        this.transitStatus = str;
        this.arrivalDescription = str2;
        this.preOrderEffectiveTime = str3;
        this.backInStock = z10;
    }

    public static /* synthetic */ EcInventory copy$default(EcInventory ecInventory, int i10, InventoryStockStatus inventoryStockStatus, String str, String str2, String str3, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = ecInventory.stockQuantity;
        }
        if ((i11 & 2) != 0) {
            inventoryStockStatus = ecInventory.stockStatus;
        }
        InventoryStockStatus inventoryStockStatus2 = inventoryStockStatus;
        if ((i11 & 4) != 0) {
            str = ecInventory.transitStatus;
        }
        String str4 = str;
        if ((i11 & 8) != 0) {
            str2 = ecInventory.arrivalDescription;
        }
        String str5 = str2;
        if ((i11 & 16) != 0) {
            str3 = ecInventory.preOrderEffectiveTime;
        }
        String str6 = str3;
        if ((i11 & 32) != 0) {
            z10 = ecInventory.backInStock;
        }
        return ecInventory.copy(i10, inventoryStockStatus2, str4, str5, str6, z10);
    }

    public final int component1() {
        return this.stockQuantity;
    }

    @NotNull
    public final InventoryStockStatus component2() {
        return this.stockStatus;
    }

    public final String component3() {
        return this.transitStatus;
    }

    public final String component4() {
        return this.arrivalDescription;
    }

    public final String component5() {
        return this.preOrderEffectiveTime;
    }

    public final boolean component6() {
        return this.backInStock;
    }

    @NotNull
    public final EcInventory copy(int i10, @NotNull InventoryStockStatus stockStatus, String str, String str2, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        return new EcInventory(i10, stockStatus, str, str2, str3, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EcInventory)) {
            return false;
        }
        EcInventory ecInventory = (EcInventory) obj;
        if (this.stockQuantity == ecInventory.stockQuantity && this.stockStatus == ecInventory.stockStatus && Intrinsics.a(this.transitStatus, ecInventory.transitStatus) && Intrinsics.a(this.arrivalDescription, ecInventory.arrivalDescription) && Intrinsics.a(this.preOrderEffectiveTime, ecInventory.preOrderEffectiveTime) && this.backInStock == ecInventory.backInStock) {
            return true;
        }
        return false;
    }

    public final String getArrivalDescription() {
        return this.arrivalDescription;
    }

    public final boolean getBackInStock() {
        return this.backInStock;
    }

    public final String getPreOrderEffectiveTime() {
        return this.preOrderEffectiveTime;
    }

    public final int getStockQuantity() {
        return this.stockQuantity;
    }

    @NotNull
    public final InventoryStockStatus getStockStatus() {
        return this.stockStatus;
    }

    public final String getTransitStatus() {
        return this.transitStatus;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.stockStatus.hashCode() + (Integer.hashCode(this.stockQuantity) * 31)) * 31;
        String str = this.transitStatus;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        String str2 = this.arrivalDescription;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.preOrderEffectiveTime;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return Boolean.hashCode(this.backInStock) + ((i12 + i10) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("EcInventory(stockQuantity=");
        sb2.append(this.stockQuantity);
        sb2.append(", stockStatus=");
        sb2.append(this.stockStatus);
        sb2.append(", transitStatus=");
        sb2.append(this.transitStatus);
        sb2.append(", arrivalDescription=");
        sb2.append(this.arrivalDescription);
        sb2.append(", preOrderEffectiveTime=");
        sb2.append(this.preOrderEffectiveTime);
        sb2.append(", backInStock=");
        return f.l(sb2, this.backInStock, ')');
    }

    public /* synthetic */ EcInventory(int i10, InventoryStockStatus inventoryStockStatus, String str, String str2, String str3, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, inventoryStockStatus, str, (i11 & 8) != 0 ? null : str2, str3, (i11 & 32) != 0 ? false : z10);
    }
}
