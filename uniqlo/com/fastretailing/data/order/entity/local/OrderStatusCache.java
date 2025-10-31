package com.fastretailing.data.order.entity.local;

import ag.x;
import as.b;
import io.objectbox.annotation.Entity;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o8.j;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class OrderStatusCache {

    /* renamed from: id, reason: collision with root package name */
    private long f7992id;

    @NotNull
    private final List<j> orders;

    public OrderStatusCache(long j10, @NotNull List<j> orders) {
        Intrinsics.checkNotNullParameter(orders, "orders");
        this.f7992id = j10;
        this.orders = orders;
    }

    public static OrderStatusCache a(OrderStatusCache orderStatusCache, b orders) {
        long j10 = orderStatusCache.f7992id;
        Intrinsics.checkNotNullParameter(orders, "orders");
        return new OrderStatusCache(j10, orders);
    }

    public final long b() {
        return this.f7992id;
    }

    @NotNull
    public final List<j> c() {
        return this.orders;
    }

    public final void d(long j10) {
        this.f7992id = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusCache)) {
            return false;
        }
        OrderStatusCache orderStatusCache = (OrderStatusCache) obj;
        if (this.f7992id == orderStatusCache.f7992id && Intrinsics.a(this.orders, orderStatusCache.orders)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.orders.hashCode() + (Long.hashCode(this.f7992id) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusCache(id=");
        sb2.append(this.f7992id);
        sb2.append(", orders=");
        return x.j(sb2, this.orders, ')');
    }

    public /* synthetic */ OrderStatusCache(long j10, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, list);
    }
}
