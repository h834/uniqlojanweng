package com.fastretailing.data.order.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusDelivery {

    @b("deliveryDateFrom")
    private final Long deliveryDateFrom;

    @b("deliveryDateTo")
    private final Long deliveryDateTo;

    @b("deliveryStoreName")
    private final String deliveryStoreName;

    @b("location")
    private final String location;

    @b("methodType")
    private final String methodType;

    @b("optionType")
    private final String optionType;

    @b("preOrderDeliveryTimeWording")
    private final OrderStatusPreOrderDeliveryTime preOrderDeliveryTimeWording;

    @b("shipmentDate")
    private final Long shipmentDate;

    @b("shippingCarrier")
    private final String shippingCarrier;

    @b("shippingCarrierWording")
    private final String shippingCarrierWording;

    @b("storeArrivalDate")
    private final Long storeArrivalDate;

    @b("storeName")
    private final String storeName;

    @b("trackingUrl")
    private final String trackingUrl;

    @b("trackingUrls")
    private final List<String> trackingUrls;

    @b("unattendedDeliveryType")
    private final String unattendedDeliveryType;

    @b("userSelected")
    private final String userSelected;

    @b("voucherNo")
    private final List<String> voucherNo;

    public OrderStatusDelivery(Long l10, Long l11, String str, OrderStatusPreOrderDeliveryTime orderStatusPreOrderDeliveryTime, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<String> list, String str10, List<String> list2, Long l12, Long l13) {
        this.deliveryDateFrom = l10;
        this.deliveryDateTo = l11;
        this.userSelected = str;
        this.preOrderDeliveryTimeWording = orderStatusPreOrderDeliveryTime;
        this.methodType = str2;
        this.optionType = str3;
        this.location = str4;
        this.unattendedDeliveryType = str5;
        this.deliveryStoreName = str6;
        this.storeName = str7;
        this.shippingCarrier = str8;
        this.shippingCarrierWording = str9;
        this.voucherNo = list;
        this.trackingUrl = str10;
        this.trackingUrls = list2;
        this.storeArrivalDate = l12;
        this.shipmentDate = l13;
    }

    public final Long component1() {
        return this.deliveryDateFrom;
    }

    public final String component10() {
        return this.storeName;
    }

    public final String component11() {
        return this.shippingCarrier;
    }

    public final String component12() {
        return this.shippingCarrierWording;
    }

    public final List<String> component13() {
        return this.voucherNo;
    }

    public final String component14() {
        return this.trackingUrl;
    }

    public final List<String> component15() {
        return this.trackingUrls;
    }

    public final Long component16() {
        return this.storeArrivalDate;
    }

    public final Long component17() {
        return this.shipmentDate;
    }

    public final Long component2() {
        return this.deliveryDateTo;
    }

    public final String component3() {
        return this.userSelected;
    }

    public final OrderStatusPreOrderDeliveryTime component4() {
        return this.preOrderDeliveryTimeWording;
    }

    public final String component5() {
        return this.methodType;
    }

    public final String component6() {
        return this.optionType;
    }

    public final String component7() {
        return this.location;
    }

    public final String component8() {
        return this.unattendedDeliveryType;
    }

    public final String component9() {
        return this.deliveryStoreName;
    }

    @NotNull
    public final OrderStatusDelivery copy(Long l10, Long l11, String str, OrderStatusPreOrderDeliveryTime orderStatusPreOrderDeliveryTime, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<String> list, String str10, List<String> list2, Long l12, Long l13) {
        return new OrderStatusDelivery(l10, l11, str, orderStatusPreOrderDeliveryTime, str2, str3, str4, str5, str6, str7, str8, str9, list, str10, list2, l12, l13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusDelivery)) {
            return false;
        }
        OrderStatusDelivery orderStatusDelivery = (OrderStatusDelivery) obj;
        if (Intrinsics.a(this.deliveryDateFrom, orderStatusDelivery.deliveryDateFrom) && Intrinsics.a(this.deliveryDateTo, orderStatusDelivery.deliveryDateTo) && Intrinsics.a(this.userSelected, orderStatusDelivery.userSelected) && Intrinsics.a(this.preOrderDeliveryTimeWording, orderStatusDelivery.preOrderDeliveryTimeWording) && Intrinsics.a(this.methodType, orderStatusDelivery.methodType) && Intrinsics.a(this.optionType, orderStatusDelivery.optionType) && Intrinsics.a(this.location, orderStatusDelivery.location) && Intrinsics.a(this.unattendedDeliveryType, orderStatusDelivery.unattendedDeliveryType) && Intrinsics.a(this.deliveryStoreName, orderStatusDelivery.deliveryStoreName) && Intrinsics.a(this.storeName, orderStatusDelivery.storeName) && Intrinsics.a(this.shippingCarrier, orderStatusDelivery.shippingCarrier) && Intrinsics.a(this.shippingCarrierWording, orderStatusDelivery.shippingCarrierWording) && Intrinsics.a(this.voucherNo, orderStatusDelivery.voucherNo) && Intrinsics.a(this.trackingUrl, orderStatusDelivery.trackingUrl) && Intrinsics.a(this.trackingUrls, orderStatusDelivery.trackingUrls) && Intrinsics.a(this.storeArrivalDate, orderStatusDelivery.storeArrivalDate) && Intrinsics.a(this.shipmentDate, orderStatusDelivery.shipmentDate)) {
            return true;
        }
        return false;
    }

    public final Long getDeliveryDateFrom() {
        return this.deliveryDateFrom;
    }

    public final Long getDeliveryDateTo() {
        return this.deliveryDateTo;
    }

    public final String getDeliveryStoreName() {
        return this.deliveryStoreName;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getMethodType() {
        return this.methodType;
    }

    public final String getOptionType() {
        return this.optionType;
    }

    public final OrderStatusPreOrderDeliveryTime getPreOrderDeliveryTimeWording() {
        return this.preOrderDeliveryTimeWording;
    }

    public final Long getShipmentDate() {
        return this.shipmentDate;
    }

    public final String getShippingCarrier() {
        return this.shippingCarrier;
    }

    public final String getShippingCarrierWording() {
        return this.shippingCarrierWording;
    }

    public final Long getStoreArrivalDate() {
        return this.storeArrivalDate;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final String getTrackingUrl() {
        return this.trackingUrl;
    }

    public final List<String> getTrackingUrls() {
        return this.trackingUrls;
    }

    public final String getUnattendedDeliveryType() {
        return this.unattendedDeliveryType;
    }

    public final String getUserSelected() {
        return this.userSelected;
    }

    public final List<String> getVoucherNo() {
        return this.voucherNo;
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
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        Long l10 = this.deliveryDateFrom;
        int i10 = 0;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int i11 = hashCode * 31;
        Long l11 = this.deliveryDateTo;
        if (l11 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l11.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.userSelected;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        OrderStatusPreOrderDeliveryTime orderStatusPreOrderDeliveryTime = this.preOrderDeliveryTimeWording;
        if (orderStatusPreOrderDeliveryTime == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = orderStatusPreOrderDeliveryTime.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.methodType;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.optionType;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str4 = this.location;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.unattendedDeliveryType;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.deliveryStoreName;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.storeName;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str8 = this.shippingCarrier;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str9 = this.shippingCarrierWording;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        List<String> list = this.voucherNo;
        if (list == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = list.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str10 = this.trackingUrl;
        if (str10 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str10.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        List<String> list2 = this.trackingUrls;
        if (list2 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = list2.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Long l12 = this.storeArrivalDate;
        if (l12 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = l12.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        Long l13 = this.shipmentDate;
        if (l13 != null) {
            i10 = l13.hashCode();
        }
        return i26 + i10;
    }

    @NotNull
    public String toString() {
        return "OrderStatusDelivery(deliveryDateFrom=" + this.deliveryDateFrom + ", deliveryDateTo=" + this.deliveryDateTo + ", userSelected=" + this.userSelected + ", preOrderDeliveryTimeWording=" + this.preOrderDeliveryTimeWording + ", methodType=" + this.methodType + ", optionType=" + this.optionType + ", location=" + this.location + ", unattendedDeliveryType=" + this.unattendedDeliveryType + ", deliveryStoreName=" + this.deliveryStoreName + ", storeName=" + this.storeName + ", shippingCarrier=" + this.shippingCarrier + ", shippingCarrierWording=" + this.shippingCarrierWording + ", voucherNo=" + this.voucherNo + ", trackingUrl=" + this.trackingUrl + ", trackingUrls=" + this.trackingUrls + ", storeArrivalDate=" + this.storeArrivalDate + ", shipmentDate=" + this.shipmentDate + ')';
    }
}
