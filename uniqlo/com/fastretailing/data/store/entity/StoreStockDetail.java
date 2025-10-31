package com.fastretailing.data.store.entity;

import a0.a;
import com.fastretailing.data.search.entity.StockStatus;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Store.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreStockDetail {

    @b("babyFlag")
    private final Boolean babyFlag;

    @b("businessStatus")
    private final String businessStatus;

    @b("businessStatusComment")
    private final String businessStatusComment;

    @b("distance")
    private final Double distance;

    @b("g1ImsStoreId6")
    private final String g1ImsStoreId6;

    @b("irregularOpenTimeComment")
    private final String irregularOpenTimeComment;

    @b("kidsFlag")
    private final Boolean kidsFlag;

    @b("maternityFlag")
    private final Boolean maternityFlag;

    @b("menFlag")
    private final Boolean menFlag;

    @b("orderAndPickFlag")
    private final Boolean orderAndPickFlag;

    @b("stockStatus")
    private final StockStatus stockStatus;

    @b("storeName")
    private final String storeName;

    @b("storeTypeCode")
    private final Integer storeTypeCode;

    @b("womenFlag")
    private final Boolean womenFlag;

    public StoreStockDetail(String str, String str2, String str3, String str4, Double d5, StockStatus stockStatus, Boolean bool, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Integer num) {
        this.g1ImsStoreId6 = str;
        this.storeName = str2;
        this.businessStatusComment = str3;
        this.irregularOpenTimeComment = str4;
        this.distance = d5;
        this.stockStatus = stockStatus;
        this.orderAndPickFlag = bool;
        this.businessStatus = str5;
        this.kidsFlag = bool2;
        this.babyFlag = bool3;
        this.maternityFlag = bool4;
        this.womenFlag = bool5;
        this.menFlag = bool6;
        this.storeTypeCode = num;
    }

    public static /* synthetic */ StoreStockDetail copy$default(StoreStockDetail storeStockDetail, String str, String str2, String str3, String str4, Double d5, StockStatus stockStatus, Boolean bool, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Integer num, int i10, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        Double d10;
        StockStatus stockStatus2;
        Boolean bool7;
        String str10;
        Boolean bool8;
        Boolean bool9;
        Boolean bool10;
        Boolean bool11;
        Boolean bool12;
        Integer num2;
        if ((i10 & 1) != 0) {
            str6 = storeStockDetail.g1ImsStoreId6;
        } else {
            str6 = str;
        }
        if ((i10 & 2) != 0) {
            str7 = storeStockDetail.storeName;
        } else {
            str7 = str2;
        }
        if ((i10 & 4) != 0) {
            str8 = storeStockDetail.businessStatusComment;
        } else {
            str8 = str3;
        }
        if ((i10 & 8) != 0) {
            str9 = storeStockDetail.irregularOpenTimeComment;
        } else {
            str9 = str4;
        }
        if ((i10 & 16) != 0) {
            d10 = storeStockDetail.distance;
        } else {
            d10 = d5;
        }
        if ((i10 & 32) != 0) {
            stockStatus2 = storeStockDetail.stockStatus;
        } else {
            stockStatus2 = stockStatus;
        }
        if ((i10 & 64) != 0) {
            bool7 = storeStockDetail.orderAndPickFlag;
        } else {
            bool7 = bool;
        }
        if ((i10 & 128) != 0) {
            str10 = storeStockDetail.businessStatus;
        } else {
            str10 = str5;
        }
        if ((i10 & 256) != 0) {
            bool8 = storeStockDetail.kidsFlag;
        } else {
            bool8 = bool2;
        }
        if ((i10 & 512) != 0) {
            bool9 = storeStockDetail.babyFlag;
        } else {
            bool9 = bool3;
        }
        if ((i10 & 1024) != 0) {
            bool10 = storeStockDetail.maternityFlag;
        } else {
            bool10 = bool4;
        }
        if ((i10 & 2048) != 0) {
            bool11 = storeStockDetail.womenFlag;
        } else {
            bool11 = bool5;
        }
        if ((i10 & 4096) != 0) {
            bool12 = storeStockDetail.menFlag;
        } else {
            bool12 = bool6;
        }
        if ((i10 & 8192) != 0) {
            num2 = storeStockDetail.storeTypeCode;
        } else {
            num2 = num;
        }
        return storeStockDetail.copy(str6, str7, str8, str9, d10, stockStatus2, bool7, str10, bool8, bool9, bool10, bool11, bool12, num2);
    }

    public final String component1() {
        return this.g1ImsStoreId6;
    }

    public final Boolean component10() {
        return this.babyFlag;
    }

    public final Boolean component11() {
        return this.maternityFlag;
    }

    public final Boolean component12() {
        return this.womenFlag;
    }

    public final Boolean component13() {
        return this.menFlag;
    }

    public final Integer component14() {
        return this.storeTypeCode;
    }

    public final String component2() {
        return this.storeName;
    }

    public final String component3() {
        return this.businessStatusComment;
    }

    public final String component4() {
        return this.irregularOpenTimeComment;
    }

    public final Double component5() {
        return this.distance;
    }

    public final StockStatus component6() {
        return this.stockStatus;
    }

    public final Boolean component7() {
        return this.orderAndPickFlag;
    }

    public final String component8() {
        return this.businessStatus;
    }

    public final Boolean component9() {
        return this.kidsFlag;
    }

    @NotNull
    public final StoreStockDetail copy(String str, String str2, String str3, String str4, Double d5, StockStatus stockStatus, Boolean bool, String str5, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Integer num) {
        return new StoreStockDetail(str, str2, str3, str4, d5, stockStatus, bool, str5, bool2, bool3, bool4, bool5, bool6, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreStockDetail)) {
            return false;
        }
        StoreStockDetail storeStockDetail = (StoreStockDetail) obj;
        if (Intrinsics.a(this.g1ImsStoreId6, storeStockDetail.g1ImsStoreId6) && Intrinsics.a(this.storeName, storeStockDetail.storeName) && Intrinsics.a(this.businessStatusComment, storeStockDetail.businessStatusComment) && Intrinsics.a(this.irregularOpenTimeComment, storeStockDetail.irregularOpenTimeComment) && Intrinsics.a(this.distance, storeStockDetail.distance) && this.stockStatus == storeStockDetail.stockStatus && Intrinsics.a(this.orderAndPickFlag, storeStockDetail.orderAndPickFlag) && Intrinsics.a(this.businessStatus, storeStockDetail.businessStatus) && Intrinsics.a(this.kidsFlag, storeStockDetail.kidsFlag) && Intrinsics.a(this.babyFlag, storeStockDetail.babyFlag) && Intrinsics.a(this.maternityFlag, storeStockDetail.maternityFlag) && Intrinsics.a(this.womenFlag, storeStockDetail.womenFlag) && Intrinsics.a(this.menFlag, storeStockDetail.menFlag) && Intrinsics.a(this.storeTypeCode, storeStockDetail.storeTypeCode)) {
            return true;
        }
        return false;
    }

    public final Boolean getBabyFlag() {
        return this.babyFlag;
    }

    public final String getBusinessStatus() {
        return this.businessStatus;
    }

    public final String getBusinessStatusComment() {
        return this.businessStatusComment;
    }

    public final Double getDistance() {
        return this.distance;
    }

    public final String getG1ImsStoreId6() {
        return this.g1ImsStoreId6;
    }

    public final String getIrregularOpenTimeComment() {
        return this.irregularOpenTimeComment;
    }

    public final Boolean getKidsFlag() {
        return this.kidsFlag;
    }

    public final Boolean getMaternityFlag() {
        return this.maternityFlag;
    }

    public final Boolean getMenFlag() {
        return this.menFlag;
    }

    public final Boolean getOrderAndPickFlag() {
        return this.orderAndPickFlag;
    }

    public final StockStatus getStockStatus() {
        return this.stockStatus;
    }

    public final String getStoreName() {
        return this.storeName;
    }

    public final Integer getStoreTypeCode() {
        return this.storeTypeCode;
    }

    public final Boolean getWomenFlag() {
        return this.womenFlag;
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
        String str = this.g1ImsStoreId6;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.storeName;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.businessStatusComment;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.irregularOpenTimeComment;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Double d5 = this.distance;
        if (d5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = d5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        StockStatus stockStatus = this.stockStatus;
        if (stockStatus == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = stockStatus.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool = this.orderAndPickFlag;
        if (bool == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = bool.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.businessStatus;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Boolean bool2 = this.kidsFlag;
        if (bool2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Boolean bool3 = this.babyFlag;
        if (bool3 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = bool3.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Boolean bool4 = this.maternityFlag;
        if (bool4 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = bool4.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Boolean bool5 = this.womenFlag;
        if (bool5 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = bool5.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Boolean bool6 = this.menFlag;
        if (bool6 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = bool6.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        Integer num = this.storeTypeCode;
        if (num != null) {
            i10 = num.hashCode();
        }
        return i23 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreStockDetail(g1ImsStoreId6=");
        sb2.append(this.g1ImsStoreId6);
        sb2.append(", storeName=");
        sb2.append(this.storeName);
        sb2.append(", businessStatusComment=");
        sb2.append(this.businessStatusComment);
        sb2.append(", irregularOpenTimeComment=");
        sb2.append(this.irregularOpenTimeComment);
        sb2.append(", distance=");
        sb2.append(this.distance);
        sb2.append(", stockStatus=");
        sb2.append(this.stockStatus);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.orderAndPickFlag);
        sb2.append(", businessStatus=");
        sb2.append(this.businessStatus);
        sb2.append(", kidsFlag=");
        sb2.append(this.kidsFlag);
        sb2.append(", babyFlag=");
        sb2.append(this.babyFlag);
        sb2.append(", maternityFlag=");
        sb2.append(this.maternityFlag);
        sb2.append(", womenFlag=");
        sb2.append(this.womenFlag);
        sb2.append(", menFlag=");
        sb2.append(this.menFlag);
        sb2.append(", storeTypeCode=");
        return a.m(sb2, this.storeTypeCode, ')');
    }
}
