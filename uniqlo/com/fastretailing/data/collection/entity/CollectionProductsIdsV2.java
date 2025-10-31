package com.fastretailing.data.collection.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionProductsIdsV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionProductsIdsV2 {

    @b("isRepresentative")
    private final boolean isRepresentative;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    public CollectionProductsIdsV2(@NotNull String l2Id, boolean z10) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        this.l2Id = l2Id;
        this.isRepresentative = z10;
    }

    public static /* synthetic */ CollectionProductsIdsV2 copy$default(CollectionProductsIdsV2 collectionProductsIdsV2, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = collectionProductsIdsV2.l2Id;
        }
        if ((i10 & 2) != 0) {
            z10 = collectionProductsIdsV2.isRepresentative;
        }
        return collectionProductsIdsV2.copy(str, z10);
    }

    @NotNull
    public final String component1() {
        return this.l2Id;
    }

    public final boolean component2() {
        return this.isRepresentative;
    }

    @NotNull
    public final CollectionProductsIdsV2 copy(@NotNull String l2Id, boolean z10) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        return new CollectionProductsIdsV2(l2Id, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionProductsIdsV2)) {
            return false;
        }
        CollectionProductsIdsV2 collectionProductsIdsV2 = (CollectionProductsIdsV2) obj;
        if (Intrinsics.a(this.l2Id, collectionProductsIdsV2.l2Id) && this.isRepresentative == collectionProductsIdsV2.isRepresentative) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isRepresentative) + (this.l2Id.hashCode() * 31);
    }

    public final boolean isRepresentative() {
        return this.isRepresentative;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionProductsIdsV2(l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", isRepresentative=");
        return f.l(sb2, this.isRepresentative, ')');
    }
}
