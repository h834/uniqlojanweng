package com.fastretailing.data.order.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusPay {

    @b("deadline")
    private final Long deadline;

    @b("store")
    private final OrderStatusStore store;

    public OrderStatusPay(OrderStatusStore orderStatusStore, Long l10) {
        this.store = orderStatusStore;
        this.deadline = l10;
    }

    public static /* synthetic */ OrderStatusPay copy$default(OrderStatusPay orderStatusPay, OrderStatusStore orderStatusStore, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            orderStatusStore = orderStatusPay.store;
        }
        if ((i10 & 2) != 0) {
            l10 = orderStatusPay.deadline;
        }
        return orderStatusPay.copy(orderStatusStore, l10);
    }

    public final OrderStatusStore component1() {
        return this.store;
    }

    public final Long component2() {
        return this.deadline;
    }

    @NotNull
    public final OrderStatusPay copy(OrderStatusStore orderStatusStore, Long l10) {
        return new OrderStatusPay(orderStatusStore, l10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusPay)) {
            return false;
        }
        OrderStatusPay orderStatusPay = (OrderStatusPay) obj;
        if (Intrinsics.a(this.store, orderStatusPay.store) && Intrinsics.a(this.deadline, orderStatusPay.deadline)) {
            return true;
        }
        return false;
    }

    public final Long getDeadline() {
        return this.deadline;
    }

    public final OrderStatusStore getStore() {
        return this.store;
    }

    public int hashCode() {
        int hashCode;
        OrderStatusStore orderStatusStore = this.store;
        int i10 = 0;
        if (orderStatusStore == null) {
            hashCode = 0;
        } else {
            hashCode = orderStatusStore.hashCode();
        }
        int i11 = hashCode * 31;
        Long l10 = this.deadline;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "OrderStatusPay(store=" + this.store + ", deadline=" + this.deadline + ')';
    }
}
