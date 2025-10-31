package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoContent.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoContent {

    @b("_type")
    private final String _type;

    @b("align")
    private final String align;

    @b("autoPlay")
    private final Boolean autoPlay;

    @b("categoryId")
    private final String categoryId;

    @b("children")
    private final List<CmsInfoContentItemChild> children;

    @b("color")
    private final String color;

    @b("content")
    private final Object content;

    @b("contentsType")
    private final String contentsType;

    @b("defaultIndex")
    private final Integer defaultIndex;

    @b("description")
    private final String description;

    @b("enableAutoHide")
    private final Boolean enableAutoHide;

    @b("favoriteButtonHidden")
    private final Boolean favoriteButtonHidden;

    @b("filter")
    private final String filter;

    @b("formLabel")
    private final Boolean formLabel;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("gender")
    private final String gender;

    @b("genderCode")
    private final String genderCode;

    @b("hasNavigationButton")
    private final Boolean hasNavigationButton;

    @b("icon")
    private final String icon;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f7974id;

    @b("imageAlt")
    private final String imageAlt;

    @b("imageUrl")
    private final String imageUrl;

    @b("isFullScreen")
    private final Boolean isFullScreen;

    @b("items")
    private final List<CmsInfoContentItem> items;

    @b("label")
    private final String label;

    @b("link")
    private final String link;

    @b("linkText")
    private final String linkText;

    @b("linkTextIcon")
    private final String linkTextIcon;

    @b("linkUrl")
    private final String linkUrl;

    @b("marginType")
    private final String marginType;

    @b("margins")
    private final String margins;

    @b("pageType")
    private final String pageType;

    @b("scheme")
    private final String scheme;

    @b("selectedType")
    private final String selectedType;

    @b("target")
    private final String target;

    @b("type")
    private final String type;

    @b("uppercase")
    private final Boolean uppercase;

    @b("url")
    private final String url;

    @b("weak")
    private final Boolean weak;

    public CmsInfoContent(String str, Object obj, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, Boolean bool2, String str17, String str18, String str19, String str20, Boolean bool3, Integer num, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, List<CmsInfoContentItem> list, List<CmsInfoContentItemChild> list2) {
        this._type = str;
        this.content = obj;
        this.type = str2;
        this.label = str3;
        this.url = str4;
        this.linkUrl = str5;
        this.align = str6;
        this.color = str7;
        this.icon = str8;
        this.f7974id = str9;
        this.imageUrl = str10;
        this.link = str11;
        this.linkText = str12;
        this.linkTextIcon = str13;
        this.description = str14;
        this.target = str15;
        this.imageAlt = str16;
        this.formLabel = bool;
        this.uppercase = bool2;
        this.margins = str17;
        this.marginType = str18;
        this.gaCategory = str19;
        this.gaLabel = str20;
        this.weak = bool3;
        this.defaultIndex = num;
        this.enableAutoHide = bool4;
        this.hasNavigationButton = bool5;
        this.favoriteButtonHidden = bool6;
        this.autoPlay = bool7;
        this.isFullScreen = bool8;
        this.selectedType = str21;
        this.categoryId = str22;
        this.genderCode = str23;
        this.filter = str24;
        this.pageType = str25;
        this.scheme = str26;
        this.gender = str27;
        this.contentsType = str28;
        this.items = list;
        this.children = list2;
    }

    public final String component1() {
        return this._type;
    }

    public final String component10() {
        return this.f7974id;
    }

    public final String component11() {
        return this.imageUrl;
    }

    public final String component12() {
        return this.link;
    }

    public final String component13() {
        return this.linkText;
    }

    public final String component14() {
        return this.linkTextIcon;
    }

    public final String component15() {
        return this.description;
    }

    public final String component16() {
        return this.target;
    }

    public final String component17() {
        return this.imageAlt;
    }

    public final Boolean component18() {
        return this.formLabel;
    }

    public final Boolean component19() {
        return this.uppercase;
    }

    public final Object component2() {
        return this.content;
    }

    public final String component20() {
        return this.margins;
    }

    public final String component21() {
        return this.marginType;
    }

    public final String component22() {
        return this.gaCategory;
    }

    public final String component23() {
        return this.gaLabel;
    }

    public final Boolean component24() {
        return this.weak;
    }

    public final Integer component25() {
        return this.defaultIndex;
    }

    public final Boolean component26() {
        return this.enableAutoHide;
    }

    public final Boolean component27() {
        return this.hasNavigationButton;
    }

    public final Boolean component28() {
        return this.favoriteButtonHidden;
    }

    public final Boolean component29() {
        return this.autoPlay;
    }

    public final String component3() {
        return this.type;
    }

    public final Boolean component30() {
        return this.isFullScreen;
    }

    public final String component31() {
        return this.selectedType;
    }

    public final String component32() {
        return this.categoryId;
    }

    public final String component33() {
        return this.genderCode;
    }

    public final String component34() {
        return this.filter;
    }

    public final String component35() {
        return this.pageType;
    }

    public final String component36() {
        return this.scheme;
    }

    public final String component37() {
        return this.gender;
    }

    public final String component38() {
        return this.contentsType;
    }

    public final List<CmsInfoContentItem> component39() {
        return this.items;
    }

    public final String component4() {
        return this.label;
    }

    public final List<CmsInfoContentItemChild> component40() {
        return this.children;
    }

    public final String component5() {
        return this.url;
    }

    public final String component6() {
        return this.linkUrl;
    }

    public final String component7() {
        return this.align;
    }

    public final String component8() {
        return this.color;
    }

    public final String component9() {
        return this.icon;
    }

    @NotNull
    public final CmsInfoContent copy(String str, Object obj, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, Boolean bool, Boolean bool2, String str17, String str18, String str19, String str20, Boolean bool3, Integer num, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, List<CmsInfoContentItem> list, List<CmsInfoContentItemChild> list2) {
        return new CmsInfoContent(str, obj, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, bool, bool2, str17, str18, str19, str20, bool3, num, bool4, bool5, bool6, bool7, bool8, str21, str22, str23, str24, str25, str26, str27, str28, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoContent)) {
            return false;
        }
        CmsInfoContent cmsInfoContent = (CmsInfoContent) obj;
        if (Intrinsics.a(this._type, cmsInfoContent._type) && Intrinsics.a(this.content, cmsInfoContent.content) && Intrinsics.a(this.type, cmsInfoContent.type) && Intrinsics.a(this.label, cmsInfoContent.label) && Intrinsics.a(this.url, cmsInfoContent.url) && Intrinsics.a(this.linkUrl, cmsInfoContent.linkUrl) && Intrinsics.a(this.align, cmsInfoContent.align) && Intrinsics.a(this.color, cmsInfoContent.color) && Intrinsics.a(this.icon, cmsInfoContent.icon) && Intrinsics.a(this.f7974id, cmsInfoContent.f7974id) && Intrinsics.a(this.imageUrl, cmsInfoContent.imageUrl) && Intrinsics.a(this.link, cmsInfoContent.link) && Intrinsics.a(this.linkText, cmsInfoContent.linkText) && Intrinsics.a(this.linkTextIcon, cmsInfoContent.linkTextIcon) && Intrinsics.a(this.description, cmsInfoContent.description) && Intrinsics.a(this.target, cmsInfoContent.target) && Intrinsics.a(this.imageAlt, cmsInfoContent.imageAlt) && Intrinsics.a(this.formLabel, cmsInfoContent.formLabel) && Intrinsics.a(this.uppercase, cmsInfoContent.uppercase) && Intrinsics.a(this.margins, cmsInfoContent.margins) && Intrinsics.a(this.marginType, cmsInfoContent.marginType) && Intrinsics.a(this.gaCategory, cmsInfoContent.gaCategory) && Intrinsics.a(this.gaLabel, cmsInfoContent.gaLabel) && Intrinsics.a(this.weak, cmsInfoContent.weak) && Intrinsics.a(this.defaultIndex, cmsInfoContent.defaultIndex) && Intrinsics.a(this.enableAutoHide, cmsInfoContent.enableAutoHide) && Intrinsics.a(this.hasNavigationButton, cmsInfoContent.hasNavigationButton) && Intrinsics.a(this.favoriteButtonHidden, cmsInfoContent.favoriteButtonHidden) && Intrinsics.a(this.autoPlay, cmsInfoContent.autoPlay) && Intrinsics.a(this.isFullScreen, cmsInfoContent.isFullScreen) && Intrinsics.a(this.selectedType, cmsInfoContent.selectedType) && Intrinsics.a(this.categoryId, cmsInfoContent.categoryId) && Intrinsics.a(this.genderCode, cmsInfoContent.genderCode) && Intrinsics.a(this.filter, cmsInfoContent.filter) && Intrinsics.a(this.pageType, cmsInfoContent.pageType) && Intrinsics.a(this.scheme, cmsInfoContent.scheme) && Intrinsics.a(this.gender, cmsInfoContent.gender) && Intrinsics.a(this.contentsType, cmsInfoContent.contentsType) && Intrinsics.a(this.items, cmsInfoContent.items) && Intrinsics.a(this.children, cmsInfoContent.children)) {
            return true;
        }
        return false;
    }

    public final String getAlign() {
        return this.align;
    }

    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<CmsInfoContentItemChild> getChildren() {
        return this.children;
    }

    public final String getColor() {
        return this.color;
    }

    public final Object getContent() {
        return this.content;
    }

    public final String getContentsType() {
        return this.contentsType;
    }

    public final Integer getDefaultIndex() {
        return this.defaultIndex;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getEnableAutoHide() {
        return this.enableAutoHide;
    }

    public final Boolean getFavoriteButtonHidden() {
        return this.favoriteButtonHidden;
    }

    public final String getFilter() {
        return this.filter;
    }

    public final Boolean getFormLabel() {
        return this.formLabel;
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

    public final String getGenderCode() {
        return this.genderCode;
    }

    public final Boolean getHasNavigationButton() {
        return this.hasNavigationButton;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getId() {
        return this.f7974id;
    }

    public final String getImageAlt() {
        return this.imageAlt;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final List<CmsInfoContentItem> getItems() {
        return this.items;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getLinkText() {
        return this.linkText;
    }

    public final String getLinkTextIcon() {
        return this.linkTextIcon;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getMarginType() {
        return this.marginType;
    }

    public final String getMargins() {
        return this.margins;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSelectedType() {
        return this.selectedType;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean getUppercase() {
        return this.uppercase;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean getWeak() {
        return this.weak;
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
        String str = this._type;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Object obj = this.content;
        if (obj == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = obj.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.type;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.label;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.url;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.linkUrl;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str6 = this.align;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str7 = this.color;
        if (str7 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str7.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str8 = this.icon;
        if (str8 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str8.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str9 = this.f7974id;
        if (str9 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str9.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str10 = this.imageUrl;
        if (str10 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str10.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str11 = this.link;
        if (str11 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str11.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str12 = this.linkText;
        if (str12 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str12.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str13 = this.linkTextIcon;
        if (str13 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str13.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str14 = this.description;
        if (str14 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str14.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str15 = this.target;
        if (str15 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str15.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str16 = this.imageAlt;
        if (str16 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str16.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        Boolean bool = this.formLabel;
        if (bool == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = bool.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        Boolean bool2 = this.uppercase;
        if (bool2 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = bool2.hashCode();
        }
        int i29 = (i28 + hashCode19) * 31;
        String str17 = this.margins;
        if (str17 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str17.hashCode();
        }
        int i30 = (i29 + hashCode20) * 31;
        String str18 = this.marginType;
        if (str18 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str18.hashCode();
        }
        int i31 = (i30 + hashCode21) * 31;
        String str19 = this.gaCategory;
        if (str19 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str19.hashCode();
        }
        int i32 = (i31 + hashCode22) * 31;
        String str20 = this.gaLabel;
        if (str20 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str20.hashCode();
        }
        int i33 = (i32 + hashCode23) * 31;
        Boolean bool3 = this.weak;
        if (bool3 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = bool3.hashCode();
        }
        int i34 = (i33 + hashCode24) * 31;
        Integer num = this.defaultIndex;
        if (num == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = num.hashCode();
        }
        int i35 = (i34 + hashCode25) * 31;
        Boolean bool4 = this.enableAutoHide;
        if (bool4 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = bool4.hashCode();
        }
        int i36 = (i35 + hashCode26) * 31;
        Boolean bool5 = this.hasNavigationButton;
        if (bool5 == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = bool5.hashCode();
        }
        int i37 = (i36 + hashCode27) * 31;
        Boolean bool6 = this.favoriteButtonHidden;
        if (bool6 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = bool6.hashCode();
        }
        int i38 = (i37 + hashCode28) * 31;
        Boolean bool7 = this.autoPlay;
        if (bool7 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = bool7.hashCode();
        }
        int i39 = (i38 + hashCode29) * 31;
        Boolean bool8 = this.isFullScreen;
        if (bool8 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = bool8.hashCode();
        }
        int i40 = (i39 + hashCode30) * 31;
        String str21 = this.selectedType;
        if (str21 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = str21.hashCode();
        }
        int i41 = (i40 + hashCode31) * 31;
        String str22 = this.categoryId;
        if (str22 == null) {
            hashCode32 = 0;
        } else {
            hashCode32 = str22.hashCode();
        }
        int i42 = (i41 + hashCode32) * 31;
        String str23 = this.genderCode;
        if (str23 == null) {
            hashCode33 = 0;
        } else {
            hashCode33 = str23.hashCode();
        }
        int i43 = (i42 + hashCode33) * 31;
        String str24 = this.filter;
        if (str24 == null) {
            hashCode34 = 0;
        } else {
            hashCode34 = str24.hashCode();
        }
        int i44 = (i43 + hashCode34) * 31;
        String str25 = this.pageType;
        if (str25 == null) {
            hashCode35 = 0;
        } else {
            hashCode35 = str25.hashCode();
        }
        int i45 = (i44 + hashCode35) * 31;
        String str26 = this.scheme;
        if (str26 == null) {
            hashCode36 = 0;
        } else {
            hashCode36 = str26.hashCode();
        }
        int i46 = (i45 + hashCode36) * 31;
        String str27 = this.gender;
        if (str27 == null) {
            hashCode37 = 0;
        } else {
            hashCode37 = str27.hashCode();
        }
        int i47 = (i46 + hashCode37) * 31;
        String str28 = this.contentsType;
        if (str28 == null) {
            hashCode38 = 0;
        } else {
            hashCode38 = str28.hashCode();
        }
        int i48 = (i47 + hashCode38) * 31;
        List<CmsInfoContentItem> list = this.items;
        if (list == null) {
            hashCode39 = 0;
        } else {
            hashCode39 = list.hashCode();
        }
        int i49 = (i48 + hashCode39) * 31;
        List<CmsInfoContentItemChild> list2 = this.children;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return i49 + i10;
    }

    public final Boolean isFullScreen() {
        return this.isFullScreen;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoContent(_type=");
        sb2.append(this._type);
        sb2.append(", content=");
        sb2.append(this.content);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", label=");
        sb2.append(this.label);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", linkUrl=");
        sb2.append(this.linkUrl);
        sb2.append(", align=");
        sb2.append(this.align);
        sb2.append(", color=");
        sb2.append(this.color);
        sb2.append(", icon=");
        sb2.append(this.icon);
        sb2.append(", id=");
        sb2.append(this.f7974id);
        sb2.append(", imageUrl=");
        sb2.append(this.imageUrl);
        sb2.append(", link=");
        sb2.append(this.link);
        sb2.append(", linkText=");
        sb2.append(this.linkText);
        sb2.append(", linkTextIcon=");
        sb2.append(this.linkTextIcon);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", imageAlt=");
        sb2.append(this.imageAlt);
        sb2.append(", formLabel=");
        sb2.append(this.formLabel);
        sb2.append(", uppercase=");
        sb2.append(this.uppercase);
        sb2.append(", margins=");
        sb2.append(this.margins);
        sb2.append(", marginType=");
        sb2.append(this.marginType);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", weak=");
        sb2.append(this.weak);
        sb2.append(", defaultIndex=");
        sb2.append(this.defaultIndex);
        sb2.append(", enableAutoHide=");
        sb2.append(this.enableAutoHide);
        sb2.append(", hasNavigationButton=");
        sb2.append(this.hasNavigationButton);
        sb2.append(", favoriteButtonHidden=");
        sb2.append(this.favoriteButtonHidden);
        sb2.append(", autoPlay=");
        sb2.append(this.autoPlay);
        sb2.append(", isFullScreen=");
        sb2.append(this.isFullScreen);
        sb2.append(", selectedType=");
        sb2.append(this.selectedType);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", genderCode=");
        sb2.append(this.genderCode);
        sb2.append(", filter=");
        sb2.append(this.filter);
        sb2.append(", pageType=");
        sb2.append(this.pageType);
        sb2.append(", scheme=");
        sb2.append(this.scheme);
        sb2.append(", gender=");
        sb2.append(this.gender);
        sb2.append(", contentsType=");
        sb2.append(this.contentsType);
        sb2.append(", items=");
        sb2.append(this.items);
        sb2.append(", children=");
        return x.j(sb2, this.children, ')');
    }
}
