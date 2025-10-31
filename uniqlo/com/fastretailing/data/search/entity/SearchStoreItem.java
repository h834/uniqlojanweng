package com.fastretailing.data.search.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchStoreItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchStoreItem {

    @b("babyFlag")
    private final boolean babyFlag;

    @b("businessStatus")
    private final String businessStatus;

    @b("businessStatusComment")
    private final String businessStatusComment;

    @b("businessStatusShortComment")
    private final String businessStatusShortComment;

    @b("distance")
    private final String distance;

    @b("friCloseAt")
    private final String friCloseAt;

    @b("friOpenAt")
    private final String friOpenAt;

    @b("g1ImsStoreId6")
    private final String g1ImsStoreId6;

    @b("irregularOpenTimeComment")
    private final String irregularOpenTimeComment;

    @b("irregularOpenTimeShortComment")
    private final String irregularOpenTimeShortComment;

    @b("kidsFlag")
    private final boolean kidsFlag;

    @b("lat")
    private final String lat;

    @b("lon")
    private final String lon;

    @b("maternityFlag")
    private final boolean maternityFlag;

    @b("menFlag")
    private final boolean menFlg;

    @b("monCloseAt")
    private final String monCloseAt;

    @b("monOpenAt")
    private final String monOpenAt;

    @b("orderAndPickFlag")
    private final Boolean orderAndPickFlag;

    @b("parkingFlag")
    private final boolean parkingFlag;

    @b("satCloseAt")
    private final String satCloseAt;

    @b("satOpenAt")
    private final String satOpenAt;

    @b("stockStatus")
    private final StockStatus stockStatus;

    @b(alternate = {"id"}, value = "storeId")
    private final long storeId;

    @b(alternate = {"storePurchaseFlag"}, value = "storeInvPurchaseAvailable")
    private final Boolean storeInvPurchaseAvailable;

    @b(alternate = {"name"}, value = "storeName")
    private final String storeName;

    @b(alternate = {"typeCode"}, value = "storeTypeCode")
    private final String storeTypeCode;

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

    @b("wedCloseAt")
    private final String wedCloseAt;

    @b("wedOpenAt")
    private final String wedOpenAt;

    @b("womenFlag")
    private final boolean womenFlg;

    public SearchStoreItem(long j10, String str, boolean z10, boolean z11, boolean z12, String str2, String str3, String str4, String str5, String str6, boolean z13, boolean z14, StockStatus stockStatus, Boolean bool, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, Boolean bool2, String str25, boolean z15) {
        this.storeId = j10;
        this.storeName = str;
        this.kidsFlag = z10;
        this.babyFlag = z11;
        this.maternityFlag = z12;
        this.g1ImsStoreId6 = str2;
        this.lat = str3;
        this.lon = str4;
        this.storeTypeCode = str5;
        this.distance = str6;
        this.womenFlg = z13;
        this.menFlg = z14;
        this.stockStatus = stockStatus;
        this.storeInvPurchaseAvailable = bool;
        this.businessStatusShortComment = str7;
        this.irregularOpenTimeShortComment = str8;
        this.monOpenAt = str9;
        this.monCloseAt = str10;
        this.tueOpenAt = str11;
        this.tueCloseAt = str12;
        this.wedOpenAt = str13;
        this.wedCloseAt = str14;
        this.thuOpenAt = str15;
        this.thuCloseAt = str16;
        this.friOpenAt = str17;
        this.friCloseAt = str18;
        this.satOpenAt = str19;
        this.satCloseAt = str20;
        this.sunOpenAt = str21;
        this.sunCloseAt = str22;
        this.businessStatusComment = str23;
        this.irregularOpenTimeComment = str24;
        this.orderAndPickFlag = bool2;
        this.businessStatus = str25;
        this.parkingFlag = z15;
    }

    public final long component1() {
        return this.storeId;
    }

    public final String component10() {
        return this.distance;
    }

    public final boolean component11() {
        return this.womenFlg;
    }

    public final boolean component12() {
        return this.menFlg;
    }

    public final StockStatus component13() {
        return this.stockStatus;
    }

    public final Boolean component14() {
        return this.storeInvPurchaseAvailable;
    }

    public final String component15() {
        return this.businessStatusShortComment;
    }

    public final String component16() {
        return this.irregularOpenTimeShortComment;
    }

    public final String component17() {
        return this.monOpenAt;
    }

    public final String component18() {
        return this.monCloseAt;
    }

    public final String component19() {
        return this.tueOpenAt;
    }

    public final String component2() {
        return this.storeName;
    }

    public final String component20() {
        return this.tueCloseAt;
    }

    public final String component21() {
        return this.wedOpenAt;
    }

    public final String component22() {
        return this.wedCloseAt;
    }

    public final String component23() {
        return this.thuOpenAt;
    }

    public final String component24() {
        return this.thuCloseAt;
    }

    public final String component25() {
        return this.friOpenAt;
    }

    public final String component26() {
        return this.friCloseAt;
    }

    public final String component27() {
        return this.satOpenAt;
    }

    public final String component28() {
        return this.satCloseAt;
    }

    public final String component29() {
        return this.sunOpenAt;
    }

    public final boolean component3() {
        return this.kidsFlag;
    }

    public final String component30() {
        return this.sunCloseAt;
    }

    public final String component31() {
        return this.businessStatusComment;
    }

    public final String component32() {
        return this.irregularOpenTimeComment;
    }

    public final Boolean component33() {
        return this.orderAndPickFlag;
    }

    public final String component34() {
        return this.businessStatus;
    }

    public final boolean component35() {
        return this.parkingFlag;
    }

    public final boolean component4() {
        return this.babyFlag;
    }

    public final boolean component5() {
        return this.maternityFlag;
    }

    public final String component6() {
        return this.g1ImsStoreId6;
    }

    public final String component7() {
        return this.lat;
    }

    public final String component8() {
        return this.lon;
    }

    public final String component9() {
        return this.storeTypeCode;
    }

    @NotNull
    public final SearchStoreItem copy(long j10, String str, boolean z10, boolean z11, boolean z12, String str2, String str3, String str4, String str5, String str6, boolean z13, boolean z14, StockStatus stockStatus, Boolean bool, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, Boolean bool2, String str25, boolean z15) {
        return new SearchStoreItem(j10, str, z10, z11, z12, str2, str3, str4, str5, str6, z13, z14, stockStatus, bool, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, bool2, str25, z15);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchStoreItem)) {
            return false;
        }
        SearchStoreItem searchStoreItem = (SearchStoreItem) obj;
        if (this.storeId == searchStoreItem.storeId && Intrinsics.a(this.storeName, searchStoreItem.storeName) && this.kidsFlag == searchStoreItem.kidsFlag && this.babyFlag == searchStoreItem.babyFlag && this.maternityFlag == searchStoreItem.maternityFlag && Intrinsics.a(this.g1ImsStoreId6, searchStoreItem.g1ImsStoreId6) && Intrinsics.a(this.lat, searchStoreItem.lat) && Intrinsics.a(this.lon, searchStoreItem.lon) && Intrinsics.a(this.storeTypeCode, searchStoreItem.storeTypeCode) && Intrinsics.a(this.distance, searchStoreItem.distance) && this.womenFlg == searchStoreItem.womenFlg && this.menFlg == searchStoreItem.menFlg && this.stockStatus == searchStoreItem.stockStatus && Intrinsics.a(this.storeInvPurchaseAvailable, searchStoreItem.storeInvPurchaseAvailable) && Intrinsics.a(this.businessStatusShortComment, searchStoreItem.businessStatusShortComment) && Intrinsics.a(this.irregularOpenTimeShortComment, searchStoreItem.irregularOpenTimeShortComment) && Intrinsics.a(this.monOpenAt, searchStoreItem.monOpenAt) && Intrinsics.a(this.monCloseAt, searchStoreItem.monCloseAt) && Intrinsics.a(this.tueOpenAt, searchStoreItem.tueOpenAt) && Intrinsics.a(this.tueCloseAt, searchStoreItem.tueCloseAt) && Intrinsics.a(this.wedOpenAt, searchStoreItem.wedOpenAt) && Intrinsics.a(this.wedCloseAt, searchStoreItem.wedCloseAt) && Intrinsics.a(this.thuOpenAt, searchStoreItem.thuOpenAt) && Intrinsics.a(this.thuCloseAt, searchStoreItem.thuCloseAt) && Intrinsics.a(this.friOpenAt, searchStoreItem.friOpenAt) && Intrinsics.a(this.friCloseAt, searchStoreItem.friCloseAt) && Intrinsics.a(this.satOpenAt, searchStoreItem.satOpenAt) && Intrinsics.a(this.satCloseAt, searchStoreItem.satCloseAt) && Intrinsics.a(this.sunOpenAt, searchStoreItem.sunOpenAt) && Intrinsics.a(this.sunCloseAt, searchStoreItem.sunCloseAt) && Intrinsics.a(this.businessStatusComment, searchStoreItem.businessStatusComment) && Intrinsics.a(this.irregularOpenTimeComment, searchStoreItem.irregularOpenTimeComment) && Intrinsics.a(this.orderAndPickFlag, searchStoreItem.orderAndPickFlag) && Intrinsics.a(this.businessStatus, searchStoreItem.businessStatus) && this.parkingFlag == searchStoreItem.parkingFlag) {
            return true;
        }
        return false;
    }

    public final boolean getBabyFlag() {
        return this.babyFlag;
    }

    public final String getBusinessStatus() {
        return this.businessStatus;
    }

    public final String getBusinessStatusComment() {
        return this.businessStatusComment;
    }

    public final String getBusinessStatusShortComment() {
        return this.businessStatusShortComment;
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

    public final String getG1ImsStoreId6() {
        return this.g1ImsStoreId6;
    }

    public final String getIrregularOpenTimeComment() {
        return this.irregularOpenTimeComment;
    }

    public final String getIrregularOpenTimeShortComment() {
        return this.irregularOpenTimeShortComment;
    }

    public final boolean getKidsFlag() {
        return this.kidsFlag;
    }

    public final String getLat() {
        return this.lat;
    }

    public final String getLon() {
        return this.lon;
    }

    public final boolean getMaternityFlag() {
        return this.maternityFlag;
    }

    public final boolean getMenFlg() {
        return this.menFlg;
    }

    public final String getMonCloseAt() {
        return this.monCloseAt;
    }

    public final String getMonOpenAt() {
        return this.monOpenAt;
    }

    public final Boolean getOrderAndPickFlag() {
        return this.orderAndPickFlag;
    }

    public final boolean getParkingFlag() {
        return this.parkingFlag;
    }

    public final String getSatCloseAt() {
        return this.satCloseAt;
    }

    public final String getSatOpenAt() {
        return this.satOpenAt;
    }

    public final StockStatus getStockStatus() {
        return this.stockStatus;
    }

    public final long getStoreId() {
        return this.storeId;
    }

    public final Boolean getStoreInvPurchaseAvailable() {
        return this.storeInvPurchaseAvailable;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final String getStoreTypeCode() {
        return this.storeTypeCode;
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

    public final String getWedCloseAt() {
        return this.wedCloseAt;
    }

    public final String getWedOpenAt() {
        return this.wedOpenAt;
    }

    public final boolean getWomenFlg() {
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
        int hashCode28 = Long.hashCode(this.storeId) * 31;
        String str = this.storeName;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = f.d(this.maternityFlag, f.d(this.babyFlag, f.d(this.kidsFlag, (hashCode28 + hashCode) * 31, 31), 31), 31);
        String str2 = this.g1ImsStoreId6;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        String str3 = this.lat;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str4 = this.lon;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str5 = this.storeTypeCode;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str6 = this.distance;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int d10 = f.d(this.menFlg, f.d(this.womenFlg, (i14 + hashCode6) * 31, 31), 31);
        StockStatus stockStatus = this.stockStatus;
        if (stockStatus == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = stockStatus.hashCode();
        }
        int i15 = (d10 + hashCode7) * 31;
        Boolean bool = this.storeInvPurchaseAvailable;
        if (bool == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str7 = this.businessStatusShortComment;
        if (str7 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str7.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        String str8 = this.irregularOpenTimeShortComment;
        if (str8 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str8.hashCode();
        }
        int i18 = (i17 + hashCode10) * 31;
        String str9 = this.monOpenAt;
        if (str9 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str9.hashCode();
        }
        int i19 = (i18 + hashCode11) * 31;
        String str10 = this.monCloseAt;
        if (str10 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str10.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        String str11 = this.tueOpenAt;
        if (str11 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str11.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        String str12 = this.tueCloseAt;
        if (str12 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str12.hashCode();
        }
        int i22 = (i21 + hashCode14) * 31;
        String str13 = this.wedOpenAt;
        if (str13 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str13.hashCode();
        }
        int i23 = (i22 + hashCode15) * 31;
        String str14 = this.wedCloseAt;
        if (str14 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str14.hashCode();
        }
        int i24 = (i23 + hashCode16) * 31;
        String str15 = this.thuOpenAt;
        if (str15 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str15.hashCode();
        }
        int i25 = (i24 + hashCode17) * 31;
        String str16 = this.thuCloseAt;
        if (str16 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str16.hashCode();
        }
        int i26 = (i25 + hashCode18) * 31;
        String str17 = this.friOpenAt;
        if (str17 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str17.hashCode();
        }
        int i27 = (i26 + hashCode19) * 31;
        String str18 = this.friCloseAt;
        if (str18 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str18.hashCode();
        }
        int i28 = (i27 + hashCode20) * 31;
        String str19 = this.satOpenAt;
        if (str19 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str19.hashCode();
        }
        int i29 = (i28 + hashCode21) * 31;
        String str20 = this.satCloseAt;
        if (str20 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str20.hashCode();
        }
        int i30 = (i29 + hashCode22) * 31;
        String str21 = this.sunOpenAt;
        if (str21 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str21.hashCode();
        }
        int i31 = (i30 + hashCode23) * 31;
        String str22 = this.sunCloseAt;
        if (str22 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str22.hashCode();
        }
        int i32 = (i31 + hashCode24) * 31;
        String str23 = this.businessStatusComment;
        if (str23 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = str23.hashCode();
        }
        int i33 = (i32 + hashCode25) * 31;
        String str24 = this.irregularOpenTimeComment;
        if (str24 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str24.hashCode();
        }
        int i34 = (i33 + hashCode26) * 31;
        Boolean bool2 = this.orderAndPickFlag;
        if (bool2 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = bool2.hashCode();
        }
        int i35 = (i34 + hashCode27) * 31;
        String str25 = this.businessStatus;
        if (str25 != null) {
            i10 = str25.hashCode();
        }
        return Boolean.hashCode(this.parkingFlag) + ((i35 + i10) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchStoreItem(storeId=");
        sb2.append(this.storeId);
        sb2.append(", storeName=");
        sb2.append(this.storeName);
        sb2.append(", kidsFlag=");
        sb2.append(this.kidsFlag);
        sb2.append(", babyFlag=");
        sb2.append(this.babyFlag);
        sb2.append(", maternityFlag=");
        sb2.append(this.maternityFlag);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.g1ImsStoreId6);
        sb2.append(", lat=");
        sb2.append(this.lat);
        sb2.append(", lon=");
        sb2.append(this.lon);
        sb2.append(", storeTypeCode=");
        sb2.append(this.storeTypeCode);
        sb2.append(", distance=");
        sb2.append(this.distance);
        sb2.append(", womenFlg=");
        sb2.append(this.womenFlg);
        sb2.append(", menFlg=");
        sb2.append(this.menFlg);
        sb2.append(", stockStatus=");
        sb2.append(this.stockStatus);
        sb2.append(", storeInvPurchaseAvailable=");
        sb2.append(this.storeInvPurchaseAvailable);
        sb2.append(", businessStatusShortComment=");
        sb2.append(this.businessStatusShortComment);
        sb2.append(", irregularOpenTimeShortComment=");
        sb2.append(this.irregularOpenTimeShortComment);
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
        sb2.append(", businessStatusComment=");
        sb2.append(this.businessStatusComment);
        sb2.append(", irregularOpenTimeComment=");
        sb2.append(this.irregularOpenTimeComment);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.orderAndPickFlag);
        sb2.append(", businessStatus=");
        sb2.append(this.businessStatus);
        sb2.append(", parkingFlag=");
        return f.l(sb2, this.parkingFlag, ')');
    }
}
