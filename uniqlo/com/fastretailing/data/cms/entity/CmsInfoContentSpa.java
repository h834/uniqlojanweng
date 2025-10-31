package com.fastretailing.data.cms.entity;

import java.util.List;
import jh.m;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoContentSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoContentSpa {

    @b("_type")
    @NotNull
    private final String _type;

    @b("align")
    private final String align;

    @b("alignment")
    private final String alignment;

    @b("altText")
    private final String altText;

    @b("autoplay")
    private final Boolean autoplay;

    @b("buttonLabel")
    private final String buttonLabel;

    @b("categoryLink")
    private final String categoryLink;

    @b("categoryText")
    private final String categoryText;

    @b("children")
    private final List<CmsInfoContentSpa> children;

    @b("color")
    private final String color;

    @b("content")
    private final m content;

    @b("contentType")
    private final String contentType;

    @b("copyrightText")
    private final String copyrightText;

    @b("copyrightTextColor")
    private final String copyrightTextColor;

    @b("dataType")
    private final CmsDataType dataType;

    @b("delay")
    private final Integer delay;

    @b("description")
    private final String description;

    @b("disabled")
    private final Boolean disabled;

    @b("displayViewItemButton")
    private final Boolean displayViewItemButton;

    @b("dualPriceOriginal")
    private final String dualPriceOriginal;

    @b("dualPriceOriginalTextColor")
    private final String dualPriceOriginalTextColor;

    @b("filterType")
    private final String filterType;

    @b("flag")
    private final String flag;

    @b("flagColor")
    private final String flagColor;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("hashTag")
    private final String hashTag;

    @b("head")
    private final String head;

    @b("headColor")
    private final String headColor;

    @b("headingText")
    private final String headingText;

    @b("height")
    private final Integer height;

    @b("htmlTag")
    private final String htmlTag;

    @b("iconName")
    private final String iconName;

    @b("iconPosition")
    private final String iconPosition;

    @b("image")
    private final m image;

    @b("items")
    private final List<CmsInfoContentSpa> items;

    @b("label")
    private final String label;

    @b("largeImageRatio")
    private final String largeImageRatio;

    @b("largeImageUrl")
    private final String largeImageUrl;

    @b("layout")
    private final String layout;

    @b("link")
    private final String link;

    @b("logoImage")
    private final List<CmsImageSpa> logoImage;

    @b("loop")
    private final Boolean loop;

    @b("margins")
    private final String margins;

    @b("mobileVisibility")
    private final Boolean mobileVisibility;

    @b("modelName")
    private final String modelName;

    @b("modelNameColor")
    private final String modelNameColor;

    @b("priceColor")
    private final String priceColor;

    @b("priceLabel")
    private final String priceLabel;

    @b("priceSize")
    @NotNull
    private final PriceSizeType priceSize;

    @b("priceText")
    private final String priceText;

    @b("priceTextColor")
    private final String priceTextColor;

    @b("productIds")
    private final CmsProductId productIds;

    @b("productIdsAndColors")
    private final CmsProductIdsAndColors productIdsAndColors;

    @b("productName")
    private final String productName;

    @b("productPrice")
    private final String productPrice;

    @b("productPriceSecond")
    private final String productPriceSecond;

    @b("scheme")
    private final String scheme;

    @b("schemeForRecoPF")
    private final String schemeForRecoPF;

    @b("smallMediumImageRatio")
    private final String smallMediumImageRatio;

    @b("smallMediumImageUrl")
    private final String smallMediumImageUrl;

    @b("smallMediumPosterImage")
    private final String smallMediumPosterImage;

    @b("smallMediumVideoUrl")
    private final String smallMediumVideoUrl;

    @b("spaces")
    private final CmsSpaces spaces;

    @b("src")
    private final String src;

    @b("styleIds")
    private final List<String> styleIds;

    @b("subContent")
    private final m subContent;

    @b("text")
    private final String text;

    @b("textColor")
    private final String textColor;

    @b("textWithProductPrice")
    private final String textWithProductPrice;

    @b("textWithProductPriceSecond")
    private final String textWithProductPriceSecond;

    @b("title")
    private final String title;

    @b("type")
    private final String type;

    @b("url")
    private final String url;

    @b("viewItemButtonText")
    private final String viewItemButtonText;

    @b("width")
    private final Integer width;

    public CmsInfoContentSpa(@NotNull String _type, m mVar, m mVar2, Boolean bool, Integer num, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool3, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, CmsProductId cmsProductId, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, List<CmsImageSpa> list, String str33, String str34, String str35, String str36, String str37, Boolean bool4, String str38, Integer num2, Integer num3, CmsSpaces cmsSpaces, String str39, List<String> list2, CmsDataType cmsDataType, String str40, String str41, CmsProductIdsAndColors cmsProductIdsAndColors, String str42, String str43, String str44, Boolean bool5, String str45, String str46, String str47, String str48, @NotNull PriceSizeType priceSize, String str49, String str50, List<CmsInfoContentSpa> list3, List<CmsInfoContentSpa> list4, m mVar3, String str51, String str52, String str53, String str54, String str55) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(priceSize, "priceSize");
        this._type = _type;
        this.content = mVar;
        this.subContent = mVar2;
        this.autoplay = bool;
        this.delay = num;
        this.mobileVisibility = bool2;
        this.htmlTag = str;
        this.type = str2;
        this.layout = str3;
        this.label = str4;
        this.url = str5;
        this.link = str6;
        this.categoryLink = str7;
        this.disabled = bool3;
        this.align = str8;
        this.alignment = str9;
        this.iconName = str10;
        this.iconPosition = str11;
        this.margins = str12;
        this.title = str13;
        this.text = str14;
        this.headingText = str15;
        this.description = str16;
        this.color = str17;
        this.textColor = str18;
        this.productIds = cmsProductId;
        this.productPrice = str19;
        this.priceText = str20;
        this.priceLabel = str21;
        this.priceColor = str22;
        this.priceTextColor = str23;
        this.flag = str24;
        this.flagColor = str25;
        this.buttonLabel = str26;
        this.productName = str27;
        this.modelName = str28;
        this.modelNameColor = str29;
        this.copyrightText = str30;
        this.copyrightTextColor = str31;
        this.categoryText = str32;
        this.logoImage = list;
        this.largeImageUrl = str33;
        this.smallMediumImageUrl = str34;
        this.smallMediumVideoUrl = str35;
        this.smallMediumPosterImage = str36;
        this.src = str37;
        this.loop = bool4;
        this.altText = str38;
        this.height = num2;
        this.width = num3;
        this.spaces = cmsSpaces;
        this.scheme = str39;
        this.styleIds = list2;
        this.dataType = cmsDataType;
        this.filterType = str40;
        this.hashTag = str41;
        this.productIdsAndColors = cmsProductIdsAndColors;
        this.contentType = str42;
        this.gaCategory = str43;
        this.gaLabel = str44;
        this.displayViewItemButton = bool5;
        this.viewItemButtonText = str45;
        this.textWithProductPrice = str46;
        this.textWithProductPriceSecond = str47;
        this.productPriceSecond = str48;
        this.priceSize = priceSize;
        this.head = str49;
        this.headColor = str50;
        this.children = list3;
        this.items = list4;
        this.image = mVar3;
        this.smallMediumImageRatio = str51;
        this.largeImageRatio = str52;
        this.dualPriceOriginal = str53;
        this.dualPriceOriginalTextColor = str54;
        this.schemeForRecoPF = str55;
    }

    @NotNull
    public final String component1() {
        return this._type;
    }

    public final String component10() {
        return this.label;
    }

    public final String component11() {
        return this.url;
    }

    public final String component12() {
        return this.link;
    }

    public final String component13() {
        return this.categoryLink;
    }

    public final Boolean component14() {
        return this.disabled;
    }

    public final String component15() {
        return this.align;
    }

    public final String component16() {
        return this.alignment;
    }

    public final String component17() {
        return this.iconName;
    }

    public final String component18() {
        return this.iconPosition;
    }

    public final String component19() {
        return this.margins;
    }

    public final m component2() {
        return this.content;
    }

    public final String component20() {
        return this.title;
    }

    public final String component21() {
        return this.text;
    }

    public final String component22() {
        return this.headingText;
    }

    public final String component23() {
        return this.description;
    }

    public final String component24() {
        return this.color;
    }

    public final String component25() {
        return this.textColor;
    }

    public final CmsProductId component26() {
        return this.productIds;
    }

    public final String component27() {
        return this.productPrice;
    }

    public final String component28() {
        return this.priceText;
    }

    public final String component29() {
        return this.priceLabel;
    }

    public final m component3() {
        return this.subContent;
    }

    public final String component30() {
        return this.priceColor;
    }

    public final String component31() {
        return this.priceTextColor;
    }

    public final String component32() {
        return this.flag;
    }

    public final String component33() {
        return this.flagColor;
    }

    public final String component34() {
        return this.buttonLabel;
    }

    public final String component35() {
        return this.productName;
    }

    public final String component36() {
        return this.modelName;
    }

    public final String component37() {
        return this.modelNameColor;
    }

    public final String component38() {
        return this.copyrightText;
    }

    public final String component39() {
        return this.copyrightTextColor;
    }

    public final Boolean component4() {
        return this.autoplay;
    }

    public final String component40() {
        return this.categoryText;
    }

    public final List<CmsImageSpa> component41() {
        return this.logoImage;
    }

    public final String component42() {
        return this.largeImageUrl;
    }

    public final String component43() {
        return this.smallMediumImageUrl;
    }

    public final String component44() {
        return this.smallMediumVideoUrl;
    }

    public final String component45() {
        return this.smallMediumPosterImage;
    }

    public final String component46() {
        return this.src;
    }

    public final Boolean component47() {
        return this.loop;
    }

    public final String component48() {
        return this.altText;
    }

    public final Integer component49() {
        return this.height;
    }

    public final Integer component5() {
        return this.delay;
    }

    public final Integer component50() {
        return this.width;
    }

    public final CmsSpaces component51() {
        return this.spaces;
    }

    public final String component52() {
        return this.scheme;
    }

    public final List<String> component53() {
        return this.styleIds;
    }

    public final CmsDataType component54() {
        return this.dataType;
    }

    public final String component55() {
        return this.filterType;
    }

    public final String component56() {
        return this.hashTag;
    }

    public final CmsProductIdsAndColors component57() {
        return this.productIdsAndColors;
    }

    public final String component58() {
        return this.contentType;
    }

    public final String component59() {
        return this.gaCategory;
    }

    public final Boolean component6() {
        return this.mobileVisibility;
    }

    public final String component60() {
        return this.gaLabel;
    }

    public final Boolean component61() {
        return this.displayViewItemButton;
    }

    public final String component62() {
        return this.viewItemButtonText;
    }

    public final String component63() {
        return this.textWithProductPrice;
    }

    public final String component64() {
        return this.textWithProductPriceSecond;
    }

    public final String component65() {
        return this.productPriceSecond;
    }

    @NotNull
    public final PriceSizeType component66() {
        return this.priceSize;
    }

    public final String component67() {
        return this.head;
    }

    public final String component68() {
        return this.headColor;
    }

    public final List<CmsInfoContentSpa> component69() {
        return this.children;
    }

    public final String component7() {
        return this.htmlTag;
    }

    public final List<CmsInfoContentSpa> component70() {
        return this.items;
    }

    public final m component71() {
        return this.image;
    }

    public final String component72() {
        return this.smallMediumImageRatio;
    }

    public final String component73() {
        return this.largeImageRatio;
    }

    public final String component74() {
        return this.dualPriceOriginal;
    }

    public final String component75() {
        return this.dualPriceOriginalTextColor;
    }

    public final String component76() {
        return this.schemeForRecoPF;
    }

    public final String component8() {
        return this.type;
    }

    public final String component9() {
        return this.layout;
    }

    @NotNull
    public final CmsInfoContentSpa copy(@NotNull String _type, m mVar, m mVar2, Boolean bool, Integer num, Boolean bool2, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool3, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, CmsProductId cmsProductId, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, List<CmsImageSpa> list, String str33, String str34, String str35, String str36, String str37, Boolean bool4, String str38, Integer num2, Integer num3, CmsSpaces cmsSpaces, String str39, List<String> list2, CmsDataType cmsDataType, String str40, String str41, CmsProductIdsAndColors cmsProductIdsAndColors, String str42, String str43, String str44, Boolean bool5, String str45, String str46, String str47, String str48, @NotNull PriceSizeType priceSize, String str49, String str50, List<CmsInfoContentSpa> list3, List<CmsInfoContentSpa> list4, m mVar3, String str51, String str52, String str53, String str54, String str55) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        Intrinsics.checkNotNullParameter(priceSize, "priceSize");
        return new CmsInfoContentSpa(_type, mVar, mVar2, bool, num, bool2, str, str2, str3, str4, str5, str6, str7, bool3, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, cmsProductId, str19, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, list, str33, str34, str35, str36, str37, bool4, str38, num2, num3, cmsSpaces, str39, list2, cmsDataType, str40, str41, cmsProductIdsAndColors, str42, str43, str44, bool5, str45, str46, str47, str48, priceSize, str49, str50, list3, list4, mVar3, str51, str52, str53, str54, str55);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoContentSpa)) {
            return false;
        }
        CmsInfoContentSpa cmsInfoContentSpa = (CmsInfoContentSpa) obj;
        if (Intrinsics.a(this._type, cmsInfoContentSpa._type) && Intrinsics.a(this.content, cmsInfoContentSpa.content) && Intrinsics.a(this.subContent, cmsInfoContentSpa.subContent) && Intrinsics.a(this.autoplay, cmsInfoContentSpa.autoplay) && Intrinsics.a(this.delay, cmsInfoContentSpa.delay) && Intrinsics.a(this.mobileVisibility, cmsInfoContentSpa.mobileVisibility) && Intrinsics.a(this.htmlTag, cmsInfoContentSpa.htmlTag) && Intrinsics.a(this.type, cmsInfoContentSpa.type) && Intrinsics.a(this.layout, cmsInfoContentSpa.layout) && Intrinsics.a(this.label, cmsInfoContentSpa.label) && Intrinsics.a(this.url, cmsInfoContentSpa.url) && Intrinsics.a(this.link, cmsInfoContentSpa.link) && Intrinsics.a(this.categoryLink, cmsInfoContentSpa.categoryLink) && Intrinsics.a(this.disabled, cmsInfoContentSpa.disabled) && Intrinsics.a(this.align, cmsInfoContentSpa.align) && Intrinsics.a(this.alignment, cmsInfoContentSpa.alignment) && Intrinsics.a(this.iconName, cmsInfoContentSpa.iconName) && Intrinsics.a(this.iconPosition, cmsInfoContentSpa.iconPosition) && Intrinsics.a(this.margins, cmsInfoContentSpa.margins) && Intrinsics.a(this.title, cmsInfoContentSpa.title) && Intrinsics.a(this.text, cmsInfoContentSpa.text) && Intrinsics.a(this.headingText, cmsInfoContentSpa.headingText) && Intrinsics.a(this.description, cmsInfoContentSpa.description) && Intrinsics.a(this.color, cmsInfoContentSpa.color) && Intrinsics.a(this.textColor, cmsInfoContentSpa.textColor) && Intrinsics.a(this.productIds, cmsInfoContentSpa.productIds) && Intrinsics.a(this.productPrice, cmsInfoContentSpa.productPrice) && Intrinsics.a(this.priceText, cmsInfoContentSpa.priceText) && Intrinsics.a(this.priceLabel, cmsInfoContentSpa.priceLabel) && Intrinsics.a(this.priceColor, cmsInfoContentSpa.priceColor) && Intrinsics.a(this.priceTextColor, cmsInfoContentSpa.priceTextColor) && Intrinsics.a(this.flag, cmsInfoContentSpa.flag) && Intrinsics.a(this.flagColor, cmsInfoContentSpa.flagColor) && Intrinsics.a(this.buttonLabel, cmsInfoContentSpa.buttonLabel) && Intrinsics.a(this.productName, cmsInfoContentSpa.productName) && Intrinsics.a(this.modelName, cmsInfoContentSpa.modelName) && Intrinsics.a(this.modelNameColor, cmsInfoContentSpa.modelNameColor) && Intrinsics.a(this.copyrightText, cmsInfoContentSpa.copyrightText) && Intrinsics.a(this.copyrightTextColor, cmsInfoContentSpa.copyrightTextColor) && Intrinsics.a(this.categoryText, cmsInfoContentSpa.categoryText) && Intrinsics.a(this.logoImage, cmsInfoContentSpa.logoImage) && Intrinsics.a(this.largeImageUrl, cmsInfoContentSpa.largeImageUrl) && Intrinsics.a(this.smallMediumImageUrl, cmsInfoContentSpa.smallMediumImageUrl) && Intrinsics.a(this.smallMediumVideoUrl, cmsInfoContentSpa.smallMediumVideoUrl) && Intrinsics.a(this.smallMediumPosterImage, cmsInfoContentSpa.smallMediumPosterImage) && Intrinsics.a(this.src, cmsInfoContentSpa.src) && Intrinsics.a(this.loop, cmsInfoContentSpa.loop) && Intrinsics.a(this.altText, cmsInfoContentSpa.altText) && Intrinsics.a(this.height, cmsInfoContentSpa.height) && Intrinsics.a(this.width, cmsInfoContentSpa.width) && this.spaces == cmsInfoContentSpa.spaces && Intrinsics.a(this.scheme, cmsInfoContentSpa.scheme) && Intrinsics.a(this.styleIds, cmsInfoContentSpa.styleIds) && this.dataType == cmsInfoContentSpa.dataType && Intrinsics.a(this.filterType, cmsInfoContentSpa.filterType) && Intrinsics.a(this.hashTag, cmsInfoContentSpa.hashTag) && Intrinsics.a(this.productIdsAndColors, cmsInfoContentSpa.productIdsAndColors) && Intrinsics.a(this.contentType, cmsInfoContentSpa.contentType) && Intrinsics.a(this.gaCategory, cmsInfoContentSpa.gaCategory) && Intrinsics.a(this.gaLabel, cmsInfoContentSpa.gaLabel) && Intrinsics.a(this.displayViewItemButton, cmsInfoContentSpa.displayViewItemButton) && Intrinsics.a(this.viewItemButtonText, cmsInfoContentSpa.viewItemButtonText) && Intrinsics.a(this.textWithProductPrice, cmsInfoContentSpa.textWithProductPrice) && Intrinsics.a(this.textWithProductPriceSecond, cmsInfoContentSpa.textWithProductPriceSecond) && Intrinsics.a(this.productPriceSecond, cmsInfoContentSpa.productPriceSecond) && this.priceSize == cmsInfoContentSpa.priceSize && Intrinsics.a(this.head, cmsInfoContentSpa.head) && Intrinsics.a(this.headColor, cmsInfoContentSpa.headColor) && Intrinsics.a(this.children, cmsInfoContentSpa.children) && Intrinsics.a(this.items, cmsInfoContentSpa.items) && Intrinsics.a(this.image, cmsInfoContentSpa.image) && Intrinsics.a(this.smallMediumImageRatio, cmsInfoContentSpa.smallMediumImageRatio) && Intrinsics.a(this.largeImageRatio, cmsInfoContentSpa.largeImageRatio) && Intrinsics.a(this.dualPriceOriginal, cmsInfoContentSpa.dualPriceOriginal) && Intrinsics.a(this.dualPriceOriginalTextColor, cmsInfoContentSpa.dualPriceOriginalTextColor) && Intrinsics.a(this.schemeForRecoPF, cmsInfoContentSpa.schemeForRecoPF)) {
            return true;
        }
        return false;
    }

    public final String getAlign() {
        return this.align;
    }

    public final String getAlignment() {
        return this.alignment;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final Boolean getAutoplay() {
        return this.autoplay;
    }

    public final String getButtonLabel() {
        return this.buttonLabel;
    }

    public final String getCategoryLink() {
        return this.categoryLink;
    }

    public final String getCategoryText() {
        return this.categoryText;
    }

    public final List<CmsInfoContentSpa> getChildren() {
        return this.children;
    }

    public final String getColor() {
        return this.color;
    }

    public final m getContent() {
        return this.content;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getCopyrightText() {
        return this.copyrightText;
    }

    public final String getCopyrightTextColor() {
        return this.copyrightTextColor;
    }

    public final CmsDataType getDataType() {
        return this.dataType;
    }

    public final Integer getDelay() {
        return this.delay;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getDisabled() {
        return this.disabled;
    }

    public final Boolean getDisplayViewItemButton() {
        return this.displayViewItemButton;
    }

    public final String getDualPriceOriginal() {
        return this.dualPriceOriginal;
    }

    public final String getDualPriceOriginalTextColor() {
        return this.dualPriceOriginalTextColor;
    }

    public final String getFilterType() {
        return this.filterType;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getFlagColor() {
        return this.flagColor;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getHashTag() {
        return this.hashTag;
    }

    public final String getHead() {
        return this.head;
    }

    public final String getHeadColor() {
        return this.headColor;
    }

    public final String getHeadingText() {
        return this.headingText;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getHtmlTag() {
        return this.htmlTag;
    }

    public final String getIconName() {
        return this.iconName;
    }

    public final String getIconPosition() {
        return this.iconPosition;
    }

    public final m getImage() {
        return this.image;
    }

    public final List<CmsInfoContentSpa> getItems() {
        return this.items;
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

    public final String getLayout() {
        return this.layout;
    }

    public final String getLink() {
        return this.link;
    }

    public final List<CmsImageSpa> getLogoImage() {
        return this.logoImage;
    }

    public final Boolean getLoop() {
        return this.loop;
    }

    public final String getMargins() {
        return this.margins;
    }

    public final Boolean getMobileVisibility() {
        return this.mobileVisibility;
    }

    public final String getModelName() {
        return this.modelName;
    }

    public final String getModelNameColor() {
        return this.modelNameColor;
    }

    public final String getPriceColor() {
        return this.priceColor;
    }

    public final String getPriceLabel() {
        return this.priceLabel;
    }

    @NotNull
    public final PriceSizeType getPriceSize() {
        return this.priceSize;
    }

    public final String getPriceText() {
        return this.priceText;
    }

    public final String getPriceTextColor() {
        return this.priceTextColor;
    }

    public final CmsProductId getProductIds() {
        return this.productIds;
    }

    public final CmsProductIdsAndColors getProductIdsAndColors() {
        return this.productIdsAndColors;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final String getProductPrice() {
        return this.productPrice;
    }

    public final String getProductPriceSecond() {
        return this.productPriceSecond;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSchemeForRecoPF() {
        return this.schemeForRecoPF;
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

    public final String getSmallMediumVideoUrl() {
        return this.smallMediumVideoUrl;
    }

    public final CmsSpaces getSpaces() {
        return this.spaces;
    }

    public final String getSrc() {
        return this.src;
    }

    public final List<String> getStyleIds() {
        return this.styleIds;
    }

    public final m getSubContent() {
        return this.subContent;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTextColor() {
        return this.textColor;
    }

    public final String getTextWithProductPrice() {
        return this.textWithProductPrice;
    }

    public final String getTextWithProductPriceSecond() {
        return this.textWithProductPriceSecond;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getViewItemButtonText() {
        return this.viewItemButtonText;
    }

    public final Integer getWidth() {
        return this.width;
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
        int hashCode74 = this._type.hashCode() * 31;
        m mVar = this.content;
        int i10 = 0;
        if (mVar == null) {
            hashCode = 0;
        } else {
            hashCode = mVar.hashCode();
        }
        int i11 = (hashCode74 + hashCode) * 31;
        m mVar2 = this.subContent;
        if (mVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = mVar2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.autoplay;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num = this.delay;
        if (num == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Boolean bool2 = this.mobileVisibility;
        if (bool2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str = this.htmlTag;
        if (str == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str2 = this.type;
        if (str2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str2.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str3 = this.layout;
        if (str3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str3.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str4 = this.label;
        if (str4 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str4.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str5 = this.url;
        if (str5 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str5.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str6 = this.link;
        if (str6 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str6.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str7 = this.categoryLink;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Boolean bool3 = this.disabled;
        if (bool3 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = bool3.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str8 = this.align;
        if (str8 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str8.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str9 = this.alignment;
        if (str9 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str9.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str10 = this.iconName;
        if (str10 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str10.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str11 = this.iconPosition;
        if (str11 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str11.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        String str12 = this.margins;
        if (str12 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str12.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        String str13 = this.title;
        if (str13 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str13.hashCode();
        }
        int i29 = (i28 + hashCode19) * 31;
        String str14 = this.text;
        if (str14 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str14.hashCode();
        }
        int i30 = (i29 + hashCode20) * 31;
        String str15 = this.headingText;
        if (str15 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str15.hashCode();
        }
        int i31 = (i30 + hashCode21) * 31;
        String str16 = this.description;
        if (str16 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str16.hashCode();
        }
        int i32 = (i31 + hashCode22) * 31;
        String str17 = this.color;
        if (str17 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str17.hashCode();
        }
        int i33 = (i32 + hashCode23) * 31;
        String str18 = this.textColor;
        if (str18 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str18.hashCode();
        }
        int i34 = (i33 + hashCode24) * 31;
        CmsProductId cmsProductId = this.productIds;
        if (cmsProductId == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = cmsProductId.hashCode();
        }
        int i35 = (i34 + hashCode25) * 31;
        String str19 = this.productPrice;
        if (str19 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str19.hashCode();
        }
        int i36 = (i35 + hashCode26) * 31;
        String str20 = this.priceText;
        if (str20 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = str20.hashCode();
        }
        int i37 = (i36 + hashCode27) * 31;
        String str21 = this.priceLabel;
        if (str21 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str21.hashCode();
        }
        int i38 = (i37 + hashCode28) * 31;
        String str22 = this.priceColor;
        if (str22 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str22.hashCode();
        }
        int i39 = (i38 + hashCode29) * 31;
        String str23 = this.priceTextColor;
        if (str23 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = str23.hashCode();
        }
        int i40 = (i39 + hashCode30) * 31;
        String str24 = this.flag;
        if (str24 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = str24.hashCode();
        }
        int i41 = (i40 + hashCode31) * 31;
        String str25 = this.flagColor;
        if (str25 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = str25.hashCode();
        }
        int i42 = (i41 + hashCode32) * 31;
        String str26 = this.buttonLabel;
        if (str26 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = str26.hashCode();
        }
        int i43 = (i42 + hashCode33) * 31;
        String str27 = this.productName;
        if (str27 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str27.hashCode();
        }
        int i44 = (i43 + hashCode34) * 31;
        String str28 = this.modelName;
        if (str28 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str28.hashCode();
        }
        int i45 = (i44 + hashCode35) * 31;
        String str29 = this.modelNameColor;
        if (str29 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = str29.hashCode();
        }
        int i46 = (i45 + hashCode36) * 31;
        String str30 = this.copyrightText;
        if (str30 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = str30.hashCode();
        }
        int i47 = (i46 + hashCode37) * 31;
        String str31 = this.copyrightTextColor;
        if (str31 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = str31.hashCode();
        }
        int i48 = (i47 + hashCode38) * 31;
        String str32 = this.categoryText;
        if (str32 == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = str32.hashCode();
        }
        int i49 = (i48 + hashCode39) * 31;
        List<CmsImageSpa> list = this.logoImage;
        if (list == null) {
            hashCode40 = 0;
        } else {
            hashCode40 = list.hashCode();
        }
        int i50 = (i49 + hashCode40) * 31;
        String str33 = this.largeImageUrl;
        if (str33 == null) {
            hashCode41 = 0;
        } else {
            hashCode41 = str33.hashCode();
        }
        int i51 = (i50 + hashCode41) * 31;
        String str34 = this.smallMediumImageUrl;
        if (str34 == null) {
            hashCode42 = 0;
        } else {
            hashCode42 = str34.hashCode();
        }
        int i52 = (i51 + hashCode42) * 31;
        String str35 = this.smallMediumVideoUrl;
        if (str35 == null) {
            hashCode43 = 0;
        } else {
            hashCode43 = str35.hashCode();
        }
        int i53 = (i52 + hashCode43) * 31;
        String str36 = this.smallMediumPosterImage;
        if (str36 == null) {
            hashCode44 = 0;
        } else {
            hashCode44 = str36.hashCode();
        }
        int i54 = (i53 + hashCode44) * 31;
        String str37 = this.src;
        if (str37 == null) {
            hashCode45 = 0;
        } else {
            hashCode45 = str37.hashCode();
        }
        int i55 = (i54 + hashCode45) * 31;
        Boolean bool4 = this.loop;
        if (bool4 == null) {
            hashCode46 = 0;
        } else {
            hashCode46 = bool4.hashCode();
        }
        int i56 = (i55 + hashCode46) * 31;
        String str38 = this.altText;
        if (str38 == null) {
            hashCode47 = 0;
        } else {
            hashCode47 = str38.hashCode();
        }
        int i57 = (i56 + hashCode47) * 31;
        Integer num2 = this.height;
        if (num2 == null) {
            hashCode48 = 0;
        } else {
            hashCode48 = num2.hashCode();
        }
        int i58 = (i57 + hashCode48) * 31;
        Integer num3 = this.width;
        if (num3 == null) {
            hashCode49 = 0;
        } else {
            hashCode49 = num3.hashCode();
        }
        int i59 = (i58 + hashCode49) * 31;
        CmsSpaces cmsSpaces = this.spaces;
        if (cmsSpaces == null) {
            hashCode50 = 0;
        } else {
            hashCode50 = cmsSpaces.hashCode();
        }
        int i60 = (i59 + hashCode50) * 31;
        String str39 = this.scheme;
        if (str39 == null) {
            hashCode51 = 0;
        } else {
            hashCode51 = str39.hashCode();
        }
        int i61 = (i60 + hashCode51) * 31;
        List<String> list2 = this.styleIds;
        if (list2 == null) {
            hashCode52 = 0;
        } else {
            hashCode52 = list2.hashCode();
        }
        int i62 = (i61 + hashCode52) * 31;
        CmsDataType cmsDataType = this.dataType;
        if (cmsDataType == null) {
            hashCode53 = 0;
        } else {
            hashCode53 = cmsDataType.hashCode();
        }
        int i63 = (i62 + hashCode53) * 31;
        String str40 = this.filterType;
        if (str40 == null) {
            hashCode54 = 0;
        } else {
            hashCode54 = str40.hashCode();
        }
        int i64 = (i63 + hashCode54) * 31;
        String str41 = this.hashTag;
        if (str41 == null) {
            hashCode55 = 0;
        } else {
            hashCode55 = str41.hashCode();
        }
        int i65 = (i64 + hashCode55) * 31;
        CmsProductIdsAndColors cmsProductIdsAndColors = this.productIdsAndColors;
        if (cmsProductIdsAndColors == null) {
            hashCode56 = 0;
        } else {
            hashCode56 = cmsProductIdsAndColors.hashCode();
        }
        int i66 = (i65 + hashCode56) * 31;
        String str42 = this.contentType;
        if (str42 == null) {
            hashCode57 = 0;
        } else {
            hashCode57 = str42.hashCode();
        }
        int i67 = (i66 + hashCode57) * 31;
        String str43 = this.gaCategory;
        if (str43 == null) {
            hashCode58 = 0;
        } else {
            hashCode58 = str43.hashCode();
        }
        int i68 = (i67 + hashCode58) * 31;
        String str44 = this.gaLabel;
        if (str44 == null) {
            hashCode59 = 0;
        } else {
            hashCode59 = str44.hashCode();
        }
        int i69 = (i68 + hashCode59) * 31;
        Boolean bool5 = this.displayViewItemButton;
        if (bool5 == null) {
            hashCode60 = 0;
        } else {
            hashCode60 = bool5.hashCode();
        }
        int i70 = (i69 + hashCode60) * 31;
        String str45 = this.viewItemButtonText;
        if (str45 == null) {
            hashCode61 = 0;
        } else {
            hashCode61 = str45.hashCode();
        }
        int i71 = (i70 + hashCode61) * 31;
        String str46 = this.textWithProductPrice;
        if (str46 == null) {
            hashCode62 = 0;
        } else {
            hashCode62 = str46.hashCode();
        }
        int i72 = (i71 + hashCode62) * 31;
        String str47 = this.textWithProductPriceSecond;
        if (str47 == null) {
            hashCode63 = 0;
        } else {
            hashCode63 = str47.hashCode();
        }
        int i73 = (i72 + hashCode63) * 31;
        String str48 = this.productPriceSecond;
        if (str48 == null) {
            hashCode64 = 0;
        } else {
            hashCode64 = str48.hashCode();
        }
        int hashCode75 = (this.priceSize.hashCode() + ((i73 + hashCode64) * 31)) * 31;
        String str49 = this.head;
        if (str49 == null) {
            hashCode65 = 0;
        } else {
            hashCode65 = str49.hashCode();
        }
        int i74 = (hashCode75 + hashCode65) * 31;
        String str50 = this.headColor;
        if (str50 == null) {
            hashCode66 = 0;
        } else {
            hashCode66 = str50.hashCode();
        }
        int i75 = (i74 + hashCode66) * 31;
        List<CmsInfoContentSpa> list3 = this.children;
        if (list3 == null) {
            hashCode67 = 0;
        } else {
            hashCode67 = list3.hashCode();
        }
        int i76 = (i75 + hashCode67) * 31;
        List<CmsInfoContentSpa> list4 = this.items;
        if (list4 == null) {
            hashCode68 = 0;
        } else {
            hashCode68 = list4.hashCode();
        }
        int i77 = (i76 + hashCode68) * 31;
        m mVar3 = this.image;
        if (mVar3 == null) {
            hashCode69 = 0;
        } else {
            hashCode69 = mVar3.hashCode();
        }
        int i78 = (i77 + hashCode69) * 31;
        String str51 = this.smallMediumImageRatio;
        if (str51 == null) {
            hashCode70 = 0;
        } else {
            hashCode70 = str51.hashCode();
        }
        int i79 = (i78 + hashCode70) * 31;
        String str52 = this.largeImageRatio;
        if (str52 == null) {
            hashCode71 = 0;
        } else {
            hashCode71 = str52.hashCode();
        }
        int i80 = (i79 + hashCode71) * 31;
        String str53 = this.dualPriceOriginal;
        if (str53 == null) {
            hashCode72 = 0;
        } else {
            hashCode72 = str53.hashCode();
        }
        int i81 = (i80 + hashCode72) * 31;
        String str54 = this.dualPriceOriginalTextColor;
        if (str54 == null) {
            hashCode73 = 0;
        } else {
            hashCode73 = str54.hashCode();
        }
        int i82 = (i81 + hashCode73) * 31;
        String str55 = this.schemeForRecoPF;
        if (str55 != null) {
            i10 = str55.hashCode();
        }
        return i82 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoContentSpa(_type=");
        sb2.append(this._type);
        sb2.append(", content=");
        sb2.append(this.content);
        sb2.append(", subContent=");
        sb2.append(this.subContent);
        sb2.append(", autoplay=");
        sb2.append(this.autoplay);
        sb2.append(", delay=");
        sb2.append(this.delay);
        sb2.append(", mobileVisibility=");
        sb2.append(this.mobileVisibility);
        sb2.append(", htmlTag=");
        sb2.append(this.htmlTag);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", layout=");
        sb2.append(this.layout);
        sb2.append(", label=");
        sb2.append(this.label);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", link=");
        sb2.append(this.link);
        sb2.append(", categoryLink=");
        sb2.append(this.categoryLink);
        sb2.append(", disabled=");
        sb2.append(this.disabled);
        sb2.append(", align=");
        sb2.append(this.align);
        sb2.append(", alignment=");
        sb2.append(this.alignment);
        sb2.append(", iconName=");
        sb2.append(this.iconName);
        sb2.append(", iconPosition=");
        sb2.append(this.iconPosition);
        sb2.append(", margins=");
        sb2.append(this.margins);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", text=");
        sb2.append(this.text);
        sb2.append(", headingText=");
        sb2.append(this.headingText);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", color=");
        sb2.append(this.color);
        sb2.append(", textColor=");
        sb2.append(this.textColor);
        sb2.append(", productIds=");
        sb2.append(this.productIds);
        sb2.append(", productPrice=");
        sb2.append(this.productPrice);
        sb2.append(", priceText=");
        sb2.append(this.priceText);
        sb2.append(", priceLabel=");
        sb2.append(this.priceLabel);
        sb2.append(", priceColor=");
        sb2.append(this.priceColor);
        sb2.append(", priceTextColor=");
        sb2.append(this.priceTextColor);
        sb2.append(", flag=");
        sb2.append(this.flag);
        sb2.append(", flagColor=");
        sb2.append(this.flagColor);
        sb2.append(", buttonLabel=");
        sb2.append(this.buttonLabel);
        sb2.append(", productName=");
        sb2.append(this.productName);
        sb2.append(", modelName=");
        sb2.append(this.modelName);
        sb2.append(", modelNameColor=");
        sb2.append(this.modelNameColor);
        sb2.append(", copyrightText=");
        sb2.append(this.copyrightText);
        sb2.append(", copyrightTextColor=");
        sb2.append(this.copyrightTextColor);
        sb2.append(", categoryText=");
        sb2.append(this.categoryText);
        sb2.append(", logoImage=");
        sb2.append(this.logoImage);
        sb2.append(", largeImageUrl=");
        sb2.append(this.largeImageUrl);
        sb2.append(", smallMediumImageUrl=");
        sb2.append(this.smallMediumImageUrl);
        sb2.append(", smallMediumVideoUrl=");
        sb2.append(this.smallMediumVideoUrl);
        sb2.append(", smallMediumPosterImage=");
        sb2.append(this.smallMediumPosterImage);
        sb2.append(", src=");
        sb2.append(this.src);
        sb2.append(", loop=");
        sb2.append(this.loop);
        sb2.append(", altText=");
        sb2.append(this.altText);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", spaces=");
        sb2.append(this.spaces);
        sb2.append(", scheme=");
        sb2.append(this.scheme);
        sb2.append(", styleIds=");
        sb2.append(this.styleIds);
        sb2.append(", dataType=");
        sb2.append(this.dataType);
        sb2.append(", filterType=");
        sb2.append(this.filterType);
        sb2.append(", hashTag=");
        sb2.append(this.hashTag);
        sb2.append(", productIdsAndColors=");
        sb2.append(this.productIdsAndColors);
        sb2.append(", contentType=");
        sb2.append(this.contentType);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", displayViewItemButton=");
        sb2.append(this.displayViewItemButton);
        sb2.append(", viewItemButtonText=");
        sb2.append(this.viewItemButtonText);
        sb2.append(", textWithProductPrice=");
        sb2.append(this.textWithProductPrice);
        sb2.append(", textWithProductPriceSecond=");
        sb2.append(this.textWithProductPriceSecond);
        sb2.append(", productPriceSecond=");
        sb2.append(this.productPriceSecond);
        sb2.append(", priceSize=");
        sb2.append(this.priceSize);
        sb2.append(", head=");
        sb2.append(this.head);
        sb2.append(", headColor=");
        sb2.append(this.headColor);
        sb2.append(", children=");
        sb2.append(this.children);
        sb2.append(", items=");
        sb2.append(this.items);
        sb2.append(", image=");
        sb2.append(this.image);
        sb2.append(", smallMediumImageRatio=");
        sb2.append(this.smallMediumImageRatio);
        sb2.append(", largeImageRatio=");
        sb2.append(this.largeImageRatio);
        sb2.append(", dualPriceOriginal=");
        sb2.append(this.dualPriceOriginal);
        sb2.append(", dualPriceOriginalTextColor=");
        sb2.append(this.dualPriceOriginalTextColor);
        sb2.append(", schemeForRecoPF=");
        return androidx.activity.b.h(sb2, this.schemeForRecoPF, ')');
    }

    public /* synthetic */ CmsInfoContentSpa(String str, m mVar, m mVar2, Boolean bool, Integer num, Boolean bool2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool3, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, CmsProductId cmsProductId, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, String str32, String str33, List list, String str34, String str35, String str36, String str37, String str38, Boolean bool4, String str39, Integer num2, Integer num3, CmsSpaces cmsSpaces, String str40, List list2, CmsDataType cmsDataType, String str41, String str42, CmsProductIdsAndColors cmsProductIdsAndColors, String str43, String str44, String str45, Boolean bool5, String str46, String str47, String str48, String str49, PriceSizeType priceSizeType, String str50, String str51, List list3, List list4, m mVar3, String str52, String str53, String str54, String str55, String str56, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, mVar, mVar2, bool, num, bool2, str2, str3, str4, str5, str6, str7, str8, bool3, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, cmsProductId, str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, list, str34, str35, str36, str37, str38, (i11 & 16384) != 0 ? Boolean.FALSE : bool4, str39, num2, num3, cmsSpaces, str40, list2, cmsDataType, str41, str42, cmsProductIdsAndColors, str43, str44, str45, bool5, str46, str47, str48, str49, priceSizeType, str50, str51, list3, list4, mVar3, str52, str53, str54, str55, str56);
    }
}
