package com.fastretailing.data.cms.entity;

import a0.a;
import a2.p;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoBodySpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoBodySpa {

    @b("_type")
    @NotNull
    private final String _type;

    @b("categoryContainer")
    private final List<CmsInfoContentSpa> categoryContainer;

    @b("categoryId")
    @NotNull
    private final String categoryId;

    @b("children")
    @NotNull
    private final List<CmsInfoChildren> children;

    @b("content")
    private final List<CmsInfoContentSpa> content;

    @b("contentsType")
    @NotNull
    private final String contentsType;

    @b("floatingTickers")
    private final List<FloatingTicker> floatingTickers;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("gender")
    @NotNull
    private final String gender;

    @b("heading")
    @NotNull
    private final String heading;

    @b("headingType")
    @NotNull
    private final String headingType;

    @b("isArea")
    @NotNull
    private final String isArea;

    @b("isDiscountFilter")
    private final Boolean isDiscountFilter;

    @b("isLimitedOffer")
    private final Boolean isLimitedOfferFilter;

    @b("isNew")
    private final Boolean isNewFilter;

    @b("items")
    private final List<CmsInfoContentSpa> items;

    @b("linksContainer")
    private final List<CmsInfoContentSpa> linksContainer;

    @b("pageType")
    @NotNull
    private final String pageType;

    @b("platform")
    @NotNull
    private final String platform;

    @b("productIds")
    private final CmsProductId productIds;

    @b("scheme")
    @NotNull
    private final String scheme;

    @b("schemeForRecoPF")
    @NotNull
    private final String schemeForRecoPF;

    @b("spaces")
    private final CmsSpaces spaces;

    @b("target")
    private final String target;

    @b("type")
    @NotNull
    private final String type;

    @b("url")
    private final String url;

    public CmsInfoBodySpa(@NotNull String _type, @NotNull String type, CmsSpaces cmsSpaces, List<CmsInfoContentSpa> list, List<FloatingTicker> list2, List<CmsInfoContentSpa> list3, @NotNull List<CmsInfoChildren> children, List<CmsInfoContentSpa> list4, List<CmsInfoContentSpa> list5, String str, CmsProductId cmsProductId, String str2, String str3, String str4, @NotNull String categoryId, @NotNull String contentsType, @NotNull String gender, @NotNull String heading, @NotNull String headingType, @NotNull String isArea, Boolean bool, Boolean bool2, Boolean bool3, @NotNull String pageType, @NotNull String platform, @NotNull String scheme, @NotNull String schemeForRecoPF) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(contentsType, "contentsType");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(headingType, "headingType");
        Intrinsics.checkNotNullParameter(isArea, "isArea");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(schemeForRecoPF, "schemeForRecoPF");
        this._type = _type;
        this.type = type;
        this.spaces = cmsSpaces;
        this.content = list;
        this.floatingTickers = list2;
        this.items = list3;
        this.children = children;
        this.categoryContainer = list4;
        this.linksContainer = list5;
        this.url = str;
        this.productIds = cmsProductId;
        this.gaCategory = str2;
        this.gaLabel = str3;
        this.target = str4;
        this.categoryId = categoryId;
        this.contentsType = contentsType;
        this.gender = gender;
        this.heading = heading;
        this.headingType = headingType;
        this.isArea = isArea;
        this.isDiscountFilter = bool;
        this.isLimitedOfferFilter = bool2;
        this.isNewFilter = bool3;
        this.pageType = pageType;
        this.platform = platform;
        this.scheme = scheme;
        this.schemeForRecoPF = schemeForRecoPF;
    }

    @NotNull
    public final String component1() {
        return this._type;
    }

    public final String component10() {
        return this.url;
    }

    public final CmsProductId component11() {
        return this.productIds;
    }

    public final String component12() {
        return this.gaCategory;
    }

    public final String component13() {
        return this.gaLabel;
    }

    public final String component14() {
        return this.target;
    }

    @NotNull
    public final String component15() {
        return this.categoryId;
    }

    @NotNull
    public final String component16() {
        return this.contentsType;
    }

    @NotNull
    public final String component17() {
        return this.gender;
    }

    @NotNull
    public final String component18() {
        return this.heading;
    }

    @NotNull
    public final String component19() {
        return this.headingType;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final String component20() {
        return this.isArea;
    }

    public final Boolean component21() {
        return this.isDiscountFilter;
    }

    public final Boolean component22() {
        return this.isLimitedOfferFilter;
    }

    public final Boolean component23() {
        return this.isNewFilter;
    }

    @NotNull
    public final String component24() {
        return this.pageType;
    }

    @NotNull
    public final String component25() {
        return this.platform;
    }

    @NotNull
    public final String component26() {
        return this.scheme;
    }

    @NotNull
    public final String component27() {
        return this.schemeForRecoPF;
    }

    public final CmsSpaces component3() {
        return this.spaces;
    }

    public final List<CmsInfoContentSpa> component4() {
        return this.content;
    }

    public final List<FloatingTicker> component5() {
        return this.floatingTickers;
    }

    public final List<CmsInfoContentSpa> component6() {
        return this.items;
    }

    @NotNull
    public final List<CmsInfoChildren> component7() {
        return this.children;
    }

    public final List<CmsInfoContentSpa> component8() {
        return this.categoryContainer;
    }

    public final List<CmsInfoContentSpa> component9() {
        return this.linksContainer;
    }

    @NotNull
    public final CmsInfoBodySpa copy(@NotNull String _type, @NotNull String type, CmsSpaces cmsSpaces, List<CmsInfoContentSpa> list, List<FloatingTicker> list2, List<CmsInfoContentSpa> list3, @NotNull List<CmsInfoChildren> children, List<CmsInfoContentSpa> list4, List<CmsInfoContentSpa> list5, String str, CmsProductId cmsProductId, String str2, String str3, String str4, @NotNull String categoryId, @NotNull String contentsType, @NotNull String gender, @NotNull String heading, @NotNull String headingType, @NotNull String isArea, Boolean bool, Boolean bool2, Boolean bool3, @NotNull String pageType, @NotNull String platform, @NotNull String scheme, @NotNull String schemeForRecoPF) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(contentsType, "contentsType");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(headingType, "headingType");
        Intrinsics.checkNotNullParameter(isArea, "isArea");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(schemeForRecoPF, "schemeForRecoPF");
        return new CmsInfoBodySpa(_type, type, cmsSpaces, list, list2, list3, children, list4, list5, str, cmsProductId, str2, str3, str4, categoryId, contentsType, gender, heading, headingType, isArea, bool, bool2, bool3, pageType, platform, scheme, schemeForRecoPF);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoBodySpa)) {
            return false;
        }
        CmsInfoBodySpa cmsInfoBodySpa = (CmsInfoBodySpa) obj;
        if (Intrinsics.a(this._type, cmsInfoBodySpa._type) && Intrinsics.a(this.type, cmsInfoBodySpa.type) && this.spaces == cmsInfoBodySpa.spaces && Intrinsics.a(this.content, cmsInfoBodySpa.content) && Intrinsics.a(this.floatingTickers, cmsInfoBodySpa.floatingTickers) && Intrinsics.a(this.items, cmsInfoBodySpa.items) && Intrinsics.a(this.children, cmsInfoBodySpa.children) && Intrinsics.a(this.categoryContainer, cmsInfoBodySpa.categoryContainer) && Intrinsics.a(this.linksContainer, cmsInfoBodySpa.linksContainer) && Intrinsics.a(this.url, cmsInfoBodySpa.url) && Intrinsics.a(this.productIds, cmsInfoBodySpa.productIds) && Intrinsics.a(this.gaCategory, cmsInfoBodySpa.gaCategory) && Intrinsics.a(this.gaLabel, cmsInfoBodySpa.gaLabel) && Intrinsics.a(this.target, cmsInfoBodySpa.target) && Intrinsics.a(this.categoryId, cmsInfoBodySpa.categoryId) && Intrinsics.a(this.contentsType, cmsInfoBodySpa.contentsType) && Intrinsics.a(this.gender, cmsInfoBodySpa.gender) && Intrinsics.a(this.heading, cmsInfoBodySpa.heading) && Intrinsics.a(this.headingType, cmsInfoBodySpa.headingType) && Intrinsics.a(this.isArea, cmsInfoBodySpa.isArea) && Intrinsics.a(this.isDiscountFilter, cmsInfoBodySpa.isDiscountFilter) && Intrinsics.a(this.isLimitedOfferFilter, cmsInfoBodySpa.isLimitedOfferFilter) && Intrinsics.a(this.isNewFilter, cmsInfoBodySpa.isNewFilter) && Intrinsics.a(this.pageType, cmsInfoBodySpa.pageType) && Intrinsics.a(this.platform, cmsInfoBodySpa.platform) && Intrinsics.a(this.scheme, cmsInfoBodySpa.scheme) && Intrinsics.a(this.schemeForRecoPF, cmsInfoBodySpa.schemeForRecoPF)) {
            return true;
        }
        return false;
    }

    public final List<CmsInfoContentSpa> getCategoryContainer() {
        return this.categoryContainer;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final List<CmsInfoChildren> getChildren() {
        return this.children;
    }

    public final List<CmsInfoContentSpa> getContent() {
        return this.content;
    }

    @NotNull
    public final String getContentsType() {
        return this.contentsType;
    }

    public final List<FloatingTicker> getFloatingTickers() {
        return this.floatingTickers;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    @NotNull
    public final String getGender() {
        return this.gender;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    public final String getHeadingType() {
        return this.headingType;
    }

    public final List<CmsInfoContentSpa> getItems() {
        return this.items;
    }

    public final List<CmsInfoContentSpa> getLinksContainer() {
        return this.linksContainer;
    }

    @NotNull
    public final String getPageType() {
        return this.pageType;
    }

    @NotNull
    public final String getPlatform() {
        return this.platform;
    }

    public final CmsProductId getProductIds() {
        return this.productIds;
    }

    @NotNull
    public final String getScheme() {
        return this.scheme;
    }

    @NotNull
    public final String getSchemeForRecoPF() {
        return this.schemeForRecoPF;
    }

    public final CmsSpaces getSpaces() {
        return this.spaces;
    }

    public final String getTarget() {
        return this.target;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String get_type() {
        return this._type;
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
        int d5 = a.d(this.type, this._type.hashCode() * 31, 31);
        CmsSpaces cmsSpaces = this.spaces;
        int i10 = 0;
        if (cmsSpaces == null) {
            hashCode = 0;
        } else {
            hashCode = cmsSpaces.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        List<CmsInfoContentSpa> list = this.content;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<FloatingTicker> list2 = this.floatingTickers;
        if (list2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<CmsInfoContentSpa> list3 = this.items;
        if (list3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list3.hashCode();
        }
        int c10 = p.c(this.children, (i13 + hashCode4) * 31, 31);
        List<CmsInfoContentSpa> list4 = this.categoryContainer;
        if (list4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list4.hashCode();
        }
        int i14 = (c10 + hashCode5) * 31;
        List<CmsInfoContentSpa> list5 = this.linksContainer;
        if (list5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list5.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        String str = this.url;
        if (str == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        CmsProductId cmsProductId = this.productIds;
        if (cmsProductId == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = cmsProductId.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        String str2 = this.gaCategory;
        if (str2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str2.hashCode();
        }
        int i18 = (i17 + hashCode9) * 31;
        String str3 = this.gaLabel;
        if (str3 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str3.hashCode();
        }
        int i19 = (i18 + hashCode10) * 31;
        String str4 = this.target;
        if (str4 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str4.hashCode();
        }
        int d10 = a.d(this.isArea, a.d(this.headingType, a.d(this.heading, a.d(this.gender, a.d(this.contentsType, a.d(this.categoryId, (i19 + hashCode11) * 31, 31), 31), 31), 31), 31), 31);
        Boolean bool = this.isDiscountFilter;
        if (bool == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = bool.hashCode();
        }
        int i20 = (d10 + hashCode12) * 31;
        Boolean bool2 = this.isLimitedOfferFilter;
        if (bool2 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = bool2.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        Boolean bool3 = this.isNewFilter;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return this.schemeForRecoPF.hashCode() + a.d(this.scheme, a.d(this.platform, a.d(this.pageType, (i21 + i10) * 31, 31), 31), 31);
    }

    @NotNull
    public final String isArea() {
        return this.isArea;
    }

    public final Boolean isDiscountFilter() {
        return this.isDiscountFilter;
    }

    public final Boolean isLimitedOfferFilter() {
        return this.isLimitedOfferFilter;
    }

    public final Boolean isNewFilter() {
        return this.isNewFilter;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoBodySpa(_type=");
        sb2.append(this._type);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", spaces=");
        sb2.append(this.spaces);
        sb2.append(", content=");
        sb2.append(this.content);
        sb2.append(", floatingTickers=");
        sb2.append(this.floatingTickers);
        sb2.append(", items=");
        sb2.append(this.items);
        sb2.append(", children=");
        sb2.append(this.children);
        sb2.append(", categoryContainer=");
        sb2.append(this.categoryContainer);
        sb2.append(", linksContainer=");
        sb2.append(this.linksContainer);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", productIds=");
        sb2.append(this.productIds);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", contentsType=");
        sb2.append(this.contentsType);
        sb2.append(", gender=");
        sb2.append(this.gender);
        sb2.append(", heading=");
        sb2.append(this.heading);
        sb2.append(", headingType=");
        sb2.append(this.headingType);
        sb2.append(", isArea=");
        sb2.append(this.isArea);
        sb2.append(", isDiscountFilter=");
        sb2.append(this.isDiscountFilter);
        sb2.append(", isLimitedOfferFilter=");
        sb2.append(this.isLimitedOfferFilter);
        sb2.append(", isNewFilter=");
        sb2.append(this.isNewFilter);
        sb2.append(", pageType=");
        sb2.append(this.pageType);
        sb2.append(", platform=");
        sb2.append(this.platform);
        sb2.append(", scheme=");
        sb2.append(this.scheme);
        sb2.append(", schemeForRecoPF=");
        return androidx.activity.b.h(sb2, this.schemeForRecoPF, ')');
    }
}
