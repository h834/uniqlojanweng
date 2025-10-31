package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketResult {

    @b("basketId")
    @NotNull
    private final String basketId;

    @b("orderSummary")
    private final BasketOrderSummary orderSummary;

    public BasketResult(@NotNull String basketId, BasketOrderSummary basketOrderSummary) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.basketId = basketId;
        this.orderSummary = basketOrderSummary;
    }

    public static /* synthetic */ BasketResult copy$default(BasketResult basketResult, String str, BasketOrderSummary basketOrderSummary, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = basketResult.basketId;
        }
        if ((i10 & 2) != 0) {
            basketOrderSummary = basketResult.orderSummary;
        }
        return basketResult.copy(str, basketOrderSummary);
    }

    @NotNull
    public final String component1() {
        return this.basketId;
    }

    public final BasketOrderSummary component2() {
        return this.orderSummary;
    }

    @NotNull
    public final BasketResult copy(@NotNull String basketId, BasketOrderSummary basketOrderSummary) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        return new BasketResult(basketId, basketOrderSummary);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketResult)) {
            return false;
        }
        BasketResult basketResult = (BasketResult) obj;
        if (Intrinsics.a(this.basketId, basketResult.basketId) && Intrinsics.a(this.orderSummary, basketResult.orderSummary)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBasketId() {
        return this.basketId;
    }

    public final BasketOrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.basketId.hashCode() * 31;
        BasketOrderSummary basketOrderSummary = this.orderSummary;
        if (basketOrderSummary == null) {
            hashCode = 0;
        } else {
            hashCode = basketOrderSummary.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "BasketResult(basketId=" + this.basketId + ", orderSummary=" + this.orderSummary + ')';
    }
}
