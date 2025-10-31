package com.fastretailing.data.cms.entity;

import java.io.Serializable;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsDestination.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsDestination implements Serializable {

    @b("destinationType")
    private final CmsDestinationType destinationType;

    @b(alternate = {"eventCategory"}, value = "analyticsEventCategory")
    private final String eventCategory;

    @b(alternate = {"eventLabel"}, value = "analyticsEventLabel")
    private final String eventLabel;

    @b("headerDescription")
    private final String headerDescription;

    @b("headerImageUrl")
    private final String headerImageUrl;

    @b("headerTitle")
    private final String headerTitle;

    @b("productId")
    private final String productId;

    @b("productIds")
    private final List<ProductIdPriceGroup> productIds;

    @b("targetKey")
    private final String targetKey;

    @b("url")
    private final String url;

    public CmsDestination() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
    }

    public static /* synthetic */ CmsDestination copy$default(CmsDestination cmsDestination, CmsDestinationType cmsDestinationType, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, int i10, Object obj) {
        CmsDestinationType cmsDestinationType2;
        String str9;
        String str10;
        String str11;
        String str12;
        List list2;
        String str13;
        String str14;
        String str15;
        String str16;
        if ((i10 & 1) != 0) {
            cmsDestinationType2 = cmsDestination.destinationType;
        } else {
            cmsDestinationType2 = cmsDestinationType;
        }
        if ((i10 & 2) != 0) {
            str9 = cmsDestination.headerTitle;
        } else {
            str9 = str;
        }
        if ((i10 & 4) != 0) {
            str10 = cmsDestination.headerImageUrl;
        } else {
            str10 = str2;
        }
        if ((i10 & 8) != 0) {
            str11 = cmsDestination.headerDescription;
        } else {
            str11 = str3;
        }
        if ((i10 & 16) != 0) {
            str12 = cmsDestination.targetKey;
        } else {
            str12 = str4;
        }
        if ((i10 & 32) != 0) {
            list2 = cmsDestination.productIds;
        } else {
            list2 = list;
        }
        if ((i10 & 64) != 0) {
            str13 = cmsDestination.url;
        } else {
            str13 = str5;
        }
        if ((i10 & 128) != 0) {
            str14 = cmsDestination.productId;
        } else {
            str14 = str6;
        }
        if ((i10 & 256) != 0) {
            str15 = cmsDestination.eventCategory;
        } else {
            str15 = str7;
        }
        if ((i10 & 512) != 0) {
            str16 = cmsDestination.eventLabel;
        } else {
            str16 = str8;
        }
        return cmsDestination.copy(cmsDestinationType2, str9, str10, str11, str12, list2, str13, str14, str15, str16);
    }

    public final CmsDestinationType component1() {
        return this.destinationType;
    }

    public final String component10() {
        return this.eventLabel;
    }

    public final String component2() {
        return this.headerTitle;
    }

    public final String component3() {
        return this.headerImageUrl;
    }

    public final String component4() {
        return this.headerDescription;
    }

    public final String component5() {
        return this.targetKey;
    }

    public final List<ProductIdPriceGroup> component6() {
        return this.productIds;
    }

    public final String component7() {
        return this.url;
    }

    public final String component8() {
        return this.productId;
    }

    public final String component9() {
        return this.eventCategory;
    }

    @NotNull
    public final CmsDestination copy(CmsDestinationType cmsDestinationType, String str, String str2, String str3, String str4, List<ProductIdPriceGroup> list, String str5, String str6, String str7, String str8) {
        return new CmsDestination(cmsDestinationType, str, str2, str3, str4, list, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsDestination)) {
            return false;
        }
        CmsDestination cmsDestination = (CmsDestination) obj;
        if (this.destinationType == cmsDestination.destinationType && Intrinsics.a(this.headerTitle, cmsDestination.headerTitle) && Intrinsics.a(this.headerImageUrl, cmsDestination.headerImageUrl) && Intrinsics.a(this.headerDescription, cmsDestination.headerDescription) && Intrinsics.a(this.targetKey, cmsDestination.targetKey) && Intrinsics.a(this.productIds, cmsDestination.productIds) && Intrinsics.a(this.url, cmsDestination.url) && Intrinsics.a(this.productId, cmsDestination.productId) && Intrinsics.a(this.eventCategory, cmsDestination.eventCategory) && Intrinsics.a(this.eventLabel, cmsDestination.eventLabel)) {
            return true;
        }
        return false;
    }

    public final CmsDestinationType getDestinationType() {
        return this.destinationType;
    }

    public final String getEventCategory() {
        return this.eventCategory;
    }

    public final String getEventLabel() {
        return this.eventLabel;
    }

    public final String getHeaderDescription() {
        return this.headerDescription;
    }

    public final String getHeaderImageUrl() {
        return this.headerImageUrl;
    }

    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final List<ProductIdPriceGroup> getProductIds() {
        return this.productIds;
    }

    public final String getTargetKey() {
        return this.targetKey;
    }

    public final String getUrl() {
        return this.url;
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
        CmsDestinationType cmsDestinationType = this.destinationType;
        int i10 = 0;
        if (cmsDestinationType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsDestinationType.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.headerTitle;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.headerImageUrl;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.headerDescription;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.targetKey;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<ProductIdPriceGroup> list = this.productIds;
        if (list == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.url;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str6 = this.productId;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str7 = this.eventCategory;
        if (str7 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str7.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str8 = this.eventLabel;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return i19 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsDestination(destinationType=");
        sb2.append(this.destinationType);
        sb2.append(", headerTitle=");
        sb2.append(this.headerTitle);
        sb2.append(", headerImageUrl=");
        sb2.append(this.headerImageUrl);
        sb2.append(", headerDescription=");
        sb2.append(this.headerDescription);
        sb2.append(", targetKey=");
        sb2.append(this.targetKey);
        sb2.append(", productIds=");
        sb2.append(this.productIds);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", productId=");
        sb2.append(this.productId);
        sb2.append(", eventCategory=");
        sb2.append(this.eventCategory);
        sb2.append(", eventLabel=");
        return androidx.activity.b.h(sb2, this.eventLabel, ')');
    }

    public CmsDestination(CmsDestinationType cmsDestinationType, String str, String str2, String str3, String str4, List<ProductIdPriceGroup> list, String str5, String str6, String str7, String str8) {
        this.destinationType = cmsDestinationType;
        this.headerTitle = str;
        this.headerImageUrl = str2;
        this.headerDescription = str3;
        this.targetKey = str4;
        this.productIds = list;
        this.url = str5;
        this.productId = str6;
        this.eventCategory = str7;
        this.eventLabel = str8;
    }

    public /* synthetic */ CmsDestination(CmsDestinationType cmsDestinationType, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : cmsDestinationType, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : list, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & 512) == 0 ? str8 : null);
    }
}
