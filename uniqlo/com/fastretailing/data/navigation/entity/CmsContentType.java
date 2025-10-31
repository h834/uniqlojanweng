package com.fastretailing.data.navigation.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsContentType.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsContentType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsContentType[] $VALUES;

    @NotNull
    private final String key;

    @b("GenderCollectionER")
    public static final CmsContentType CMS_GENDER_COLLECTION = new CmsContentType("CMS_GENDER_COLLECTION", 0, "GenderCollectionER");

    @b("CmsFloatingTickers")
    public static final CmsContentType CMS_FLOATING_TICKERS = new CmsContentType("CMS_FLOATING_TICKERS", 1, "CmsFloatingTickers");

    @b("SpacerER")
    public static final CmsContentType SPACER = new CmsContentType("SPACER", 2, "SpacerER");

    @b("ContentsCardER")
    public static final CmsContentType CONTENTS_CARD = new CmsContentType("CONTENTS_CARD", 3, "ContentsCardER");

    @b("LinkTextER")
    public static final CmsContentType LINK_TEXT = new CmsContentType("LINK_TEXT", 4, "LinkTextER");

    @b("HeadingER")
    public static final CmsContentType HEADING = new CmsContentType("HEADING", 5, "HeadingER");

    @b("ImagePlusTextCollectionER")
    public static final CmsContentType IMAGE_PLUS_TEXT_COLLECTION = new CmsContentType("IMAGE_PLUS_TEXT_COLLECTION", 6, "ImagePlusTextCollectionER");

    @b("LinkER")
    public static final CmsContentType LINK = new CmsContentType("LINK", 7, "LinkER");

    @b("ImagePlusTextER")
    public static final CmsContentType IMAGE_PLUS_TEXT = new CmsContentType("IMAGE_PLUS_TEXT", 8, "ImagePlusTextER");

    @b("ClassListER")
    public static final CmsContentType CLASS_LIST = new CmsContentType("CLASS_LIST", 9, "ClassListER");

    @b("ClassItemER")
    public static final CmsContentType CLASS_ITEM = new CmsContentType("CLASS_ITEM", 10, "ClassItemER");

    @b("HorizontalRuleER")
    public static final CmsContentType HORIZONTAL_RULER = new CmsContentType("HORIZONTAL_RULER", 11, "HorizontalRuleER");

    @b("ImageER")
    public static final CmsContentType IMAGE = new CmsContentType("IMAGE", 12, "ImageER");

    @b("CategoryListER")
    public static final CmsContentType CATEGORY_LIST = new CmsContentType("CATEGORY_LIST", 13, "CategoryListER");

    @b("VideoInlineER")
    public static final CmsContentType VIDEO_IN_LINE = new CmsContentType("VIDEO_IN_LINE", 14, "VideoInlineER");

    @b("NoDat")
    public static final CmsContentType NO_DATA = new CmsContentType("NO_DATA", 15, "GenderCollectionER");

    @b("MediaBannerER")
    public static final CmsContentType MEDIA_BANNER = new CmsContentType("MEDIA_BANNER", 16, "MediaBannerER");

    @b("TabsER")
    public static final CmsContentType TABS_ER = new CmsContentType("TABS_ER", 17, "TabsER");

    @b("TabER")
    public static final CmsContentType TAB = new CmsContentType("TAB", 18, "TabER");

    @b("ButtonWithModalGroupER")
    public static final CmsContentType BUTTON_WITH_MODAL_GROUP = new CmsContentType("BUTTON_WITH_MODAL_GROUP", 19, "ButtonWithModalGroupER");

    @b("ButtonWithModalER")
    public static final CmsContentType BUTTON_WITH_MODAL = new CmsContentType("BUTTON_WITH_MODAL", 20, "ButtonWithModalER");

    @b("CaptionER")
    public static final CmsContentType CAPTION = new CmsContentType("CAPTION", 21, "CaptionER");

    @b("MediaWithProductsER")
    public static final CmsContentType MEDIA_WITH_PRODUCTS = new CmsContentType("MEDIA_WITH_PRODUCTS", 22, "MediaWithProductsER");

    @b("MediaEnhancementsER")
    public static final CmsContentType MEDIA_ENHANCEMENTS = new CmsContentType("MEDIA_ENHANCEMENTS", 23, "MediaEnhancementsER");

    @b("ButtonER")
    public static final CmsContentType BUTTON = new CmsContentType("BUTTON", 24, "ButtonER");

    @b("ProductCollectionER")
    public static final CmsContentType PRODUCT_COLLECTION = new CmsContentType("PRODUCT_COLLECTION", 25, "ProductCollectionER");

    @b("BodyER")
    public static final CmsContentType BODY = new CmsContentType("BODY", 26, "BodyER");

    @b("PLPTemplateER")
    public static final CmsContentType PLP_TEMPLATE = new CmsContentType("PLP_TEMPLATE", 27, "PLPTemplateER");

    @b("MediaCarouselER")
    public static final CmsContentType MEDIA_CAROUSEL = new CmsContentType("MEDIA_CAROUSEL", 28, "MediaCarouselER");

    @b("TextER")
    public static final CmsContentType TEXT = new CmsContentType("TEXT", 29, "TextER");

    @b("AnnotationER")
    public static final CmsContentType ANNOTATION = new CmsContentType("ANNOTATION", 30, "AnnotationER");

    @b("AccordionER")
    public static final CmsContentType ACCORDION = new CmsContentType("ACCORDION", 31, "AccordionER");

    private static final /* synthetic */ CmsContentType[] $values() {
        return new CmsContentType[]{CMS_GENDER_COLLECTION, CMS_FLOATING_TICKERS, SPACER, CONTENTS_CARD, LINK_TEXT, HEADING, IMAGE_PLUS_TEXT_COLLECTION, LINK, IMAGE_PLUS_TEXT, CLASS_LIST, CLASS_ITEM, HORIZONTAL_RULER, IMAGE, CATEGORY_LIST, VIDEO_IN_LINE, NO_DATA, MEDIA_BANNER, TABS_ER, TAB, BUTTON_WITH_MODAL_GROUP, BUTTON_WITH_MODAL, CAPTION, MEDIA_WITH_PRODUCTS, MEDIA_ENHANCEMENTS, BUTTON, PRODUCT_COLLECTION, BODY, PLP_TEMPLATE, MEDIA_CAROUSEL, TEXT, ANNOTATION, ACCORDION};
    }

    static {
        CmsContentType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsContentType(String str, int i10, String str2) {
        this.key = str2;
    }

    @NotNull
    public static a<CmsContentType> getEntries() {
        return $ENTRIES;
    }

    public static CmsContentType valueOf(String str) {
        return (CmsContentType) Enum.valueOf(CmsContentType.class, str);
    }

    public static CmsContentType[] values() {
        return (CmsContentType[]) $VALUES.clone();
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }
}
