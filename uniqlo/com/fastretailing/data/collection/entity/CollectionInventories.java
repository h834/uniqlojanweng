package com.fastretailing.data.collection.entity;

import com.fastretailing.data.inventory.entity.EcInventory;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionInventories.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionInventories {

    /* renamed from: ec, reason: collision with root package name */
    @b("ec")
    private final EcInventory f7976ec;

    @b("stores")
    private final CollectionStore stores;

    public CollectionInventories(EcInventory ecInventory, CollectionStore collectionStore) {
        this.f7976ec = ecInventory;
        this.stores = collectionStore;
    }

    public static /* synthetic */ CollectionInventories copy$default(CollectionInventories collectionInventories, EcInventory ecInventory, CollectionStore collectionStore, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ecInventory = collectionInventories.f7976ec;
        }
        if ((i10 & 2) != 0) {
            collectionStore = collectionInventories.stores;
        }
        return collectionInventories.copy(ecInventory, collectionStore);
    }

    public final EcInventory component1() {
        return this.f7976ec;
    }

    public final CollectionStore component2() {
        return this.stores;
    }

    @NotNull
    public final CollectionInventories copy(EcInventory ecInventory, CollectionStore collectionStore) {
        return new CollectionInventories(ecInventory, collectionStore);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionInventories)) {
            return false;
        }
        CollectionInventories collectionInventories = (CollectionInventories) obj;
        if (Intrinsics.a(this.f7976ec, collectionInventories.f7976ec) && Intrinsics.a(this.stores, collectionInventories.stores)) {
            return true;
        }
        return false;
    }

    public final EcInventory getEc() {
        return this.f7976ec;
    }

    public final CollectionStore getStores() {
        return this.stores;
    }

    public int hashCode() {
        int hashCode;
        EcInventory ecInventory = this.f7976ec;
        int i10 = 0;
        if (ecInventory == null) {
            hashCode = 0;
        } else {
            hashCode = ecInventory.hashCode();
        }
        int i11 = hashCode * 31;
        CollectionStore collectionStore = this.stores;
        if (collectionStore != null) {
            i10 = collectionStore.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "CollectionInventories(ec=" + this.f7976ec + ", stores=" + this.stores + ')';
    }
}
