package com.fastretailing.data.inventory.entity;

import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventory.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreInventory {

    @b("result")
    private final Map<String, StoreInventoryStockStatus> result;

    @b("status")
    private final String status;

    public StoreInventory(String str, Map<String, StoreInventoryStockStatus> map) {
        this.status = str;
        this.result = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreInventory copy$default(StoreInventory storeInventory, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeInventory.status;
        }
        if ((i10 & 2) != 0) {
            map = storeInventory.result;
        }
        return storeInventory.copy(str, map);
    }

    public final String component1() {
        return this.status;
    }

    public final Map<String, StoreInventoryStockStatus> component2() {
        return this.result;
    }

    @NotNull
    public final StoreInventory copy(String str, Map<String, StoreInventoryStockStatus> map) {
        return new StoreInventory(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreInventory)) {
            return false;
        }
        StoreInventory storeInventory = (StoreInventory) obj;
        if (Intrinsics.a(this.status, storeInventory.status) && Intrinsics.a(this.result, storeInventory.result)) {
            return true;
        }
        return false;
    }

    public final Map<String, StoreInventoryStockStatus> getResult() {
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
        Map<String, StoreInventoryStockStatus> map = this.result;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "StoreInventory(status=" + this.status + ", result=" + this.result + ')';
    }
}
