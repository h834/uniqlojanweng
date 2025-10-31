package com.fastretailing.data.inventory.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreInventoryV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreInventoryV2 implements SPABFFResponse {

    @b("result")
    private final Map<String, Map<String, StoreInventoryStockStatusV2>> result;

    @b("status")
    private final String status;

    /* JADX WARN: Multi-variable type inference failed */
    public StoreInventoryV2(String str, Map<String, ? extends Map<String, StoreInventoryStockStatusV2>> map) {
        this.status = str;
        this.result = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreInventoryV2 copy$default(StoreInventoryV2 storeInventoryV2, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeInventoryV2.status;
        }
        if ((i10 & 2) != 0) {
            map = storeInventoryV2.result;
        }
        return storeInventoryV2.copy(str, map);
    }

    public final String component1() {
        return this.status;
    }

    public final Map<String, Map<String, StoreInventoryStockStatusV2>> component2() {
        return this.result;
    }

    @NotNull
    public final StoreInventoryV2 copy(String str, Map<String, ? extends Map<String, StoreInventoryStockStatusV2>> map) {
        return new StoreInventoryV2(str, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreInventoryV2)) {
            return false;
        }
        StoreInventoryV2 storeInventoryV2 = (StoreInventoryV2) obj;
        if (Intrinsics.a(this.status, storeInventoryV2.status) && Intrinsics.a(this.result, storeInventoryV2.result)) {
            return true;
        }
        return false;
    }

    public final Map<String, Map<String, StoreInventoryStockStatusV2>> getResult() {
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
        Map<String, Map<String, StoreInventoryStockStatusV2>> map = this.result;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "StoreInventoryV2(status=" + this.status + ", result=" + this.result + ')';
    }
}
