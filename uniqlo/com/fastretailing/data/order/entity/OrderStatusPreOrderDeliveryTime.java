package com.fastretailing.data.order.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusPreOrderDeliveryTime {

    @b("format")
    private final String format;

    @b("fromDate")
    private final String fromDate;

    @b("substitutions")
    private final OrderStatusSubtitutions substitutions;

    public OrderStatusPreOrderDeliveryTime(String str, String str2, OrderStatusSubtitutions orderStatusSubtitutions) {
        this.fromDate = str;
        this.format = str2;
        this.substitutions = orderStatusSubtitutions;
    }

    public static /* synthetic */ OrderStatusPreOrderDeliveryTime copy$default(OrderStatusPreOrderDeliveryTime orderStatusPreOrderDeliveryTime, String str, String str2, OrderStatusSubtitutions orderStatusSubtitutions, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = orderStatusPreOrderDeliveryTime.fromDate;
        }
        if ((i10 & 2) != 0) {
            str2 = orderStatusPreOrderDeliveryTime.format;
        }
        if ((i10 & 4) != 0) {
            orderStatusSubtitutions = orderStatusPreOrderDeliveryTime.substitutions;
        }
        return orderStatusPreOrderDeliveryTime.copy(str, str2, orderStatusSubtitutions);
    }

    public final String component1() {
        return this.fromDate;
    }

    public final String component2() {
        return this.format;
    }

    public final OrderStatusSubtitutions component3() {
        return this.substitutions;
    }

    @NotNull
    public final OrderStatusPreOrderDeliveryTime copy(String str, String str2, OrderStatusSubtitutions orderStatusSubtitutions) {
        return new OrderStatusPreOrderDeliveryTime(str, str2, orderStatusSubtitutions);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusPreOrderDeliveryTime)) {
            return false;
        }
        OrderStatusPreOrderDeliveryTime orderStatusPreOrderDeliveryTime = (OrderStatusPreOrderDeliveryTime) obj;
        if (Intrinsics.a(this.fromDate, orderStatusPreOrderDeliveryTime.fromDate) && Intrinsics.a(this.format, orderStatusPreOrderDeliveryTime.format) && Intrinsics.a(this.substitutions, orderStatusPreOrderDeliveryTime.substitutions)) {
            return true;
        }
        return false;
    }

    public final String getFormat() {
        return this.format;
    }

    public final String getFromDate() {
        return this.fromDate;
    }

    public final OrderStatusSubtitutions getSubstitutions() {
        return this.substitutions;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.fromDate;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.format;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        OrderStatusSubtitutions orderStatusSubtitutions = this.substitutions;
        if (orderStatusSubtitutions != null) {
            i10 = orderStatusSubtitutions.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "OrderStatusPreOrderDeliveryTime(fromDate=" + this.fromDate + ", format=" + this.format + ", substitutions=" + this.substitutions + ')';
    }
}
