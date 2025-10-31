package com.fastretailing.data.collection.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreCollectionResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreCollectionResult {

    @b("items")
    private final List<StoreCollectionItem> items;

    @b("total")
    private final int total;

    public StoreCollectionResult(int i10, List<StoreCollectionItem> list) {
        this.total = i10;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreCollectionResult copy$default(StoreCollectionResult storeCollectionResult, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = storeCollectionResult.total;
        }
        if ((i11 & 2) != 0) {
            list = storeCollectionResult.items;
        }
        return storeCollectionResult.copy(i10, list);
    }

    public final int component1() {
        return this.total;
    }

    public final List<StoreCollectionItem> component2() {
        return this.items;
    }

    @NotNull
    public final StoreCollectionResult copy(int i10, List<StoreCollectionItem> list) {
        return new StoreCollectionResult(i10, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreCollectionResult)) {
            return false;
        }
        StoreCollectionResult storeCollectionResult = (StoreCollectionResult) obj;
        if (this.total == storeCollectionResult.total && Intrinsics.a(this.items, storeCollectionResult.items)) {
            return true;
        }
        return false;
    }

    public final List<StoreCollectionItem> getItems() {
        return this.items;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.total) * 31;
        List<StoreCollectionItem> list = this.items;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreCollectionResult(total=");
        sb2.append(this.total);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
