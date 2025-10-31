package com.fastretailing.data.order.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusResult {

    @b("orders")
    @NotNull
    private final List<OrderStatusOrder> orders;

    @b("pagination")
    private final z pagination;

    public OrderStatusResult(@NotNull List<OrderStatusOrder> orders, z zVar) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        this.orders = orders;
        this.pagination = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrderStatusResult copy$default(OrderStatusResult orderStatusResult, List list, z zVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = orderStatusResult.orders;
        }
        if ((i10 & 2) != 0) {
            zVar = orderStatusResult.pagination;
        }
        return orderStatusResult.copy(list, zVar);
    }

    @NotNull
    public final List<OrderStatusOrder> component1() {
        return this.orders;
    }

    public final z component2() {
        return this.pagination;
    }

    @NotNull
    public final OrderStatusResult copy(@NotNull List<OrderStatusOrder> orders, z zVar) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        return new OrderStatusResult(orders, zVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusResult)) {
            return false;
        }
        OrderStatusResult orderStatusResult = (OrderStatusResult) obj;
        if (Intrinsics.a(this.orders, orderStatusResult.orders) && Intrinsics.a(this.pagination, orderStatusResult.pagination)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<OrderStatusOrder> getOrders() {
        return this.orders;
    }

    public final z getPagination() {
        return this.pagination;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.orders.hashCode() * 31;
        z zVar = this.pagination;
        if (zVar == null) {
            hashCode = 0;
        } else {
            hashCode = zVar.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        return "OrderStatusResult(orders=" + this.orders + ", pagination=" + this.pagination + ')';
    }
}
