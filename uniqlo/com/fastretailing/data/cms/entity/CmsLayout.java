package com.fastretailing.data.cms.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsLayout.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsLayout {

    @b("_type")
    private final String _type;

    @b("alignment")
    private final String alignment;

    @b("altText")
    private final String altText;

    @b("buttonLabel")
    private final String buttonLabel;

    @b("categoryFilter")
    private final String categoryFilter;

    @b("categoryId")
    private final String categoryId;

    @b("categoryText")
    private final String categoryText;

    @b("color")
    private final String color;

    @b("contentsType")
    private final String contentsType;

    @b("copyrightText")
    private final String copyrightText;

    @b("copyrightTextColor")
    private final String copyrightTextColor;

    @b("description")
    private final String description;

    @b("disable")
    private final Boolean disable;

    @b("dualPriceOriginal")
    private final String dualPriceOriginal;

    @b("dualPriceOriginalAlignment")
    private final String dualPriceOriginalAlignment;

    @b("dualPriceOriginalTextColor")
    private final String dualPriceOriginalTextColor;

    @b("favoriteButtonHidden")
    private final Boolean favoriteButtonHidden;

    @b("flagColor")
    private final String flagColor;

    @b("flagName")
    private final String flagName;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("gender")
    private final String gender;

    @b("headerType")
    private final String headerType;

    @b("heading")
    private final String heading;

    @b("headingType")
    private final String headingType;

    @b("height")
    private final Integer height;

    @b("imageSize")
    private final String imageSize;

    @b("imageUrl")
    private final String imageUrl;

    @b("isArea")
    private final Boolean isArea;

    @b("isDiscountFilter")
    private final Boolean isDiscountFilter;

    @b("isLimitedOfferFilter")
    private final Boolean isLimitedOfferFilter;

    @b("isNew")
    private final Boolean isNewFilter;

    @b("isPriceBorder")
    private final Boolean isPriceBorder;

    @b("isTemperature")
    private final Boolean isTemperature;

    @b("label")
    private final String label;

    @b("layout")
    private final String layout;

    @b("logoImage")
    private final List<ImageVideoLayout> logoImage;

    @b("loop")
    private final Boolean loop;

    @b("margins")
    private final String margins;

    @b("modelName")
    private final String modelName;

    @b("modelNameColor")
    private final String modelNameColor;

    @b("pageType")
    private final String pageType;

    @b("platform")
    private final String platform;

    @b("price")
    private final String price;

    @b("priceColor")
    private final String priceColor;

    @b("productName")
    private final String productName;

    @b("scheme")
    private final String scheme;

    @b("schemeForRecoPF")
    private final String schemeForRecoPF;

    @b("targetKey")
    private final String targetKey;

    @b("text")
    private final String text;

    @b("title")
    private final String title;

    @b("titleColor")
    private final String titleColor;

    @b("type")
    private final String type;

    @b("uppercase")
    private final Boolean uppercase;

    @b("videoUrl")
    private final String videoUrl;

    @b("width")
    private final Integer width;

    public CmsLayout(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, String str14, String str15, Boolean bool3, Integer num, Integer num2, String str16, Boolean bool4, String str17, String str18, String str19, String str20, String str21, List<ImageVideoLayout> list, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, String str43) {
        this.imageUrl = str;
        this.title = str2;
        this.text = str3;
        this.description = str4;
        this.targetKey = str5;
        this.scheme = str6;
        this.price = str7;
        this.priceColor = str8;
        this.flagName = str9;
        this.flagColor = str10;
        this.titleColor = str11;
        this.headerType = str12;
        this.label = str13;
        this.disable = bool;
        this.favoriteButtonHidden = bool2;
        this.videoUrl = str14;
        this.altText = str15;
        this.loop = bool3;
        this.width = num;
        this.height = num2;
        this.imageSize = str16;
        this.uppercase = bool4;
        this.alignment = str17;
        this.margins = str18;
        this.type = str19;
        this.buttonLabel = str20;
        this.layout = str21;
        this.logoImage = list;
        this.color = str22;
        this.productName = str23;
        this.modelName = str24;
        this.categoryText = str25;
        this.modelNameColor = str26;
        this.copyrightText = str27;
        this.copyrightTextColor = str28;
        this.dualPriceOriginal = str29;
        this.dualPriceOriginalTextColor = str30;
        this.gaCategory = str31;
        this.gaLabel = str32;
        this._type = str33;
        this.heading = str34;
        this.pageType = str35;
        this.headingType = str36;
        this.gender = str37;
        this.contentsType = str38;
        this.categoryId = str39;
        this.platform = str40;
        this.schemeForRecoPF = str41;
        this.categoryFilter = str42;
        this.isArea = bool5;
        this.isNewFilter = bool6;
        this.isLimitedOfferFilter = bool7;
        this.isDiscountFilter = bool8;
        this.isTemperature = bool9;
        this.isPriceBorder = bool10;
        this.dualPriceOriginalAlignment = str43;
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final String component10() {
        return this.flagColor;
    }

    public final String component11() {
        return this.titleColor;
    }

    public final String component12() {
        return this.headerType;
    }

    public final String component13() {
        return this.label;
    }

    public final Boolean component14() {
        return this.disable;
    }

    public final Boolean component15() {
        return this.favoriteButtonHidden;
    }

    public final String component16() {
        return this.videoUrl;
    }

    public final String component17() {
        return this.altText;
    }

    public final Boolean component18() {
        return this.loop;
    }

    public final Integer component19() {
        return this.width;
    }

    public final String component2() {
        return this.title;
    }

    public final Integer component20() {
        return this.height;
    }

    public final String component21() {
        return this.imageSize;
    }

    public final Boolean component22() {
        return this.uppercase;
    }

    public final String component23() {
        return this.alignment;
    }

    public final String component24() {
        return this.margins;
    }

    public final String component25() {
        return this.type;
    }

    public final String component26() {
        return this.buttonLabel;
    }

    public final String component27() {
        return this.layout;
    }

    public final List<ImageVideoLayout> component28() {
        return this.logoImage;
    }

    public final String component29() {
        return this.color;
    }

    public final String component3() {
        return this.text;
    }

    public final String component30() {
        return this.productName;
    }

    public final String component31() {
        return this.modelName;
    }

    public final String component32() {
        return this.categoryText;
    }

    public final String component33() {
        return this.modelNameColor;
    }

    public final String component34() {
        return this.copyrightText;
    }

    public final String component35() {
        return this.copyrightTextColor;
    }

    public final String component36() {
        return this.dualPriceOriginal;
    }

    public final String component37() {
        return this.dualPriceOriginalTextColor;
    }

    public final String component38() {
        return this.gaCategory;
    }

    public final String component39() {
        return this.gaLabel;
    }

    public final String component4() {
        return this.description;
    }

    public final String component40() {
        return this._type;
    }

    public final String component41() {
        return this.heading;
    }

    public final String component42() {
        return this.pageType;
    }

    public final String component43() {
        return this.headingType;
    }

    public final String component44() {
        return this.gender;
    }

    public final String component45() {
        return this.contentsType;
    }

    public final String component46() {
        return this.categoryId;
    }

    public final String component47() {
        return this.platform;
    }

    public final String component48() {
        return this.schemeForRecoPF;
    }

    public final String component49() {
        return this.categoryFilter;
    }

    public final String component5() {
        return this.targetKey;
    }

    public final Boolean component50() {
        return this.isArea;
    }

    public final Boolean component51() {
        return this.isNewFilter;
    }

    public final Boolean component52() {
        return this.isLimitedOfferFilter;
    }

    public final Boolean component53() {
        return this.isDiscountFilter;
    }

    public final Boolean component54() {
        return this.isTemperature;
    }

    public final Boolean component55() {
        return this.isPriceBorder;
    }

    public final String component56() {
        return this.dualPriceOriginalAlignment;
    }

    public final String component6() {
        return this.scheme;
    }

    public final String component7() {
        return this.price;
    }

    public final String component8() {
        return this.priceColor;
    }

    public final String component9() {
        return this.flagName;
    }

    @NotNull
    public final CmsLayout copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, String str14, String str15, Boolean bool3, Integer num, Integer num2, String str16, Boolean bool4, String str17, String str18, String str19, String str20, String str21, List<ImageVideoLayout> list, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, String str43) {
        return new CmsLayout(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, bool, bool2, str14, str15, bool3, num, num2, str16, bool4, str17, str18, str19, str20, str21, list, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, bool5, bool6, bool7, bool8, bool9, bool10, str43);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsLayout)) {
            return false;
        }
        CmsLayout cmsLayout = (CmsLayout) obj;
        if (Intrinsics.a(this.imageUrl, cmsLayout.imageUrl) && Intrinsics.a(this.title, cmsLayout.title) && Intrinsics.a(this.text, cmsLayout.text) && Intrinsics.a(this.description, cmsLayout.description) && Intrinsics.a(this.targetKey, cmsLayout.targetKey) && Intrinsics.a(this.scheme, cmsLayout.scheme) && Intrinsics.a(this.price, cmsLayout.price) && Intrinsics.a(this.priceColor, cmsLayout.priceColor) && Intrinsics.a(this.flagName, cmsLayout.flagName) && Intrinsics.a(this.flagColor, cmsLayout.flagColor) && Intrinsics.a(this.titleColor, cmsLayout.titleColor) && Intrinsics.a(this.headerType, cmsLayout.headerType) && Intrinsics.a(this.label, cmsLayout.label) && Intrinsics.a(this.disable, cmsLayout.disable) && Intrinsics.a(this.favoriteButtonHidden, cmsLayout.favoriteButtonHidden) && Intrinsics.a(this.videoUrl, cmsLayout.videoUrl) && Intrinsics.a(this.altText, cmsLayout.altText) && Intrinsics.a(this.loop, cmsLayout.loop) && Intrinsics.a(this.width, cmsLayout.width) && Intrinsics.a(this.height, cmsLayout.height) && Intrinsics.a(this.imageSize, cmsLayout.imageSize) && Intrinsics.a(this.uppercase, cmsLayout.uppercase) && Intrinsics.a(this.alignment, cmsLayout.alignment) && Intrinsics.a(this.margins, cmsLayout.margins) && Intrinsics.a(this.type, cmsLayout.type) && Intrinsics.a(this.buttonLabel, cmsLayout.buttonLabel) && Intrinsics.a(this.layout, cmsLayout.layout) && Intrinsics.a(this.logoImage, cmsLayout.logoImage) && Intrinsics.a(this.color, cmsLayout.color) && Intrinsics.a(this.productName, cmsLayout.productName) && Intrinsics.a(this.modelName, cmsLayout.modelName) && Intrinsics.a(this.categoryText, cmsLayout.categoryText) && Intrinsics.a(this.modelNameColor, cmsLayout.modelNameColor) && Intrinsics.a(this.copyrightText, cmsLayout.copyrightText) && Intrinsics.a(this.copyrightTextColor, cmsLayout.copyrightTextColor) && Intrinsics.a(this.dualPriceOriginal, cmsLayout.dualPriceOriginal) && Intrinsics.a(this.dualPriceOriginalTextColor, cmsLayout.dualPriceOriginalTextColor) && Intrinsics.a(this.gaCategory, cmsLayout.gaCategory) && Intrinsics.a(this.gaLabel, cmsLayout.gaLabel) && Intrinsics.a(this._type, cmsLayout._type) && Intrinsics.a(this.heading, cmsLayout.heading) && Intrinsics.a(this.pageType, cmsLayout.pageType) && Intrinsics.a(this.headingType, cmsLayout.headingType) && Intrinsics.a(this.gender, cmsLayout.gender) && Intrinsics.a(this.contentsType, cmsLayout.contentsType) && Intrinsics.a(this.categoryId, cmsLayout.categoryId) && Intrinsics.a(this.platform, cmsLayout.platform) && Intrinsics.a(this.schemeForRecoPF, cmsLayout.schemeForRecoPF) && Intrinsics.a(this.categoryFilter, cmsLayout.categoryFilter) && Intrinsics.a(this.isArea, cmsLayout.isArea) && Intrinsics.a(this.isNewFilter, cmsLayout.isNewFilter) && Intrinsics.a(this.isLimitedOfferFilter, cmsLayout.isLimitedOfferFilter) && Intrinsics.a(this.isDiscountFilter, cmsLayout.isDiscountFilter) && Intrinsics.a(this.isTemperature, cmsLayout.isTemperature) && Intrinsics.a(this.isPriceBorder, cmsLayout.isPriceBorder) && Intrinsics.a(this.dualPriceOriginalAlignment, cmsLayout.dualPriceOriginalAlignment)) {
            return true;
        }
        return false;
    }

    public final String getAlignment() {
        return this.alignment;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final String getCategoryFilter() {
        return this.categoryFilter;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryText() {
        return this.categoryText;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContentsType() {
        return this.contentsType;
    }

    public final String getCopyrightText() {
        return this.copyrightText;
    }

    public final String getCopyrightTextColor() {
        return this.copyrightTextColor;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getDisable() {
        return this.disable;
    }

    public final String getDualPriceOriginal() {
        return this.dualPriceOriginal;
    }

    public final String getDualPriceOriginalAlignment() {
        return this.dualPriceOriginalAlignment;
    }

    public final String getDualPriceOriginalTextColor() {
        return this.dualPriceOriginalTextColor;
    }

    public final Boolean getFavoriteButtonHidden() {
        return this.favoriteButtonHidden;
    }

    public final String getFlagColor() {
        return this.flagColor;
    }

    public final String getFlagName() {
        return this.flagName;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getHeaderType() {
        return this.headerType;
    }

    public final String getHeading() {
        return this.heading;
    }

    public final String getHeadingType() {
        return this.headingType;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getImageSize() {
        return this.imageSize;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLayout() {
        return this.layout;
    }

    public final List<ImageVideoLayout> getLogoImage() {
        return this.logoImage;
    }

    public final Boolean getLoop() {
        return this.loop;
    }

    public final String getMargins() {
        return this.margins;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelNameColor() {
        return this.modelNameColor;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getPriceColor() {
        return this.priceColor;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSchemeForRecoPF() {
        return this.schemeForRecoPF;
    }

    public final String getTargetKey() {
        return this.targetKey;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleColor() {
        return this.titleColor;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean getUppercase() {
        return this.uppercase;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Integer getWidth() {
        return this.width;
    }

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
        String str = this.imageUrl;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.title;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.text;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.description;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.targetKey;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.scheme;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.price;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.priceColor;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str9 = this.flagName;
        if (str9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str9.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str10 = this.flagColor;
        if (str10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str11 = this.titleColor;
        if (str11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str11.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str12 = this.headerType;
        if (str12 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str12.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str13 = this.label;
        if (str13 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str13.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        Boolean bool = this.disable;
        if (bool == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = bool.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Boolean bool2 = this.favoriteButtonHidden;
        if (bool2 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = bool2.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str14 = this.videoUrl;
        if (str14 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str14.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str15 = this.altText;
        if (str15 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str15.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        Boolean bool3 = this.loop;
        if (bool3 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = bool3.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        Integer num = this.width;
        if (num == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = num.hashCode();
        }
        int i29 = (i28 + hashCode19) * 31;
        Integer num2 = this.height;
        if (num2 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = num2.hashCode();
        }
        int i30 = (i29 + hashCode20) * 31;
        String str16 = this.imageSize;
        if (str16 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str16.hashCode();
        }
        int i31 = (i30 + hashCode21) * 31;
        Boolean bool4 = this.uppercase;
        if (bool4 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = bool4.hashCode();
        }
        int i32 = (i31 + hashCode22) * 31;
        String str17 = this.alignment;
        if (str17 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str17.hashCode();
        }
        int i33 = (i32 + hashCode23) * 31;
        String str18 = this.margins;
        if (str18 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str18.hashCode();
        }
        int i34 = (i33 + hashCode24) * 31;
        String str19 = this.type;
        if (str19 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = str19.hashCode();
        }
        int i35 = (i34 + hashCode25) * 31;
        String str20 = this.buttonLabel;
        if (str20 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str20.hashCode();
        }
        int i36 = (i35 + hashCode26) * 31;
        String str21 = this.layout;
        if (str21 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = str21.hashCode();
        }
        int i37 = (i36 + hashCode27) * 31;
        List<ImageVideoLayout> list = this.logoImage;
        if (list == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = list.hashCode();
        }
        int i38 = (i37 + hashCode28) * 31;
        String str22 = this.color;
        if (str22 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str22.hashCode();
        }
        int i39 = (i38 + hashCode29) * 31;
        String str23 = this.productName;
        if (str23 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = str23.hashCode();
        }
        int i40 = (i39 + hashCode30) * 31;
        String str24 = this.modelName;
        if (str24 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = str24.hashCode();
        }
        int i41 = (i40 + hashCode31) * 31;
        String str25 = this.categoryText;
        if (str25 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = str25.hashCode();
        }
        int i42 = (i41 + hashCode32) * 31;
        String str26 = this.modelNameColor;
        if (str26 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = str26.hashCode();
        }
        int i43 = (i42 + hashCode33) * 31;
        String str27 = this.copyrightText;
        if (str27 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str27.hashCode();
        }
        int i44 = (i43 + hashCode34) * 31;
        String str28 = this.copyrightTextColor;
        if (str28 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str28.hashCode();
        }
        int i45 = (i44 + hashCode35) * 31;
        String str29 = this.dualPriceOriginal;
        if (str29 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = str29.hashCode();
        }
        int i46 = (i45 + hashCode36) * 31;
        String str30 = this.dualPriceOriginalTextColor;
        if (str30 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = str30.hashCode();
        }
        int i47 = (i46 + hashCode37) * 31;
        String str31 = this.gaCategory;
        if (str31 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = str31.hashCode();
        }
        int i48 = (i47 + hashCode38) * 31;
        String str32 = this.gaLabel;
        if (str32 == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = str32.hashCode();
        }
        int i49 = (i48 + hashCode39) * 31;
        String str33 = this._type;
        if (str33 == null) {
            hashCode40 = 0;
        } else {
            hashCode40 = str33.hashCode();
        }
        int i50 = (i49 + hashCode40) * 31;
        String str34 = this.heading;
        if (str34 == null) {
            hashCode41 = 0;
        } else {
            hashCode41 = str34.hashCode();
        }
        int i51 = (i50 + hashCode41) * 31;
        String str35 = this.pageType;
        if (str35 == null) {
            hashCode42 = 0;
        } else {
            hashCode42 = str35.hashCode();
        }
        int i52 = (i51 + hashCode42) * 31;
        String str36 = this.headingType;
        if (str36 == null) {
            hashCode43 = 0;
        } else {
            hashCode43 = str36.hashCode();
        }
        int i53 = (i52 + hashCode43) * 31;
        String str37 = this.gender;
        if (str37 == null) {
            hashCode44 = 0;
        } else {
            hashCode44 = str37.hashCode();
        }
        int i54 = (i53 + hashCode44) * 31;
        String str38 = this.contentsType;
        if (str38 == null) {
            hashCode45 = 0;
        } else {
            hashCode45 = str38.hashCode();
        }
        int i55 = (i54 + hashCode45) * 31;
        String str39 = this.categoryId;
        if (str39 == null) {
            hashCode46 = 0;
        } else {
            hashCode46 = str39.hashCode();
        }
        int i56 = (i55 + hashCode46) * 31;
        String str40 = this.platform;
        if (str40 == null) {
            hashCode47 = 0;
        } else {
            hashCode47 = str40.hashCode();
        }
        int i57 = (i56 + hashCode47) * 31;
        String str41 = this.schemeForRecoPF;
        if (str41 == null) {
            hashCode48 = 0;
        } else {
            hashCode48 = str41.hashCode();
        }
        int i58 = (i57 + hashCode48) * 31;
        String str42 = this.categoryFilter;
        if (str42 == null) {
            hashCode49 = 0;
        } else {
            hashCode49 = str42.hashCode();
        }
        int i59 = (i58 + hashCode49) * 31;
        Boolean bool5 = this.isArea;
        if (bool5 == null) {
            hashCode50 = 0;
        } else {
            hashCode50 = bool5.hashCode();
        }
        int i60 = (i59 + hashCode50) * 31;
        Boolean bool6 = this.isNewFilter;
        if (bool6 == null) {
            hashCode51 = 0;
        } else {
            hashCode51 = bool6.hashCode();
        }
        int i61 = (i60 + hashCode51) * 31;
        Boolean bool7 = this.isLimitedOfferFilter;
        if (bool7 == null) {
            hashCode52 = 0;
        } else {
            hashCode52 = bool7.hashCode();
        }
        int i62 = (i61 + hashCode52) * 31;
        Boolean bool8 = this.isDiscountFilter;
        if (bool8 == null) {
            hashCode53 = 0;
        } else {
            hashCode53 = bool8.hashCode();
        }
        int i63 = (i62 + hashCode53) * 31;
        Boolean bool9 = this.isTemperature;
        if (bool9 == null) {
            hashCode54 = 0;
        } else {
            hashCode54 = bool9.hashCode();
        }
        int i64 = (i63 + hashCode54) * 31;
        Boolean bool10 = this.isPriceBorder;
        if (bool10 == null) {
            hashCode55 = 0;
        } else {
            hashCode55 = bool10.hashCode();
        }
        int i65 = (i64 + hashCode55) * 31;
        String str43 = this.dualPriceOriginalAlignment;
        if (str43 != null) {
            i10 = str43.hashCode();
        }
        return i65 + i10;
    }

    public final Boolean isArea() {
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

    public final Boolean isPriceBorder() {
        return this.isPriceBorder;
    }

    public final Boolean isTemperature() {
        return this.isTemperature;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsLayout(imageUrl=");
        sb2.append(this.imageUrl);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", text=");
        sb2.append(this.text);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", targetKey=");
        sb2.append(this.targetKey);
        sb2.append(", scheme=");
        sb2.append(this.scheme);
        sb2.append(", price=");
        sb2.append(this.price);
        sb2.append(", priceColor=");
        sb2.append(this.priceColor);
        sb2.append(", flagName=");
        sb2.append(this.flagName);
        sb2.append(", flagColor=");
        sb2.append(this.flagColor);
        sb2.append(", titleColor=");
        sb2.append(this.titleColor);
        sb2.append(", headerType=");
        sb2.append(this.headerType);
        sb2.append(", label=");
        sb2.append(this.label);
        sb2.append(", disable=");
        sb2.append(this.disable);
        sb2.append(", favoriteButtonHidden=");
        sb2.append(this.favoriteButtonHidden);
        sb2.append(", videoUrl=");
        sb2.append(this.videoUrl);
        sb2.append(", altText=");
        sb2.append(this.altText);
        sb2.append(", loop=");
        sb2.append(this.loop);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", imageSize=");
        sb2.append(this.imageSize);
        sb2.append(", uppercase=");
        sb2.append(this.uppercase);
        sb2.append(", alignment=");
        sb2.append(this.alignment);
        sb2.append(", margins=");
        sb2.append(this.margins);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", buttonLabel=");
        sb2.append(this.buttonLabel);
        sb2.append(", layout=");
        sb2.append(this.layout);
        sb2.append(", logoImage=");
        sb2.append(this.logoImage);
        sb2.append(", color=");
        sb2.append(this.color);
        sb2.append(", productName=");
        sb2.append(this.productName);
        sb2.append(", modelName=");
        sb2.append(this.modelName);
        sb2.append(", categoryText=");
        sb2.append(this.categoryText);
        sb2.append(", modelNameColor=");
        sb2.append(this.modelNameColor);
        sb2.append(", copyrightText=");
        sb2.append(this.copyrightText);
        sb2.append(", copyrightTextColor=");
        sb2.append(this.copyrightTextColor);
        sb2.append(", dualPriceOriginal=");
        sb2.append(this.dualPriceOriginal);
        sb2.append(", dualPriceOriginalTextColor=");
        sb2.append(this.dualPriceOriginalTextColor);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", _type=");
        sb2.append(this._type);
        sb2.append(", heading=");
        sb2.append(this.heading);
        sb2.append(", pageType=");
        sb2.append(this.pageType);
        sb2.append(", headingType=");
        sb2.append(this.headingType);
        sb2.append(", gender=");
        sb2.append(this.gender);
        sb2.append(", contentsType=");
        sb2.append(this.contentsType);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", platform=");
        sb2.append(this.platform);
        sb2.append(", schemeForRecoPF=");
        sb2.append(this.schemeForRecoPF);
        sb2.append(", categoryFilter=");
        sb2.append(this.categoryFilter);
        sb2.append(", isArea=");
        sb2.append(this.isArea);
        sb2.append(", isNewFilter=");
        sb2.append(this.isNewFilter);
        sb2.append(", isLimitedOfferFilter=");
        sb2.append(this.isLimitedOfferFilter);
        sb2.append(", isDiscountFilter=");
        sb2.append(this.isDiscountFilter);
        sb2.append(", isTemperature=");
        sb2.append(this.isTemperature);
        sb2.append(", isPriceBorder=");
        sb2.append(this.isPriceBorder);
        sb2.append(", dualPriceOriginalAlignment=");
        return androidx.activity.b.h(sb2, this.dualPriceOriginalAlignment, ')');
    }

    public /* synthetic */ CmsLayout(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, String str14, String str15, Boolean bool3, Integer num, Integer num2, String str16, Boolean bool4, String str17, String str18, String str19, String str20, String str21, List list, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, String str35, String str36, String str37, String str38, String str39, String str40, String str41, String str42, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, String str43, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, (i10 & 8192) != 0 ? null : bool, bool2, str14, str15, bool3, num, num2, str16, bool4, str17, str18, str19, str20, str21, list, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str36, str37, str38, str39, str40, str41, str42, bool5, bool6, bool7, bool8, bool9, bool10, str43);
    }
}
