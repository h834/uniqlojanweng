package com.fastretailing.data.navigation.entity;

import java.util.List;
import jh.m;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u7.g;

/* compiled from: CmsContentEr.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsContentEr {

    @b("alignment")
    private final String alignment;

    @b("alt")
    private final String alt;

    @b("altText")
    private final String altText;

    @b("arrowVariant")
    private final String arrowVariant;

    @b("aspectRatio")
    private final String aspectRatio;

    @b("autoplay")
    private final Boolean autoplay;

    @b("bottomLeftContent")
    private final List<CmsContentEr> bottomLeftContent;

    @b("bottomRightContent")
    private final List<CmsContentEr> bottomRightContent;

    @b("buttonContainer")
    private final List<CmsContentEr> buttonContainer;

    @b("buttonLabel")
    private final String buttonLabel;

    @b("buttonText")
    private final String buttonText;

    @b("caption")
    private final String caption;

    @b("children")
    private final m children;

    @b("color")
    private final String color;

    @b("content")
    private final List<CmsContentEr> content;

    @b("copyrightText")
    private final String copyrightText;

    @b("copyrightTextColor")
    private final String copyrightTextColor;

    @b("customContent")
    private final m customContent;

    /* renamed from: default, reason: not valid java name */
    @b("default")
    private final List<String> f2default;

    @b("defaultIndex")
    private final Integer defaultIndex;

    @b("deprioritized")
    private final List<String> deprioritized;

    @b("description")
    private final String description;

    @b("disabled")
    private final Boolean disabled;

    @b("type")
    private final String displayType;

    @b("dualPriceOriginal")
    private final String dualPriceOriginal;

    @b("dualPriceOriginalAlignment")
    private final String dualPriceOriginalAlignment;

    @b("dualPriceOriginalTextColor")
    private final String dualPriceOriginalTextColor;

    @b("ecRenewal")
    private final Boolean ecRenewal;

    @b("expanded")
    private final Boolean expanded;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("height")
    private final Integer height;

    @b("href")
    private final String href;

    @b("htmlTag")
    private final String htmlTag;

    @b("icon")
    private final String icon;

    @b("iconPosition")
    private final String iconPosition;

    @b("informationContent")
    private final List<Object> informationContent;

    @b("isSmall")
    private final Boolean isSmall;

    @b("label")
    private final String label;

    @b("largeImageRatio")
    private final String largeImageRatio;

    @b("largeImageUrl")
    private final String largeImageUrl;

    @b("largePosterImage")
    private final String largePosterImage;

    @b("largeVideoRatio")
    private final String largeVideoRatio;

    @b("largeVideoUrl")
    private final String largeVideoUrl;

    @b("linkText")
    @NotNull
    private final m linkText;

    @b("logoImage")
    private final List<g> logoImage;

    @b("loop")
    private final Boolean loop;

    @b("margin")
    private final String margin;

    @b("media")
    private final List<CmsContentEr> media;

    @b("modalContents")
    private final List<CmsContentEr> modalContents;

    @b("modalTitle")
    private final String modalTitle;

    @b("modelName")
    private final String modelName;

    @b("modelNameColor")
    private final String modelNameColor;

    @b("posterImage")
    private final String posterImage;

    @b("priceLabel")
    private final String priceLabel;

    @b("priceText")
    private final String priceText;

    @b("priceTextColor")
    private final String priceTextColor;

    @b("prioritized")
    private final List<String> prioritized;

    @b("productIds")
    private final CmsContentEr productIds;

    @b("productName")
    private final String productName;

    @b("progressBar")
    private final Boolean progressBar;

    @b("smallMediumImageRatio")
    private final String smallMediumImageRatio;

    @b("smallMediumImageUrl")
    private final String smallMediumImageUrl;

    @b("smallMediumPosterImage")
    private final String smallMediumPosterImage;

    @b("smallMediumVideoRatio")
    private final String smallMediumVideoRatio;

    @b("smallMediumVideoUrl")
    private final String smallMediumVideoUrl;

    @b("src")
    private final String src;

    @b("subCategoryId")
    private final String subCategoryId;

    @b("swipeable")
    private final Boolean swipeable;

    @b("target")
    private final String target;

    @b("textAlign")
    private final String textAlign;

    @b("textColor")
    private final String textColor;

    @b("title")
    private final String title;

    @b("topLeftContent")
    private final List<CmsContentEr> topLeftContent;

    @b("topRightContent")
    private final List<CmsContentEr> topRightContent;

    @b("_type")
    private final CmsContentType type;

    @b("url")
    private final String url;

    @b("variant")
    private final CmsContentVariantType variant;

    @b("videoUrl")
    private final String videoUrl;

    @b("width")
    private final Integer width;

    public CmsContentEr(CmsContentType cmsContentType, String str, m mVar, List<CmsContentEr> list, CmsContentVariantType cmsContentVariantType, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<CmsContentEr> list2, String str12, String str13, String str14, String str15, @NotNull m linkText, String str16, String str17, String str18, Boolean bool, String str19, String str20, String str21, List<? extends Object> list3, List<g> list4, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, Boolean bool2, String str35, String str36, String str37, Integer num3, String str38, m mVar2, String str39, String str40, String str41, String str42, List<CmsContentEr> list5, String str43, Boolean bool3, String str44, String str45, String str46, List<CmsContentEr> list6, String str47, String str48, Boolean bool4, Boolean bool5, Boolean bool6, List<CmsContentEr> list7, List<CmsContentEr> list8, List<CmsContentEr> list9, List<CmsContentEr> list10, CmsContentEr cmsContentEr, List<String> list11, List<String> list12, List<String> list13, String str49, Boolean bool7, String str50, Boolean bool8) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        this.type = cmsContentType;
        this.alignment = str;
        this.children = mVar;
        this.content = list;
        this.variant = cmsContentVariantType;
        this.src = str2;
        this.alt = str3;
        this.height = num;
        this.width = num2;
        this.href = str4;
        this.target = str5;
        this.icon = str6;
        this.iconPosition = str7;
        this.gaLabel = str8;
        this.gaCategory = str9;
        this.url = str10;
        this.description = str11;
        this.media = list2;
        this.title = str12;
        this.caption = str13;
        this.margin = str14;
        this.htmlTag = str15;
        this.linkText = linkText;
        this.videoUrl = str16;
        this.posterImage = str17;
        this.altText = str18;
        this.loop = bool;
        this.aspectRatio = str19;
        this.copyrightText = str20;
        this.copyrightTextColor = str21;
        this.informationContent = list3;
        this.logoImage = list4;
        this.modelName = str22;
        this.modelNameColor = str23;
        this.priceLabel = str24;
        this.priceText = str25;
        this.priceTextColor = str26;
        this.dualPriceOriginalTextColor = str27;
        this.dualPriceOriginalAlignment = str28;
        this.dualPriceOriginal = str29;
        this.productName = str30;
        this.textColor = str31;
        this.largePosterImage = str32;
        this.largeVideoRatio = str33;
        this.largeVideoUrl = str34;
        this.progressBar = bool2;
        this.smallMediumPosterImage = str35;
        this.smallMediumVideoRatio = str36;
        this.smallMediumVideoUrl = str37;
        this.defaultIndex = num3;
        this.label = str38;
        this.customContent = mVar2;
        this.largeImageRatio = str39;
        this.smallMediumImageRatio = str40;
        this.smallMediumImageUrl = str41;
        this.buttonLabel = str42;
        this.modalContents = list5;
        this.modalTitle = str43;
        this.swipeable = bool3;
        this.color = str44;
        this.largeImageUrl = str45;
        this.textAlign = str46;
        this.buttonContainer = list6;
        this.buttonText = str47;
        this.subCategoryId = str48;
        this.disabled = bool4;
        this.ecRenewal = bool5;
        this.isSmall = bool6;
        this.bottomLeftContent = list7;
        this.bottomRightContent = list8;
        this.topLeftContent = list9;
        this.topRightContent = list10;
        this.productIds = cmsContentEr;
        this.f2default = list11;
        this.deprioritized = list12;
        this.prioritized = list13;
        this.arrowVariant = str49;
        this.autoplay = bool7;
        this.displayType = str50;
        this.expanded = bool8;
    }

    public final CmsContentType component1() {
        return this.type;
    }

    public final String component10() {
        return this.href;
    }

    public final String component11() {
        return this.target;
    }

    public final String component12() {
        return this.icon;
    }

    public final String component13() {
        return this.iconPosition;
    }

    public final String component14() {
        return this.gaLabel;
    }

    public final String component15() {
        return this.gaCategory;
    }

    public final String component16() {
        return this.url;
    }

    public final String component17() {
        return this.description;
    }

    public final List<CmsContentEr> component18() {
        return this.media;
    }

    public final String component19() {
        return this.title;
    }

    public final String component2() {
        return this.alignment;
    }

    public final String component20() {
        return this.caption;
    }

    public final String component21() {
        return this.margin;
    }

    public final String component22() {
        return this.htmlTag;
    }

    @NotNull
    public final m component23() {
        return this.linkText;
    }

    public final String component24() {
        return this.videoUrl;
    }

    public final String component25() {
        return this.posterImage;
    }

    public final String component26() {
        return this.altText;
    }

    public final Boolean component27() {
        return this.loop;
    }

    public final String component28() {
        return this.aspectRatio;
    }

    public final String component29() {
        return this.copyrightText;
    }

    public final m component3() {
        return this.children;
    }

    public final String component30() {
        return this.copyrightTextColor;
    }

    public final List<Object> component31() {
        return this.informationContent;
    }

    public final List<g> component32() {
        return this.logoImage;
    }

    public final String component33() {
        return this.modelName;
    }

    public final String component34() {
        return this.modelNameColor;
    }

    public final String component35() {
        return this.priceLabel;
    }

    public final String component36() {
        return this.priceText;
    }

    public final String component37() {
        return this.priceTextColor;
    }

    public final String component38() {
        return this.dualPriceOriginalTextColor;
    }

    public final String component39() {
        return this.dualPriceOriginalAlignment;
    }

    public final List<CmsContentEr> component4() {
        return this.content;
    }

    public final String component40() {
        return this.dualPriceOriginal;
    }

    public final String component41() {
        return this.productName;
    }

    public final String component42() {
        return this.textColor;
    }

    public final String component43() {
        return this.largePosterImage;
    }

    public final String component44() {
        return this.largeVideoRatio;
    }

    public final String component45() {
        return this.largeVideoUrl;
    }

    public final Boolean component46() {
        return this.progressBar;
    }

    public final String component47() {
        return this.smallMediumPosterImage;
    }

    public final String component48() {
        return this.smallMediumVideoRatio;
    }

    public final String component49() {
        return this.smallMediumVideoUrl;
    }

    public final CmsContentVariantType component5() {
        return this.variant;
    }

    public final Integer component50() {
        return this.defaultIndex;
    }

    public final String component51() {
        return this.label;
    }

    public final m component52() {
        return this.customContent;
    }

    public final String component53() {
        return this.largeImageRatio;
    }

    public final String component54() {
        return this.smallMediumImageRatio;
    }

    public final String component55() {
        return this.smallMediumImageUrl;
    }

    public final String component56() {
        return this.buttonLabel;
    }

    public final List<CmsContentEr> component57() {
        return this.modalContents;
    }

    public final String component58() {
        return this.modalTitle;
    }

    public final Boolean component59() {
        return this.swipeable;
    }

    public final String component6() {
        return this.src;
    }

    public final String component60() {
        return this.color;
    }

    public final String component61() {
        return this.largeImageUrl;
    }

    public final String component62() {
        return this.textAlign;
    }

    public final List<CmsContentEr> component63() {
        return this.buttonContainer;
    }

    public final String component64() {
        return this.buttonText;
    }

    public final String component65() {
        return this.subCategoryId;
    }

    public final Boolean component66() {
        return this.disabled;
    }

    public final Boolean component67() {
        return this.ecRenewal;
    }

    public final Boolean component68() {
        return this.isSmall;
    }

    public final List<CmsContentEr> component69() {
        return this.bottomLeftContent;
    }

    public final String component7() {
        return this.alt;
    }

    public final List<CmsContentEr> component70() {
        return this.bottomRightContent;
    }

    public final List<CmsContentEr> component71() {
        return this.topLeftContent;
    }

    public final List<CmsContentEr> component72() {
        return this.topRightContent;
    }

    public final CmsContentEr component73() {
        return this.productIds;
    }

    public final List<String> component74() {
        return this.f2default;
    }

    public final List<String> component75() {
        return this.deprioritized;
    }

    public final List<String> component76() {
        return this.prioritized;
    }

    public final String component77() {
        return this.arrowVariant;
    }

    public final Boolean component78() {
        return this.autoplay;
    }

    public final String component79() {
        return this.displayType;
    }

    public final Integer component8() {
        return this.height;
    }

    public final Boolean component80() {
        return this.expanded;
    }

    public final Integer component9() {
        return this.width;
    }

    @NotNull
    public final CmsContentEr copy(CmsContentType cmsContentType, String str, m mVar, List<CmsContentEr> list, CmsContentVariantType cmsContentVariantType, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, List<CmsContentEr> list2, String str12, String str13, String str14, String str15, @NotNull m linkText, String str16, String str17, String str18, Boolean bool, String str19, String str20, String str21, List<? extends Object> list3, List<g> list4, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, String str34, Boolean bool2, String str35, String str36, String str37, Integer num3, String str38, m mVar2, String str39, String str40, String str41, String str42, List<CmsContentEr> list5, String str43, Boolean bool3, String str44, String str45, String str46, List<CmsContentEr> list6, String str47, String str48, Boolean bool4, Boolean bool5, Boolean bool6, List<CmsContentEr> list7, List<CmsContentEr> list8, List<CmsContentEr> list9, List<CmsContentEr> list10, CmsContentEr cmsContentEr, List<String> list11, List<String> list12, List<String> list13, String str49, Boolean bool7, String str50, Boolean bool8) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        return new CmsContentEr(cmsContentType, str, mVar, list, cmsContentVariantType, str2, str3, num, num2, str4, str5, str6, str7, str8, str9, str10, str11, list2, str12, str13, str14, str15, linkText, str16, str17, str18, bool, str19, str20, str21, list3, list4, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, bool2, str35, str36, str37, num3, str38, mVar2, str39, str40, str41, str42, list5, str43, bool3, str44, str45, str46, list6, str47, str48, bool4, bool5, bool6, list7, list8, list9, list10, cmsContentEr, list11, list12, list13, str49, bool7, str50, bool8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsContentEr)) {
            return false;
        }
        CmsContentEr cmsContentEr = (CmsContentEr) obj;
        if (this.type == cmsContentEr.type && Intrinsics.a(this.alignment, cmsContentEr.alignment) && Intrinsics.a(this.children, cmsContentEr.children) && Intrinsics.a(this.content, cmsContentEr.content) && this.variant == cmsContentEr.variant && Intrinsics.a(this.src, cmsContentEr.src) && Intrinsics.a(this.alt, cmsContentEr.alt) && Intrinsics.a(this.height, cmsContentEr.height) && Intrinsics.a(this.width, cmsContentEr.width) && Intrinsics.a(this.href, cmsContentEr.href) && Intrinsics.a(this.target, cmsContentEr.target) && Intrinsics.a(this.icon, cmsContentEr.icon) && Intrinsics.a(this.iconPosition, cmsContentEr.iconPosition) && Intrinsics.a(this.gaLabel, cmsContentEr.gaLabel) && Intrinsics.a(this.gaCategory, cmsContentEr.gaCategory) && Intrinsics.a(this.url, cmsContentEr.url) && Intrinsics.a(this.description, cmsContentEr.description) && Intrinsics.a(this.media, cmsContentEr.media) && Intrinsics.a(this.title, cmsContentEr.title) && Intrinsics.a(this.caption, cmsContentEr.caption) && Intrinsics.a(this.margin, cmsContentEr.margin) && Intrinsics.a(this.htmlTag, cmsContentEr.htmlTag) && Intrinsics.a(this.linkText, cmsContentEr.linkText) && Intrinsics.a(this.videoUrl, cmsContentEr.videoUrl) && Intrinsics.a(this.posterImage, cmsContentEr.posterImage) && Intrinsics.a(this.altText, cmsContentEr.altText) && Intrinsics.a(this.loop, cmsContentEr.loop) && Intrinsics.a(this.aspectRatio, cmsContentEr.aspectRatio) && Intrinsics.a(this.copyrightText, cmsContentEr.copyrightText) && Intrinsics.a(this.copyrightTextColor, cmsContentEr.copyrightTextColor) && Intrinsics.a(this.informationContent, cmsContentEr.informationContent) && Intrinsics.a(this.logoImage, cmsContentEr.logoImage) && Intrinsics.a(this.modelName, cmsContentEr.modelName) && Intrinsics.a(this.modelNameColor, cmsContentEr.modelNameColor) && Intrinsics.a(this.priceLabel, cmsContentEr.priceLabel) && Intrinsics.a(this.priceText, cmsContentEr.priceText) && Intrinsics.a(this.priceTextColor, cmsContentEr.priceTextColor) && Intrinsics.a(this.dualPriceOriginalTextColor, cmsContentEr.dualPriceOriginalTextColor) && Intrinsics.a(this.dualPriceOriginalAlignment, cmsContentEr.dualPriceOriginalAlignment) && Intrinsics.a(this.dualPriceOriginal, cmsContentEr.dualPriceOriginal) && Intrinsics.a(this.productName, cmsContentEr.productName) && Intrinsics.a(this.textColor, cmsContentEr.textColor) && Intrinsics.a(this.largePosterImage, cmsContentEr.largePosterImage) && Intrinsics.a(this.largeVideoRatio, cmsContentEr.largeVideoRatio) && Intrinsics.a(this.largeVideoUrl, cmsContentEr.largeVideoUrl) && Intrinsics.a(this.progressBar, cmsContentEr.progressBar) && Intrinsics.a(this.smallMediumPosterImage, cmsContentEr.smallMediumPosterImage) && Intrinsics.a(this.smallMediumVideoRatio, cmsContentEr.smallMediumVideoRatio) && Intrinsics.a(this.smallMediumVideoUrl, cmsContentEr.smallMediumVideoUrl) && Intrinsics.a(this.defaultIndex, cmsContentEr.defaultIndex) && Intrinsics.a(this.label, cmsContentEr.label) && Intrinsics.a(this.customContent, cmsContentEr.customContent) && Intrinsics.a(this.largeImageRatio, cmsContentEr.largeImageRatio) && Intrinsics.a(this.smallMediumImageRatio, cmsContentEr.smallMediumImageRatio) && Intrinsics.a(this.smallMediumImageUrl, cmsContentEr.smallMediumImageUrl) && Intrinsics.a(this.buttonLabel, cmsContentEr.buttonLabel) && Intrinsics.a(this.modalContents, cmsContentEr.modalContents) && Intrinsics.a(this.modalTitle, cmsContentEr.modalTitle) && Intrinsics.a(this.swipeable, cmsContentEr.swipeable) && Intrinsics.a(this.color, cmsContentEr.color) && Intrinsics.a(this.largeImageUrl, cmsContentEr.largeImageUrl) && Intrinsics.a(this.textAlign, cmsContentEr.textAlign) && Intrinsics.a(this.buttonContainer, cmsContentEr.buttonContainer) && Intrinsics.a(this.buttonText, cmsContentEr.buttonText) && Intrinsics.a(this.subCategoryId, cmsContentEr.subCategoryId) && Intrinsics.a(this.disabled, cmsContentEr.disabled) && Intrinsics.a(this.ecRenewal, cmsContentEr.ecRenewal) && Intrinsics.a(this.isSmall, cmsContentEr.isSmall) && Intrinsics.a(this.bottomLeftContent, cmsContentEr.bottomLeftContent) && Intrinsics.a(this.bottomRightContent, cmsContentEr.bottomRightContent) && Intrinsics.a(this.topLeftContent, cmsContentEr.topLeftContent) && Intrinsics.a(this.topRightContent, cmsContentEr.topRightContent) && Intrinsics.a(this.productIds, cmsContentEr.productIds) && Intrinsics.a(this.f2default, cmsContentEr.f2default) && Intrinsics.a(this.deprioritized, cmsContentEr.deprioritized) && Intrinsics.a(this.prioritized, cmsContentEr.prioritized) && Intrinsics.a(this.arrowVariant, cmsContentEr.arrowVariant) && Intrinsics.a(this.autoplay, cmsContentEr.autoplay) && Intrinsics.a(this.displayType, cmsContentEr.displayType) && Intrinsics.a(this.expanded, cmsContentEr.expanded)) {
            return true;
        }
        return false;
    }

    public final String getAlignment() {
        return this.alignment;
    }

    public final String getAlt() {
        return this.alt;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final String getArrowVariant() {
        return this.arrowVariant;
    }

    public final String getAspectRatio() {
        return this.aspectRatio;
    }

    public final Boolean getAutoplay() {
        return this.autoplay;
    }

    public final List<CmsContentEr> getBottomLeftContent() {
        return this.bottomLeftContent;
    }

    public final List<CmsContentEr> getBottomRightContent() {
        return this.bottomRightContent;
    }

    public final List<CmsContentEr> getButtonContainer() {
        return this.buttonContainer;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final String getCaption() {
        return this.caption;
    }

    public final m getChildren() {
        return this.children;
    }

    public final String getColor() {
        return this.color;
    }

    public final List<CmsContentEr> getContent() {
        return this.content;
    }

    public final String getCopyrightText() {
        return this.copyrightText;
    }

    public final String getCopyrightTextColor() {
        return this.copyrightTextColor;
    }

    public final m getCustomContent() {
        return this.customContent;
    }

    public final List<String> getDefault() {
        return this.f2default;
    }

    public final Integer getDefaultIndex() {
        return this.defaultIndex;
    }

    public final List<String> getDeprioritized() {
        return this.deprioritized;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getDisabled() {
        return this.disabled;
    }

    public final String getDisplayType() {
        return this.displayType;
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

    public final Boolean getEcRenewal() {
        return this.ecRenewal;
    }

    public final Boolean getExpanded() {
        return this.expanded;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getHtmlTag() {
        return this.htmlTag;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getIconPosition() {
        return this.iconPosition;
    }

    public final List<Object> getInformationContent() {
        return this.informationContent;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLargeImageRatio() {
        return this.largeImageRatio;
    }

    public final String getLargeImageUrl() {
        return this.largeImageUrl;
    }

    public final String getLargePosterImage() {
        return this.largePosterImage;
    }

    public final String getLargeVideoRatio() {
        return this.largeVideoRatio;
    }

    public final String getLargeVideoUrl() {
        return this.largeVideoUrl;
    }

    @NotNull
    public final m getLinkText() {
        return this.linkText;
    }

    public final List<g> getLogoImage() {
        return this.logoImage;
    }

    public final Boolean getLoop() {
        return this.loop;
    }

    public final String getMargin() {
        return this.margin;
    }

    public final List<CmsContentEr> getMedia() {
        return this.media;
    }

    public final List<CmsContentEr> getModalContents() {
        return this.modalContents;
    }

    public final String getModalTitle() {
        return this.modalTitle;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelNameColor() {
        return this.modelNameColor;
    }

    public final String getPosterImage() {
        return this.posterImage;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    public final String getPriceText() {
        return this.priceText;
    }

    public final String getPriceTextColor() {
        return this.priceTextColor;
    }

    public final List<String> getPrioritized() {
        return this.prioritized;
    }

    public final CmsContentEr getProductIds() {
        return this.productIds;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final Boolean getProgressBar() {
        return this.progressBar;
    }

    public final String getSmallMediumImageRatio() {
        return this.smallMediumImageRatio;
    }

    public final String getSmallMediumImageUrl() {
        return this.smallMediumImageUrl;
    }

    public final String getSmallMediumPosterImage() {
        return this.smallMediumPosterImage;
    }

    public final String getSmallMediumVideoRatio() {
        return this.smallMediumVideoRatio;
    }

    public final String getSmallMediumVideoUrl() {
        return this.smallMediumVideoUrl;
    }

    public final String getSrc() {
        return this.src;
    }

    public final String getSubCategoryId() {
        return this.subCategoryId;
    }

    public final Boolean getSwipeable() {
        return this.swipeable;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getTextAlign() {
        return this.textAlign;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<CmsContentEr> getTopLeftContent() {
        return this.topLeftContent;
    }

    public final List<CmsContentEr> getTopRightContent() {
        return this.topRightContent;
    }

    public final CmsContentType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final CmsContentVariantType getVariant() {
        return this.variant;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Integer getWidth() {
        return this.width;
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
        int hashCode67;
        int hashCode68;
        int hashCode69;
        int hashCode70;
        int hashCode71;
        int hashCode72;
        int hashCode73;
        int hashCode74;
        int hashCode75;
        int hashCode76;
        int hashCode77;
        int hashCode78;
        CmsContentType cmsContentType = this.type;
        int i10 = 0;
        if (cmsContentType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsContentType.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.alignment;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        m mVar = this.children;
        if (mVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = mVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<CmsContentEr> list = this.content;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        CmsContentVariantType cmsContentVariantType = this.variant;
        if (cmsContentVariantType == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = cmsContentVariantType.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str2 = this.src;
        if (str2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str2.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str3 = this.alt;
        if (str3 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str3.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Integer num = this.height;
        if (num == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = num.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Integer num2 = this.width;
        if (num2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str4 = this.href;
        if (str4 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str4.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str5 = this.target;
        if (str5 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str5.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str6 = this.icon;
        if (str6 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str6.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str7 = this.iconPosition;
        if (str7 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str7.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str8 = this.gaLabel;
        if (str8 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str8.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str9 = this.gaCategory;
        if (str9 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str9.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str10 = this.url;
        if (str10 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str10.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str11 = this.description;
        if (str11 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str11.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        List<CmsContentEr> list2 = this.media;
        if (list2 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = list2.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        String str12 = this.title;
        if (str12 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str12.hashCode();
        }
        int i29 = (i28 + hashCode19) * 31;
        String str13 = this.caption;
        if (str13 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str13.hashCode();
        }
        int i30 = (i29 + hashCode20) * 31;
        String str14 = this.margin;
        if (str14 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str14.hashCode();
        }
        int i31 = (i30 + hashCode21) * 31;
        String str15 = this.htmlTag;
        if (str15 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str15.hashCode();
        }
        int hashCode79 = (this.linkText.hashCode() + ((i31 + hashCode22) * 31)) * 31;
        String str16 = this.videoUrl;
        if (str16 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str16.hashCode();
        }
        int i32 = (hashCode79 + hashCode23) * 31;
        String str17 = this.posterImage;
        if (str17 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str17.hashCode();
        }
        int i33 = (i32 + hashCode24) * 31;
        String str18 = this.altText;
        if (str18 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = str18.hashCode();
        }
        int i34 = (i33 + hashCode25) * 31;
        Boolean bool = this.loop;
        if (bool == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = bool.hashCode();
        }
        int i35 = (i34 + hashCode26) * 31;
        String str19 = this.aspectRatio;
        if (str19 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = str19.hashCode();
        }
        int i36 = (i35 + hashCode27) * 31;
        String str20 = this.copyrightText;
        if (str20 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str20.hashCode();
        }
        int i37 = (i36 + hashCode28) * 31;
        String str21 = this.copyrightTextColor;
        if (str21 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str21.hashCode();
        }
        int i38 = (i37 + hashCode29) * 31;
        List<Object> list3 = this.informationContent;
        if (list3 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = list3.hashCode();
        }
        int i39 = (i38 + hashCode30) * 31;
        List<g> list4 = this.logoImage;
        if (list4 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = list4.hashCode();
        }
        int i40 = (i39 + hashCode31) * 31;
        String str22 = this.modelName;
        if (str22 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = str22.hashCode();
        }
        int i41 = (i40 + hashCode32) * 31;
        String str23 = this.modelNameColor;
        if (str23 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = str23.hashCode();
        }
        int i42 = (i41 + hashCode33) * 31;
        String str24 = this.priceLabel;
        if (str24 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str24.hashCode();
        }
        int i43 = (i42 + hashCode34) * 31;
        String str25 = this.priceText;
        if (str25 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str25.hashCode();
        }
        int i44 = (i43 + hashCode35) * 31;
        String str26 = this.priceTextColor;
        if (str26 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = str26.hashCode();
        }
        int i45 = (i44 + hashCode36) * 31;
        String str27 = this.dualPriceOriginalTextColor;
        if (str27 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = str27.hashCode();
        }
        int i46 = (i45 + hashCode37) * 31;
        String str28 = this.dualPriceOriginalAlignment;
        if (str28 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = str28.hashCode();
        }
        int i47 = (i46 + hashCode38) * 31;
        String str29 = this.dualPriceOriginal;
        if (str29 == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = str29.hashCode();
        }
        int i48 = (i47 + hashCode39) * 31;
        String str30 = this.productName;
        if (str30 == null) {
            hashCode40 = 0;
        } else {
            hashCode40 = str30.hashCode();
        }
        int i49 = (i48 + hashCode40) * 31;
        String str31 = this.textColor;
        if (str31 == null) {
            hashCode41 = 0;
        } else {
            hashCode41 = str31.hashCode();
        }
        int i50 = (i49 + hashCode41) * 31;
        String str32 = this.largePosterImage;
        if (str32 == null) {
            hashCode42 = 0;
        } else {
            hashCode42 = str32.hashCode();
        }
        int i51 = (i50 + hashCode42) * 31;
        String str33 = this.largeVideoRatio;
        if (str33 == null) {
            hashCode43 = 0;
        } else {
            hashCode43 = str33.hashCode();
        }
        int i52 = (i51 + hashCode43) * 31;
        String str34 = this.largeVideoUrl;
        if (str34 == null) {
            hashCode44 = 0;
        } else {
            hashCode44 = str34.hashCode();
        }
        int i53 = (i52 + hashCode44) * 31;
        Boolean bool2 = this.progressBar;
        if (bool2 == null) {
            hashCode45 = 0;
        } else {
            hashCode45 = bool2.hashCode();
        }
        int i54 = (i53 + hashCode45) * 31;
        String str35 = this.smallMediumPosterImage;
        if (str35 == null) {
            hashCode46 = 0;
        } else {
            hashCode46 = str35.hashCode();
        }
        int i55 = (i54 + hashCode46) * 31;
        String str36 = this.smallMediumVideoRatio;
        if (str36 == null) {
            hashCode47 = 0;
        } else {
            hashCode47 = str36.hashCode();
        }
        int i56 = (i55 + hashCode47) * 31;
        String str37 = this.smallMediumVideoUrl;
        if (str37 == null) {
            hashCode48 = 0;
        } else {
            hashCode48 = str37.hashCode();
        }
        int i57 = (i56 + hashCode48) * 31;
        Integer num3 = this.defaultIndex;
        if (num3 == null) {
            hashCode49 = 0;
        } else {
            hashCode49 = num3.hashCode();
        }
        int i58 = (i57 + hashCode49) * 31;
        String str38 = this.label;
        if (str38 == null) {
            hashCode50 = 0;
        } else {
            hashCode50 = str38.hashCode();
        }
        int i59 = (i58 + hashCode50) * 31;
        m mVar2 = this.customContent;
        if (mVar2 == null) {
            hashCode51 = 0;
        } else {
            hashCode51 = mVar2.hashCode();
        }
        int i60 = (i59 + hashCode51) * 31;
        String str39 = this.largeImageRatio;
        if (str39 == null) {
            hashCode52 = 0;
        } else {
            hashCode52 = str39.hashCode();
        }
        int i61 = (i60 + hashCode52) * 31;
        String str40 = this.smallMediumImageRatio;
        if (str40 == null) {
            hashCode53 = 0;
        } else {
            hashCode53 = str40.hashCode();
        }
        int i62 = (i61 + hashCode53) * 31;
        String str41 = this.smallMediumImageUrl;
        if (str41 == null) {
            hashCode54 = 0;
        } else {
            hashCode54 = str41.hashCode();
        }
        int i63 = (i62 + hashCode54) * 31;
        String str42 = this.buttonLabel;
        if (str42 == null) {
            hashCode55 = 0;
        } else {
            hashCode55 = str42.hashCode();
        }
        int i64 = (i63 + hashCode55) * 31;
        List<CmsContentEr> list5 = this.modalContents;
        if (list5 == null) {
            hashCode56 = 0;
        } else {
            hashCode56 = list5.hashCode();
        }
        int i65 = (i64 + hashCode56) * 31;
        String str43 = this.modalTitle;
        if (str43 == null) {
            hashCode57 = 0;
        } else {
            hashCode57 = str43.hashCode();
        }
        int i66 = (i65 + hashCode57) * 31;
        Boolean bool3 = this.swipeable;
        if (bool3 == null) {
            hashCode58 = 0;
        } else {
            hashCode58 = bool3.hashCode();
        }
        int i67 = (i66 + hashCode58) * 31;
        String str44 = this.color;
        if (str44 == null) {
            hashCode59 = 0;
        } else {
            hashCode59 = str44.hashCode();
        }
        int i68 = (i67 + hashCode59) * 31;
        String str45 = this.largeImageUrl;
        if (str45 == null) {
            hashCode60 = 0;
        } else {
            hashCode60 = str45.hashCode();
        }
        int i69 = (i68 + hashCode60) * 31;
        String str46 = this.textAlign;
        if (str46 == null) {
            hashCode61 = 0;
        } else {
            hashCode61 = str46.hashCode();
        }
        int i70 = (i69 + hashCode61) * 31;
        List<CmsContentEr> list6 = this.buttonContainer;
        if (list6 == null) {
            hashCode62 = 0;
        } else {
            hashCode62 = list6.hashCode();
        }
        int i71 = (i70 + hashCode62) * 31;
        String str47 = this.buttonText;
        if (str47 == null) {
            hashCode63 = 0;
        } else {
            hashCode63 = str47.hashCode();
        }
        int i72 = (i71 + hashCode63) * 31;
        String str48 = this.subCategoryId;
        if (str48 == null) {
            hashCode64 = 0;
        } else {
            hashCode64 = str48.hashCode();
        }
        int i73 = (i72 + hashCode64) * 31;
        Boolean bool4 = this.disabled;
        if (bool4 == null) {
            hashCode65 = 0;
        } else {
            hashCode65 = bool4.hashCode();
        }
        int i74 = (i73 + hashCode65) * 31;
        Boolean bool5 = this.ecRenewal;
        if (bool5 == null) {
            hashCode66 = 0;
        } else {
            hashCode66 = bool5.hashCode();
        }
        int i75 = (i74 + hashCode66) * 31;
        Boolean bool6 = this.isSmall;
        if (bool6 == null) {
            hashCode67 = 0;
        } else {
            hashCode67 = bool6.hashCode();
        }
        int i76 = (i75 + hashCode67) * 31;
        List<CmsContentEr> list7 = this.bottomLeftContent;
        if (list7 == null) {
            hashCode68 = 0;
        } else {
            hashCode68 = list7.hashCode();
        }
        int i77 = (i76 + hashCode68) * 31;
        List<CmsContentEr> list8 = this.bottomRightContent;
        if (list8 == null) {
            hashCode69 = 0;
        } else {
            hashCode69 = list8.hashCode();
        }
        int i78 = (i77 + hashCode69) * 31;
        List<CmsContentEr> list9 = this.topLeftContent;
        if (list9 == null) {
            hashCode70 = 0;
        } else {
            hashCode70 = list9.hashCode();
        }
        int i79 = (i78 + hashCode70) * 31;
        List<CmsContentEr> list10 = this.topRightContent;
        if (list10 == null) {
            hashCode71 = 0;
        } else {
            hashCode71 = list10.hashCode();
        }
        int i80 = (i79 + hashCode71) * 31;
        CmsContentEr cmsContentEr = this.productIds;
        if (cmsContentEr == null) {
            hashCode72 = 0;
        } else {
            hashCode72 = cmsContentEr.hashCode();
        }
        int i81 = (i80 + hashCode72) * 31;
        List<String> list11 = this.f2default;
        if (list11 == null) {
            hashCode73 = 0;
        } else {
            hashCode73 = list11.hashCode();
        }
        int i82 = (i81 + hashCode73) * 31;
        List<String> list12 = this.deprioritized;
        if (list12 == null) {
            hashCode74 = 0;
        } else {
            hashCode74 = list12.hashCode();
        }
        int i83 = (i82 + hashCode74) * 31;
        List<String> list13 = this.prioritized;
        if (list13 == null) {
            hashCode75 = 0;
        } else {
            hashCode75 = list13.hashCode();
        }
        int i84 = (i83 + hashCode75) * 31;
        String str49 = this.arrowVariant;
        if (str49 == null) {
            hashCode76 = 0;
        } else {
            hashCode76 = str49.hashCode();
        }
        int i85 = (i84 + hashCode76) * 31;
        Boolean bool7 = this.autoplay;
        if (bool7 == null) {
            hashCode77 = 0;
        } else {
            hashCode77 = bool7.hashCode();
        }
        int i86 = (i85 + hashCode77) * 31;
        String str50 = this.displayType;
        if (str50 == null) {
            hashCode78 = 0;
        } else {
            hashCode78 = str50.hashCode();
        }
        int i87 = (i86 + hashCode78) * 31;
        Boolean bool8 = this.expanded;
        if (bool8 != null) {
            i10 = bool8.hashCode();
        }
        return i87 + i10;
    }

    public final Boolean isSmall() {
        return this.isSmall;
    }

    @NotNull
    public String toString() {
        return "CmsContentEr(type=" + this.type + ", alignment=" + this.alignment + ", children=" + this.children + ", content=" + this.content + ", variant=" + this.variant + ", src=" + this.src + ", alt=" + this.alt + ", height=" + this.height + ", width=" + this.width + ", href=" + this.href + ", target=" + this.target + ", icon=" + this.icon + ", iconPosition=" + this.iconPosition + ", gaLabel=" + this.gaLabel + ", gaCategory=" + this.gaCategory + ", url=" + this.url + ", description=" + this.description + ", media=" + this.media + ", title=" + this.title + ", caption=" + this.caption + ", margin=" + this.margin + ", htmlTag=" + this.htmlTag + ", linkText=" + this.linkText + ", videoUrl=" + this.videoUrl + ", posterImage=" + this.posterImage + ", altText=" + this.altText + ", loop=" + this.loop + ", aspectRatio=" + this.aspectRatio + ", copyrightText=" + this.copyrightText + ", copyrightTextColor=" + this.copyrightTextColor + ", informationContent=" + this.informationContent + ", logoImage=" + this.logoImage + ", modelName=" + this.modelName + ", modelNameColor=" + this.modelNameColor + ", priceLabel=" + this.priceLabel + ", priceText=" + this.priceText + ", priceTextColor=" + this.priceTextColor + ", dualPriceOriginalTextColor=" + this.dualPriceOriginalTextColor + ", dualPriceOriginalAlignment=" + this.dualPriceOriginalAlignment + ", dualPriceOriginal=" + this.dualPriceOriginal + ", productName=" + this.productName + ", textColor=" + this.textColor + ", largePosterImage=" + this.largePosterImage + ", largeVideoRatio=" + this.largeVideoRatio + ", largeVideoUrl=" + this.largeVideoUrl + ", progressBar=" + this.progressBar + ", smallMediumPosterImage=" + this.smallMediumPosterImage + ", smallMediumVideoRatio=" + this.smallMediumVideoRatio + ", smallMediumVideoUrl=" + this.smallMediumVideoUrl + ", defaultIndex=" + this.defaultIndex + ", label=" + this.label + ", customContent=" + this.customContent + ", largeImageRatio=" + this.largeImageRatio + ", smallMediumImageRatio=" + this.smallMediumImageRatio + ", smallMediumImageUrl=" + this.smallMediumImageUrl + ", buttonLabel=" + this.buttonLabel + ", modalContents=" + this.modalContents + ", modalTitle=" + this.modalTitle + ", swipeable=" + this.swipeable + ", color=" + this.color + ", largeImageUrl=" + this.largeImageUrl + ", textAlign=" + this.textAlign + ", buttonContainer=" + this.buttonContainer + ", buttonText=" + this.buttonText + ", subCategoryId=" + this.subCategoryId + ", disabled=" + this.disabled + ", ecRenewal=" + this.ecRenewal + ", isSmall=" + this.isSmall + ", bottomLeftContent=" + this.bottomLeftContent + ", bottomRightContent=" + this.bottomRightContent + ", topLeftContent=" + this.topLeftContent + ", topRightContent=" + this.topRightContent + ", productIds=" + this.productIds + ", default=" + this.f2default + ", deprioritized=" + this.deprioritized + ", prioritized=" + this.prioritized + ", arrowVariant=" + this.arrowVariant + ", autoplay=" + this.autoplay + ", displayType=" + this.displayType + ", expanded=" + this.expanded + ')';
    }
}
