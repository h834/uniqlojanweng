package com.fastretailing.data.collection.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.t;

/* compiled from: StoreCollectionItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreCollectionItem {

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
    private final t babyFlag;

    @b("building")
    private final String building;

    @b("categoryLabel")
    private final List<CollectionStoreCategoryLabel> categoryLabel;

    @b("clickAndCollectFlg")
    private final t clickAndCollectFlg;

    @b("countryNameShort")
    private final String countryNameShort;

    @b("distance")
    private final String distance;

    @b("floorMapFlg")
    private final t floorMapFlg;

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
    private final t inventoryFlg;

    @b("kidsFlag")
    private final t kidsFlag;

    @b("lat")
    private final String lat;

    @b("lon")
    private final String lon;

    @b("maternityFlg")
    private final t maternityFlg;

    @b("menFlg")
    private final t menFlg;

    @b("monCloseAt")
    private final String monCloseAt;

    @b("monOpenAt")
    private final String monOpenAt;

    @b("municipality")
    private final String municipality;

    @b("myStoreFlag")
    private final t myStoreFlag;

    @b("number")
    private final String number;

    @b("openDate")
    private final String openDate;

    @b("openHours")
    private final String openHours;

    @b("parkingFlg")
    private final t parkingFlg;

    @b("phone")
    private final String phone;

    @b("postcode")
    private final String postcode;

    @b("recruitFlg")
    private final t recruitFlg;

    @b("recruitLinkUrl")
    private final String recruitLinkUrl;

    @b("regionalRecruitFlg")
    private final t regionalRecruitFlg;

    @b("regionalRecruitLinkUrl")
    private final String regionalRecruitLinkUrl;

    @b("satCloseAt")
    private final String satCloseAt;

    @b("satOpenAt")
    private final String satOpenAt;

    @b("stockStatus")
    private final CollectionStockStatus stockStatus;

    @b("storeDeliveryFlg")
    private final t storeDeliveryFlg;

    @b("storeHoliday")
    private final String storeHoliday;

    @b("storeId")
    private final Integer storeId;

    @b("storeImages")
    private final List<CollectionStoreImage> storeImages;

    @b("storeName")
    private final String storeName;

    @b("storeTypeCode")
    private final CollectionStoreTypeCode storeTypeCode;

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

    @b("tueCloseAt")
    private final String tueCloseAt;

    @b("tueOpenAt")
    private final String tueOpenAt;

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
    private final t womenFlg;

    public StoreCollectionItem(Integer num, String str, String str2, String str3, Integer num2, String str4, Integer num3, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, t tVar, t tVar2, String str17, String str18, String str19, t tVar3, String str20, t tVar4, String str21, String str22, String str23, CollectionStoreTypeCode collectionStoreTypeCode, t tVar5, t tVar6, String str24, String str25, t tVar7, t tVar8, t tVar9, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, t tVar10, t tVar11, t tVar12, String str42, t tVar13, List<CollectionStoreImage> list, List<CollectionStoreCategoryLabel> list2, CollectionStockStatus collectionStockStatus) {
        this.storeId = num;
        this.storeName = str;
        this.countryNameShort = str2;
        this.postcode = str3;
        this.area0Code = num2;
        this.area0Name = str4;
        this.area1Code = num3;
        this.area1Name = str5;
        this.municipality = str6;
        this.number = str7;
        this.building = str8;
        this.phone = str9;
        this.wdOpenAt = str10;
        this.wdCloseAt = str11;
        this.weOpenAt = str12;
        this.weCloseAt = str13;
        this.storeUrl = str14;
        this.openHours = str15;
        this.storeHoliday = str16;
        this.kidsFlag = tVar;
        this.babyFlag = tVar2;
        this.g1ImsStoreId4 = str17;
        this.g1ImsStoreId6 = str18;
        this.g1ImsStoreId13 = str19;
        this.regionalRecruitFlg = tVar3;
        this.regionalRecruitLinkUrl = str20;
        this.recruitFlg = tVar4;
        this.recruitLinkUrl = str21;
        this.lat = str22;
        this.lon = str23;
        this.storeTypeCode = collectionStoreTypeCode;
        this.floorMapFlg = tVar5;
        this.inventoryFlg = tVar6;
        this.distance = str24;
        this.openDate = str25;
        this.parkingFlg = tVar7;
        this.womenFlg = tVar8;
        this.menFlg = tVar9;
        this.monOpenAt = str26;
        this.monCloseAt = str27;
        this.tueOpenAt = str28;
        this.tueCloseAt = str29;
        this.wedOpenAt = str30;
        this.wedCloseAt = str31;
        this.thuOpenAt = str32;
        this.thuCloseAt = str33;
        this.friOpenAt = str34;
        this.friCloseAt = str35;
        this.satOpenAt = str36;
        this.satCloseAt = str37;
        this.sunOpenAt = str38;
        this.sunCloseAt = str39;
        this.holOpenAt = str40;
        this.holCloseAt = str41;
        this.storeDeliveryFlg = tVar10;
        this.clickAndCollectFlg = tVar11;
        this.myStoreFlag = tVar12;
        this.announcement = str42;
        this.maternityFlg = tVar13;
        this.storeImages = list;
        this.categoryLabel = list2;
        this.stockStatus = collectionStockStatus;
    }

    public final Integer component1() {
        return this.storeId;
    }

    public final String component10() {
        return this.number;
    }

    public final String component11() {
        return this.building;
    }

    public final String component12() {
        return this.phone;
    }

    public final String component13() {
        return this.wdOpenAt;
    }

    public final String component14() {
        return this.wdCloseAt;
    }

    public final String component15() {
        return this.weOpenAt;
    }

    public final String component16() {
        return this.weCloseAt;
    }

    public final String component17() {
        return this.storeUrl;
    }

    public final String component18() {
        return this.openHours;
    }

    public final String component19() {
        return this.storeHoliday;
    }

    public final String component2() {
        return this.storeName;
    }

    public final t component20() {
        return this.kidsFlag;
    }

    public final t component21() {
        return this.babyFlag;
    }

    public final String component22() {
        return this.g1ImsStoreId4;
    }

    public final String component23() {
        return this.g1ImsStoreId6;
    }

    public final String component24() {
        return this.g1ImsStoreId13;
    }

    public final t component25() {
        return this.regionalRecruitFlg;
    }

    public final String component26() {
        return this.regionalRecruitLinkUrl;
    }

    public final t component27() {
        return this.recruitFlg;
    }

    public final String component28() {
        return this.recruitLinkUrl;
    }

    public final String component29() {
        return this.lat;
    }

    public final String component3() {
        return this.countryNameShort;
    }

    public final String component30() {
        return this.lon;
    }

    public final CollectionStoreTypeCode component31() {
        return this.storeTypeCode;
    }

    public final t component32() {
        return this.floorMapFlg;
    }

    public final t component33() {
        return this.inventoryFlg;
    }

    public final String component34() {
        return this.distance;
    }

    public final String component35() {
        return this.openDate;
    }

    public final t component36() {
        return this.parkingFlg;
    }

    public final t component37() {
        return this.womenFlg;
    }

    public final t component38() {
        return this.menFlg;
    }

    public final String component39() {
        return this.monOpenAt;
    }

    public final String component4() {
        return this.postcode;
    }

    public final String component40() {
        return this.monCloseAt;
    }

    public final String component41() {
        return this.tueOpenAt;
    }

    public final String component42() {
        return this.tueCloseAt;
    }

    public final String component43() {
        return this.wedOpenAt;
    }

    public final String component44() {
        return this.wedCloseAt;
    }

    public final String component45() {
        return this.thuOpenAt;
    }

    public final String component46() {
        return this.thuCloseAt;
    }

    public final String component47() {
        return this.friOpenAt;
    }

    public final String component48() {
        return this.friCloseAt;
    }

    public final String component49() {
        return this.satOpenAt;
    }

    public final Integer component5() {
        return this.area0Code;
    }

    public final String component50() {
        return this.satCloseAt;
    }

    public final String component51() {
        return this.sunOpenAt;
    }

    public final String component52() {
        return this.sunCloseAt;
    }

    public final String component53() {
        return this.holOpenAt;
    }

    public final String component54() {
        return this.holCloseAt;
    }

    public final t component55() {
        return this.storeDeliveryFlg;
    }

    public final t component56() {
        return this.clickAndCollectFlg;
    }

    public final t component57() {
        return this.myStoreFlag;
    }

    public final String component58() {
        return this.announcement;
    }

    public final t component59() {
        return this.maternityFlg;
    }

    public final String component6() {
        return this.area0Name;
    }

    public final List<CollectionStoreImage> component60() {
        return this.storeImages;
    }

    public final List<CollectionStoreCategoryLabel> component61() {
        return this.categoryLabel;
    }

    public final CollectionStockStatus component62() {
        return this.stockStatus;
    }

    public final Integer component7() {
        return this.area1Code;
    }

    public final String component8() {
        return this.area1Name;
    }

    public final String component9() {
        return this.municipality;
    }

    @NotNull
    public final StoreCollectionItem copy(Integer num, String str, String str2, String str3, Integer num2, String str4, Integer num3, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, t tVar, t tVar2, String str17, String str18, String str19, t tVar3, String str20, t tVar4, String str21, String str22, String str23, CollectionStoreTypeCode collectionStoreTypeCode, t tVar5, t tVar6, String str24, String str25, t tVar7, t tVar8, t tVar9, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, t tVar10, t tVar11, t tVar12, String str42, t tVar13, List<CollectionStoreImage> list, List<CollectionStoreCategoryLabel> list2, CollectionStockStatus collectionStockStatus) {
        return new StoreCollectionItem(num, str, str2, str3, num2, str4, num3, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, tVar, tVar2, str17, str18, str19, tVar3, str20, tVar4, str21, str22, str23, collectionStoreTypeCode, tVar5, tVar6, str24, str25, tVar7, tVar8, tVar9, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, tVar10, tVar11, tVar12, str42, tVar13, list, list2, collectionStockStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreCollectionItem)) {
            return false;
        }
        StoreCollectionItem storeCollectionItem = (StoreCollectionItem) obj;
        if (Intrinsics.a(this.storeId, storeCollectionItem.storeId) && Intrinsics.a(this.storeName, storeCollectionItem.storeName) && Intrinsics.a(this.countryNameShort, storeCollectionItem.countryNameShort) && Intrinsics.a(this.postcode, storeCollectionItem.postcode) && Intrinsics.a(this.area0Code, storeCollectionItem.area0Code) && Intrinsics.a(this.area0Name, storeCollectionItem.area0Name) && Intrinsics.a(this.area1Code, storeCollectionItem.area1Code) && Intrinsics.a(this.area1Name, storeCollectionItem.area1Name) && Intrinsics.a(this.municipality, storeCollectionItem.municipality) && Intrinsics.a(this.number, storeCollectionItem.number) && Intrinsics.a(this.building, storeCollectionItem.building) && Intrinsics.a(this.phone, storeCollectionItem.phone) && Intrinsics.a(this.wdOpenAt, storeCollectionItem.wdOpenAt) && Intrinsics.a(this.wdCloseAt, storeCollectionItem.wdCloseAt) && Intrinsics.a(this.weOpenAt, storeCollectionItem.weOpenAt) && Intrinsics.a(this.weCloseAt, storeCollectionItem.weCloseAt) && Intrinsics.a(this.storeUrl, storeCollectionItem.storeUrl) && Intrinsics.a(this.openHours, storeCollectionItem.openHours) && Intrinsics.a(this.storeHoliday, storeCollectionItem.storeHoliday) && this.kidsFlag == storeCollectionItem.kidsFlag && this.babyFlag == storeCollectionItem.babyFlag && Intrinsics.a(this.g1ImsStoreId4, storeCollectionItem.g1ImsStoreId4) && Intrinsics.a(this.g1ImsStoreId6, storeCollectionItem.g1ImsStoreId6) && Intrinsics.a(this.g1ImsStoreId13, storeCollectionItem.g1ImsStoreId13) && this.regionalRecruitFlg == storeCollectionItem.regionalRecruitFlg && Intrinsics.a(this.regionalRecruitLinkUrl, storeCollectionItem.regionalRecruitLinkUrl) && this.recruitFlg == storeCollectionItem.recruitFlg && Intrinsics.a(this.recruitLinkUrl, storeCollectionItem.recruitLinkUrl) && Intrinsics.a(this.lat, storeCollectionItem.lat) && Intrinsics.a(this.lon, storeCollectionItem.lon) && this.storeTypeCode == storeCollectionItem.storeTypeCode && this.floorMapFlg == storeCollectionItem.floorMapFlg && this.inventoryFlg == storeCollectionItem.inventoryFlg && Intrinsics.a(this.distance, storeCollectionItem.distance) && Intrinsics.a(this.openDate, storeCollectionItem.openDate) && this.parkingFlg == storeCollectionItem.parkingFlg && this.womenFlg == storeCollectionItem.womenFlg && this.menFlg == storeCollectionItem.menFlg && Intrinsics.a(this.monOpenAt, storeCollectionItem.monOpenAt) && Intrinsics.a(this.monCloseAt, storeCollectionItem.monCloseAt) && Intrinsics.a(this.tueOpenAt, storeCollectionItem.tueOpenAt) && Intrinsics.a(this.tueCloseAt, storeCollectionItem.tueCloseAt) && Intrinsics.a(this.wedOpenAt, storeCollectionItem.wedOpenAt) && Intrinsics.a(this.wedCloseAt, storeCollectionItem.wedCloseAt) && Intrinsics.a(this.thuOpenAt, storeCollectionItem.thuOpenAt) && Intrinsics.a(this.thuCloseAt, storeCollectionItem.thuCloseAt) && Intrinsics.a(this.friOpenAt, storeCollectionItem.friOpenAt) && Intrinsics.a(this.friCloseAt, storeCollectionItem.friCloseAt) && Intrinsics.a(this.satOpenAt, storeCollectionItem.satOpenAt) && Intrinsics.a(this.satCloseAt, storeCollectionItem.satCloseAt) && Intrinsics.a(this.sunOpenAt, storeCollectionItem.sunOpenAt) && Intrinsics.a(this.sunCloseAt, storeCollectionItem.sunCloseAt) && Intrinsics.a(this.holOpenAt, storeCollectionItem.holOpenAt) && Intrinsics.a(this.holCloseAt, storeCollectionItem.holCloseAt) && this.storeDeliveryFlg == storeCollectionItem.storeDeliveryFlg && this.clickAndCollectFlg == storeCollectionItem.clickAndCollectFlg && this.myStoreFlag == storeCollectionItem.myStoreFlag && Intrinsics.a(this.announcement, storeCollectionItem.announcement) && this.maternityFlg == storeCollectionItem.maternityFlg && Intrinsics.a(this.storeImages, storeCollectionItem.storeImages) && Intrinsics.a(this.categoryLabel, storeCollectionItem.categoryLabel) && this.stockStatus == storeCollectionItem.stockStatus) {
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

    public final t getBabyFlag() {
        return this.babyFlag;
    }

    public final String getBuilding() {
        return this.building;
    }

    public final List<CollectionStoreCategoryLabel> getCategoryLabel() {
        return this.categoryLabel;
    }

    public final t getClickAndCollectFlg() {
        return this.clickAndCollectFlg;
    }

    public final String getCountryNameShort() {
        return this.countryNameShort;
    }

    public final String getDistance() {
        return this.distance;
    }

    public final t getFloorMapFlg() {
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

    public final t getInventoryFlg() {
        return this.inventoryFlg;
    }

    public final t getKidsFlag() {
        return this.kidsFlag;
    }

    public final String getLat() {
        return this.lat;
    }

    public final String getLon() {
        return this.lon;
    }

    public final t getMaternityFlg() {
        return this.maternityFlg;
    }

    public final t getMenFlg() {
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

    public final t getMyStoreFlag() {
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

    public final t getParkingFlg() {
        return this.parkingFlg;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPostcode() {
        return this.postcode;
    }

    public final t getRecruitFlg() {
        return this.recruitFlg;
    }

    public final String getRecruitLinkUrl() {
        return this.recruitLinkUrl;
    }

    public final t getRegionalRecruitFlg() {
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

    public final CollectionStockStatus getStockStatus() {
        return this.stockStatus;
    }

    public final t getStoreDeliveryFlg() {
        return this.storeDeliveryFlg;
    }

    public final String getStoreHoliday() {
        return this.storeHoliday;
    }

    public final Integer getStoreId() {
        return this.storeId;
    }

    public final List<CollectionStoreImage> getStoreImages() {
        return this.storeImages;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final CollectionStoreTypeCode getStoreTypeCode() {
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

    public final String getTueCloseAt() {
        return this.tueCloseAt;
    }

    public final String getTueOpenAt() {
        return this.tueOpenAt;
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

    public final t getWomenFlg() {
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
        Integer num = this.storeId;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.storeName;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.countryNameShort;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.postcode;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num2 = this.area0Code;
        if (num2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = num2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.area0Name;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num3 = this.area1Code;
        if (num3 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num3.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.area1Name;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.municipality;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.number;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str8 = this.building;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str9 = this.phone;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str10 = this.wdOpenAt;
        if (str10 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str10.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str11 = this.wdCloseAt;
        if (str11 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str11.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str12 = this.weOpenAt;
        if (str12 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str12.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str13 = this.weCloseAt;
        if (str13 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str13.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str14 = this.storeUrl;
        if (str14 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str14.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        String str15 = this.openHours;
        if (str15 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str15.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        String str16 = this.storeHoliday;
        if (str16 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str16.hashCode();
        }
        int i29 = (i28 + hashCode19) * 31;
        t tVar = this.kidsFlag;
        if (tVar == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = tVar.hashCode();
        }
        int i30 = (i29 + hashCode20) * 31;
        t tVar2 = this.babyFlag;
        if (tVar2 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = tVar2.hashCode();
        }
        int i31 = (i30 + hashCode21) * 31;
        String str17 = this.g1ImsStoreId4;
        if (str17 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str17.hashCode();
        }
        int i32 = (i31 + hashCode22) * 31;
        String str18 = this.g1ImsStoreId6;
        if (str18 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str18.hashCode();
        }
        int i33 = (i32 + hashCode23) * 31;
        String str19 = this.g1ImsStoreId13;
        if (str19 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str19.hashCode();
        }
        int i34 = (i33 + hashCode24) * 31;
        t tVar3 = this.regionalRecruitFlg;
        if (tVar3 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = tVar3.hashCode();
        }
        int i35 = (i34 + hashCode25) * 31;
        String str20 = this.regionalRecruitLinkUrl;
        if (str20 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str20.hashCode();
        }
        int i36 = (i35 + hashCode26) * 31;
        t tVar4 = this.recruitFlg;
        if (tVar4 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = tVar4.hashCode();
        }
        int i37 = (i36 + hashCode27) * 31;
        String str21 = this.recruitLinkUrl;
        if (str21 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str21.hashCode();
        }
        int i38 = (i37 + hashCode28) * 31;
        String str22 = this.lat;
        if (str22 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str22.hashCode();
        }
        int i39 = (i38 + hashCode29) * 31;
        String str23 = this.lon;
        if (str23 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = str23.hashCode();
        }
        int i40 = (i39 + hashCode30) * 31;
        CollectionStoreTypeCode collectionStoreTypeCode = this.storeTypeCode;
        if (collectionStoreTypeCode == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = collectionStoreTypeCode.hashCode();
        }
        int i41 = (i40 + hashCode31) * 31;
        t tVar5 = this.floorMapFlg;
        if (tVar5 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = tVar5.hashCode();
        }
        int i42 = (i41 + hashCode32) * 31;
        t tVar6 = this.inventoryFlg;
        if (tVar6 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = tVar6.hashCode();
        }
        int i43 = (i42 + hashCode33) * 31;
        String str24 = this.distance;
        if (str24 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str24.hashCode();
        }
        int i44 = (i43 + hashCode34) * 31;
        String str25 = this.openDate;
        if (str25 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str25.hashCode();
        }
        int i45 = (i44 + hashCode35) * 31;
        t tVar7 = this.parkingFlg;
        if (tVar7 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = tVar7.hashCode();
        }
        int i46 = (i45 + hashCode36) * 31;
        t tVar8 = this.womenFlg;
        if (tVar8 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = tVar8.hashCode();
        }
        int i47 = (i46 + hashCode37) * 31;
        t tVar9 = this.menFlg;
        if (tVar9 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = tVar9.hashCode();
        }
        int i48 = (i47 + hashCode38) * 31;
        String str26 = this.monOpenAt;
        if (str26 == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = str26.hashCode();
        }
        int i49 = (i48 + hashCode39) * 31;
        String str27 = this.monCloseAt;
        if (str27 == null) {
            hashCode40 = 0;
        } else {
            hashCode40 = str27.hashCode();
        }
        int i50 = (i49 + hashCode40) * 31;
        String str28 = this.tueOpenAt;
        if (str28 == null) {
            hashCode41 = 0;
        } else {
            hashCode41 = str28.hashCode();
        }
        int i51 = (i50 + hashCode41) * 31;
        String str29 = this.tueCloseAt;
        if (str29 == null) {
            hashCode42 = 0;
        } else {
            hashCode42 = str29.hashCode();
        }
        int i52 = (i51 + hashCode42) * 31;
        String str30 = this.wedOpenAt;
        if (str30 == null) {
            hashCode43 = 0;
        } else {
            hashCode43 = str30.hashCode();
        }
        int i53 = (i52 + hashCode43) * 31;
        String str31 = this.wedCloseAt;
        if (str31 == null) {
            hashCode44 = 0;
        } else {
            hashCode44 = str31.hashCode();
        }
        int i54 = (i53 + hashCode44) * 31;
        String str32 = this.thuOpenAt;
        if (str32 == null) {
            hashCode45 = 0;
        } else {
            hashCode45 = str32.hashCode();
        }
        int i55 = (i54 + hashCode45) * 31;
        String str33 = this.thuCloseAt;
        if (str33 == null) {
            hashCode46 = 0;
        } else {
            hashCode46 = str33.hashCode();
        }
        int i56 = (i55 + hashCode46) * 31;
        String str34 = this.friOpenAt;
        if (str34 == null) {
            hashCode47 = 0;
        } else {
            hashCode47 = str34.hashCode();
        }
        int i57 = (i56 + hashCode47) * 31;
        String str35 = this.friCloseAt;
        if (str35 == null) {
            hashCode48 = 0;
        } else {
            hashCode48 = str35.hashCode();
        }
        int i58 = (i57 + hashCode48) * 31;
        String str36 = this.satOpenAt;
        if (str36 == null) {
            hashCode49 = 0;
        } else {
            hashCode49 = str36.hashCode();
        }
        int i59 = (i58 + hashCode49) * 31;
        String str37 = this.satCloseAt;
        if (str37 == null) {
            hashCode50 = 0;
        } else {
            hashCode50 = str37.hashCode();
        }
        int i60 = (i59 + hashCode50) * 31;
        String str38 = this.sunOpenAt;
        if (str38 == null) {
            hashCode51 = 0;
        } else {
            hashCode51 = str38.hashCode();
        }
        int i61 = (i60 + hashCode51) * 31;
        String str39 = this.sunCloseAt;
        if (str39 == null) {
            hashCode52 = 0;
        } else {
            hashCode52 = str39.hashCode();
        }
        int i62 = (i61 + hashCode52) * 31;
        String str40 = this.holOpenAt;
        if (str40 == null) {
            hashCode53 = 0;
        } else {
            hashCode53 = str40.hashCode();
        }
        int i63 = (i62 + hashCode53) * 31;
        String str41 = this.holCloseAt;
        if (str41 == null) {
            hashCode54 = 0;
        } else {
            hashCode54 = str41.hashCode();
        }
        int i64 = (i63 + hashCode54) * 31;
        t tVar10 = this.storeDeliveryFlg;
        if (tVar10 == null) {
            hashCode55 = 0;
        } else {
            hashCode55 = tVar10.hashCode();
        }
        int i65 = (i64 + hashCode55) * 31;
        t tVar11 = this.clickAndCollectFlg;
        if (tVar11 == null) {
            hashCode56 = 0;
        } else {
            hashCode56 = tVar11.hashCode();
        }
        int i66 = (i65 + hashCode56) * 31;
        t tVar12 = this.myStoreFlag;
        if (tVar12 == null) {
            hashCode57 = 0;
        } else {
            hashCode57 = tVar12.hashCode();
        }
        int i67 = (i66 + hashCode57) * 31;
        String str42 = this.announcement;
        if (str42 == null) {
            hashCode58 = 0;
        } else {
            hashCode58 = str42.hashCode();
        }
        int i68 = (i67 + hashCode58) * 31;
        t tVar13 = this.maternityFlg;
        if (tVar13 == null) {
            hashCode59 = 0;
        } else {
            hashCode59 = tVar13.hashCode();
        }
        int i69 = (i68 + hashCode59) * 31;
        List<CollectionStoreImage> list = this.storeImages;
        if (list == null) {
            hashCode60 = 0;
        } else {
            hashCode60 = list.hashCode();
        }
        int i70 = (i69 + hashCode60) * 31;
        List<CollectionStoreCategoryLabel> list2 = this.categoryLabel;
        if (list2 == null) {
            hashCode61 = 0;
        } else {
            hashCode61 = list2.hashCode();
        }
        int i71 = (i70 + hashCode61) * 31;
        CollectionStockStatus collectionStockStatus = this.stockStatus;
        if (collectionStockStatus != null) {
            i10 = collectionStockStatus.hashCode();
        }
        return i71 + i10;
    }

    @NotNull
    public String toString() {
        return "StoreCollectionItem(storeId=" + this.storeId + ", storeName=" + this.storeName + ", countryNameShort=" + this.countryNameShort + ", postcode=" + this.postcode + ", area0Code=" + this.area0Code + ", area0Name=" + this.area0Name + ", area1Code=" + this.area1Code + ", area1Name=" + this.area1Name + ", municipality=" + this.municipality + ", number=" + this.number + ", building=" + this.building + ", phone=" + this.phone + ", wdOpenAt=" + this.wdOpenAt + ", wdCloseAt=" + this.wdCloseAt + ", weOpenAt=" + this.weOpenAt + ", weCloseAt=" + this.weCloseAt + ", storeUrl=" + this.storeUrl + ", openHours=" + this.openHours + ", storeHoliday=" + this.storeHoliday + ", kidsFlag=" + this.kidsFlag + ", babyFlag=" + this.babyFlag + ", g1ImsStoreId4=" + this.g1ImsStoreId4 + ", g1ImsStoreId6=" + this.g1ImsStoreId6 + ", g1ImsStoreId13=" + this.g1ImsStoreId13 + ", regionalRecruitFlg=" + this.regionalRecruitFlg + ", regionalRecruitLinkUrl=" + this.regionalRecruitLinkUrl + ", recruitFlg=" + this.recruitFlg + ", recruitLinkUrl=" + this.recruitLinkUrl + ", lat=" + this.lat + ", lon=" + this.lon + ", storeTypeCode=" + this.storeTypeCode + ", floorMapFlg=" + this.floorMapFlg + ", inventoryFlg=" + this.inventoryFlg + ", distance=" + this.distance + ", openDate=" + this.openDate + ", parkingFlg=" + this.parkingFlg + ", womenFlg=" + this.womenFlg + ", menFlg=" + this.menFlg + ", monOpenAt=" + this.monOpenAt + ", monCloseAt=" + this.monCloseAt + ", tueOpenAt=" + this.tueOpenAt + ", tueCloseAt=" + this.tueCloseAt + ", wedOpenAt=" + this.wedOpenAt + ", wedCloseAt=" + this.wedCloseAt + ", thuOpenAt=" + this.thuOpenAt + ", thuCloseAt=" + this.thuCloseAt + ", friOpenAt=" + this.friOpenAt + ", friCloseAt=" + this.friCloseAt + ", satOpenAt=" + this.satOpenAt + ", satCloseAt=" + this.satCloseAt + ", sunOpenAt=" + this.sunOpenAt + ", sunCloseAt=" + this.sunCloseAt + ", holOpenAt=" + this.holOpenAt + ", holCloseAt=" + this.holCloseAt + ", storeDeliveryFlg=" + this.storeDeliveryFlg + ", clickAndCollectFlg=" + this.clickAndCollectFlg + ", myStoreFlag=" + this.myStoreFlag + ", announcement=" + this.announcement + ", maternityFlg=" + this.maternityFlg + ", storeImages=" + this.storeImages + ", categoryLabel=" + this.categoryLabel + ", stockStatus=" + this.stockStatus + ')';
    }
}
