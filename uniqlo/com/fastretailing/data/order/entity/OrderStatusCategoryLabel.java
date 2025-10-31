package com.fastretailing.data.order.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusCategoryLabel {

    @b("name")
    @NotNull
    private final String name;

    public OrderStatusCategoryLabel(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static /* synthetic */ OrderStatusCategoryLabel copy$default(OrderStatusCategoryLabel orderStatusCategoryLabel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = orderStatusCategoryLabel.name;
        }
        return orderStatusCategoryLabel.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final OrderStatusCategoryLabel copy(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new OrderStatusCategoryLabel(name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof OrderStatusCategoryLabel) && Intrinsics.a(this.name, ((OrderStatusCategoryLabel) obj).name)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("OrderStatusCategoryLabel(name="), this.name, ')');
    }
}
