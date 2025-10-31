package com.fastretailing.data.navigation.entity;

import fs.a;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CmsContentVariantType.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsContentVariantType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CmsContentVariantType[] $VALUES;

    @NotNull
    private final String variantKey;

    @b("navigation-fullscreen")
    public static final CmsContentVariantType NAVIGATION_FULLSCREEN = new CmsContentVariantType("NAVIGATION_FULLSCREEN", 0, "navigation-fullscreen");

    @b("classCategoryItem")
    public static final CmsContentVariantType CLASS_CATEGORY_ITEM = new CmsContentVariantType("CLASS_CATEGORY_ITEM", 1, "classCategoryItem");

    @b("navigation-contained")
    public static final CmsContentVariantType NAVIGATION_CONTAINED = new CmsContentVariantType("NAVIGATION_CONTAINED", 2, "navigation-contained");

    @b("navigationDetails")
    public static final CmsContentVariantType NAVIGATION_DETAILS = new CmsContentVariantType("NAVIGATION_DETAILS", 3, "navigationDetails");

    @b("default")
    public static final CmsContentVariantType DEFAULT = new CmsContentVariantType("DEFAULT", 4, "default");

    @b("gender")
    public static final CmsContentVariantType GENDER = new CmsContentVariantType("GENDER", 5, "gender");

    @b("plp-contained")
    public static final CmsContentVariantType PLP_CONTAINED = new CmsContentVariantType("PLP_CONTAINED", 6, "plp-contained");

    @b("plp-fullscreen")
    public static final CmsContentVariantType PLP_FULLSCREEN = new CmsContentVariantType("PLP_FULLSCREEN", 7, "plp-fullscreen");

    @b("plp-centered")
    public static final CmsContentVariantType PLP_CENTERED = new CmsContentVariantType("PLP_CENTERED", 8, "plp-centered");

    @b("lineup")
    public static final CmsContentVariantType LINE_UP = new CmsContentVariantType("LINE_UP", 9, "lineup");

    @b("carouselGrid")
    public static final CmsContentVariantType CAROUSEL_GRID = new CmsContentVariantType("CAROUSEL_GRID", 10, "carouselGrid");

    @b("standard")
    public static final CmsContentVariantType STANDARD = new CmsContentVariantType("STANDARD", 11, "standard");

    @b("secondary")
    public static final CmsContentVariantType SECONDARY = new CmsContentVariantType("SECONDARY", 12, "secondary");

    @b("list")
    public static final CmsContentVariantType LIST = new CmsContentVariantType("LIST", 13, "list");

    @b("horizontalSmall")
    public static final CmsContentVariantType HORIZONTAL_SMALL = new CmsContentVariantType("HORIZONTAL_SMALL", 14, "horizontalSmall");

    @b("horizontalExtraSmall")
    public static final CmsContentVariantType HORIZONTAL_EXTRA_SMALL = new CmsContentVariantType("HORIZONTAL_EXTRA_SMALL", 15, "horizontalExtraSmall");

    @b("horizontalLarge")
    public static final CmsContentVariantType HORIZONTAL_LARGE = new CmsContentVariantType("HORIZONTAL_LARGE", 16, "horizontalLarge");

    @b("spacing-01")
    public static final CmsContentVariantType SPACE_VARIANT_01 = new CmsContentVariantType("SPACE_VARIANT_01", 17, "spacing-01");

    @b("spacing-02")
    public static final CmsContentVariantType SPACE_VARIANT_02 = new CmsContentVariantType("SPACE_VARIANT_02", 18, "spacing-02");

    @b("spacing-03")
    public static final CmsContentVariantType SPACE_VARIANT_03 = new CmsContentVariantType("SPACE_VARIANT_03", 19, "spacing-03");

    @b("spacing-04")
    public static final CmsContentVariantType SPACE_VARIANT_04 = new CmsContentVariantType("SPACE_VARIANT_04", 20, "spacing-04");

    @b("spacing-05")
    public static final CmsContentVariantType SPACE_VARIANT_05 = new CmsContentVariantType("SPACE_VARIANT_05", 21, "spacing-05");

    @b("spacing-06")
    public static final CmsContentVariantType SPACE_VARIANT_06 = new CmsContentVariantType("SPACE_VARIANT_06", 22, "spacing-06");

    @b("spacing-07")
    public static final CmsContentVariantType SPACE_VARIANT_07 = new CmsContentVariantType("SPACE_VARIANT_07", 23, "spacing-07");

    @b("spacing-08")
    public static final CmsContentVariantType SPACE_VARIANT_08 = new CmsContentVariantType("SPACE_VARIANT_08", 24, "spacing-08");

    @b("primary")
    public static final CmsContentVariantType PRIMARY = new CmsContentVariantType("PRIMARY", 25, "primary");

    @b("transactional")
    public static final CmsContentVariantType TRANSACTIONAL = new CmsContentVariantType("TRANSACTIONAL", 26, "transactional");

    @b("withPrice")
    public static final CmsContentVariantType WITH_PRICE = new CmsContentVariantType("WITH_PRICE", 27, "withPrice");

    @b("withDualPriceOriginal")
    public static final CmsContentVariantType WITH_DUAL_PRICE_ORIGINAL = new CmsContentVariantType("WITH_DUAL_PRICE_ORIGINAL", 28, "withDualPriceOriginal");

    @b("subcategory")
    public static final CmsContentVariantType SUB_CATEGORY = new CmsContentVariantType("SUB_CATEGORY", 29, "subcategory");

    @b("setup")
    public static final CmsContentVariantType SETUP = new CmsContentVariantType("SETUP", 30, "setup");

    @b("small")
    public static final CmsContentVariantType SMALL = new CmsContentVariantType("SMALL", 31, "small");

    @b("extra-small")
    public static final CmsContentVariantType EXTRA_SMALL = new CmsContentVariantType("EXTRA_SMALL", 32, "extra-small");

    private static final /* synthetic */ CmsContentVariantType[] $values() {
        return new CmsContentVariantType[]{NAVIGATION_FULLSCREEN, CLASS_CATEGORY_ITEM, NAVIGATION_CONTAINED, NAVIGATION_DETAILS, DEFAULT, GENDER, PLP_CONTAINED, PLP_FULLSCREEN, PLP_CENTERED, LINE_UP, CAROUSEL_GRID, STANDARD, SECONDARY, LIST, HORIZONTAL_SMALL, HORIZONTAL_EXTRA_SMALL, HORIZONTAL_LARGE, SPACE_VARIANT_01, SPACE_VARIANT_02, SPACE_VARIANT_03, SPACE_VARIANT_04, SPACE_VARIANT_05, SPACE_VARIANT_06, SPACE_VARIANT_07, SPACE_VARIANT_08, PRIMARY, TRANSACTIONAL, WITH_PRICE, WITH_DUAL_PRICE_ORIGINAL, SUB_CATEGORY, SETUP, SMALL, EXTRA_SMALL};
    }

    static {
        CmsContentVariantType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private CmsContentVariantType(String str, int i10, String str2) {
        this.variantKey = str2;
    }

    @NotNull
    public static a<CmsContentVariantType> getEntries() {
        return $ENTRIES;
    }

    public static CmsContentVariantType valueOf(String str) {
        return (CmsContentVariantType) Enum.valueOf(CmsContentVariantType.class, str);
    }

    public static CmsContentVariantType[] values() {
        return (CmsContentVariantType[]) $VALUES.clone();
    }

    @NotNull
    public final String getVariantKey() {
        return this.variantKey;
    }
}
