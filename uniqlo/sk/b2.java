package sk;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b2 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b2[] $VALUES;
    public static final b2 COMING_SOON;

    @NotNull
    public static final a Companion;
    public static final b2 DISCOUNT;
    public static final b2 DISCOUNT_PERSONALIZATION;
    public static final b2 LIMITED_OFFER = new b2("LIMITED_OFFER", 0, "limitedOffer", R.string.text_limited_offer, R.drawable.icn_limited, false, 8, null);
    public static final b2 LIMITED_OFFER_PERSONALIZATION;
    public static final b2 NEW_ARRIVALS;
    public static final b2 NEW_ARRIVALS_PERSONALIZATION;
    public static final b2 ONLINE_EARLY_ACCESS;
    public static final b2 ONLINE_EXCLUSIVE;
    public static final b2 STORE_LIMITED;
    public static final b2 STORE_SEARCH;
    private final int icon;
    private final boolean isFromPersonalizationStore;

    @NotNull
    private final String key;
    private final int textRes;

    /* compiled from: HomeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static b2 a(@NotNull String targetKey, boolean z10) {
            boolean z11;
            Intrinsics.checkNotNullParameter(targetKey, "targetKey");
            for (b2 b2Var : b2.values()) {
                if (Intrinsics.a(b2Var.getKey(), targetKey) && b2Var.isFromPersonalizationStore() == z10) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    return b2Var;
                }
            }
            return null;
        }
    }

    private static final /* synthetic */ b2[] $values() {
        return new b2[]{LIMITED_OFFER, NEW_ARRIVALS, DISCOUNT, COMING_SOON, STORE_LIMITED, STORE_SEARCH, ONLINE_EXCLUSIVE, ONLINE_EARLY_ACCESS, LIMITED_OFFER_PERSONALIZATION, NEW_ARRIVALS_PERSONALIZATION, DISCOUNT_PERSONALIZATION};
    }

    static {
        boolean z10 = false;
        int i10 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        NEW_ARRIVALS = new b2("NEW_ARRIVALS", 1, "newArrivals", R.string.text_newarrivals, R.drawable.icn_new, z10, i10, defaultConstructorMarker);
        boolean z11 = false;
        int i11 = 8;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        DISCOUNT = new b2("DISCOUNT", 2, "discount", R.string.text_markdown_items, R.drawable.icn_pricedown, z11, i11, defaultConstructorMarker2);
        boolean z12 = false;
        int i12 = 8;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        COMING_SOON = new b2("COMING_SOON", 3, "comingSoon", R.string.text_coming_soon, R.drawable.icn_calender, z12, i12, defaultConstructorMarker3);
        int i13 = R.string.text_store_only;
        int i14 = R.drawable.icn_ec_online_limited;
        STORE_LIMITED = new b2("STORE_LIMITED", 4, "storeLimited", i13, R.drawable.icn_ec_online_limited, z11, i11, defaultConstructorMarker2);
        STORE_SEARCH = new b2("STORE_SEARCH", 5, "storeSearch", R.string.text_store_search, R.drawable.icn_store, z12, i12, defaultConstructorMarker3);
        ONLINE_EXCLUSIVE = new b2("ONLINE_EXCLUSIVE", 6, "onlineExclusive", R.string.text_online_store_only, i14, z10, i10, defaultConstructorMarker);
        ONLINE_EARLY_ACCESS = new b2("ONLINE_EARLY_ACCESS", 7, "onlineEarlyAccess", R.string.text_presale, R.drawable.icn_ec_online_limited, false, 8, null);
        LIMITED_OFFER_PERSONALIZATION = new b2("LIMITED_OFFER_PERSONALIZATION", 8, "limitedOffer", R.string.text_personalization_frequently_visited_store_limited_offer, 0, true);
        NEW_ARRIVALS_PERSONALIZATION = new b2("NEW_ARRIVALS_PERSONALIZATION", 9, "newArrivals", R.string.text_personalization_frequently_visited_store_new_arrivals, 0, true);
        DISCOUNT_PERSONALIZATION = new b2("DISCOUNT_PERSONALIZATION", 10, "discount", R.string.text_personalization_frequently_visited_store_sale, 0, true);
        b2[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private b2(String str, int i10, String str2, int i11, int i12, boolean z10) {
        this.key = str2;
        this.textRes = i11;
        this.icon = i12;
        this.isFromPersonalizationStore = z10;
    }

    @NotNull
    public static fs.a<b2> getEntries() {
        return $ENTRIES;
    }

    public static b2 valueOf(String str) {
        return (b2) Enum.valueOf(b2.class, str);
    }

    public static b2[] values() {
        return (b2[]) $VALUES.clone();
    }

    public final int getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    public final int getTextRes() {
        return this.textRes;
    }

    public final boolean isFromPersonalizationStore() {
        return this.isFromPersonalizationStore;
    }

    public /* synthetic */ b2(String str, int i10, String str2, int i11, int i12, boolean z10, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, str2, i11, i12, (i13 & 8) != 0 ? false : z10);
    }
}
