package com.fastretailing.data.order.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusPayment {

    @b("authorizationPrice")
    private final OrderStatusPaymentPrice authorizationPrice;

    @b("expiryDatetime")
    private final Long expiryDatetime;

    @b("paidFlag")
    private final Boolean paidFlag;

    @b("receiptFlag")
    private final Boolean receiptFlag;

    @b("type")
    @NotNull
    private final String type;

    public OrderStatusPayment(@NotNull String type, OrderStatusPaymentPrice orderStatusPaymentPrice, Boolean bool, Boolean bool2, Long l10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.authorizationPrice = orderStatusPaymentPrice;
        this.paidFlag = bool;
        this.receiptFlag = bool2;
        this.expiryDatetime = l10;
    }

    public static /* synthetic */ OrderStatusPayment copy$default(OrderStatusPayment orderStatusPayment, String str, OrderStatusPaymentPrice orderStatusPaymentPrice, Boolean bool, Boolean bool2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = orderStatusPayment.type;
        }
        if ((i10 & 2) != 0) {
            orderStatusPaymentPrice = orderStatusPayment.authorizationPrice;
        }
        OrderStatusPaymentPrice orderStatusPaymentPrice2 = orderStatusPaymentPrice;
        if ((i10 & 4) != 0) {
            bool = orderStatusPayment.paidFlag;
        }
        Boolean bool3 = bool;
        if ((i10 & 8) != 0) {
            bool2 = orderStatusPayment.receiptFlag;
        }
        Boolean bool4 = bool2;
        if ((i10 & 16) != 0) {
            l10 = orderStatusPayment.expiryDatetime;
        }
        return orderStatusPayment.copy(str, orderStatusPaymentPrice2, bool3, bool4, l10);
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    public final OrderStatusPaymentPrice component2() {
        return this.authorizationPrice;
    }

    public final Boolean component3() {
        return this.paidFlag;
    }

    public final Boolean component4() {
        return this.receiptFlag;
    }

    public final Long component5() {
        return this.expiryDatetime;
    }

    @NotNull
    public final OrderStatusPayment copy(@NotNull String type, OrderStatusPaymentPrice orderStatusPaymentPrice, Boolean bool, Boolean bool2, Long l10) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new OrderStatusPayment(type, orderStatusPaymentPrice, bool, bool2, l10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusPayment)) {
            return false;
        }
        OrderStatusPayment orderStatusPayment = (OrderStatusPayment) obj;
        if (Intrinsics.a(this.type, orderStatusPayment.type) && Intrinsics.a(this.authorizationPrice, orderStatusPayment.authorizationPrice) && Intrinsics.a(this.paidFlag, orderStatusPayment.paidFlag) && Intrinsics.a(this.receiptFlag, orderStatusPayment.receiptFlag) && Intrinsics.a(this.expiryDatetime, orderStatusPayment.expiryDatetime)) {
            return true;
        }
        return false;
    }

    public final OrderStatusPaymentPrice getAuthorizationPrice() {
        return this.authorizationPrice;
    }

    public final Long getExpiryDatetime() {
        return this.expiryDatetime;
    }

    public final Boolean getPaidFlag() {
        return this.paidFlag;
    }

    public final Boolean getReceiptFlag() {
        return this.receiptFlag;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.type.hashCode() * 31;
        OrderStatusPaymentPrice orderStatusPaymentPrice = this.authorizationPrice;
        int i10 = 0;
        if (orderStatusPaymentPrice == null) {
            hashCode = 0;
        } else {
            hashCode = orderStatusPaymentPrice.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        Boolean bool = this.paidFlag;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool2 = this.receiptFlag;
        if (bool2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Long l10 = this.expiryDatetime;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "OrderStatusPayment(type=" + this.type + ", authorizationPrice=" + this.authorizationPrice + ", paidFlag=" + this.paidFlag + ", receiptFlag=" + this.receiptFlag + ", expiryDatetime=" + this.expiryDatetime + ')';
    }
}
