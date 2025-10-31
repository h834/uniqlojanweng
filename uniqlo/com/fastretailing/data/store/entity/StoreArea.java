package com.fastretailing.data.store.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreArea.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreArea {

    @b("result")
    private final StoreAreaResult result;

    @b("status")
    @NotNull
    private final String status;

    public StoreArea(@NotNull String status, StoreAreaResult storeAreaResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.result = storeAreaResult;
    }

    public static /* synthetic */ StoreArea copy$default(StoreArea storeArea, String str, StoreAreaResult storeAreaResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeArea.status;
        }
        if ((i10 & 2) != 0) {
            storeAreaResult = storeArea.result;
        }
        return storeArea.copy(str, storeAreaResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    public final StoreAreaResult component2() {
        return this.result;
    }

    @NotNull
    public final StoreArea copy(@NotNull String status, StoreAreaResult storeAreaResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new StoreArea(status, storeAreaResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreArea)) {
            return false;
        }
        StoreArea storeArea = (StoreArea) obj;
        if (Intrinsics.a(this.status, storeArea.status) && Intrinsics.a(this.result, storeArea.result)) {
            return true;
        }
        return false;
    }

    public final StoreAreaResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.status.hashCode() * 31;
        StoreAreaResult storeAreaResult = this.result;
        if (storeAreaResult == null) {
            hashCode = 0;
        } else {
            hashCode = storeAreaResult.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "StoreArea(status=" + this.status + ", result=" + this.result + ')';
    }
}
