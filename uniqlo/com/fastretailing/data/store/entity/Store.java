package com.fastretailing.data.store.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Store.kt */
@Metadata
/* loaded from: classes.dex */
public final class Store {

    @b("address")
    private final String address;

    @b("addressPhonogram")
    private final String addressPhonogram;

    @b("announcement")
    private final String announcement;

    @b("area0Code")
    private final int area0Code;

    @b("area0Name")
    private final String area0Name;

    @b("area1Code")
    private final int area1Code;

    @b("area1Name")
    private final String area1Name;

    @b("babyFlag")
    private final int babyFlag;

    @b("building")
    private final String building;

    @b("busAccess")
    private final String busAccess;

    @b("businessStatus")
    private final String businessStatus;

    @b("businessStatusShortComment")
    private final String businessStatusShortComment;

    @b("carAccess")
    private final String carAccess;

    @b("categoryLabel")
    private final List<StoreCategoryLabel> categoryLabel;

    @b("clickAndCollectFlg")
    private final int clickAndCollectFlg;

    @b("closedFlg")
    private final int closedFlg;

    @b("comment1")
    private final String comment1;

    @b("comment2")
    private final String comment2;

    @b("comment3")
    private final String comment3;

    @b("countryNameShort")
    private final String countryNameShort;

    @b("deliveryFlg")
    private Integer deliveryFlg;

    @b("distance")
    private final String distance;

    @b("fax")
    private final String fax;

    @b("floorMapFlg")
    private final int floorMapFlg;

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

    @b("inventoryFlg")
    private final int inventoryFlg;

    @b("irregularOpenTimeShortComment")
    private final String irregularOpenTimeShortComment;

    @b("kidsFlag")
    private final int kidsFlag;

    @b("lat")
    private final String lat;

    @b("lon")
    private final String lon;

    @b("maternityFlg")
    private final int maternityFlag;

    @b("menFlg")
    private final int menFlg;

    @b("monCloseAt")
    private final String monCloseAt;

    @b("monOpenAt")
    private final String monOpenAt;

    @b("municipality")
    private final String municipality;

    @b("myStoreFlag")
    private final int myStoreFlag;

    @b("number")
    private final String number;

    @b("openDate")
    private final String openDate;

    @b("openHours")
    private final String openHours;

    @b("orderAndPickFlag")
    private final Boolean orderAndPickFlag;

    @b("parkingComment")
    private final String parkingComment;

    @b("parkingCouponFlag")
    private final Integer parkingCouponFlag;

    @b("parkingFlg")
    private final int parkingFlg;

    @b("parkingMax")
    private final Integer parkingMax;

    @b("paymentMethods")
    private final String paymentMethods;

    @b("phone")
    private final String phone;

    @b("pickupLocation")
    private final String pickupLocation;

    @b("postcode")
    private final String postcode;

    @b("recruitFlg")
    private final int recruitFlg;

    @b("recruitLinkUrl")
    private final String recruitLinkUrl;

    @b("regionalRecruitFlg")
    private final int regionalRecruitFlg;

    @b("regionalRecruitLinkUrl")
    private final String regionalRecruitLinkUrl;

    @b("satCloseAt")
    private final String satCloseAt;

    @b("satOpenAt")
    private final String satOpenAt;

    @b("stockStatus")
    private final int stockStatus;

    @b("storeDeliveryFlg")
    private final int storeDeliveryFlg;

    @b("holiday")
    private final String storeHoliday;

    @b(alternate = {"id"}, value = "storeId")
    private final long storeId;

    @b("storeImages")
    private final List<StoreImages> storeImages;

    @b(alternate = {"name"}, value = "storeName")
    private final String storeName;

    @b("storeNamePhonogram")
    private final String storeNamePhonogram;

    @b(alternate = {"typeCode"}, value = "storeTypeCode")
    private final int storeTypeCode;

    @b("storeUrl")
    private final String storeUrl;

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

    @b("trainAccess")
    private final String trainAccess;

    @b("tueCloseAt")
    private final String tueCloseAt;

    @b("tueOpenAt")
    private final String tueOpenAt;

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
    private final int womenFlg;

    public Store(long j10, String str, String str2, String str3, int i10, String str4, int i11, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i12, int i13, int i14, String str18, String str19, String str20, int i15, String str21, int i16, String str22, String str23, String str24, int i17, int i18, int i19, String str25, int i20, String str26, int i21, String str27, int i22, int i23, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, int i24, int i25, String str44, List<StoreImages> list, List<StoreCategoryLabel> list2, int i26, int i27, Boolean bool, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, String str56, Integer num, String str57, String str58, String str59, String str60, Integer num2, Integer num3, String str61) {
        this.storeId = j10;
        this.storeName = str;
        this.countryNameShort = str2;
        this.postcode = str3;
        this.area0Code = i10;
        this.area0Name = str4;
        this.area1Code = i11;
        this.area1Name = str5;
        this.municipality = str6;
        this.number = str7;
        this.building = str8;
        this.address = str9;
        this.phone = str10;
        this.wdOpenAt = str11;
        this.wdCloseAt = str12;
        this.weOpenAt = str13;
        this.weCloseAt = str14;
        this.storeUrl = str15;
        this.openHours = str16;
        this.storeHoliday = str17;
        this.kidsFlag = i12;
        this.babyFlag = i13;
        this.maternityFlag = i14;
        this.g1ImsStoreId4 = str18;
        this.g1ImsStoreId6 = str19;
        this.g1ImsStoreId13 = str20;
        this.regionalRecruitFlg = i15;
        this.regionalRecruitLinkUrl = str21;
        this.recruitFlg = i16;
        this.recruitLinkUrl = str22;
        this.lat = str23;
        this.lon = str24;
        this.storeTypeCode = i17;
        this.floorMapFlg = i18;
        this.inventoryFlg = i19;
        this.distance = str25;
        this.closedFlg = i20;
        this.openDate = str26;
        this.parkingFlg = i21;
        this.parkingComment = str27;
        this.womenFlg = i22;
        this.menFlg = i23;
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
        this.storeDeliveryFlg = i24;
        this.clickAndCollectFlg = i25;
        this.announcement = str44;
        this.storeImages = list;
        this.categoryLabel = list2;
        this.myStoreFlag = i26;
        this.stockStatus = i27;
        this.orderAndPickFlag = bool;
        this.carAccess = str45;
        this.busAccess = str46;
        this.trainAccess = str47;
        this.businessStatusShortComment = str48;
        this.irregularOpenTimeShortComment = str49;
        this.pickupLocation = str50;
        this.comment1 = str51;
        this.comment2 = str52;
        this.comment3 = str53;
        this.paymentMethods = str54;
        this.businessStatus = str55;
        this.url = str56;
        this.deliveryFlg = num;
        this.todayOpenTimeRangeStart = str57;
        this.todayOpenTimeRangeEnd = str58;
        this.addressPhonogram = str59;
        this.fax = str60;
        this.parkingMax = num2;
        this.parkingCouponFlag = num3;
        this.storeNamePhonogram = str61;
    }

    public final long component1() {
        return this.storeId;
    }

    public final String component10() {
        return this.number;
    }

    public final String component11() {
        return this.building;
    }

    public final String component12() {
        return this.address;
    }

    public final String component13() {
        return this.phone;
    }

    public final String component14() {
        return this.wdOpenAt;
    }

    public final String component15() {
        return this.wdCloseAt;
    }

    public final String component16() {
        return this.weOpenAt;
    }

    public final String component17() {
        return this.weCloseAt;
    }

    public final String component18() {
        return this.storeUrl;
    }

    public final String component19() {
        return this.openHours;
    }

    public final String component2() {
        return this.storeName;
    }

    public final String component20() {
        return this.storeHoliday;
    }

    public final int component21() {
        return this.kidsFlag;
    }

    public final int component22() {
        return this.babyFlag;
    }

    public final int component23() {
        return this.maternityFlag;
    }

    public final String component24() {
        return this.g1ImsStoreId4;
    }

    public final String component25() {
        return this.g1ImsStoreId6;
    }

    public final String component26() {
        return this.g1ImsStoreId13;
    }

    public final int component27() {
        return this.regionalRecruitFlg;
    }

    public final String component28() {
        return this.regionalRecruitLinkUrl;
    }

    public final int component29() {
        return this.recruitFlg;
    }

    public final String component3() {
        return this.countryNameShort;
    }

    public final String component30() {
        return this.recruitLinkUrl;
    }

    public final String component31() {
        return this.lat;
    }

    public final String component32() {
        return this.lon;
    }

    public final int component33() {
        return this.storeTypeCode;
    }

    public final int component34() {
        return this.floorMapFlg;
    }

    public final int component35() {
        return this.inventoryFlg;
    }

    public final String component36() {
        return this.distance;
    }

    public final int component37() {
        return this.closedFlg;
    }

    public final String component38() {
        return this.openDate;
    }

    public final int component39() {
        return this.parkingFlg;
    }

    public final String component4() {
        return this.postcode;
    }

    public final String component40() {
        return this.parkingComment;
    }

    public final int component41() {
        return this.womenFlg;
    }

    public final int component42() {
        return this.menFlg;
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

    public final int component5() {
        return this.area0Code;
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

    public final int component59() {
        return this.storeDeliveryFlg;
    }

    public final String component6() {
        return this.area0Name;
    }

    public final int component60() {
        return this.clickAndCollectFlg;
    }

    public final String component61() {
        return this.announcement;
    }

    public final List<StoreImages> component62() {
        return this.storeImages;
    }

    public final List<StoreCategoryLabel> component63() {
        return this.categoryLabel;
    }

    public final int component64() {
        return this.myStoreFlag;
    }

    public final int component65() {
        return this.stockStatus;
    }

    public final Boolean component66() {
        return this.orderAndPickFlag;
    }

    public final String component67() {
        return this.carAccess;
    }

    public final String component68() {
        return this.busAccess;
    }

    public final String component69() {
        return this.trainAccess;
    }

    public final int component7() {
        return this.area1Code;
    }

    public final String component70() {
        return this.businessStatusShortComment;
    }

    public final String component71() {
        return this.irregularOpenTimeShortComment;
    }

    public final String component72() {
        return this.pickupLocation;
    }

    public final String component73() {
        return this.comment1;
    }

    public final String component74() {
        return this.comment2;
    }

    public final String component75() {
        return this.comment3;
    }

    public final String component76() {
        return this.paymentMethods;
    }

    public final String component77() {
        return this.businessStatus;
    }

    public final String component78() {
        return this.url;
    }

    public final Integer component79() {
        return this.deliveryFlg;
    }

    public final String component8() {
        return this.area1Name;
    }

    public final String component80() {
        return this.todayOpenTimeRangeStart;
    }

    public final String component81() {
        return this.todayOpenTimeRangeEnd;
    }

    public final String component82() {
        return this.addressPhonogram;
    }

    public final String component83() {
        return this.fax;
    }

    public final Integer component84() {
        return this.parkingMax;
    }

    public final Integer component85() {
        return this.parkingCouponFlag;
    }

    public final String component86() {
        return this.storeNamePhonogram;
    }

    public final String component9() {
        return this.municipality;
    }

    @NotNull
    public final Store copy(long j10, String str, String str2, String str3, int i10, String str4, int i11, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i12, int i13, int i14, String str18, String str19, String str20, int i15, String str21, int i16, String str22, String str23, String str24, int i17, int i18, int i19, String str25, int i20, String str26, int i21, String str27, int i22, int i23, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, String str43, int i24, int i25, String str44, List<StoreImages> list, List<StoreCategoryLabel> list2, int i26, int i27, Boolean bool, String str45, String str46, String str47, String str48, String str49, String str50, String str51, String str52, String str53, String str54, String str55, String str56, Integer num, String str57, String str58, String str59, String str60, Integer num2, Integer num3, String str61) {
        return new Store(j10, str, str2, str3, i10, str4, i11, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, i12, i13, i14, str18, str19, str20, i15, str21, i16, str22, str23, str24, i17, i18, i19, str25, i20, str26, i21, str27, i22, i23, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, str43, i24, i25, str44, list, list2, i26, i27, bool, str45, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, num, str57, str58, str59, str60, num2, num3, str61);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Store)) {
            return false;
        }
        Store store = (Store) obj;
        if (this.storeId == store.storeId && Intrinsics.a(this.storeName, store.storeName) && Intrinsics.a(this.countryNameShort, store.countryNameShort) && Intrinsics.a(this.postcode, store.postcode) && this.area0Code == store.area0Code && Intrinsics.a(this.area0Name, store.area0Name) && this.area1Code == store.area1Code && Intrinsics.a(this.area1Name, store.area1Name) && Intrinsics.a(this.municipality, store.municipality) && Intrinsics.a(this.number, store.number) && Intrinsics.a(this.building, store.building) && Intrinsics.a(this.address, store.address) && Intrinsics.a(this.phone, store.phone) && Intrinsics.a(this.wdOpenAt, store.wdOpenAt) && Intrinsics.a(this.wdCloseAt, store.wdCloseAt) && Intrinsics.a(this.weOpenAt, store.weOpenAt) && Intrinsics.a(this.weCloseAt, store.weCloseAt) && Intrinsics.a(this.storeUrl, store.storeUrl) && Intrinsics.a(this.openHours, store.openHours) && Intrinsics.a(this.storeHoliday, store.storeHoliday) && this.kidsFlag == store.kidsFlag && this.babyFlag == store.babyFlag && this.maternityFlag == store.maternityFlag && Intrinsics.a(this.g1ImsStoreId4, store.g1ImsStoreId4) && Intrinsics.a(this.g1ImsStoreId6, store.g1ImsStoreId6) && Intrinsics.a(this.g1ImsStoreId13, store.g1ImsStoreId13) && this.regionalRecruitFlg == store.regionalRecruitFlg && Intrinsics.a(this.regionalRecruitLinkUrl, store.regionalRecruitLinkUrl) && this.recruitFlg == store.recruitFlg && Intrinsics.a(this.recruitLinkUrl, store.recruitLinkUrl) && Intrinsics.a(this.lat, store.lat) && Intrinsics.a(this.lon, store.lon) && this.storeTypeCode == store.storeTypeCode && this.floorMapFlg == store.floorMapFlg && this.inventoryFlg == store.inventoryFlg && Intrinsics.a(this.distance, store.distance) && this.closedFlg == store.closedFlg && Intrinsics.a(this.openDate, store.openDate) && this.parkingFlg == store.parkingFlg && Intrinsics.a(this.parkingComment, store.parkingComment) && this.womenFlg == store.womenFlg && this.menFlg == store.menFlg && Intrinsics.a(this.monOpenAt, store.monOpenAt) && Intrinsics.a(this.monCloseAt, store.monCloseAt) && Intrinsics.a(this.tueOpenAt, store.tueOpenAt) && Intrinsics.a(this.tueCloseAt, store.tueCloseAt) && Intrinsics.a(this.wedOpenAt, store.wedOpenAt) && Intrinsics.a(this.wedCloseAt, store.wedCloseAt) && Intrinsics.a(this.thuOpenAt, store.thuOpenAt) && Intrinsics.a(this.thuCloseAt, store.thuCloseAt) && Intrinsics.a(this.friOpenAt, store.friOpenAt) && Intrinsics.a(this.friCloseAt, store.friCloseAt) && Intrinsics.a(this.satOpenAt, store.satOpenAt) && Intrinsics.a(this.satCloseAt, store.satCloseAt) && Intrinsics.a(this.sunOpenAt, store.sunOpenAt) && Intrinsics.a(this.sunCloseAt, store.sunCloseAt) && Intrinsics.a(this.holOpenAt, store.holOpenAt) && Intrinsics.a(this.holCloseAt, store.holCloseAt) && this.storeDeliveryFlg == store.storeDeliveryFlg && this.clickAndCollectFlg == store.clickAndCollectFlg && Intrinsics.a(this.announcement, store.announcement) && Intrinsics.a(this.storeImages, store.storeImages) && Intrinsics.a(this.categoryLabel, store.categoryLabel) && this.myStoreFlag == store.myStoreFlag && this.stockStatus == store.stockStatus && Intrinsics.a(this.orderAndPickFlag, store.orderAndPickFlag) && Intrinsics.a(this.carAccess, store.carAccess) && Intrinsics.a(this.busAccess, store.busAccess) && Intrinsics.a(this.trainAccess, store.trainAccess) && Intrinsics.a(this.businessStatusShortComment, store.businessStatusShortComment) && Intrinsics.a(this.irregularOpenTimeShortComment, store.irregularOpenTimeShortComment) && Intrinsics.a(this.pickupLocation, store.pickupLocation) && Intrinsics.a(this.comment1, store.comment1) && Intrinsics.a(this.comment2, store.comment2) && Intrinsics.a(this.comment3, store.comment3) && Intrinsics.a(this.paymentMethods, store.paymentMethods) && Intrinsics.a(this.businessStatus, store.businessStatus) && Intrinsics.a(this.url, store.url) && Intrinsics.a(this.deliveryFlg, store.deliveryFlg) && Intrinsics.a(this.todayOpenTimeRangeStart, store.todayOpenTimeRangeStart) && Intrinsics.a(this.todayOpenTimeRangeEnd, store.todayOpenTimeRangeEnd) && Intrinsics.a(this.addressPhonogram, store.addressPhonogram) && Intrinsics.a(this.fax, store.fax) && Intrinsics.a(this.parkingMax, store.parkingMax) && Intrinsics.a(this.parkingCouponFlag, store.parkingCouponFlag) && Intrinsics.a(this.storeNamePhonogram, store.storeNamePhonogram)) {
            return true;
        }
        return false;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getAddressPhonogram() {
        return this.addressPhonogram;
    }

    public final String getAnnouncement() {
        return this.announcement;
    }

    public final int getArea0Code() {
        return this.area0Code;
    }

    public final String getArea0Name() {
        return this.area0Name;
    }

    public final int getArea1Code() {
        return this.area1Code;
    }

    public final String getArea1Name() {
        return this.area1Name;
    }

    public final int getBabyFlag() {
        return this.babyFlag;
    }

    public final String getBuilding() {
        return this.building;
    }

    public final String getBusAccess() {
        return this.busAccess;
    }

    public final String getBusinessStatus() {
        return this.businessStatus;
    }

    public final String getBusinessStatusShortComment() {
        return this.businessStatusShortComment;
    }

    public final String getCarAccess() {
        return this.carAccess;
    }

    public final List<StoreCategoryLabel> getCategoryLabel() {
        return this.categoryLabel;
    }

    public final int getClickAndCollectFlg() {
        return this.clickAndCollectFlg;
    }

    public final int getClosedFlg() {
        return this.closedFlg;
    }

    public final String getComment1() {
        return this.comment1;
    }

    public final String getComment2() {
        return this.comment2;
    }

    public final String getComment3() {
        return this.comment3;
    }

    public final String getCountryNameShort() {
        return this.countryNameShort;
    }

    public final Integer getDeliveryFlg() {
        return this.deliveryFlg;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final String getFax() {
        return this.fax;
    }

    public final int getFloorMapFlg() {
        return this.floorMapFlg;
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

    public final int getInventoryFlg() {
        return this.inventoryFlg;
    }

    public final String getIrregularOpenTimeShortComment() {
        return this.irregularOpenTimeShortComment;
    }

    public final int getKidsFlag() {
        return this.kidsFlag;
    }

    public final String getLat() {
        return this.lat;
    }

    public final String getLon() {
        return this.lon;
    }

    public final int getMaternityFlag() {
        return this.maternityFlag;
    }

    public final int getMenFlg() {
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

    public final int getMyStoreFlag() {
        return this.myStoreFlag;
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

    public final String getParkingComment() {
        return this.parkingComment;
    }

    public final Integer getParkingCouponFlag() {
        return this.parkingCouponFlag;
    }

    public final int getParkingFlg() {
        return this.parkingFlg;
    }

    public final Integer getParkingMax() {
        return this.parkingMax;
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

    public final int getRecruitFlg() {
        return this.recruitFlg;
    }

    public final String getRecruitLinkUrl() {
        return this.recruitLinkUrl;
    }

    public final int getRegionalRecruitFlg() {
        return this.regionalRecruitFlg;
    }

    public final String getRegionalRecruitLinkUrl() {
        return this.regionalRecruitLinkUrl;
    }

    public final String getSatCloseAt() {
        return this.satCloseAt;
    }

    public final String getSatOpenAt() {
        return this.satOpenAt;
    }

    public final int getStockStatus() {
        return this.stockStatus;
    }

    public final int getStoreDeliveryFlg() {
        return this.storeDeliveryFlg;
    }

    public final String getStoreHoliday() {
        return this.storeHoliday;
    }

    public final long getStoreId() {
        return this.storeId;
    }

    public final List<StoreImages> getStoreImages() {
        return this.storeImages;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final String getStoreNamePhonogram() {
        return this.storeNamePhonogram;
    }

    public final int getStoreTypeCode() {
        return this.storeTypeCode;
    }

    public final String getStoreUrl() {
        return this.storeUrl;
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

    public final String getTrainAccess() {
        return this.trainAccess;
    }

    public final String getTueCloseAt() {
        return this.tueCloseAt;
    }

    public final String getTueOpenAt() {
        return this.tueOpenAt;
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

    public final int getWomenFlg() {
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
        int hashCode58;
        int hashCode59;
        int hashCode60;
        int hashCode61;
        int hashCode62;
        int hashCode63;
        int hashCode64;
        int hashCode65;
        int hashCode66;
        int hashCode67 = Long.hashCode(this.storeId) * 31;
        String str = this.storeName;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode67 + hashCode) * 31;
        String str2 = this.countryNameShort;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.postcode;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int c10 = x.c(this.area0Code, (i12 + hashCode3) * 31, 31);
        String str4 = this.area0Name;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int c11 = x.c(this.area1Code, (c10 + hashCode4) * 31, 31);
        String str5 = this.area1Name;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i13 = (c11 + hashCode5) * 31;
        String str6 = this.municipality;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i14 = (i13 + hashCode6) * 31;
        String str7 = this.number;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i15 = (i14 + hashCode7) * 31;
        String str8 = this.building;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str9 = this.address;
        if (str9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str9.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        String str10 = this.phone;
        if (str10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i18 = (i17 + hashCode10) * 31;
        String str11 = this.wdOpenAt;
        if (str11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str11.hashCode();
        }
        int i19 = (i18 + hashCode11) * 31;
        String str12 = this.wdCloseAt;
        if (str12 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str12.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        String str13 = this.weOpenAt;
        if (str13 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str13.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        String str14 = this.weCloseAt;
        if (str14 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str14.hashCode();
        }
        int i22 = (i21 + hashCode14) * 31;
        String str15 = this.storeUrl;
        if (str15 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str15.hashCode();
        }
        int i23 = (i22 + hashCode15) * 31;
        String str16 = this.openHours;
        if (str16 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str16.hashCode();
        }
        int i24 = (i23 + hashCode16) * 31;
        String str17 = this.storeHoliday;
        if (str17 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str17.hashCode();
        }
        int c12 = x.c(this.maternityFlag, x.c(this.babyFlag, x.c(this.kidsFlag, (i24 + hashCode17) * 31, 31), 31), 31);
        String str18 = this.g1ImsStoreId4;
        if (str18 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str18.hashCode();
        }
        int i25 = (c12 + hashCode18) * 31;
        String str19 = this.g1ImsStoreId6;
        if (str19 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str19.hashCode();
        }
        int i26 = (i25 + hashCode19) * 31;
        String str20 = this.g1ImsStoreId13;
        if (str20 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str20.hashCode();
        }
        int c13 = x.c(this.regionalRecruitFlg, (i26 + hashCode20) * 31, 31);
        String str21 = this.regionalRecruitLinkUrl;
        if (str21 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str21.hashCode();
        }
        int c14 = x.c(this.recruitFlg, (c13 + hashCode21) * 31, 31);
        String str22 = this.recruitLinkUrl;
        if (str22 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str22.hashCode();
        }
        int i27 = (c14 + hashCode22) * 31;
        String str23 = this.lat;
        if (str23 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str23.hashCode();
        }
        int i28 = (i27 + hashCode23) * 31;
        String str24 = this.lon;
        if (str24 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str24.hashCode();
        }
        int c15 = x.c(this.inventoryFlg, x.c(this.floorMapFlg, x.c(this.storeTypeCode, (i28 + hashCode24) * 31, 31), 31), 31);
        String str25 = this.distance;
        if (str25 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = str25.hashCode();
        }
        int c16 = x.c(this.closedFlg, (c15 + hashCode25) * 31, 31);
        String str26 = this.openDate;
        if (str26 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str26.hashCode();
        }
        int c17 = x.c(this.parkingFlg, (c16 + hashCode26) * 31, 31);
        String str27 = this.parkingComment;
        if (str27 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = str27.hashCode();
        }
        int c18 = x.c(this.menFlg, x.c(this.womenFlg, (c17 + hashCode27) * 31, 31), 31);
        String str28 = this.monOpenAt;
        if (str28 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str28.hashCode();
        }
        int i29 = (c18 + hashCode28) * 31;
        String str29 = this.monCloseAt;
        if (str29 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str29.hashCode();
        }
        int i30 = (i29 + hashCode29) * 31;
        String str30 = this.tueOpenAt;
        if (str30 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = str30.hashCode();
        }
        int i31 = (i30 + hashCode30) * 31;
        String str31 = this.tueCloseAt;
        if (str31 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = str31.hashCode();
        }
        int i32 = (i31 + hashCode31) * 31;
        String str32 = this.wedOpenAt;
        if (str32 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = str32.hashCode();
        }
        int i33 = (i32 + hashCode32) * 31;
        String str33 = this.wedCloseAt;
        if (str33 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = str33.hashCode();
        }
        int i34 = (i33 + hashCode33) * 31;
        String str34 = this.thuOpenAt;
        if (str34 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str34.hashCode();
        }
        int i35 = (i34 + hashCode34) * 31;
        String str35 = this.thuCloseAt;
        if (str35 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str35.hashCode();
        }
        int i36 = (i35 + hashCode35) * 31;
        String str36 = this.friOpenAt;
        if (str36 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = str36.hashCode();
        }
        int i37 = (i36 + hashCode36) * 31;
        String str37 = this.friCloseAt;
        if (str37 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = str37.hashCode();
        }
        int i38 = (i37 + hashCode37) * 31;
        String str38 = this.satOpenAt;
        if (str38 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = str38.hashCode();
        }
        int i39 = (i38 + hashCode38) * 31;
        String str39 = this.satCloseAt;
        if (str39 == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = str39.hashCode();
        }
        int i40 = (i39 + hashCode39) * 31;
        String str40 = this.sunOpenAt;
        if (str40 == null) {
            hashCode40 = 0;
        } else {
            hashCode40 = str40.hashCode();
        }
        int i41 = (i40 + hashCode40) * 31;
        String str41 = this.sunCloseAt;
        if (str41 == null) {
            hashCode41 = 0;
        } else {
            hashCode41 = str41.hashCode();
        }
        int i42 = (i41 + hashCode41) * 31;
        String str42 = this.holOpenAt;
        if (str42 == null) {
            hashCode42 = 0;
        } else {
            hashCode42 = str42.hashCode();
        }
        int i43 = (i42 + hashCode42) * 31;
        String str43 = this.holCloseAt;
        if (str43 == null) {
            hashCode43 = 0;
        } else {
            hashCode43 = str43.hashCode();
        }
        int c19 = x.c(this.clickAndCollectFlg, x.c(this.storeDeliveryFlg, (i43 + hashCode43) * 31, 31), 31);
        String str44 = this.announcement;
        if (str44 == null) {
            hashCode44 = 0;
        } else {
            hashCode44 = str44.hashCode();
        }
        int i44 = (c19 + hashCode44) * 31;
        List<StoreImages> list = this.storeImages;
        if (list == null) {
            hashCode45 = 0;
        } else {
            hashCode45 = list.hashCode();
        }
        int i45 = (i44 + hashCode45) * 31;
        List<StoreCategoryLabel> list2 = this.categoryLabel;
        if (list2 == null) {
            hashCode46 = 0;
        } else {
            hashCode46 = list2.hashCode();
        }
        int c20 = x.c(this.stockStatus, x.c(this.myStoreFlag, (i45 + hashCode46) * 31, 31), 31);
        Boolean bool = this.orderAndPickFlag;
        if (bool == null) {
            hashCode47 = 0;
        } else {
            hashCode47 = bool.hashCode();
        }
        int i46 = (c20 + hashCode47) * 31;
        String str45 = this.carAccess;
        if (str45 == null) {
            hashCode48 = 0;
        } else {
            hashCode48 = str45.hashCode();
        }
        int i47 = (i46 + hashCode48) * 31;
        String str46 = this.busAccess;
        if (str46 == null) {
            hashCode49 = 0;
        } else {
            hashCode49 = str46.hashCode();
        }
        int i48 = (i47 + hashCode49) * 31;
        String str47 = this.trainAccess;
        if (str47 == null) {
            hashCode50 = 0;
        } else {
            hashCode50 = str47.hashCode();
        }
        int i49 = (i48 + hashCode50) * 31;
        String str48 = this.businessStatusShortComment;
        if (str48 == null) {
            hashCode51 = 0;
        } else {
            hashCode51 = str48.hashCode();
        }
        int i50 = (i49 + hashCode51) * 31;
        String str49 = this.irregularOpenTimeShortComment;
        if (str49 == null) {
            hashCode52 = 0;
        } else {
            hashCode52 = str49.hashCode();
        }
        int i51 = (i50 + hashCode52) * 31;
        String str50 = this.pickupLocation;
        if (str50 == null) {
            hashCode53 = 0;
        } else {
            hashCode53 = str50.hashCode();
        }
        int i52 = (i51 + hashCode53) * 31;
        String str51 = this.comment1;
        if (str51 == null) {
            hashCode54 = 0;
        } else {
            hashCode54 = str51.hashCode();
        }
        int i53 = (i52 + hashCode54) * 31;
        String str52 = this.comment2;
        if (str52 == null) {
            hashCode55 = 0;
        } else {
            hashCode55 = str52.hashCode();
        }
        int i54 = (i53 + hashCode55) * 31;
        String str53 = this.comment3;
        if (str53 == null) {
            hashCode56 = 0;
        } else {
            hashCode56 = str53.hashCode();
        }
        int i55 = (i54 + hashCode56) * 31;
        String str54 = this.paymentMethods;
        if (str54 == null) {
            hashCode57 = 0;
        } else {
            hashCode57 = str54.hashCode();
        }
        int i56 = (i55 + hashCode57) * 31;
        String str55 = this.businessStatus;
        if (str55 == null) {
            hashCode58 = 0;
        } else {
            hashCode58 = str55.hashCode();
        }
        int i57 = (i56 + hashCode58) * 31;
        String str56 = this.url;
        if (str56 == null) {
            hashCode59 = 0;
        } else {
            hashCode59 = str56.hashCode();
        }
        int i58 = (i57 + hashCode59) * 31;
        Integer num = this.deliveryFlg;
        if (num == null) {
            hashCode60 = 0;
        } else {
            hashCode60 = num.hashCode();
        }
        int i59 = (i58 + hashCode60) * 31;
        String str57 = this.todayOpenTimeRangeStart;
        if (str57 == null) {
            hashCode61 = 0;
        } else {
            hashCode61 = str57.hashCode();
        }
        int i60 = (i59 + hashCode61) * 31;
        String str58 = this.todayOpenTimeRangeEnd;
        if (str58 == null) {
            hashCode62 = 0;
        } else {
            hashCode62 = str58.hashCode();
        }
        int i61 = (i60 + hashCode62) * 31;
        String str59 = this.addressPhonogram;
        if (str59 == null) {
            hashCode63 = 0;
        } else {
            hashCode63 = str59.hashCode();
        }
        int i62 = (i61 + hashCode63) * 31;
        String str60 = this.fax;
        if (str60 == null) {
            hashCode64 = 0;
        } else {
            hashCode64 = str60.hashCode();
        }
        int i63 = (i62 + hashCode64) * 31;
        Integer num2 = this.parkingMax;
        if (num2 == null) {
            hashCode65 = 0;
        } else {
            hashCode65 = num2.hashCode();
        }
        int i64 = (i63 + hashCode65) * 31;
        Integer num3 = this.parkingCouponFlag;
        if (num3 == null) {
            hashCode66 = 0;
        } else {
            hashCode66 = num3.hashCode();
        }
        int i65 = (i64 + hashCode66) * 31;
        String str61 = this.storeNamePhonogram;
        if (str61 != null) {
            i10 = str61.hashCode();
        }
        return i65 + i10;
    }

    public final void setDeliveryFlg(Integer num) {
        this.deliveryFlg = num;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Store(storeId=");
        sb2.append(this.storeId);
        sb2.append(", storeName=");
        sb2.append(this.storeName);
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
        sb2.append(", address=");
        sb2.append(this.address);
        sb2.append(", phone=");
        sb2.append(this.phone);
        sb2.append(", wdOpenAt=");
        sb2.append(this.wdOpenAt);
        sb2.append(", wdCloseAt=");
        sb2.append(this.wdCloseAt);
        sb2.append(", weOpenAt=");
        sb2.append(this.weOpenAt);
        sb2.append(", weCloseAt=");
        sb2.append(this.weCloseAt);
        sb2.append(", storeUrl=");
        sb2.append(this.storeUrl);
        sb2.append(", openHours=");
        sb2.append(this.openHours);
        sb2.append(", storeHoliday=");
        sb2.append(this.storeHoliday);
        sb2.append(", kidsFlag=");
        sb2.append(this.kidsFlag);
        sb2.append(", babyFlag=");
        sb2.append(this.babyFlag);
        sb2.append(", maternityFlag=");
        sb2.append(this.maternityFlag);
        sb2.append(", g1ImsStoreId4=");
        sb2.append(this.g1ImsStoreId4);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.g1ImsStoreId6);
        sb2.append(", g1ImsStoreId13=");
        sb2.append(this.g1ImsStoreId13);
        sb2.append(", regionalRecruitFlg=");
        sb2.append(this.regionalRecruitFlg);
        sb2.append(", regionalRecruitLinkUrl=");
        sb2.append(this.regionalRecruitLinkUrl);
        sb2.append(", recruitFlg=");
        sb2.append(this.recruitFlg);
        sb2.append(", recruitLinkUrl=");
        sb2.append(this.recruitLinkUrl);
        sb2.append(", lat=");
        sb2.append(this.lat);
        sb2.append(", lon=");
        sb2.append(this.lon);
        sb2.append(", storeTypeCode=");
        sb2.append(this.storeTypeCode);
        sb2.append(", floorMapFlg=");
        sb2.append(this.floorMapFlg);
        sb2.append(", inventoryFlg=");
        sb2.append(this.inventoryFlg);
        sb2.append(", distance=");
        sb2.append(this.distance);
        sb2.append(", closedFlg=");
        sb2.append(this.closedFlg);
        sb2.append(", openDate=");
        sb2.append(this.openDate);
        sb2.append(", parkingFlg=");
        sb2.append(this.parkingFlg);
        sb2.append(", parkingComment=");
        sb2.append(this.parkingComment);
        sb2.append(", womenFlg=");
        sb2.append(this.womenFlg);
        sb2.append(", menFlg=");
        sb2.append(this.menFlg);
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
        sb2.append(", storeDeliveryFlg=");
        sb2.append(this.storeDeliveryFlg);
        sb2.append(", clickAndCollectFlg=");
        sb2.append(this.clickAndCollectFlg);
        sb2.append(", announcement=");
        sb2.append(this.announcement);
        sb2.append(", storeImages=");
        sb2.append(this.storeImages);
        sb2.append(", categoryLabel=");
        sb2.append(this.categoryLabel);
        sb2.append(", myStoreFlag=");
        sb2.append(this.myStoreFlag);
        sb2.append(", stockStatus=");
        sb2.append(this.stockStatus);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.orderAndPickFlag);
        sb2.append(", carAccess=");
        sb2.append(this.carAccess);
        sb2.append(", busAccess=");
        sb2.append(this.busAccess);
        sb2.append(", trainAccess=");
        sb2.append(this.trainAccess);
        sb2.append(", businessStatusShortComment=");
        sb2.append(this.businessStatusShortComment);
        sb2.append(", irregularOpenTimeShortComment=");
        sb2.append(this.irregularOpenTimeShortComment);
        sb2.append(", pickupLocation=");
        sb2.append(this.pickupLocation);
        sb2.append(", comment1=");
        sb2.append(this.comment1);
        sb2.append(", comment2=");
        sb2.append(this.comment2);
        sb2.append(", comment3=");
        sb2.append(this.comment3);
        sb2.append(", paymentMethods=");
        sb2.append(this.paymentMethods);
        sb2.append(", businessStatus=");
        sb2.append(this.businessStatus);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", deliveryFlg=");
        sb2.append(this.deliveryFlg);
        sb2.append(", todayOpenTimeRangeStart=");
        sb2.append(this.todayOpenTimeRangeStart);
        sb2.append(", todayOpenTimeRangeEnd=");
        sb2.append(this.todayOpenTimeRangeEnd);
        sb2.append(", addressPhonogram=");
        sb2.append(this.addressPhonogram);
        sb2.append(", fax=");
        sb2.append(this.fax);
        sb2.append(", parkingMax=");
        sb2.append(this.parkingMax);
        sb2.append(", parkingCouponFlag=");
        sb2.append(this.parkingCouponFlag);
        sb2.append(", storeNamePhonogram=");
        return androidx.activity.b.h(sb2, this.storeNamePhonogram, ')');
    }
}
