package com.fastretailing.data.store.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreAreaItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreAreaItem {

    @b(alternate = {"stateCode"}, value = "areaCode")
    private final int areaCode;

    @b(alternate = {"stateName"}, value = "areaName")
    private final String areaName;

    public StoreAreaItem(int i10, String str) {
        this.areaCode = i10;
        this.areaName = str;
    }

    public static /* synthetic */ StoreAreaItem copy$default(StoreAreaItem storeAreaItem, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = storeAreaItem.areaCode;
        }
        if ((i11 & 2) != 0) {
            str = storeAreaItem.areaName;
        }
        return storeAreaItem.copy(i10, str);
    }

    public final int component1() {
        return this.areaCode;
    }

    public final String component2() {
        return this.areaName;
    }

    @NotNull
    public final StoreAreaItem copy(int i10, String str) {
        return new StoreAreaItem(i10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreAreaItem)) {
            return false;
        }
        StoreAreaItem storeAreaItem = (StoreAreaItem) obj;
        if (this.areaCode == storeAreaItem.areaCode && Intrinsics.a(this.areaName, storeAreaItem.areaName)) {
            return true;
        }
        return false;
    }

    public final int getAreaCode() {
        return this.areaCode;
    }

    public final String getAreaName() {
        return this.areaName;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.areaCode) * 31;
        String str = this.areaName;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreAreaItem(areaCode=");
        sb2.append(this.areaCode);
        sb2.append(", areaName=");
        return androidx.activity.b.h(sb2, this.areaName, ')');
    }
}
