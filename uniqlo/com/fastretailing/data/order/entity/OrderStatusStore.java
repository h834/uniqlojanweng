package com.fastretailing.data.order.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class OrderStatusStore {

    @b("announcement")
    private final String announcement;

    @b("area0Code")
    private final Integer area0Code;

    @b("area0Name")
    private final String area0Name;

    @b("area1Code")
    private final Integer area1Code;

    @b("area1Name")
    private final String area1Name;

    @b("babyFlag")
    private final Integer babyFlag;

    @b("building")
    private final String building;

    @b("businessStatus")
    private final String businessStatus;

    @b("businessStatusShortComment")
    private final String businessStatusShortComment;

    @b("categoryLabel")
    private final List<OrderStatusCategoryLabel> categoryLabel;

    @b("clickAndCollectFlg")
    private final Long clickAndCollectFlg;

    @b("countryNameShort")
    private final String countryNameShort;

    @b("deliveryFlg")
    private final Long deliveryFlg;

    @b("distance")
    private final String distance;

    @b("friCloseAt")
    private final String friCloseAt;

    @b("friOpenAt")
    private final String friOpenAt;

    @b("g1ImsStoreId13")
    private final String g1ImsStoreId13;

    @b("g1ImsStoreId4")
    private final String g1ImsStoreId4;

    @b("g1ImsStoreId6")
    private final String g1ImsStoreId6;

    @b("holCloseAt")
    private final String holCloseAt;

    @b("holOpenAt")
    private final String holOpenAt;

    @b("holiday")
    private final String holiday;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final long f7991id;

    @b("inventoryFlg")
    private final Integer inventoryFlg;

    @b("irregularOpenTimeShortComment")
    private final String irregularOpenTimeShortComment;

    @b("kidsFlag")
    private final Integer kidsFlag;

    @b("lat")
    @NotNull
    private final String lat;

    @b("lon")
    @NotNull
    private final String lon;

    @b("maternityFlg")
    private final Integer maternityFlg;

    @b("menFlg")
    private final Integer menFlg;

    @b("monCloseAt")
    private final String monCloseAt;

    @b("monOpenAt")
    private final String monOpenAt;

    @b("municipality")
    private final String municipality;

    @b("name")
    @NotNull
    private final String name;

    @b("number")
    private final String number;

    @b("openDate")
    private final String openDate;

    @b("openHours")
    private final String openHours;

    @b("orderAndPickFlag")
    private final Boolean orderAndPickFlag;

    @b("parkingFlg")
    private final Integer parkingFlg;

    @b("paymentMethods")
    private final String paymentMethods;

    @b("phone")
    private final String phone;

    @b("pickupLocation")
    private final String pickupLocation;

    @b("postcode")
    private final String postcode;

    @b("satCloseAt")
    private final String satCloseAt;

    @b("satOpenAt")
    private final String satOpenAt;

    @b("sunCloseAt")
    private final String sunCloseAt;

    @b("sunOpenAt")
    private final String sunOpenAt;

    @b("thuCloseAt")
    private final String thuCloseAt;

    @b("thuOpenAt")
    private final String thuOpenAt;

    @b("todayOpenTimeRangeEnd")
    private final String todayOpenTimeRangeEnd;

    @b("todayOpenTimeRangeStart")
    private final String todayOpenTimeRangeStart;

    @b("tueCloseAt")
    private final String tueCloseAt;

    @b("tueOpenAt")
    private final String tueOpenAt;

    @b("typeCode")
    private final Long typeCode;

    @b("url")
    private final String url;

    @b("wdCloseAt")
    private final String wdCloseAt;

    @b("wdOpenAt")
    private final String wdOpenAt;

    @b("weCloseAt")
    private final String weCloseAt;

    @b("weOpenAt")
    private final String weOpenAt;

    @b("wedCloseAt")
    private final String wedCloseAt;

    @b("wedOpenAt")
    private final String wedOpenAt;

    @b("womenFlg")
    private final Integer womenFlg;

    public OrderStatusStore(long j10, @NotNull String str, String str2, String str3, String str4, Long l10, String str5, Long l11, Long l12, String str6, List<OrderStatusCategoryLabel> list, Integer num, Integer num2, Integer num3, Integer num4, String str7, Integer num5, Integer num6, Integer num7, String str8, String str9, Boolean bool, @NotNull String str10, @NotNull String str11, String str12, String str13, String str14, Integer num8, String str15, Integer num9, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44, String str45, String str46, String str47) {
        x.l(str, "name", str10, "lat", str11, "lon");
        this.f7991id = j10;
        this.name = str;
        this.g1ImsStoreId4 = str2;
        this.g1ImsStoreId6 = str3;
        this.g1ImsStoreId13 = str4;
        this.typeCode = l10;
        this.url = str5;
        this.deliveryFlg = l11;
        this.clickAndCollectFlg = l12;
        this.announcement = str6;
        this.categoryLabel = list;
        this.kidsFlag = num;
        this.babyFlag = num2;
        this.inventoryFlg = num3;
        this.maternityFlg = num4;
        this.openDate = str7;
        this.parkingFlg = num5;
        this.womenFlg = num6;
        this.menFlg = num7;
        this.paymentMethods = str8;
        this.businessStatus = str9;
        this.orderAndPickFlag = bool;
        this.lat = str10;
        this.lon = str11;
        this.distance = str12;
        this.countryNameShort = str13;
        this.postcode = str14;
        this.area0Code = num8;
        this.area0Name = str15;
        this.area1Code = num9;
        this.area1Name = str16;
        this.municipality = str17;
        this.number = str18;
        this.building = str19;
        this.phone = str20;
        this.pickupLocation = str21;
        this.wdOpenAt = str22;
        this.wdCloseAt = str23;
        this.weOpenAt = str24;
        this.weCloseAt = str25;
        this.openHours = str26;
        this.holiday = str27;
        this.monOpenAt = str28;
        this.monCloseAt = str29;
        this.tueOpenAt = str30;
        this.tueCloseAt = str31;
        this.wedOpenAt = str32;
        this.wedCloseAt = str33;
        this.thuOpenAt = str34;
        this.thuCloseAt = str35;
        this.friOpenAt = str36;
        this.friCloseAt = str37;
        this.satOpenAt = str38;
        this.satCloseAt = str39;
        this.sunOpenAt = str40;
        this.sunCloseAt = str41;
        this.holOpenAt = str42;
        this.holCloseAt = str43;
        this.businessStatusShortComment = str44;
        this.irregularOpenTimeShortComment = str45;
        this.todayOpenTimeRangeStart = str46;
        this.todayOpenTimeRangeEnd = str47;
    }

    public final long component1() {
        return this.f7991id;
    }

    public final String component10() {
        return this.announcement;
    }

    public final List<OrderStatusCategoryLabel> component11() {
        return this.categoryLabel;
    }

    public final Integer component12() {
        return this.kidsFlag;
    }

    public final Integer component13() {
        return this.babyFlag;
    }

    public final Integer component14() {
        return this.inventoryFlg;
    }

    public final Integer component15() {
        return this.maternityFlg;
    }

    public final String component16() {
        return this.openDate;
    }

    public final Integer component17() {
        return this.parkingFlg;
    }

    public final Integer component18() {
        return this.womenFlg;
    }

    public final Integer component19() {
        return this.menFlg;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final String component20() {
        return this.paymentMethods;
    }

    public final String component21() {
        return this.businessStatus;
    }

    public final Boolean component22() {
        return this.orderAndPickFlag;
    }

    @NotNull
    public final String component23() {
        return this.lat;
    }

    @NotNull
    public final String component24() {
        return this.lon;
    }

    public final String component25() {
        return this.distance;
    }

    public final String component26() {
        return this.countryNameShort;
    }

    public final String component27() {
        return this.postcode;
    }

    public final Integer component28() {
        return this.area0Code;
    }

    public final String component29() {
        return this.area0Name;
    }

    public final String component3() {
        return this.g1ImsStoreId4;
    }

    public final Integer component30() {
        return this.area1Code;
    }

    public final String component31() {
        return this.area1Name;
    }

    public final String component32() {
        return this.municipality;
    }

    public final String component33() {
        return this.number;
    }

    public final String component34() {
        return this.building;
    }

    public final String component35() {
        return this.phone;
    }

    public final String component36() {
        return this.pickupLocation;
    }

    public final String component37() {
        return this.wdOpenAt;
    }

    public final String component38() {
        return this.wdCloseAt;
    }

    public final String component39() {
        return this.weOpenAt;
    }

    public final String component4() {
        return this.g1ImsStoreId6;
    }

    public final String component40() {
        return this.weCloseAt;
    }

    public final String component41() {
        return this.openHours;
    }

    public final String component42() {
        return this.holiday;
    }

    public final String component43() {
        return this.monOpenAt;
    }

    public final String component44() {
        return this.monCloseAt;
    }

    public final String component45() {
        return this.tueOpenAt;
    }

    public final String component46() {
        return this.tueCloseAt;
    }

    public final String component47() {
        return this.wedOpenAt;
    }

    public final String component48() {
        return this.wedCloseAt;
    }

    public final String component49() {
        return this.thuOpenAt;
    }

    public final String component5() {
        return this.g1ImsStoreId13;
    }

    public final String component50() {
        return this.thuCloseAt;
    }

    public final String component51() {
        return this.friOpenAt;
    }

    public final String component52() {
        return this.friCloseAt;
    }

    public final String component53() {
        return this.satOpenAt;
    }

    public final String component54() {
        return this.satCloseAt;
    }

    public final String component55() {
        return this.sunOpenAt;
    }

    public final String component56() {
        return this.sunCloseAt;
    }

    public final String component57() {
        return this.holOpenAt;
    }

    public final String component58() {
        return this.holCloseAt;
    }

    public final String component59() {
        return this.businessStatusShortComment;
    }

    public final Long component6() {
        return this.typeCode;
    }

    public final String component60() {
        return this.irregularOpenTimeShortComment;
    }

    public final String component61() {
        return this.todayOpenTimeRangeStart;
    }

    public final String component62() {
        return this.todayOpenTimeRangeEnd;
    }

    public final String component7() {
        return this.url;
    }

    public final Long component8() {
        return this.deliveryFlg;
    }

    public final Long component9() {
        return this.clickAndCollectFlg;
    }

    @NotNull
    public final OrderStatusStore copy(long j10, @NotNull String name, String str, String str2, String str3, Long l10, String str4, Long l11, Long l12, String str5, List<OrderStatusCategoryLabel> list, Integer num, Integer num2, Integer num3, Integer num4, String str6, Integer num5, Integer num6, Integer num7, String str7, String str8, Boolean bool, @NotNull String lat, @NotNull String lon, String str9, String str10, String str11, Integer num8, String str12, Integer num9, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, String str44) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(lat, "lat");
        Intrinsics.checkNotNullParameter(lon, "lon");
        return new OrderStatusStore(j10, name, str, str2, str3, l10, str4, l11, l12, str5, list, num, num2, num3, num4, str6, num5, num6, num7, str7, str8, bool, lat, lon, str9, str10, str11, num8, str12, num9, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, str44);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderStatusStore)) {
            return false;
        }
        OrderStatusStore orderStatusStore = (OrderStatusStore) obj;
        if (this.f7991id == orderStatusStore.f7991id && Intrinsics.a(this.name, orderStatusStore.name) && Intrinsics.a(this.g1ImsStoreId4, orderStatusStore.g1ImsStoreId4) && Intrinsics.a(this.g1ImsStoreId6, orderStatusStore.g1ImsStoreId6) && Intrinsics.a(this.g1ImsStoreId13, orderStatusStore.g1ImsStoreId13) && Intrinsics.a(this.typeCode, orderStatusStore.typeCode) && Intrinsics.a(this.url, orderStatusStore.url) && Intrinsics.a(this.deliveryFlg, orderStatusStore.deliveryFlg) && Intrinsics.a(this.clickAndCollectFlg, orderStatusStore.clickAndCollectFlg) && Intrinsics.a(this.announcement, orderStatusStore.announcement) && Intrinsics.a(this.categoryLabel, orderStatusStore.categoryLabel) && Intrinsics.a(this.kidsFlag, orderStatusStore.kidsFlag) && Intrinsics.a(this.babyFlag, orderStatusStore.babyFlag) && Intrinsics.a(this.inventoryFlg, orderStatusStore.inventoryFlg) && Intrinsics.a(this.maternityFlg, orderStatusStore.maternityFlg) && Intrinsics.a(this.openDate, orderStatusStore.openDate) && Intrinsics.a(this.parkingFlg, orderStatusStore.parkingFlg) && Intrinsics.a(this.womenFlg, orderStatusStore.womenFlg) && Intrinsics.a(this.menFlg, orderStatusStore.menFlg) && Intrinsics.a(this.paymentMethods, orderStatusStore.paymentMethods) && Intrinsics.a(this.businessStatus, orderStatusStore.businessStatus) && Intrinsics.a(this.orderAndPickFlag, orderStatusStore.orderAndPickFlag) && Intrinsics.a(this.lat, orderStatusStore.lat) && Intrinsics.a(this.lon, orderStatusStore.lon) && Intrinsics.a(this.distance, orderStatusStore.distance) && Intrinsics.a(this.countryNameShort, orderStatusStore.countryNameShort) && Intrinsics.a(this.postcode, orderStatusStore.postcode) && Intrinsics.a(this.area0Code, orderStatusStore.area0Code) && Intrinsics.a(this.area0Name, orderStatusStore.area0Name) && Intrinsics.a(this.area1Code, orderStatusStore.area1Code) && Intrinsics.a(this.area1Name, orderStatusStore.area1Name) && Intrinsics.a(this.municipality, orderStatusStore.municipality) && Intrinsics.a(this.number, orderStatusStore.number) && Intrinsics.a(this.building, orderStatusStore.building) && Intrinsics.a(this.phone, orderStatusStore.phone) && Intrinsics.a(this.pickupLocation, orderStatusStore.pickupLocation) && Intrinsics.a(this.wdOpenAt, orderStatusStore.wdOpenAt) && Intrinsics.a(this.wdCloseAt, orderStatusStore.wdCloseAt) && Intrinsics.a(this.weOpenAt, orderStatusStore.weOpenAt) && Intrinsics.a(this.weCloseAt, orderStatusStore.weCloseAt) && Intrinsics.a(this.openHours, orderStatusStore.openHours) && Intrinsics.a(this.holiday, orderStatusStore.holiday) && Intrinsics.a(this.monOpenAt, orderStatusStore.monOpenAt) && Intrinsics.a(this.monCloseAt, orderStatusStore.monCloseAt) && Intrinsics.a(this.tueOpenAt, orderStatusStore.tueOpenAt) && Intrinsics.a(this.tueCloseAt, orderStatusStore.tueCloseAt) && Intrinsics.a(this.wedOpenAt, orderStatusStore.wedOpenAt) && Intrinsics.a(this.wedCloseAt, orderStatusStore.wedCloseAt) && Intrinsics.a(this.thuOpenAt, orderStatusStore.thuOpenAt) && Intrinsics.a(this.thuCloseAt, orderStatusStore.thuCloseAt) && Intrinsics.a(this.friOpenAt, orderStatusStore.friOpenAt) && Intrinsics.a(this.friCloseAt, orderStatusStore.friCloseAt) && Intrinsics.a(this.satOpenAt, orderStatusStore.satOpenAt) && Intrinsics.a(this.satCloseAt, orderStatusStore.satCloseAt) && Intrinsics.a(this.sunOpenAt, orderStatusStore.sunOpenAt) && Intrinsics.a(this.sunCloseAt, orderStatusStore.sunCloseAt) && Intrinsics.a(this.holOpenAt, orderStatusStore.holOpenAt) && Intrinsics.a(this.holCloseAt, orderStatusStore.holCloseAt) && Intrinsics.a(this.businessStatusShortComment, orderStatusStore.businessStatusShortComment) && Intrinsics.a(this.irregularOpenTimeShortComment, orderStatusStore.irregularOpenTimeShortComment) && Intrinsics.a(this.todayOpenTimeRangeStart, orderStatusStore.todayOpenTimeRangeStart) && Intrinsics.a(this.todayOpenTimeRangeEnd, orderStatusStore.todayOpenTimeRangeEnd)) {
            return true;
        }
        return false;
    }

    public final String getAnnouncement() {
        return this.announcement;
    }

    public final Integer getArea0Code() {
        return this.area0Code;
    }

    public final String getArea0Name() {
        return this.area0Name;
    }

    public final Integer getArea1Code() {
        return this.area1Code;
    }

    public final String getArea1Name() {
        return this.area1Name;
    }

    public final Integer getBabyFlag() {
        return this.babyFlag;
    }

    public final String getBuilding() {
        return this.building;
    }

    public final String getBusinessStatus() {
        return this.businessStatus;
    }

    public final String getBusinessStatusShortComment() {
        return this.businessStatusShortComment;
    }

    public final List<OrderStatusCategoryLabel> getCategoryLabel() {
        return this.categoryLabel;
    }

    public final Long getClickAndCollectFlg() {
        return this.clickAndCollectFlg;
    }

    public final String getCountryNameShort() {
        return this.countryNameShort;
    }

    public final Long getDeliveryFlg() {
        return this.deliveryFlg;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final String getFriCloseAt() {
        return this.friCloseAt;
    }

    public final String getFriOpenAt() {
        return this.friOpenAt;
    }

    public final String getG1ImsStoreId13() {
        return this.g1ImsStoreId13;
    }

    public final String getG1ImsStoreId4() {
        return this.g1ImsStoreId4;
    }

    public final String getG1ImsStoreId6() {
        return this.g1ImsStoreId6;
    }

    public final String getHolCloseAt() {
        return this.holCloseAt;
    }

    public final String getHolOpenAt() {
        return this.holOpenAt;
    }

    public final String getHoliday() {
        return this.holiday;
    }

    public final long getId() {
        return this.f7991id;
    }

    public final Integer getInventoryFlg() {
        return this.inventoryFlg;
    }

    public final String getIrregularOpenTimeShortComment() {
        return this.irregularOpenTimeShortComment;
    }

    public final Integer getKidsFlag() {
        return this.kidsFlag;
    }

    @NotNull
    public final String getLat() {
        return this.lat;
    }

    @NotNull
    public final String getLon() {
        return this.lon;
    }

    public final Integer getMaternityFlg() {
        return this.maternityFlg;
    }

    public final Integer getMenFlg() {
        return this.menFlg;
    }

    public final String getMonCloseAt() {
        return this.monCloseAt;
    }

    public final String getMonOpenAt() {
        return this.monOpenAt;
    }

    public final String getMunicipality() {
        return this.municipality;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getNumber() {
        return this.number;
    }

    public final String getOpenDate() {
        return this.openDate;
    }

    public final String getOpenHours() {
        return this.openHours;
    }

    public final Boolean getOrderAndPickFlag() {
        return this.orderAndPickFlag;
    }

    public final Integer getParkingFlg() {
        return this.parkingFlg;
    }

    public final String getPaymentMethods() {
        return this.paymentMethods;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPickupLocation() {
        return this.pickupLocation;
    }

    public final String getPostcode() {
        return this.postcode;
    }

    public final String getSatCloseAt() {
        return this.satCloseAt;
    }

    public final String getSatOpenAt() {
        return this.satOpenAt;
    }

    public final String getSunCloseAt() {
        return this.sunCloseAt;
    }

    public final String getSunOpenAt() {
        return this.sunOpenAt;
    }

    public final String getThuCloseAt() {
        return this.thuCloseAt;
    }

    public final String getThuOpenAt() {
        return this.thuOpenAt;
    }

    public final String getTodayOpenTimeRangeEnd() {
        return this.todayOpenTimeRangeEnd;
    }

    public final String getTodayOpenTimeRangeStart() {
        return this.todayOpenTimeRangeStart;
    }

    public final String getTueCloseAt() {
        return this.tueCloseAt;
    }

    public final String getTueOpenAt() {
        return this.tueOpenAt;
    }

    public final Long getTypeCode() {
        return this.typeCode;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getWdCloseAt() {
        return this.wdCloseAt;
    }

    public final String getWdOpenAt() {
        return this.wdOpenAt;
    }

    public final String getWeCloseAt() {
        return this.weCloseAt;
    }

    public final String getWeOpenAt() {
        return this.weOpenAt;
    }

    public final String getWedCloseAt() {
        return this.wedCloseAt;
    }

    public final String getWedOpenAt() {
        return this.wedOpenAt;
    }

    public final Integer getWomenFlg() {
        return this.womenFlg;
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
        int hashCode17;
        int hashCode18;
        int hashCode19;
        int hashCode20;
        int hashCode21;
        int hashCode22;
        int hashCode23;
        int hashCode24;
        int hashCode25;
        int hashCode26;
        int hashCode27;
        int hashCode28;
        int hashCode29;
        int hashCode30;
        int hashCode31;
        int hashCode32;
        int hashCode33;
        int hashCode34;
        int hashCode35;
        int hashCode36;
        int hashCode37;
        int hashCode38;
        int hashCode39;
        int hashCode40;
        int hashCode41;
        int hashCode42;
        int hashCode43;
        int hashCode44;
        int hashCode45;
        int hashCode46;
        int hashCode47;
        int hashCode48;
        int hashCode49;
        int hashCode50;
        int hashCode51;
        int hashCode52;
        int hashCode53;
        int hashCode54;
        int hashCode55;
        int hashCode56;
        int hashCode57;
        int d5 = a.d(this.name, Long.hashCode(this.f7991id) * 31, 31);
        String str = this.g1ImsStoreId4;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.g1ImsStoreId6;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.g1ImsStoreId13;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Long l10 = this.typeCode;
        if (l10 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = l10.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.url;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Long l11 = this.deliveryFlg;
        if (l11 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l11.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Long l12 = this.clickAndCollectFlg;
        if (l12 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = l12.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.announcement;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        List<OrderStatusCategoryLabel> list = this.categoryLabel;
        if (list == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Integer num = this.kidsFlag;
        if (num == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = num.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Integer num2 = this.babyFlag;
        if (num2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num2.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Integer num3 = this.inventoryFlg;
        if (num3 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = num3.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Integer num4 = this.maternityFlg;
        if (num4 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = num4.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str6 = this.openDate;
        if (str6 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str6.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Integer num5 = this.parkingFlg;
        if (num5 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = num5.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Integer num6 = this.womenFlg;
        if (num6 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = num6.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        Integer num7 = this.menFlg;
        if (num7 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = num7.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        String str7 = this.paymentMethods;
        if (str7 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str7.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        String str8 = this.businessStatus;
        if (str8 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str8.hashCode();
        }
        int i29 = (i28 + hashCode19) * 31;
        Boolean bool = this.orderAndPickFlag;
        if (bool == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = bool.hashCode();
        }
        int d10 = a.d(this.lon, a.d(this.lat, (i29 + hashCode20) * 31, 31), 31);
        String str9 = this.distance;
        if (str9 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str9.hashCode();
        }
        int i30 = (d10 + hashCode21) * 31;
        String str10 = this.countryNameShort;
        if (str10 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str10.hashCode();
        }
        int i31 = (i30 + hashCode22) * 31;
        String str11 = this.postcode;
        if (str11 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str11.hashCode();
        }
        int i32 = (i31 + hashCode23) * 31;
        Integer num8 = this.area0Code;
        if (num8 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = num8.hashCode();
        }
        int i33 = (i32 + hashCode24) * 31;
        String str12 = this.area0Name;
        if (str12 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = str12.hashCode();
        }
        int i34 = (i33 + hashCode25) * 31;
        Integer num9 = this.area1Code;
        if (num9 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = num9.hashCode();
        }
        int i35 = (i34 + hashCode26) * 31;
        String str13 = this.area1Name;
        if (str13 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = str13.hashCode();
        }
        int i36 = (i35 + hashCode27) * 31;
        String str14 = this.municipality;
        if (str14 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str14.hashCode();
        }
        int i37 = (i36 + hashCode28) * 31;
        String str15 = this.number;
        if (str15 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str15.hashCode();
        }
        int i38 = (i37 + hashCode29) * 31;
        String str16 = this.building;
        if (str16 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = str16.hashCode();
        }
        int i39 = (i38 + hashCode30) * 31;
        String str17 = this.phone;
        if (str17 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = str17.hashCode();
        }
        int i40 = (i39 + hashCode31) * 31;
        String str18 = this.pickupLocation;
        if (str18 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = str18.hashCode();
        }
        int i41 = (i40 + hashCode32) * 31;
        String str19 = this.wdOpenAt;
        if (str19 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = str19.hashCode();
        }
        int i42 = (i41 + hashCode33) * 31;
        String str20 = this.wdCloseAt;
        if (str20 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str20.hashCode();
        }
        int i43 = (i42 + hashCode34) * 31;
        String str21 = this.weOpenAt;
        if (str21 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str21.hashCode();
        }
        int i44 = (i43 + hashCode35) * 31;
        String str22 = this.weCloseAt;
        if (str22 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = str22.hashCode();
        }
        int i45 = (i44 + hashCode36) * 31;
        String str23 = this.openHours;
        if (str23 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = str23.hashCode();
        }
        int i46 = (i45 + hashCode37) * 31;
        String str24 = this.holiday;
        if (str24 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = str24.hashCode();
        }
        int i47 = (i46 + hashCode38) * 31;
        String str25 = this.monOpenAt;
        if (str25 == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = str25.hashCode();
        }
        int i48 = (i47 + hashCode39) * 31;
        String str26 = this.monCloseAt;
        if (str26 == null) {
            hashCode40 = 0;
        } else {
            hashCode40 = str26.hashCode();
        }
        int i49 = (i48 + hashCode40) * 31;
        String str27 = this.tueOpenAt;
        if (str27 == null) {
            hashCode41 = 0;
        } else {
            hashCode41 = str27.hashCode();
        }
        int i50 = (i49 + hashCode41) * 31;
        String str28 = this.tueCloseAt;
        if (str28 == null) {
            hashCode42 = 0;
        } else {
            hashCode42 = str28.hashCode();
        }
        int i51 = (i50 + hashCode42) * 31;
        String str29 = this.wedOpenAt;
        if (str29 == null) {
            hashCode43 = 0;
        } else {
            hashCode43 = str29.hashCode();
        }
        int i52 = (i51 + hashCode43) * 31;
        String str30 = this.wedCloseAt;
        if (str30 == null) {
            hashCode44 = 0;
        } else {
            hashCode44 = str30.hashCode();
        }
        int i53 = (i52 + hashCode44) * 31;
        String str31 = this.thuOpenAt;
        if (str31 == null) {
            hashCode45 = 0;
        } else {
            hashCode45 = str31.hashCode();
        }
        int i54 = (i53 + hashCode45) * 31;
        String str32 = this.thuCloseAt;
        if (str32 == null) {
            hashCode46 = 0;
        } else {
            hashCode46 = str32.hashCode();
        }
        int i55 = (i54 + hashCode46) * 31;
        String str33 = this.friOpenAt;
        if (str33 == null) {
            hashCode47 = 0;
        } else {
            hashCode47 = str33.hashCode();
        }
        int i56 = (i55 + hashCode47) * 31;
        String str34 = this.friCloseAt;
        if (str34 == null) {
            hashCode48 = 0;
        } else {
            hashCode48 = str34.hashCode();
        }
        int i57 = (i56 + hashCode48) * 31;
        String str35 = this.satOpenAt;
        if (str35 == null) {
            hashCode49 = 0;
        } else {
            hashCode49 = str35.hashCode();
        }
        int i58 = (i57 + hashCode49) * 31;
        String str36 = this.satCloseAt;
        if (str36 == null) {
            hashCode50 = 0;
        } else {
            hashCode50 = str36.hashCode();
        }
        int i59 = (i58 + hashCode50) * 31;
        String str37 = this.sunOpenAt;
        if (str37 == null) {
            hashCode51 = 0;
        } else {
            hashCode51 = str37.hashCode();
        }
        int i60 = (i59 + hashCode51) * 31;
        String str38 = this.sunCloseAt;
        if (str38 == null) {
            hashCode52 = 0;
        } else {
            hashCode52 = str38.hashCode();
        }
        int i61 = (i60 + hashCode52) * 31;
        String str39 = this.holOpenAt;
        if (str39 == null) {
            hashCode53 = 0;
        } else {
            hashCode53 = str39.hashCode();
        }
        int i62 = (i61 + hashCode53) * 31;
        String str40 = this.holCloseAt;
        if (str40 == null) {
            hashCode54 = 0;
        } else {
            hashCode54 = str40.hashCode();
        }
        int i63 = (i62 + hashCode54) * 31;
        String str41 = this.businessStatusShortComment;
        if (str41 == null) {
            hashCode55 = 0;
        } else {
            hashCode55 = str41.hashCode();
        }
        int i64 = (i63 + hashCode55) * 31;
        String str42 = this.irregularOpenTimeShortComment;
        if (str42 == null) {
            hashCode56 = 0;
        } else {
            hashCode56 = str42.hashCode();
        }
        int i65 = (i64 + hashCode56) * 31;
        String str43 = this.todayOpenTimeRangeStart;
        if (str43 == null) {
            hashCode57 = 0;
        } else {
            hashCode57 = str43.hashCode();
        }
        int i66 = (i65 + hashCode57) * 31;
        String str44 = this.todayOpenTimeRangeEnd;
        if (str44 != null) {
            i10 = str44.hashCode();
        }
        return i66 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusStore(id=");
        sb2.append(this.f7991id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", g1ImsStoreId4=");
        sb2.append(this.g1ImsStoreId4);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.g1ImsStoreId6);
        sb2.append(", g1ImsStoreId13=");
        sb2.append(this.g1ImsStoreId13);
        sb2.append(", typeCode=");
        sb2.append(this.typeCode);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", deliveryFlg=");
        sb2.append(this.deliveryFlg);
        sb2.append(", clickAndCollectFlg=");
        sb2.append(this.clickAndCollectFlg);
        sb2.append(", announcement=");
        sb2.append(this.announcement);
        sb2.append(", categoryLabel=");
        sb2.append(this.categoryLabel);
        sb2.append(", kidsFlag=");
        sb2.append(this.kidsFlag);
        sb2.append(", babyFlag=");
        sb2.append(this.babyFlag);
        sb2.append(", inventoryFlg=");
        sb2.append(this.inventoryFlg);
        sb2.append(", maternityFlg=");
        sb2.append(this.maternityFlg);
        sb2.append(", openDate=");
        sb2.append(this.openDate);
        sb2.append(", parkingFlg=");
        sb2.append(this.parkingFlg);
        sb2.append(", womenFlg=");
        sb2.append(this.womenFlg);
        sb2.append(", menFlg=");
        sb2.append(this.menFlg);
        sb2.append(", paymentMethods=");
        sb2.append(this.paymentMethods);
        sb2.append(", businessStatus=");
        sb2.append(this.businessStatus);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.orderAndPickFlag);
        sb2.append(", lat=");
        sb2.append(this.lat);
        sb2.append(", lon=");
        sb2.append(this.lon);
        sb2.append(", distance=");
        sb2.append(this.distance);
        sb2.append(", countryNameShort=");
        sb2.append(this.countryNameShort);
        sb2.append(", postcode=");
        sb2.append(this.postcode);
        sb2.append(", area0Code=");
        sb2.append(this.area0Code);
        sb2.append(", area0Name=");
        sb2.append(this.area0Name);
        sb2.append(", area1Code=");
        sb2.append(this.area1Code);
        sb2.append(", area1Name=");
        sb2.append(this.area1Name);
        sb2.append(", municipality=");
        sb2.append(this.municipality);
        sb2.append(", number=");
        sb2.append(this.number);
        sb2.append(", building=");
        sb2.append(this.building);
        sb2.append(", phone=");
        sb2.append(this.phone);
        sb2.append(", pickupLocation=");
        sb2.append(this.pickupLocation);
        sb2.append(", wdOpenAt=");
        sb2.append(this.wdOpenAt);
        sb2.append(", wdCloseAt=");
        sb2.append(this.wdCloseAt);
        sb2.append(", weOpenAt=");
        sb2.append(this.weOpenAt);
        sb2.append(", weCloseAt=");
        sb2.append(this.weCloseAt);
        sb2.append(", openHours=");
        sb2.append(this.openHours);
        sb2.append(", holiday=");
        sb2.append(this.holiday);
        sb2.append(", monOpenAt=");
        sb2.append(this.monOpenAt);
        sb2.append(", monCloseAt=");
        sb2.append(this.monCloseAt);
        sb2.append(", tueOpenAt=");
        sb2.append(this.tueOpenAt);
        sb2.append(", tueCloseAt=");
        sb2.append(this.tueCloseAt);
        sb2.append(", wedOpenAt=");
        sb2.append(this.wedOpenAt);
        sb2.append(", wedCloseAt=");
        sb2.append(this.wedCloseAt);
        sb2.append(", thuOpenAt=");
        sb2.append(this.thuOpenAt);
        sb2.append(", thuCloseAt=");
        sb2.append(this.thuCloseAt);
        sb2.append(", friOpenAt=");
        sb2.append(this.friOpenAt);
        sb2.append(", friCloseAt=");
        sb2.append(this.friCloseAt);
        sb2.append(", satOpenAt=");
        sb2.append(this.satOpenAt);
        sb2.append(", satCloseAt=");
        sb2.append(this.satCloseAt);
        sb2.append(", sunOpenAt=");
        sb2.append(this.sunOpenAt);
        sb2.append(", sunCloseAt=");
        sb2.append(this.sunCloseAt);
        sb2.append(", holOpenAt=");
        sb2.append(this.holOpenAt);
        sb2.append(", holCloseAt=");
        sb2.append(this.holCloseAt);
        sb2.append(", businessStatusShortComment=");
        sb2.append(this.businessStatusShortComment);
        sb2.append(", irregularOpenTimeShortComment=");
        sb2.append(this.irregularOpenTimeShortComment);
        sb2.append(", todayOpenTimeRangeStart=");
        sb2.append(this.todayOpenTimeRangeStart);
        sb2.append(", todayOpenTimeRangeEnd=");
        return androidx.activity.b.h(sb2, this.todayOpenTimeRangeEnd, ')');
    }
}
