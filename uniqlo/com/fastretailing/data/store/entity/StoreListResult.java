package com.fastretailing.data.store.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreListResult {

    @b("brand_code")
    private final String brandCode;

    @b("stores")
    private final List<Store> stores;

    @b("total_count")
    private final int totalCount;

    public StoreListResult(String str, int i10, List<Store> list) {
        this.brandCode = str;
        this.totalCount = i10;
        this.stores = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreListResult copy$default(StoreListResult storeListResult, String str, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = storeListResult.brandCode;
        }
        if ((i11 & 2) != 0) {
            i10 = storeListResult.totalCount;
        }
        if ((i11 & 4) != 0) {
            list = storeListResult.stores;
        }
        return storeListResult.copy(str, i10, list);
    }

    public final String component1() {
        return this.brandCode;
    }

    public final int component2() {
        return this.totalCount;
    }

    public final List<Store> component3() {
        return this.stores;
    }

    @NotNull
    public final StoreListResult copy(String str, int i10, List<Store> list) {
        return new StoreListResult(str, i10, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreListResult)) {
            return false;
        }
        StoreListResult storeListResult = (StoreListResult) obj;
        if (Intrinsics.a(this.brandCode, storeListResult.brandCode) && this.totalCount == storeListResult.totalCount && Intrinsics.a(this.stores, storeListResult.stores)) {
            return true;
        }
        return false;
    }

    public final String getBrandCode() {
        return this.brandCode;
    }

    public final List<Store> getStores() {
        return this.stores;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int hashCode;
        String str = this.brandCode;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = x.c(this.totalCount, hashCode * 31, 31);
        List<Store> list = this.stores;
        if (list != null) {
            i10 = list.hashCode();
        }
        return c10 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreListResult(brandCode=");
        sb2.append(this.brandCode);
        sb2.append(", totalCount=");
        sb2.append(this.totalCount);
        sb2.append(", stores=");
        return x.j(sb2, this.stores, ')');
    }
}
