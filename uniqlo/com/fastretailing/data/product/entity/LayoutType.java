package com.fastretailing.data.product.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class LayoutType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ LayoutType[] $VALUES;

    @b("CmsTicker")
    public static final LayoutType CMS_TICKER = new LayoutType("CMS_TICKER", 0);

    @b("CmsImagePlusText")
    public static final LayoutType CMS_IMAGE_PLUS_TEXT = new LayoutType("CMS_IMAGE_PLUS_TEXT", 1);

    @b("CmsLink")
    public static final LayoutType CMS_LINK = new LayoutType("CMS_LINK", 2);

    @b("CmsImage")
    public static final LayoutType CMS_IMAGE = new LayoutType("CMS_IMAGE", 3);

    @b("CmsImagePlusTextCollection")
    public static final LayoutType CMS_IMAGE_PLUS_TEXT_COLLECTION = new LayoutType("CMS_IMAGE_PLUS_TEXT_COLLECTION", 4);

    @b("CmsProductCollection")
    public static final LayoutType CMS_PRODUCT_COLLECTION = new LayoutType("CMS_PRODUCT_COLLECTION", 5);

    @b("CmsHeading")
    public static final LayoutType CMS_HEADING = new LayoutType("CMS_HEADING", 6);
    public static final LayoutType NONE = new LayoutType("NONE", 7);

    private static final /* synthetic */ LayoutType[] $values() {
        return new LayoutType[]{CMS_TICKER, CMS_IMAGE_PLUS_TEXT, CMS_LINK, CMS_IMAGE, CMS_IMAGE_PLUS_TEXT_COLLECTION, CMS_PRODUCT_COLLECTION, CMS_HEADING, NONE};
    }

    static {
        LayoutType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private LayoutType(String str, int i10) {
    }

    @NotNull
    public static a<LayoutType> getEntries() {
        return $ENTRIES;
    }

    public static LayoutType valueOf(String str) {
        return (LayoutType) Enum.valueOf(LayoutType.class, str);
    }

    public static LayoutType[] values() {
        return (LayoutType[]) $VALUES.clone();
    }
}
