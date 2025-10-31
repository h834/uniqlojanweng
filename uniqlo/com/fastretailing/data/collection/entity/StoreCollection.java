package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreCollection.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreCollection {

    @b("result")
    private final StoreCollectionResult result;

    @b("status")
    @NotNull
    private final String status;

    public StoreCollection(@NotNull String status, StoreCollectionResult storeCollectionResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.result = storeCollectionResult;
    }

    public static /* synthetic */ StoreCollection copy$default(StoreCollection storeCollection, String str, StoreCollectionResult storeCollectionResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeCollection.status;
        }
        if ((i10 & 2) != 0) {
            storeCollectionResult = storeCollection.result;
        }
        return storeCollection.copy(str, storeCollectionResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    public final StoreCollectionResult component2() {
        return this.result;
    }

    @NotNull
    public final StoreCollection copy(@NotNull String status, StoreCollectionResult storeCollectionResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new StoreCollection(status, storeCollectionResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreCollection)) {
            return false;
        }
        StoreCollection storeCollection = (StoreCollection) obj;
        if (Intrinsics.a(this.status, storeCollection.status) && Intrinsics.a(this.result, storeCollection.result)) {
            return true;
        }
        return false;
    }

    public final StoreCollectionResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.status.hashCode() * 31;
        StoreCollectionResult storeCollectionResult = this.result;
        if (storeCollectionResult == null) {
            hashCode = 0;
        } else {
            hashCode = storeCollectionResult.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "StoreCollection(status=" + this.status + ", result=" + this.result + ')';
    }
}
