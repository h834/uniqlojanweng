package com.fastretailing.data.order.entity;

import com.appsflyer.AppsFlyerProperties;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusPaymentPrice {

    @b(AppsFlyerProperties.CURRENCY_CODE)
    @NotNull
    private final String currencyCode;

    @b("value")
    @NotNull
    private final String value;

    public OrderStatusPaymentPrice(@NotNull String currencyCode, @NotNull String value) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(value, "value");
        this.currencyCode = currencyCode;
        this.value = value;
    }

    public static /* synthetic */ OrderStatusPaymentPrice copy$default(OrderStatusPaymentPrice orderStatusPaymentPrice, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = orderStatusPaymentPrice.currencyCode;
        }
        if ((i10 & 2) != 0) {
            str2 = orderStatusPaymentPrice.value;
        }
        return orderStatusPaymentPrice.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.currencyCode;
    }

    @NotNull
    public final String component2() {
        return this.value;
    }

    @NotNull
    public final OrderStatusPaymentPrice copy(@NotNull String currencyCode, @NotNull String value) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(value, "value");
        return new OrderStatusPaymentPrice(currencyCode, value);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusPaymentPrice)) {
            return false;
        }
        OrderStatusPaymentPrice orderStatusPaymentPrice = (OrderStatusPaymentPrice) obj;
        if (Intrinsics.a(this.currencyCode, orderStatusPaymentPrice.currencyCode) && Intrinsics.a(this.value, orderStatusPaymentPrice.value)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.currencyCode.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusPaymentPrice(currencyCode=");
        sb2.append(this.currencyCode);
        sb2.append(", value=");
        return androidx.activity.b.h(sb2, this.value, ')');
    }
}
