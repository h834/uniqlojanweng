package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BasketOrderSummary.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketOrderSummary {

    @b("additions")
    private final BasketOrderGroup additions;

    @b("orders")
    private final BasketOrderGroup orders;

    @b("productsCount")
    private final int productsCount;

    @b("subtotal")
    private final PostBasketOrder subtotal;

    @b("total")
    private final PostBasketOrder total;

    public BasketOrderSummary(int i10, BasketOrderGroup basketOrderGroup, PostBasketOrder postBasketOrder, BasketOrderGroup basketOrderGroup2, PostBasketOrder postBasketOrder2) {
        this.productsCount = i10;
        this.orders = basketOrderGroup;
        this.subtotal = postBasketOrder;
        this.additions = basketOrderGroup2;
        this.total = postBasketOrder2;
    }

    public static /* synthetic */ BasketOrderSummary copy$default(BasketOrderSummary basketOrderSummary, int i10, BasketOrderGroup basketOrderGroup, PostBasketOrder postBasketOrder, BasketOrderGroup basketOrderGroup2, PostBasketOrder postBasketOrder2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = basketOrderSummary.productsCount;
        }
        if ((i11 & 2) != 0) {
            basketOrderGroup = basketOrderSummary.orders;
        }
        BasketOrderGroup basketOrderGroup3 = basketOrderGroup;
        if ((i11 & 4) != 0) {
            postBasketOrder = basketOrderSummary.subtotal;
        }
        PostBasketOrder postBasketOrder3 = postBasketOrder;
        if ((i11 & 8) != 0) {
            basketOrderGroup2 = basketOrderSummary.additions;
        }
        BasketOrderGroup basketOrderGroup4 = basketOrderGroup2;
        if ((i11 & 16) != 0) {
            postBasketOrder2 = basketOrderSummary.total;
        }
        return basketOrderSummary.copy(i10, basketOrderGroup3, postBasketOrder3, basketOrderGroup4, postBasketOrder2);
    }

    public final int component1() {
        return this.productsCount;
    }

    public final BasketOrderGroup component2() {
        return this.orders;
    }

    public final PostBasketOrder component3() {
        return this.subtotal;
    }

    public final BasketOrderGroup component4() {
        return this.additions;
    }

    public final PostBasketOrder component5() {
        return this.total;
    }

    @NotNull
    public final BasketOrderSummary copy(int i10, BasketOrderGroup basketOrderGroup, PostBasketOrder postBasketOrder, BasketOrderGroup basketOrderGroup2, PostBasketOrder postBasketOrder2) {
        return new BasketOrderSummary(i10, basketOrderGroup, postBasketOrder, basketOrderGroup2, postBasketOrder2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasketOrderSummary)) {
            return false;
        }
        BasketOrderSummary basketOrderSummary = (BasketOrderSummary) obj;
        if (this.productsCount == basketOrderSummary.productsCount && Intrinsics.a(this.orders, basketOrderSummary.orders) && Intrinsics.a(this.subtotal, basketOrderSummary.subtotal) && Intrinsics.a(this.additions, basketOrderSummary.additions) && Intrinsics.a(this.total, basketOrderSummary.total)) {
            return true;
        }
        return false;
    }

    public final BasketOrderGroup getAdditions() {
        return this.additions;
    }

    public final BasketOrderGroup getOrders() {
        return this.orders;
    }

    public final int getProductsCount() {
        return this.productsCount;
    }

    public final PostBasketOrder getSubtotal() {
        return this.subtotal;
    }

    public final PostBasketOrder getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = Integer.hashCode(this.productsCount) * 31;
        BasketOrderGroup basketOrderGroup = this.orders;
        int i10 = 0;
        if (basketOrderGroup == null) {
            hashCode = 0;
        } else {
            hashCode = basketOrderGroup.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        PostBasketOrder postBasketOrder = this.subtotal;
        if (postBasketOrder == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = postBasketOrder.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        BasketOrderGroup basketOrderGroup2 = this.additions;
        if (basketOrderGroup2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = basketOrderGroup2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        PostBasketOrder postBasketOrder2 = this.total;
        if (postBasketOrder2 != null) {
            i10 = postBasketOrder2.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "BasketOrderSummary(productsCount=" + this.productsCount + ", orders=" + this.orders + ", subtotal=" + this.subtotal + ", additions=" + this.additions + ", total=" + this.total + ')';
    }

    public static /* synthetic */ void getOrders$annotations() {
    }

    public static /* synthetic */ void getTotal$annotations() {
    }
}
