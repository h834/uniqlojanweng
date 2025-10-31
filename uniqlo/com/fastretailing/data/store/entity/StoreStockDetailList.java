package com.fastretailing.data.store.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: StoreStockDetailList.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreStockDetailList {

    @b(alternate = {"stores"}, value = "items")
    private final List<StoreStockDetail> items;

    @b("pagination")
    private final z pagination;

    public StoreStockDetailList(List<StoreStockDetail> list, z zVar) {
        this.items = list;
        this.pagination = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreStockDetailList copy$default(StoreStockDetailList storeStockDetailList, List list, z zVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = storeStockDetailList.items;
        }
        if ((i10 & 2) != 0) {
            zVar = storeStockDetailList.pagination;
        }
        return storeStockDetailList.copy(list, zVar);
    }

    public final List<StoreStockDetail> component1() {
        return this.items;
    }

    public final z component2() {
        return this.pagination;
    }

    @NotNull
    public final StoreStockDetailList copy(List<StoreStockDetail> list, z zVar) {
        return new StoreStockDetailList(list, zVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreStockDetailList)) {
            return false;
        }
        StoreStockDetailList storeStockDetailList = (StoreStockDetailList) obj;
        if (Intrinsics.a(this.items, storeStockDetailList.items) && Intrinsics.a(this.pagination, storeStockDetailList.pagination)) {
            return true;
        }
        return false;
    }

    public final List<StoreStockDetail> getItems() {
        return this.items;
    }

    public final z getPagination() {
        return this.pagination;
    }

    public int hashCode() {
        int hashCode;
        List<StoreStockDetail> list = this.items;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        z zVar = this.pagination;
        if (zVar != null) {
            i10 = zVar.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "StoreStockDetailList(items=" + this.items + ", pagination=" + this.pagination + ')';
    }
}
