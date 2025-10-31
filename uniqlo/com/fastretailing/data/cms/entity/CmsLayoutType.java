package com.fastretailing.data.cms.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsLayoutType.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsLayoutType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsLayoutType[] $VALUES;

    @b("mediaCarousel")
    public static final CmsLayoutType MEDIA_CAROUSEL = new CmsLayoutType("MEDIA_CAROUSEL", 0);

    @b("singleMedia")
    public static final CmsLayoutType SINGLE_MEDIA = new CmsLayoutType("SINGLE_MEDIA", 1);

    @b("imagePlusText")
    public static final CmsLayoutType IMAGE_PLUS_TEXT = new CmsLayoutType("IMAGE_PLUS_TEXT", 2);

    @b("linkList")
    public static final CmsLayoutType LINK_LIST = new CmsLayoutType("LINK_LIST", 3);

    @b("banner")
    public static final CmsLayoutType BANNER = new CmsLayoutType("BANNER", 4);

    @b("category")
    public static final CmsLayoutType CATEGORY = new CmsLayoutType("CATEGORY", 5);

    @b("header")
    public static final CmsLayoutType HEADER = new CmsLayoutType("HEADER", 6);

    @b("recommendation")
    public static final CmsLayoutType RECOMMENDATION = new CmsLayoutType("RECOMMENDATION", 7);

    @b("mediaCarouselForImage")
    public static final CmsLayoutType MEDIA_CAROUSEL_FOR_IMAGE = new CmsLayoutType("MEDIA_CAROUSEL_FOR_IMAGE", 8);

    @b("linkImage")
    public static final CmsLayoutType LINK_IMAGE = new CmsLayoutType("LINK_IMAGE", 9);

    @b("text")
    public static final CmsLayoutType TEXT = new CmsLayoutType("TEXT", 10);

    @b("productCollection")
    public static final CmsLayoutType PRODUCT_COLLECTION = new CmsLayoutType("PRODUCT_COLLECTION", 11);

    @b("linkButton")
    public static final CmsLayoutType LINK_BUTTON = new CmsLayoutType("LINK_BUTTON", 12);

    @b("imageWithOverlayTextGrid")
    public static final CmsLayoutType IMAGE_WITH_OVERLAY_TEXT_GRID = new CmsLayoutType("IMAGE_WITH_OVERLAY_TEXT_GRID", 13);

    @b("linkText")
    public static final CmsLayoutType LINK_TEXT = new CmsLayoutType("LINK_TEXT", 14);

    @b("mediaBanner")
    public static final CmsLayoutType MEDIA_BANNER = new CmsLayoutType("MEDIA_BANNER", 15);

    @b("VerticalScrollGroupER")
    public static final CmsLayoutType VERTICAL_SCROLL_GROUP_ER = new CmsLayoutType("VERTICAL_SCROLL_GROUP_ER", 16);

    @b("TabER")
    public static final CmsLayoutType TAB_ER = new CmsLayoutType("TAB_ER", 17);

    @b("VerticalScrollER")
    public static final CmsLayoutType VERTICAL_SCROLL_ER = new CmsLayoutType("VERTICAL_SCROLL_ER", 18);

    @b("LinkER")
    public static final CmsLayoutType LINK_ER = new CmsLayoutType("LINK_ER", 19);

    @b("MediaBannerER")
    public static final CmsLayoutType MEDIA_BANNER_ER = new CmsLayoutType("MEDIA_BANNER_ER", 20);

    @b("ImageER")
    public static final CmsLayoutType IMAGE_ER = new CmsLayoutType("IMAGE_ER", 21);

    @b("VideoInlineER")
    public static final CmsLayoutType VIDEO_INLINE = new CmsLayoutType("VIDEO_INLINE", 22);

    private static final /* synthetic */ CmsLayoutType[] $values() {
        return new CmsLayoutType[]{MEDIA_CAROUSEL, SINGLE_MEDIA, IMAGE_PLUS_TEXT, LINK_LIST, BANNER, CATEGORY, HEADER, RECOMMENDATION, MEDIA_CAROUSEL_FOR_IMAGE, LINK_IMAGE, TEXT, PRODUCT_COLLECTION, LINK_BUTTON, IMAGE_WITH_OVERLAY_TEXT_GRID, LINK_TEXT, MEDIA_BANNER, VERTICAL_SCROLL_GROUP_ER, TAB_ER, VERTICAL_SCROLL_ER, LINK_ER, MEDIA_BANNER_ER, IMAGE_ER, VIDEO_INLINE};
    }

    static {
        CmsLayoutType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsLayoutType(String str, int i10) {
    }

    @NotNull
    public static a<CmsLayoutType> getEntries() {
        return $ENTRIES;
    }

    public static CmsLayoutType valueOf(String str) {
        return (CmsLayoutType) Enum.valueOf(CmsLayoutType.class, str);
    }

    public static CmsLayoutType[] values() {
        return (CmsLayoutType[]) $VALUES.clone();
    }
}
