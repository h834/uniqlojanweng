package com.fastretailing.data.storebasket.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2StoreBasketResult {

    @b("etag")
    private final String etag;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f8170id;

    @b("orderSummary")
    @NotNull
    private final L2StoreBasketOrderSummaryEntity orderSummary;

    @b("pickUpStore")
    @NotNull
    private final StoreInfoEntity pickUpStore;

    @b("purchasePriorityStock")
    @NotNull
    private final String purchasePriorityStock;

    @b("taxPolicy")
    @NotNull
    private final String taxPolicy;

    public L2StoreBasketResult(String str, String str2, @NotNull L2StoreBasketOrderSummaryEntity orderSummary, @NotNull String taxPolicy, @NotNull String purchasePriorityStock, @NotNull StoreInfoEntity pickUpStore) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(taxPolicy, "taxPolicy");
        Intrinsics.checkNotNullParameter(purchasePriorityStock, "purchasePriorityStock");
        Intrinsics.checkNotNullParameter(pickUpStore, "pickUpStore");
        this.f8170id = str;
        this.etag = str2;
        this.orderSummary = orderSummary;
        this.taxPolicy = taxPolicy;
        this.purchasePriorityStock = purchasePriorityStock;
        this.pickUpStore = pickUpStore;
    }

    public static /* synthetic */ L2StoreBasketResult copy$default(L2StoreBasketResult l2StoreBasketResult, String str, String str2, L2StoreBasketOrderSummaryEntity l2StoreBasketOrderSummaryEntity, String str3, String str4, StoreInfoEntity storeInfoEntity, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = l2StoreBasketResult.f8170id;
        }
        if ((i10 & 2) != 0) {
            str2 = l2StoreBasketResult.etag;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            l2StoreBasketOrderSummaryEntity = l2StoreBasketResult.orderSummary;
        }
        L2StoreBasketOrderSummaryEntity l2StoreBasketOrderSummaryEntity2 = l2StoreBasketOrderSummaryEntity;
        if ((i10 & 8) != 0) {
            str3 = l2StoreBasketResult.taxPolicy;
        }
        String str6 = str3;
        if ((i10 & 16) != 0) {
            str4 = l2StoreBasketResult.purchasePriorityStock;
        }
        String str7 = str4;
        if ((i10 & 32) != 0) {
            storeInfoEntity = l2StoreBasketResult.pickUpStore;
        }
        return l2StoreBasketResult.copy(str, str5, l2StoreBasketOrderSummaryEntity2, str6, str7, storeInfoEntity);
    }

    public final String component1() {
        return this.f8170id;
    }

    public final String component2() {
        return this.etag;
    }

    @NotNull
    public final L2StoreBasketOrderSummaryEntity component3() {
        return this.orderSummary;
    }

    @NotNull
    public final String component4() {
        return this.taxPolicy;
    }

    @NotNull
    public final String component5() {
        return this.purchasePriorityStock;
    }

    @NotNull
    public final StoreInfoEntity component6() {
        return this.pickUpStore;
    }

    @NotNull
    public final L2StoreBasketResult copy(String str, String str2, @NotNull L2StoreBasketOrderSummaryEntity orderSummary, @NotNull String taxPolicy, @NotNull String purchasePriorityStock, @NotNull StoreInfoEntity pickUpStore) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        Intrinsics.checkNotNullParameter(taxPolicy, "taxPolicy");
        Intrinsics.checkNotNullParameter(purchasePriorityStock, "purchasePriorityStock");
        Intrinsics.checkNotNullParameter(pickUpStore, "pickUpStore");
        return new L2StoreBasketResult(str, str2, orderSummary, taxPolicy, purchasePriorityStock, pickUpStore);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2StoreBasketResult)) {
            return false;
        }
        L2StoreBasketResult l2StoreBasketResult = (L2StoreBasketResult) obj;
        if (Intrinsics.a(this.f8170id, l2StoreBasketResult.f8170id) && Intrinsics.a(this.etag, l2StoreBasketResult.etag) && Intrinsics.a(this.orderSummary, l2StoreBasketResult.orderSummary) && Intrinsics.a(this.taxPolicy, l2StoreBasketResult.taxPolicy) && Intrinsics.a(this.purchasePriorityStock, l2StoreBasketResult.purchasePriorityStock) && Intrinsics.a(this.pickUpStore, l2StoreBasketResult.pickUpStore)) {
            return true;
        }
        return false;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final String getId() {
        return this.f8170id;
    }

    @NotNull
    public final L2StoreBasketOrderSummaryEntity getOrderSummary() {
        return this.orderSummary;
    }

    @NotNull
    public final StoreInfoEntity getPickUpStore() {
        return this.pickUpStore;
    }

    @NotNull
    public final String getPurchasePriorityStock() {
        return this.purchasePriorityStock;
    }

    @NotNull
    public final String getTaxPolicy() {
        return this.taxPolicy;
    }

    public int hashCode() {
        int hashCode;
        String str = this.f8170id;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.etag;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return this.pickUpStore.hashCode() + a.d(this.purchasePriorityStock, a.d(this.taxPolicy, (this.orderSummary.hashCode() + ((i11 + i10) * 31)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "L2StoreBasketResult(id=" + this.f8170id + ", etag=" + this.etag + ", orderSummary=" + this.orderSummary + ", taxPolicy=" + this.taxPolicy + ", purchasePriorityStock=" + this.purchasePriorityStock + ", pickUpStore=" + this.pickUpStore + ')';
    }
}
