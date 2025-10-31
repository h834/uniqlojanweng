package com.fastretailing.data.preferences.entity;

import a0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreMode.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreMode {
    private final long startTime;

    @NotNull
    private final String storeId;

    @NotNull
    private final String storeName;

    public StoreMode(@NotNull String storeId, @NotNull String storeName, long j10) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        this.storeId = storeId;
        this.storeName = storeName;
        this.startTime = j10;
    }

    public static /* synthetic */ StoreMode copy$default(StoreMode storeMode, String str, String str2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeMode.storeId;
        }
        if ((i10 & 2) != 0) {
            str2 = storeMode.storeName;
        }
        if ((i10 & 4) != 0) {
            j10 = storeMode.startTime;
        }
        return storeMode.copy(str, str2, j10);
    }

    @NotNull
    public final String component1() {
        return this.storeId;
    }

    @NotNull
    public final String component2() {
        return this.storeName;
    }

    public final long component3() {
        return this.startTime;
    }

    @NotNull
    public final StoreMode copy(@NotNull String storeId, @NotNull String storeName, long j10) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        return new StoreMode(storeId, storeName, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreMode)) {
            return false;
        }
        StoreMode storeMode = (StoreMode) obj;
        if (Intrinsics.a(this.storeId, storeMode.storeId) && Intrinsics.a(this.storeName, storeMode.storeName) && this.startTime == storeMode.startTime) {
            return true;
        }
        return false;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @NotNull
    public final String getStoreName() {
        return this.storeName;
    }

    public int hashCode() {
        return Long.hashCode(this.startTime) + a.d(this.storeName, this.storeId.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "StoreMode(storeId=" + this.storeId + ", storeName=" + this.storeName + ", startTime=" + this.startTime + ')';
    }
}
