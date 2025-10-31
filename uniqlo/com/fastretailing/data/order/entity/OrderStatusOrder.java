package com.fastretailing.data.order.entity;

import a0.a;
import a0.f;
import a2.p;
import com.fastretailing.data.storebasket.entity.PriceEntity;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusOrder {

    @b("active")
    private final Boolean active;

    @b("cancelable")
    private final boolean cancelable;

    @b("createdDateTime")
    private final long createdDateTime;

    @b("delivery")
    private final OrderStatusDelivery delivery;

    @b("eReceiptId")
    @NotNull
    private final String eReceiptId;

    @b("htmlExistenceFlag")
    private final boolean htmlExistenceFlag;

    @b("image")
    private final String image;

    @b("integratedOrderNo")
    @NotNull
    private final String integratedOrderNo;

    @b("isProvisionalOrder")
    private final boolean isProvisionalOrder;

    /* renamed from: no, reason: collision with root package name */
    @b("no")
    @NotNull
    private final String f7990no;

    @b("payAtStore")
    private final OrderStatusPay payAtStore;

    @b("payment")
    private final List<OrderStatusPayment> payment;

    @b("preOrderType")
    @NotNull
    private final String preOrderType;

    @b("returnDueDate")
    private final Long returnDueDate;

    @b("returnExistenceFlag")
    private final Boolean returnExistenceFlag;

    @b("returnableOrderFlag")
    private final boolean returnableOrderFlag;

    @b("showDeliveryStatusBar")
    private final Boolean showDeliveryStatusBar;

    @b("splitOrders")
    private final List<String> splitOrders;

    @b("splitType")
    @NotNull
    private final String splitType;

    @b("status")
    @NotNull
    private final String status;

    @b("statusWording")
    @NotNull
    private final String statusWording;

    @b("subStatus")
    @NotNull
    private final String subStatus;

    @b("totalAmount")
    @NotNull
    private final PriceEntity totalAmount;

    @b("totalItems")
    private final Long totalItems;

    public OrderStatusOrder(@NotNull String status, @NotNull String subStatus, @NotNull String statusWording, boolean z10, Long l10, @NotNull String no2, @NotNull String eReceiptId, boolean z11, Boolean bool, @NotNull String integratedOrderNo, @NotNull String splitType, List<String> list, boolean z12, long j10, String str, Boolean bool2, Long l11, @NotNull PriceEntity totalAmount, boolean z13, OrderStatusPay orderStatusPay, List<OrderStatusPayment> list2, @NotNull String preOrderType, OrderStatusDelivery orderStatusDelivery, Boolean bool3) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(subStatus, "subStatus");
        Intrinsics.checkNotNullParameter(statusWording, "statusWording");
        Intrinsics.checkNotNullParameter(no2, "no");
        Intrinsics.checkNotNullParameter(eReceiptId, "eReceiptId");
        Intrinsics.checkNotNullParameter(integratedOrderNo, "integratedOrderNo");
        Intrinsics.checkNotNullParameter(splitType, "splitType");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(preOrderType, "preOrderType");
        this.status = status;
        this.subStatus = subStatus;
        this.statusWording = statusWording;
        this.returnableOrderFlag = z10;
        this.returnDueDate = l10;
        this.f7990no = no2;
        this.eReceiptId = eReceiptId;
        this.htmlExistenceFlag = z11;
        this.returnExistenceFlag = bool;
        this.integratedOrderNo = integratedOrderNo;
        this.splitType = splitType;
        this.splitOrders = list;
        this.cancelable = z12;
        this.createdDateTime = j10;
        this.image = str;
        this.active = bool2;
        this.totalItems = l11;
        this.totalAmount = totalAmount;
        this.isProvisionalOrder = z13;
        this.payAtStore = orderStatusPay;
        this.payment = list2;
        this.preOrderType = preOrderType;
        this.delivery = orderStatusDelivery;
        this.showDeliveryStatusBar = bool3;
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final String component10() {
        return this.integratedOrderNo;
    }

    @NotNull
    public final String component11() {
        return this.splitType;
    }

    public final List<String> component12() {
        return this.splitOrders;
    }

    public final boolean component13() {
        return this.cancelable;
    }

    public final long component14() {
        return this.createdDateTime;
    }

    public final String component15() {
        return this.image;
    }

    public final Boolean component16() {
        return this.active;
    }

    public final Long component17() {
        return this.totalItems;
    }

    @NotNull
    public final PriceEntity component18() {
        return this.totalAmount;
    }

    public final boolean component19() {
        return this.isProvisionalOrder;
    }

    @NotNull
    public final String component2() {
        return this.subStatus;
    }

    public final OrderStatusPay component20() {
        return this.payAtStore;
    }

    public final List<OrderStatusPayment> component21() {
        return this.payment;
    }

    @NotNull
    public final String component22() {
        return this.preOrderType;
    }

    public final OrderStatusDelivery component23() {
        return this.delivery;
    }

    public final Boolean component24() {
        return this.showDeliveryStatusBar;
    }

    @NotNull
    public final String component3() {
        return this.statusWording;
    }

    public final boolean component4() {
        return this.returnableOrderFlag;
    }

    public final Long component5() {
        return this.returnDueDate;
    }

    @NotNull
    public final String component6() {
        return this.f7990no;
    }

    @NotNull
    public final String component7() {
        return this.eReceiptId;
    }

    public final boolean component8() {
        return this.htmlExistenceFlag;
    }

    public final Boolean component9() {
        return this.returnExistenceFlag;
    }

    @NotNull
    public final OrderStatusOrder copy(@NotNull String status, @NotNull String subStatus, @NotNull String statusWording, boolean z10, Long l10, @NotNull String no2, @NotNull String eReceiptId, boolean z11, Boolean bool, @NotNull String integratedOrderNo, @NotNull String splitType, List<String> list, boolean z12, long j10, String str, Boolean bool2, Long l11, @NotNull PriceEntity totalAmount, boolean z13, OrderStatusPay orderStatusPay, List<OrderStatusPayment> list2, @NotNull String preOrderType, OrderStatusDelivery orderStatusDelivery, Boolean bool3) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(subStatus, "subStatus");
        Intrinsics.checkNotNullParameter(statusWording, "statusWording");
        Intrinsics.checkNotNullParameter(no2, "no");
        Intrinsics.checkNotNullParameter(eReceiptId, "eReceiptId");
        Intrinsics.checkNotNullParameter(integratedOrderNo, "integratedOrderNo");
        Intrinsics.checkNotNullParameter(splitType, "splitType");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(preOrderType, "preOrderType");
        return new OrderStatusOrder(status, subStatus, statusWording, z10, l10, no2, eReceiptId, z11, bool, integratedOrderNo, splitType, list, z12, j10, str, bool2, l11, totalAmount, z13, orderStatusPay, list2, preOrderType, orderStatusDelivery, bool3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusOrder)) {
            return false;
        }
        OrderStatusOrder orderStatusOrder = (OrderStatusOrder) obj;
        if (Intrinsics.a(this.status, orderStatusOrder.status) && Intrinsics.a(this.subStatus, orderStatusOrder.subStatus) && Intrinsics.a(this.statusWording, orderStatusOrder.statusWording) && this.returnableOrderFlag == orderStatusOrder.returnableOrderFlag && Intrinsics.a(this.returnDueDate, orderStatusOrder.returnDueDate) && Intrinsics.a(this.f7990no, orderStatusOrder.f7990no) && Intrinsics.a(this.eReceiptId, orderStatusOrder.eReceiptId) && this.htmlExistenceFlag == orderStatusOrder.htmlExistenceFlag && Intrinsics.a(this.returnExistenceFlag, orderStatusOrder.returnExistenceFlag) && Intrinsics.a(this.integratedOrderNo, orderStatusOrder.integratedOrderNo) && Intrinsics.a(this.splitType, orderStatusOrder.splitType) && Intrinsics.a(this.splitOrders, orderStatusOrder.splitOrders) && this.cancelable == orderStatusOrder.cancelable && this.createdDateTime == orderStatusOrder.createdDateTime && Intrinsics.a(this.image, orderStatusOrder.image) && Intrinsics.a(this.active, orderStatusOrder.active) && Intrinsics.a(this.totalItems, orderStatusOrder.totalItems) && Intrinsics.a(this.totalAmount, orderStatusOrder.totalAmount) && this.isProvisionalOrder == orderStatusOrder.isProvisionalOrder && Intrinsics.a(this.payAtStore, orderStatusOrder.payAtStore) && Intrinsics.a(this.payment, orderStatusOrder.payment) && Intrinsics.a(this.preOrderType, orderStatusOrder.preOrderType) && Intrinsics.a(this.delivery, orderStatusOrder.delivery) && Intrinsics.a(this.showDeliveryStatusBar, orderStatusOrder.showDeliveryStatusBar)) {
            return true;
        }
        return false;
    }

    public final Boolean getActive() {
        return this.active;
    }

    public final boolean getCancelable() {
        return this.cancelable;
    }

    public final long getCreatedDateTime() {
        return this.createdDateTime;
    }

    public final OrderStatusDelivery getDelivery() {
        return this.delivery;
    }

    @NotNull
    public final String getEReceiptId() {
        return this.eReceiptId;
    }

    public final boolean getHtmlExistenceFlag() {
        return this.htmlExistenceFlag;
    }

    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getIntegratedOrderNo() {
        return this.integratedOrderNo;
    }

    @NotNull
    public final String getNo() {
        return this.f7990no;
    }

    public final OrderStatusPay getPayAtStore() {
        return this.payAtStore;
    }

    public final List<OrderStatusPayment> getPayment() {
        return this.payment;
    }

    @NotNull
    public final String getPreOrderType() {
        return this.preOrderType;
    }

    public final Long getReturnDueDate() {
        return this.returnDueDate;
    }

    public final Boolean getReturnExistenceFlag() {
        return this.returnExistenceFlag;
    }

    public final boolean getReturnableOrderFlag() {
        return this.returnableOrderFlag;
    }

    public final Boolean getShowDeliveryStatusBar() {
        return this.showDeliveryStatusBar;
    }

    public final List<String> getSplitOrders() {
        return this.splitOrders;
    }

    @NotNull
    public final String getSplitType() {
        return this.splitType;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    public final String getStatusWording() {
        return this.statusWording;
    }

    @NotNull
    public final String getSubStatus() {
        return this.subStatus;
    }

    @NotNull
    public final PriceEntity getTotalAmount() {
        return this.totalAmount;
    }

    public final Long getTotalItems() {
        return this.totalItems;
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
        int d5 = f.d(this.returnableOrderFlag, a.d(this.statusWording, a.d(this.subStatus, this.status.hashCode() * 31, 31), 31), 31);
        Long l10 = this.returnDueDate;
        int i10 = 0;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int d10 = f.d(this.htmlExistenceFlag, a.d(this.eReceiptId, a.d(this.f7990no, (d5 + hashCode) * 31, 31), 31), 31);
        Boolean bool = this.returnExistenceFlag;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int d11 = a.d(this.splitType, a.d(this.integratedOrderNo, (d10 + hashCode2) * 31, 31), 31);
        List<String> list = this.splitOrders;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int b9 = p.b(this.createdDateTime, f.d(this.cancelable, (d11 + hashCode3) * 31, 31), 31);
        String str = this.image;
        if (str == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str.hashCode();
        }
        int i11 = (b9 + hashCode4) * 31;
        Boolean bool2 = this.active;
        if (bool2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool2.hashCode();
        }
        int i12 = (i11 + hashCode5) * 31;
        Long l11 = this.totalItems;
        if (l11 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l11.hashCode();
        }
        int d12 = f.d(this.isProvisionalOrder, (this.totalAmount.hashCode() + ((i12 + hashCode6) * 31)) * 31, 31);
        OrderStatusPay orderStatusPay = this.payAtStore;
        if (orderStatusPay == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = orderStatusPay.hashCode();
        }
        int i13 = (d12 + hashCode7) * 31;
        List<OrderStatusPayment> list2 = this.payment;
        if (list2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = list2.hashCode();
        }
        int d13 = a.d(this.preOrderType, (i13 + hashCode8) * 31, 31);
        OrderStatusDelivery orderStatusDelivery = this.delivery;
        if (orderStatusDelivery == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = orderStatusDelivery.hashCode();
        }
        int i14 = (d13 + hashCode9) * 31;
        Boolean bool3 = this.showDeliveryStatusBar;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i14 + i10;
    }

    public final boolean isProvisionalOrder() {
        return this.isProvisionalOrder;
    }

    @NotNull
    public String toString() {
        return "OrderStatusOrder(status=" + this.status + ", subStatus=" + this.subStatus + ", statusWording=" + this.statusWording + ", returnableOrderFlag=" + this.returnableOrderFlag + ", returnDueDate=" + this.returnDueDate + ", no=" + this.f7990no + ", eReceiptId=" + this.eReceiptId + ", htmlExistenceFlag=" + this.htmlExistenceFlag + ", returnExistenceFlag=" + this.returnExistenceFlag + ", integratedOrderNo=" + this.integratedOrderNo + ", splitType=" + this.splitType + ", splitOrders=" + this.splitOrders + ", cancelable=" + this.cancelable + ", createdDateTime=" + this.createdDateTime + ", image=" + this.image + ", active=" + this.active + ", totalItems=" + this.totalItems + ", totalAmount=" + this.totalAmount + ", isProvisionalOrder=" + this.isProvisionalOrder + ", payAtStore=" + this.payAtStore + ", payment=" + this.payment + ", preOrderType=" + this.preOrderType + ", delivery=" + this.delivery + ", showDeliveryStatusBar=" + this.showDeliveryStatusBar + ')';
    }
}
