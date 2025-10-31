package yk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RecommendationPageType.kt */
/* loaded from: classes2.dex */
public final class b {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String defaultTitle;

    @NotNull
    private final String gaAction;

    @NotNull
    private final String gaCategory;

    @NotNull
    private final String pageType;

    @NotNull
    private final String scheme;
    public static final b GENDER = new b("GENDER", 0, "gender", "", "", "", "");
    public static final b PRODUCT_LISTING = new b("PRODUCT_LISTING", 1, "productlisting", "", "", "", "");
    public static final b RANKING = new b("RANKING", 2, "ranking", "", "", "general", "");
    public static final b FEATURE = new b("FEATURE", 3, "feature", "", "", "", "");
    public static final b CART = new b("CART", 4, "cart", "", "", "", "");
    public static final b ADD_TO_CART = new b("ADD_TO_CART", 5, "addtocart", "", "add_to_cart", "", "click_frequently_bought_together_product");
    public static final b RECOMMENDATION = new b("RECOMMENDATION", 6, "recommendation", "", "", "", "");
    public static final b PRODUCT_DETAIL_PAGE = new b("PRODUCT_DETAIL_PAGE", 7, "product", "", "", "", "");
    public static final b SEARCH = new b("SEARCH", 8, "Search", "", "", "", "");
    public static final b RECOMMENDED_DISCOUNT_FOR_YOU = new b("RECOMMENDED_DISCOUNT_FOR_YOU", 9, "L1_New_Recommended_for_you", "Recommended Discount For You", "", "item2vec_purchase", "");
    public static final b RECOMMENDED_NEW_FOR_YOU = new b("RECOMMENDED_NEW_FOR_YOU", 10, "L1_Discount_Recommended_for_you", "Recommended New For You", "", "item2vec_purchase", "");
    public static final b RECOMMENDED_FOR_YOU = new b("RECOMMENDED_FOR_YOU", 11, "L1_Recommended_for_you", "Recommended For You", "", "item2vec_purchase", "");

    /* compiled from: RecommendationPageType.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
        
            if (r0 == null) goto L24;
         */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static b a(boolean z10, Boolean bool, Boolean bool2) {
            b bVar;
            if (z10) {
                return b.RANKING;
            }
            if (bool != null) {
                bool.booleanValue();
                if (bool2 != null) {
                    bool2.booleanValue();
                    if ((bool.booleanValue() && bool2.booleanValue()) || (!bool.booleanValue() && !bool2.booleanValue())) {
                        bVar = b.RECOMMENDED_FOR_YOU;
                    } else if (bool.booleanValue()) {
                        bVar = b.RECOMMENDED_DISCOUNT_FOR_YOU;
                    } else if (bool2.booleanValue()) {
                        bVar = b.RECOMMENDED_NEW_FOR_YOU;
                    } else {
                        bVar = b.RECOMMENDED_FOR_YOU;
                    }
                }
                bVar = b.RECOMMENDED_FOR_YOU;
                if (bVar != null) {
                    return bVar;
                }
            }
            return b.RECOMMENDED_FOR_YOU;
        }
    }

    private static final /* synthetic */ b[] $values() {
        return new b[]{GENDER, PRODUCT_LISTING, RANKING, FEATURE, CART, ADD_TO_CART, RECOMMENDATION, PRODUCT_DETAIL_PAGE, SEARCH, RECOMMENDED_DISCOUNT_FOR_YOU, RECOMMENDED_NEW_FOR_YOU, RECOMMENDED_FOR_YOU};
    }

    static {
        b[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private b(String str, int i10, String str2, String str3, String str4, String str5, String str6) {
        this.pageType = str2;
        this.defaultTitle = str3;
        this.gaCategory = str4;
        this.scheme = str5;
        this.gaAction = str6;
    }

    @NotNull
    public static fs.a<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @NotNull
    public final String getDefaultTitle() {
        return this.defaultTitle;
    }

    @NotNull
    public final String getGaAction() {
        return this.gaAction;
    }

    @NotNull
    public final String getGaCategory() {
        return this.gaCategory;
    }

    @NotNull
    public final String getPageType() {
        return this.pageType;
    }

    @NotNull
    public final String getScheme() {
        return this.scheme;
    }
}
