package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderSummary.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderSummary {

    @b("alteration")
    private final OrderSummaryEntry alteration;

    @b("balance")
    private final OrderSummaryEntry balance;

    @b("coupon")
    private final OrderSummaryEntry coupon;

    @b("creditCard")
    private final OrderSummaryEntry creditCard;

    @b("employeeDiscount")
    private final OrderSummaryEntry employeeDiscount;

    @b("gift")
    private final OrderSummaryEntry gift;

    @b("giftcard")
    private final OrderSummaryEntry giftcard;

    @b("itemsSubtotal")
    @NotNull
    private final OrderSummaryEntry itemsSubtotal;

    @b("paymentFee")
    private final OrderSummaryEntry paymentFee;

    @b("paypay")
    private final OrderSummaryEntry paypay;

    @b("productsCount")
    private final int productsCount;

    @b("shipping")
    private final OrderSummaryEntry shipping;

    @b("subtotal")
    @NotNull
    private final OrderSummaryEntry subtotal;

    @b("tax")
    @NotNull
    private final OrderSummaryEntry tax;

    @b("total")
    @NotNull
    private final OrderSummaryEntry total;

    @b("untilFreeShipping")
    private final OrderSummaryEntry untilFreeShipping;

    @b("uqpay")
    private final OrderSummaryEntry uqpay;

    public OrderSummary(int i10, OrderSummaryEntry orderSummaryEntry, OrderSummaryEntry orderSummaryEntry2, OrderSummaryEntry orderSummaryEntry3, OrderSummaryEntry orderSummaryEntry4, @NotNull OrderSummaryEntry itemsSubtotal, OrderSummaryEntry orderSummaryEntry5, @NotNull OrderSummaryEntry subtotal, @NotNull OrderSummaryEntry tax, OrderSummaryEntry orderSummaryEntry6, @NotNull OrderSummaryEntry total, OrderSummaryEntry orderSummaryEntry7, OrderSummaryEntry orderSummaryEntry8, OrderSummaryEntry orderSummaryEntry9, OrderSummaryEntry orderSummaryEntry10, OrderSummaryEntry orderSummaryEntry11, OrderSummaryEntry orderSummaryEntry12) {
        Intrinsics.checkNotNullParameter(itemsSubtotal, "itemsSubtotal");
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(total, "total");
        this.productsCount = i10;
        this.coupon = orderSummaryEntry;
        this.gift = orderSummaryEntry2;
        this.alteration = orderSummaryEntry3;
        this.employeeDiscount = orderSummaryEntry4;
        this.itemsSubtotal = itemsSubtotal;
        this.shipping = orderSummaryEntry5;
        this.subtotal = subtotal;
        this.tax = tax;
        this.paymentFee = orderSummaryEntry6;
        this.total = total;
        this.untilFreeShipping = orderSummaryEntry7;
        this.giftcard = orderSummaryEntry8;
        this.creditCard = orderSummaryEntry9;
        this.paypay = orderSummaryEntry10;
        this.uqpay = orderSummaryEntry11;
        this.balance = orderSummaryEntry12;
    }

    public final int component1() {
        return this.productsCount;
    }

    public final OrderSummaryEntry component10() {
        return this.paymentFee;
    }

    @NotNull
    public final OrderSummaryEntry component11() {
        return this.total;
    }

    public final OrderSummaryEntry component12() {
        return this.untilFreeShipping;
    }

    public final OrderSummaryEntry component13() {
        return this.giftcard;
    }

    public final OrderSummaryEntry component14() {
        return this.creditCard;
    }

    public final OrderSummaryEntry component15() {
        return this.paypay;
    }

    public final OrderSummaryEntry component16() {
        return this.uqpay;
    }

    public final OrderSummaryEntry component17() {
        return this.balance;
    }

    public final OrderSummaryEntry component2() {
        return this.coupon;
    }

    public final OrderSummaryEntry component3() {
        return this.gift;
    }

    public final OrderSummaryEntry component4() {
        return this.alteration;
    }

    public final OrderSummaryEntry component5() {
        return this.employeeDiscount;
    }

    @NotNull
    public final OrderSummaryEntry component6() {
        return this.itemsSubtotal;
    }

    public final OrderSummaryEntry component7() {
        return this.shipping;
    }

    @NotNull
    public final OrderSummaryEntry component8() {
        return this.subtotal;
    }

    @NotNull
    public final OrderSummaryEntry component9() {
        return this.tax;
    }

    @NotNull
    public final OrderSummary copy(int i10, OrderSummaryEntry orderSummaryEntry, OrderSummaryEntry orderSummaryEntry2, OrderSummaryEntry orderSummaryEntry3, OrderSummaryEntry orderSummaryEntry4, @NotNull OrderSummaryEntry itemsSubtotal, OrderSummaryEntry orderSummaryEntry5, @NotNull OrderSummaryEntry subtotal, @NotNull OrderSummaryEntry tax, OrderSummaryEntry orderSummaryEntry6, @NotNull OrderSummaryEntry total, OrderSummaryEntry orderSummaryEntry7, OrderSummaryEntry orderSummaryEntry8, OrderSummaryEntry orderSummaryEntry9, OrderSummaryEntry orderSummaryEntry10, OrderSummaryEntry orderSummaryEntry11, OrderSummaryEntry orderSummaryEntry12) {
        Intrinsics.checkNotNullParameter(itemsSubtotal, "itemsSubtotal");
        Intrinsics.checkNotNullParameter(subtotal, "subtotal");
        Intrinsics.checkNotNullParameter(tax, "tax");
        Intrinsics.checkNotNullParameter(total, "total");
        return new OrderSummary(i10, orderSummaryEntry, orderSummaryEntry2, orderSummaryEntry3, orderSummaryEntry4, itemsSubtotal, orderSummaryEntry5, subtotal, tax, orderSummaryEntry6, total, orderSummaryEntry7, orderSummaryEntry8, orderSummaryEntry9, orderSummaryEntry10, orderSummaryEntry11, orderSummaryEntry12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSummary)) {
            return false;
        }
        OrderSummary orderSummary = (OrderSummary) obj;
        if (this.productsCount == orderSummary.productsCount && Intrinsics.a(this.coupon, orderSummary.coupon) && Intrinsics.a(this.gift, orderSummary.gift) && Intrinsics.a(this.alteration, orderSummary.alteration) && Intrinsics.a(this.employeeDiscount, orderSummary.employeeDiscount) && Intrinsics.a(this.itemsSubtotal, orderSummary.itemsSubtotal) && Intrinsics.a(this.shipping, orderSummary.shipping) && Intrinsics.a(this.subtotal, orderSummary.subtotal) && Intrinsics.a(this.tax, orderSummary.tax) && Intrinsics.a(this.paymentFee, orderSummary.paymentFee) && Intrinsics.a(this.total, orderSummary.total) && Intrinsics.a(this.untilFreeShipping, orderSummary.untilFreeShipping) && Intrinsics.a(this.giftcard, orderSummary.giftcard) && Intrinsics.a(this.creditCard, orderSummary.creditCard) && Intrinsics.a(this.paypay, orderSummary.paypay) && Intrinsics.a(this.uqpay, orderSummary.uqpay) && Intrinsics.a(this.balance, orderSummary.balance)) {
            return true;
        }
        return false;
    }

    public final OrderSummaryEntry getAlteration() {
        return this.alteration;
    }

    public final OrderSummaryEntry getBalance() {
        return this.balance;
    }

    public final OrderSummaryEntry getCoupon() {
        return this.coupon;
    }

    public final OrderSummaryEntry getCreditCard() {
        return this.creditCard;
    }

    public final OrderSummaryEntry getEmployeeDiscount() {
        return this.employeeDiscount;
    }

    public final OrderSummaryEntry getGift() {
        return this.gift;
    }

    public final OrderSummaryEntry getGiftcard() {
        return this.giftcard;
    }

    @NotNull
    public final OrderSummaryEntry getItemsSubtotal() {
        return this.itemsSubtotal;
    }

    public final OrderSummaryEntry getPaymentFee() {
        return this.paymentFee;
    }

    public final OrderSummaryEntry getPaypay() {
        return this.paypay;
    }

    public final int getProductsCount() {
        return this.productsCount;
    }

    public final OrderSummaryEntry getShipping() {
        return this.shipping;
    }

    @NotNull
    public final OrderSummaryEntry getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final OrderSummaryEntry getTax() {
        return this.tax;
    }

    @NotNull
    public final OrderSummaryEntry getTotal() {
        return this.total;
    }

    public final OrderSummaryEntry getUntilFreeShipping() {
        return this.untilFreeShipping;
    }

    public final OrderSummaryEntry getUqpay() {
        return this.uqpay;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12 = Integer.hashCode(this.productsCount) * 31;
        OrderSummaryEntry orderSummaryEntry = this.coupon;
        int i10 = 0;
        if (orderSummaryEntry == null) {
            hashCode = 0;
        } else {
            hashCode = orderSummaryEntry.hashCode();
        }
        int i11 = (hashCode12 + hashCode) * 31;
        OrderSummaryEntry orderSummaryEntry2 = this.gift;
        if (orderSummaryEntry2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = orderSummaryEntry2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        OrderSummaryEntry orderSummaryEntry3 = this.alteration;
        if (orderSummaryEntry3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = orderSummaryEntry3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        OrderSummaryEntry orderSummaryEntry4 = this.employeeDiscount;
        if (orderSummaryEntry4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = orderSummaryEntry4.hashCode();
        }
        int hashCode13 = (this.itemsSubtotal.hashCode() + ((i13 + hashCode4) * 31)) * 31;
        OrderSummaryEntry orderSummaryEntry5 = this.shipping;
        if (orderSummaryEntry5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = orderSummaryEntry5.hashCode();
        }
        int hashCode14 = (this.tax.hashCode() + ((this.subtotal.hashCode() + ((hashCode13 + hashCode5) * 31)) * 31)) * 31;
        OrderSummaryEntry orderSummaryEntry6 = this.paymentFee;
        if (orderSummaryEntry6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = orderSummaryEntry6.hashCode();
        }
        int hashCode15 = (this.total.hashCode() + ((hashCode14 + hashCode6) * 31)) * 31;
        OrderSummaryEntry orderSummaryEntry7 = this.untilFreeShipping;
        if (orderSummaryEntry7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = orderSummaryEntry7.hashCode();
        }
        int i14 = (hashCode15 + hashCode7) * 31;
        OrderSummaryEntry orderSummaryEntry8 = this.giftcard;
        if (orderSummaryEntry8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = orderSummaryEntry8.hashCode();
        }
        int i15 = (i14 + hashCode8) * 31;
        OrderSummaryEntry orderSummaryEntry9 = this.creditCard;
        if (orderSummaryEntry9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = orderSummaryEntry9.hashCode();
        }
        int i16 = (i15 + hashCode9) * 31;
        OrderSummaryEntry orderSummaryEntry10 = this.paypay;
        if (orderSummaryEntry10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = orderSummaryEntry10.hashCode();
        }
        int i17 = (i16 + hashCode10) * 31;
        OrderSummaryEntry orderSummaryEntry11 = this.uqpay;
        if (orderSummaryEntry11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = orderSummaryEntry11.hashCode();
        }
        int i18 = (i17 + hashCode11) * 31;
        OrderSummaryEntry orderSummaryEntry12 = this.balance;
        if (orderSummaryEntry12 != null) {
            i10 = orderSummaryEntry12.hashCode();
        }
        return i18 + i10;
    }

    @NotNull
    public String toString() {
        return "OrderSummary(productsCount=" + this.productsCount + ", coupon=" + this.coupon + ", gift=" + this.gift + ", alteration=" + this.alteration + ", employeeDiscount=" + this.employeeDiscount + ", itemsSubtotal=" + this.itemsSubtotal + ", shipping=" + this.shipping + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", paymentFee=" + this.paymentFee + ", total=" + this.total + ", untilFreeShipping=" + this.untilFreeShipping + ", giftcard=" + this.giftcard + ", creditCard=" + this.creditCard + ", paypay=" + this.paypay + ", uqpay=" + this.uqpay + ", balance=" + this.balance + ')';
    }
}
