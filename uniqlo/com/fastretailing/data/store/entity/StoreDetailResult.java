package com.fastretailing.data.store.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreDetailResult {

    @b("items")
    private final List<Store> items;

    public StoreDetailResult(List<Store> list) {
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreDetailResult copy$default(StoreDetailResult storeDetailResult, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = storeDetailResult.items;
        }
        return storeDetailResult.copy(list);
    }

    public final List<Store> component1() {
        return this.items;
    }

    @NotNull
    public final StoreDetailResult copy(List<Store> list) {
        return new StoreDetailResult(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StoreDetailResult) && Intrinsics.a(this.items, ((StoreDetailResult) obj).items)) {
            return true;
        }
        return false;
    }

    public final List<Store> getItems() {
        return this.items;
    }

    public int hashCode() {
        List<Store> list = this.items;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("StoreDetailResult(items="), this.items, ')');
    }
}
