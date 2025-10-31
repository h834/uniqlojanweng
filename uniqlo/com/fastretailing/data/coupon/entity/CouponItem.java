package com.fastretailing.data.coupon.entity;

import io.objectbox.annotation.Entity;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.s;

/* compiled from: CouponItem.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class CouponItem {

    @b("activeTime")
    private final Integer activeTime;

    @b("commentAvailableStores")
    private final String commentAvailableStores;

    @b("commentCaution")
    private final String commentCaution;

    @b("commentDetailedDescription")
    private final String commentDetailedDescription;

    @b("id")
    private final String couponId;

    @b("currency")
    private final String currency;

    @b("endTime")
    private final Long endTime;

    @b("environments")
    private final List<CouponEnvironment> environments;

    @b("image")
    private final CouponImageItem image;

    @b("inTest")
    private final Integer inTest;
    private final Boolean isSynced;

    @b("lowestPrice")
    private final Float lowestPrice;

    @b("maxUsagePerCustomer")
    private final CouponMaxUsagePerCustomer maxUsagePerCustomer;
    private final String memberCouponId;

    @b("name")
    private final String name;
    private final Boolean read;
    private long rowId;
    private final Boolean used;

    public CouponItem() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public static /* synthetic */ CouponItem copy$default(CouponItem couponItem, long j10, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l10, List list, CouponImageItem couponImageItem, Integer num2, Float f10, CouponMaxUsagePerCustomer couponMaxUsagePerCustomer, Boolean bool, Boolean bool2, Boolean bool3, String str7, int i10, Object obj) {
        return couponItem.copy((i10 & 1) != 0 ? couponItem.rowId : j10, (i10 & 2) != 0 ? couponItem.activeTime : num, (i10 & 4) != 0 ? couponItem.name : str, (i10 & 8) != 0 ? couponItem.couponId : str2, (i10 & 16) != 0 ? couponItem.commentAvailableStores : str3, (i10 & 32) != 0 ? couponItem.commentCaution : str4, (i10 & 64) != 0 ? couponItem.commentDetailedDescription : str5, (i10 & 128) != 0 ? couponItem.currency : str6, (i10 & 256) != 0 ? couponItem.endTime : l10, (i10 & 512) != 0 ? couponItem.environments : list, (i10 & 1024) != 0 ? couponItem.image : couponImageItem, (i10 & 2048) != 0 ? couponItem.inTest : num2, (i10 & 4096) != 0 ? couponItem.lowestPrice : f10, (i10 & 8192) != 0 ? couponItem.maxUsagePerCustomer : couponMaxUsagePerCustomer, (i10 & 16384) != 0 ? couponItem.read : bool, (i10 & 32768) != 0 ? couponItem.used : bool2, (i10 & 65536) != 0 ? couponItem.isSynced : bool3, (i10 & 131072) != 0 ? couponItem.memberCouponId : str7);
    }

    public static /* synthetic */ CouponItem mergeWith$default(CouponItem couponItem, CouponItem couponItem2, CouponUsageData couponUsageData, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            couponItem2 = null;
        }
        if ((i10 & 2) != 0) {
            couponUsageData = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return couponItem.mergeWith(couponItem2, couponUsageData, z10);
    }

    public final long component1() {
        return this.rowId;
    }

    public final List<CouponEnvironment> component10() {
        return this.environments;
    }

    public final CouponImageItem component11() {
        return this.image;
    }

    public final Integer component12() {
        return this.inTest;
    }

    public final Float component13() {
        return this.lowestPrice;
    }

    public final CouponMaxUsagePerCustomer component14() {
        return this.maxUsagePerCustomer;
    }

    public final Boolean component15() {
        return this.read;
    }

    public final Boolean component16() {
        return this.used;
    }

    public final Boolean component17() {
        return this.isSynced;
    }

    public final String component18() {
        return this.memberCouponId;
    }

    public final Integer component2() {
        return this.activeTime;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.couponId;
    }

    public final String component5() {
        return this.commentAvailableStores;
    }

    public final String component6() {
        return this.commentCaution;
    }

    public final String component7() {
        return this.commentDetailedDescription;
    }

    public final String component8() {
        return this.currency;
    }

    public final Long component9() {
        return this.endTime;
    }

    @NotNull
    public final CouponItem copy(long j10, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l10, List<? extends CouponEnvironment> list, CouponImageItem couponImageItem, Integer num2, Float f10, CouponMaxUsagePerCustomer couponMaxUsagePerCustomer, Boolean bool, Boolean bool2, Boolean bool3, String str7) {
        return new CouponItem(j10, num, str, str2, str3, str4, str5, str6, l10, list, couponImageItem, num2, f10, couponMaxUsagePerCustomer, bool, bool2, bool3, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponItem)) {
            return false;
        }
        CouponItem couponItem = (CouponItem) obj;
        if (this.rowId == couponItem.rowId && Intrinsics.a(this.activeTime, couponItem.activeTime) && Intrinsics.a(this.name, couponItem.name) && Intrinsics.a(this.couponId, couponItem.couponId) && Intrinsics.a(this.commentAvailableStores, couponItem.commentAvailableStores) && Intrinsics.a(this.commentCaution, couponItem.commentCaution) && Intrinsics.a(this.commentDetailedDescription, couponItem.commentDetailedDescription) && Intrinsics.a(this.currency, couponItem.currency) && Intrinsics.a(this.endTime, couponItem.endTime) && Intrinsics.a(this.environments, couponItem.environments) && Intrinsics.a(this.image, couponItem.image) && Intrinsics.a(this.inTest, couponItem.inTest) && Intrinsics.a(this.lowestPrice, couponItem.lowestPrice) && Intrinsics.a(this.maxUsagePerCustomer, couponItem.maxUsagePerCustomer) && Intrinsics.a(this.read, couponItem.read) && Intrinsics.a(this.used, couponItem.used) && Intrinsics.a(this.isSynced, couponItem.isSynced) && Intrinsics.a(this.memberCouponId, couponItem.memberCouponId)) {
            return true;
        }
        return false;
    }

    public final Integer getActiveTime() {
        return this.activeTime;
    }

    public final String getCommentAvailableStores() {
        return this.commentAvailableStores;
    }

    public final String getCommentCaution() {
        return this.commentCaution;
    }

    public final String getCommentDetailedDescription() {
        return this.commentDetailedDescription;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final List<CouponEnvironment> getEnvironments() {
        return this.environments;
    }

    public final CouponImageItem getImage() {
        return this.image;
    }

    public final Integer getInTest() {
        return this.inTest;
    }

    public final Float getLowestPrice() {
        return this.lowestPrice;
    }

    public final CouponMaxUsagePerCustomer getMaxUsagePerCustomer() {
        return this.maxUsagePerCustomer;
    }

    public final String getMemberCouponId() {
        return this.memberCouponId;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getRead() {
        return this.read;
    }

    public final long getRowId() {
        return this.rowId;
    }

    public final Boolean getUsed() {
        return this.used;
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
        int hashCode17 = Long.hashCode(this.rowId) * 31;
        Integer num = this.activeTime;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = (hashCode17 + hashCode) * 31;
        String str = this.name;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.couponId;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.commentAvailableStores;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.commentCaution;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.commentDetailedDescription;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str6 = this.currency;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Long l10 = this.endTime;
        if (l10 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = l10.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        List<CouponEnvironment> list = this.environments;
        if (list == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        CouponImageItem couponImageItem = this.image;
        if (couponImageItem == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = couponImageItem.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Integer num2 = this.inTest;
        if (num2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num2.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Float f10 = this.lowestPrice;
        if (f10 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = f10.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        CouponMaxUsagePerCustomer couponMaxUsagePerCustomer = this.maxUsagePerCustomer;
        if (couponMaxUsagePerCustomer == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = couponMaxUsagePerCustomer.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        Boolean bool = this.read;
        if (bool == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = bool.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Boolean bool2 = this.used;
        if (bool2 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = bool2.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Boolean bool3 = this.isSynced;
        if (bool3 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = bool3.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str7 = this.memberCouponId;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i26 + i10;
    }

    public final Boolean isSynced() {
        return this.isSynced;
    }

    @NotNull
    public final CouponItem mergeWith(CouponItem couponItem, CouponUsageData couponUsageData, boolean z10) {
        boolean z11;
        CouponItem couponItem2;
        int i10;
        int i11;
        boolean z12;
        Integer count;
        Integer useCnt;
        CouponMaxUsagePerCustomer couponMaxUsagePerCustomer = this.maxUsagePerCustomer;
        boolean z13 = false;
        if (couponMaxUsagePerCustomer != null) {
            z11 = Intrinsics.a(couponMaxUsagePerCustomer.getInfinite(), Boolean.TRUE);
        } else {
            z11 = false;
        }
        if (z11) {
            if (couponItem != null) {
                long j10 = couponItem.rowId;
                String str = couponItem.memberCouponId;
                if (str == null) {
                    str = this.memberCouponId;
                }
                CouponItem copy$default = copy$default(this, j10, null, null, null, null, null, null, null, null, null, null, null, null, null, couponItem.read, Boolean.FALSE, couponItem.isSynced, str, 16382, null);
                if (copy$default != null) {
                    return copy$default;
                }
            }
            return copy$default(this, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, null, 229375, null);
        }
        if (z10) {
            if (couponItem != null) {
                long j11 = couponItem.rowId;
                String str2 = couponItem.memberCouponId;
                if (str2 == null) {
                    str2 = this.memberCouponId;
                }
                CouponItem copy$default2 = copy$default(this, j11, null, null, null, null, null, null, null, null, null, null, null, null, null, couponItem.read, null, couponItem.isSynced, str2, 49150, null);
                if (copy$default2 != null) {
                    return copy$default2;
                }
            }
            return copy$default(this, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
        }
        if (couponUsageData != null && (useCnt = couponUsageData.getUseCnt()) != null) {
            i10 = useCnt.intValue();
            couponItem2 = this;
        } else {
            couponItem2 = this;
            i10 = 0;
        }
        CouponMaxUsagePerCustomer couponMaxUsagePerCustomer2 = couponItem2.maxUsagePerCustomer;
        if (couponMaxUsagePerCustomer2 != null && (count = couponMaxUsagePerCustomer2.getCount()) != null) {
            i11 = count.intValue();
        } else {
            i11 = 0;
        }
        if (couponItem != null) {
            z12 = Intrinsics.a(couponItem.isSynced, Boolean.FALSE);
        } else {
            z12 = false;
        }
        Integer h = s.h(Boolean.valueOf(z12));
        Intrinsics.c(h);
        if (h.intValue() + i10 >= i11) {
            z13 = true;
        }
        boolean z14 = z13;
        if (couponItem != null) {
            long j12 = couponItem.rowId;
            String str3 = couponItem.memberCouponId;
            if (str3 == null) {
                str3 = couponItem2.memberCouponId;
            }
            CouponItem copy$default3 = copy$default(this, j12, null, null, null, null, null, null, null, null, null, null, null, null, null, couponItem.read, Boolean.valueOf(z14), couponItem.isSynced, str3, 16382, null);
            if (copy$default3 != null) {
                return copy$default3;
            }
        }
        return copy$default(this, 0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.valueOf(z14), null, null, 229375, null);
    }

    public final void setRowId(long j10) {
        this.rowId = j10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponItem(rowId=");
        sb2.append(this.rowId);
        sb2.append(", activeTime=");
        sb2.append(this.activeTime);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", couponId=");
        sb2.append(this.couponId);
        sb2.append(", commentAvailableStores=");
        sb2.append(this.commentAvailableStores);
        sb2.append(", commentCaution=");
        sb2.append(this.commentCaution);
        sb2.append(", commentDetailedDescription=");
        sb2.append(this.commentDetailedDescription);
        sb2.append(", currency=");
        sb2.append(this.currency);
        sb2.append(", endTime=");
        sb2.append(this.endTime);
        sb2.append(", environments=");
        sb2.append(this.environments);
        sb2.append(", image=");
        sb2.append(this.image);
        sb2.append(", inTest=");
        sb2.append(this.inTest);
        sb2.append(", lowestPrice=");
        sb2.append(this.lowestPrice);
        sb2.append(", maxUsagePerCustomer=");
        sb2.append(this.maxUsagePerCustomer);
        sb2.append(", read=");
        sb2.append(this.read);
        sb2.append(", used=");
        sb2.append(this.used);
        sb2.append(", isSynced=");
        sb2.append(this.isSynced);
        sb2.append(", memberCouponId=");
        return androidx.activity.b.h(sb2, this.memberCouponId, ')');
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CouponItem(long j10, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l10, List<? extends CouponEnvironment> list, CouponImageItem couponImageItem, Integer num2, Float f10, CouponMaxUsagePerCustomer couponMaxUsagePerCustomer, Boolean bool, Boolean bool2, Boolean bool3, String str7) {
        this.rowId = j10;
        this.activeTime = num;
        this.name = str;
        this.couponId = str2;
        this.commentAvailableStores = str3;
        this.commentCaution = str4;
        this.commentDetailedDescription = str5;
        this.currency = str6;
        this.endTime = l10;
        this.environments = list;
        this.image = couponImageItem;
        this.inTest = num2;
        this.lowestPrice = f10;
        this.maxUsagePerCustomer = couponMaxUsagePerCustomer;
        this.read = bool;
        this.used = bool2;
        this.isSynced = bool3;
        this.memberCouponId = str7;
    }

    public /* synthetic */ CouponItem(long j10, Integer num, String str, String str2, String str3, String str4, String str5, String str6, Long l10, List list, CouponImageItem couponImageItem, Integer num2, Float f10, CouponMaxUsagePerCustomer couponMaxUsagePerCustomer, Boolean bool, Boolean bool2, Boolean bool3, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : l10, (i10 & 512) != 0 ? null : list, (i10 & 1024) != 0 ? null : couponImageItem, (i10 & 2048) != 0 ? null : num2, (i10 & 4096) != 0 ? null : f10, (i10 & 8192) != 0 ? null : couponMaxUsagePerCustomer, (i10 & 16384) != 0 ? null : bool, (i10 & 32768) != 0 ? null : bool2, (i10 & 65536) != 0 ? null : bool3, (i10 & 131072) != 0 ? null : str7);
    }
}
