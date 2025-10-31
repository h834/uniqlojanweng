package com.fastretailing.data.store.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetail.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreDetail {

    @b("result")
    private final StoreDetailResult result;

    @b("status")
    @NotNull
    private final String status;

    public StoreDetail(@NotNull String status, StoreDetailResult storeDetailResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.result = storeDetailResult;
    }

    public static /* synthetic */ StoreDetail copy$default(StoreDetail storeDetail, String str, StoreDetailResult storeDetailResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeDetail.status;
        }
        if ((i10 & 2) != 0) {
            storeDetailResult = storeDetail.result;
        }
        return storeDetail.copy(str, storeDetailResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    public final StoreDetailResult component2() {
        return this.result;
    }

    @NotNull
    public final StoreDetail copy(@NotNull String status, StoreDetailResult storeDetailResult) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new StoreDetail(status, storeDetailResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreDetail)) {
            return false;
        }
        StoreDetail storeDetail = (StoreDetail) obj;
        if (Intrinsics.a(this.status, storeDetail.status) && Intrinsics.a(this.result, storeDetail.result)) {
            return true;
        }
        return false;
    }

    public final StoreDetailResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.status.hashCode() * 31;
        StoreDetailResult storeDetailResult = this.result;
        if (storeDetailResult == null) {
            hashCode = 0;
        } else {
            hashCode = storeDetailResult.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "StoreDetail(status=" + this.status + ", result=" + this.result + ')';
    }
}
