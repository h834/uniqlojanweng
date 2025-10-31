package com.fastretailing.data.collection.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionStoreIds.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStoreIds {

    @b("storeIds")
    @NotNull
    private final List<String> storeIds;

    public CollectionStoreIds(@NotNull List<String> storeIds) {
        Intrinsics.checkNotNullParameter(storeIds, "storeIds");
        this.storeIds = storeIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionStoreIds copy$default(CollectionStoreIds collectionStoreIds, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = collectionStoreIds.storeIds;
        }
        return collectionStoreIds.copy(list);
    }

    @NotNull
    public final List<String> component1() {
        return this.storeIds;
    }

    @NotNull
    public final CollectionStoreIds copy(@NotNull List<String> storeIds) {
        Intrinsics.checkNotNullParameter(storeIds, "storeIds");
        return new CollectionStoreIds(storeIds);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CollectionStoreIds) && Intrinsics.a(this.storeIds, ((CollectionStoreIds) obj).storeIds)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<String> getStoreIds() {
        return this.storeIds;
    }

    public int hashCode() {
        return this.storeIds.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("CollectionStoreIds(storeIds="), this.storeIds, ')');
    }
}
