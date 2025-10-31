package com.fastretailing.data.storebasket.entity;

import a0.a;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreBasketItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreBasketItem {

    @b("basketId")
    private final String basketId;

    @b("g1ImsStoreId6")
    @NotNull
    private final String g1ImsStoreId6;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    @b("priceGroupSequence")
    @NotNull
    private final String priceGroupSequence;

    @b("quantity")
    private final int quantity;

    public StoreBasketItem(String str, @NotNull String str2, @NotNull String str3, int i10, @NotNull String str4) {
        x.l(str2, "l2Id", str3, "priceGroupSequence", str4, "g1ImsStoreId6");
        this.basketId = str;
        this.l2Id = str2;
        this.priceGroupSequence = str3;
        this.quantity = i10;
        this.g1ImsStoreId6 = str4;
    }

    public static /* synthetic */ StoreBasketItem copy$default(StoreBasketItem storeBasketItem, String str, String str2, String str3, int i10, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = storeBasketItem.basketId;
        }
        if ((i11 & 2) != 0) {
            str2 = storeBasketItem.l2Id;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = storeBasketItem.priceGroupSequence;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            i10 = storeBasketItem.quantity;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            str4 = storeBasketItem.g1ImsStoreId6;
        }
        return storeBasketItem.copy(str, str5, str6, i12, str4);
    }

    public final String component1() {
        return this.basketId;
    }

    @NotNull
    public final String component2() {
        return this.l2Id;
    }

    @NotNull
    public final String component3() {
        return this.priceGroupSequence;
    }

    public final int component4() {
        return this.quantity;
    }

    @NotNull
    public final String component5() {
        return this.g1ImsStoreId6;
    }

    @NotNull
    public final StoreBasketItem copy(String str, @NotNull String l2Id, @NotNull String priceGroupSequence, int i10, @NotNull String g1ImsStoreId6) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        return new StoreBasketItem(str, l2Id, priceGroupSequence, i10, g1ImsStoreId6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreBasketItem)) {
            return false;
        }
        StoreBasketItem storeBasketItem = (StoreBasketItem) obj;
        if (Intrinsics.a(this.basketId, storeBasketItem.basketId) && Intrinsics.a(this.l2Id, storeBasketItem.l2Id) && Intrinsics.a(this.priceGroupSequence, storeBasketItem.priceGroupSequence) && this.quantity == storeBasketItem.quantity && Intrinsics.a(this.g1ImsStoreId6, storeBasketItem.g1ImsStoreId6)) {
            return true;
        }
        return false;
    }

    public final String getBasketId() {
        return this.basketId;
    }

    @NotNull
    public final String getG1ImsStoreId6() {
        return this.g1ImsStoreId6;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    @NotNull
    public final String getPriceGroupSequence() {
        return this.priceGroupSequence;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        int hashCode;
        String str = this.basketId;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.g1ImsStoreId6.hashCode() + x.c(this.quantity, a.d(this.priceGroupSequence, a.d(this.l2Id, hashCode * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreBasketItem(basketId=");
        sb2.append(this.basketId);
        sb2.append(", l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.priceGroupSequence);
        sb2.append(", quantity=");
        sb2.append(this.quantity);
        sb2.append(", g1ImsStoreId6=");
        return androidx.activity.b.h(sb2, this.g1ImsStoreId6, ')');
    }
}
