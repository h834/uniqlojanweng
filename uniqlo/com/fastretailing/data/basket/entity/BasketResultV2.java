package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketResultV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketResultV2 {

    @b(alternate = {"basketId"}, value = "id")
    @NotNull
    private final String basketId;

    @b("orderSummary")
    private final OrderSummary orderSummary;

    public BasketResultV2(@NotNull String basketId, OrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.basketId = basketId;
        this.orderSummary = orderSummary;
    }

    public static /* synthetic */ BasketResultV2 copy$default(BasketResultV2 basketResultV2, String str, OrderSummary orderSummary, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = basketResultV2.basketId;
        }
        if ((i10 & 2) != 0) {
            orderSummary = basketResultV2.orderSummary;
        }
        return basketResultV2.copy(str, orderSummary);
    }

    @NotNull
    public final String component1() {
        return this.basketId;
    }

    public final OrderSummary component2() {
        return this.orderSummary;
    }

    @NotNull
    public final BasketResultV2 copy(@NotNull String basketId, OrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        return new BasketResultV2(basketId, orderSummary);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketResultV2)) {
            return false;
        }
        BasketResultV2 basketResultV2 = (BasketResultV2) obj;
        if (Intrinsics.a(this.basketId, basketResultV2.basketId) && Intrinsics.a(this.orderSummary, basketResultV2.orderSummary)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBasketId() {
        return this.basketId;
    }

    public final OrderSummary getOrderSummary() {
        return this.orderSummary;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.basketId.hashCode() * 31;
        OrderSummary orderSummary = this.orderSummary;
        if (orderSummary == null) {
            hashCode = 0;
        } else {
            hashCode = orderSummary.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "BasketResultV2(basketId=" + this.basketId + ", orderSummary=" + this.orderSummary + ')';
    }
}
