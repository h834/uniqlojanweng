package com.fastretailing.data.store.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: StoreList.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreList {

    @b(alternate = {"stores"}, value = "items")
    private final List<Store> items;

    @b("pagination")
    private final z pagination;

    public StoreList(List<Store> list, z zVar) {
        this.items = list;
        this.pagination = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreList copy$default(StoreList storeList, List list, z zVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = storeList.items;
        }
        if ((i10 & 2) != 0) {
            zVar = storeList.pagination;
        }
        return storeList.copy(list, zVar);
    }

    public final List<Store> component1() {
        return this.items;
    }

    public final z component2() {
        return this.pagination;
    }

    @NotNull
    public final StoreList copy(List<Store> list, z zVar) {
        return new StoreList(list, zVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreList)) {
            return false;
        }
        StoreList storeList = (StoreList) obj;
        if (Intrinsics.a(this.items, storeList.items) && Intrinsics.a(this.pagination, storeList.pagination)) {
            return true;
        }
        return false;
    }

    public final List<Store> getItems() {
        return this.items;
    }

    public final z getPagination() {
        return this.pagination;
    }

    public int hashCode() {
        int hashCode;
        List<Store> list = this.items;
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
        return "StoreList(items=" + this.items + ", pagination=" + this.pagination + ')';
    }
}
