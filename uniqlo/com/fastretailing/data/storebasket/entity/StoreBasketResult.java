package com.fastretailing.data.storebasket.entity;

import com.fastretailing.data.basket.entity.BasketOrderSummary;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreBasketResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreBasketResult {

    @b("orderSummary")
    private final BasketOrderSummary orderSummary;

    public StoreBasketResult(BasketOrderSummary basketOrderSummary) {
        this.orderSummary = basketOrderSummary;
    }

    public static /* synthetic */ StoreBasketResult copy$default(StoreBasketResult storeBasketResult, BasketOrderSummary basketOrderSummary, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            basketOrderSummary = storeBasketResult.orderSummary;
        }
        return storeBasketResult.copy(basketOrderSummary);
    }

    public final BasketOrderSummary component1() {
        return this.orderSummary;
    }

    @NotNull
    public final StoreBasketResult copy(BasketOrderSummary basketOrderSummary) {
        return new StoreBasketResult(basketOrderSummary);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StoreBasketResult) && Intrinsics.a(this.orderSummary, ((StoreBasketResult) obj).orderSummary)) {
            return true;
        }
        return false;
    }

    public final BasketOrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public int hashCode() {
        BasketOrderSummary basketOrderSummary = this.orderSummary;
        if (basketOrderSummary == null) {
            return 0;
        }
        return basketOrderSummary.hashCode();
    }

    @NotNull
    public String toString() {
        return "StoreBasketResult(orderSummary=" + this.orderSummary + ')';
    }
}
