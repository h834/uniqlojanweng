package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionStore.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStore {

    @b("storeId(variable)")
    private final CollectionStoreId storeId;

    public CollectionStore(CollectionStoreId collectionStoreId) {
        this.storeId = collectionStoreId;
    }

    public static /* synthetic */ CollectionStore copy$default(CollectionStore collectionStore, CollectionStoreId collectionStoreId, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            collectionStoreId = collectionStore.storeId;
        }
        return collectionStore.copy(collectionStoreId);
    }

    public final CollectionStoreId component1() {
        return this.storeId;
    }

    @NotNull
    public final CollectionStore copy(CollectionStoreId collectionStoreId) {
        return new CollectionStore(collectionStoreId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CollectionStore) && Intrinsics.a(this.storeId, ((CollectionStore) obj).storeId)) {
            return true;
        }
        return false;
    }

    public final CollectionStoreId getStoreId() {
        return this.storeId;
    }

    public int hashCode() {
        CollectionStoreId collectionStoreId = this.storeId;
        if (collectionStoreId == null) {
            return 0;
        }
        return collectionStoreId.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollectionStore(storeId=" + this.storeId + ')';
    }
}
