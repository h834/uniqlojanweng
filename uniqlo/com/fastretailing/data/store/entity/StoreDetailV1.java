package com.fastretailing.data.store.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreDetailV1 {

    @b("result")
    private final StoreV1 result;

    @b("status")
    @NotNull
    private final String status;

    public StoreDetailV1(@NotNull String status, StoreV1 storeV1) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.status = status;
        this.result = storeV1;
    }

    public static /* synthetic */ StoreDetailV1 copy$default(StoreDetailV1 storeDetailV1, String str, StoreV1 storeV1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeDetailV1.status;
        }
        if ((i10 & 2) != 0) {
            storeV1 = storeDetailV1.result;
        }
        return storeDetailV1.copy(str, storeV1);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    public final StoreV1 component2() {
        return this.result;
    }

    @NotNull
    public final StoreDetailV1 copy(@NotNull String status, StoreV1 storeV1) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new StoreDetailV1(status, storeV1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreDetailV1)) {
            return false;
        }
        StoreDetailV1 storeDetailV1 = (StoreDetailV1) obj;
        if (Intrinsics.a(this.status, storeDetailV1.status) && Intrinsics.a(this.result, storeDetailV1.result)) {
            return true;
        }
        return false;
    }

    public final StoreV1 getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.status.hashCode() * 31;
        StoreV1 storeV1 = this.result;
        if (storeV1 == null) {
            hashCode = 0;
        } else {
            hashCode = storeV1.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "StoreDetailV1(status=" + this.status + ", result=" + this.result + ')';
    }
}
