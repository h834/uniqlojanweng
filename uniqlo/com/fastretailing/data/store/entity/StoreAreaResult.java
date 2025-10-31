package com.fastretailing.data.store.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreAreaResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreAreaResult {

    @b("items")
    private final List<StoreAreaItem> items;

    public StoreAreaResult(List<StoreAreaItem> list) {
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreAreaResult copy$default(StoreAreaResult storeAreaResult, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = storeAreaResult.items;
        }
        return storeAreaResult.copy(list);
    }

    public final List<StoreAreaItem> component1() {
        return this.items;
    }

    @NotNull
    public final StoreAreaResult copy(List<StoreAreaItem> list) {
        return new StoreAreaResult(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StoreAreaResult) && Intrinsics.a(this.items, ((StoreAreaResult) obj).items)) {
            return true;
        }
        return false;
    }

    public final List<StoreAreaItem> getItems() {
        return this.items;
    }

    public int hashCode() {
        List<StoreAreaItem> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("StoreAreaResult(items="), this.items, ')');
    }
}
