package an;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NavigationTab.kt */
/* loaded from: classes2.dex */
public final class e1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e1[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String firebaseAnalyticsLabel;
    private final int index;

    @NotNull
    private final String tag;
    public static final e1 HOME = new e1("HOME", 0, 0, "navigation_home_tab", "home");
    public static final e1 MEMBERSHIP = new e1("MEMBERSHIP", 1, 1, "navigation_membership_tab", "membership");
    public static final e1 WISHLIST = new e1("WISHLIST", 2, 2, "navigation_wishlist_tab", "wishlist");
    public static final e1 NOTIFICATION = new e1("NOTIFICATION", 3, 3, "navigation_notification_tab", "message_box");
    public static final e1 Default = new e1("Default", 4, 4, "navigation_deafult_tab", "");
    public static final e1 NAVIGATION = new e1("NAVIGATION", 5, 4, "navigation_tab", "navigation");
    public static final e1 PDP_NAVIGATION = new e1("PDP_NAVIGATION", 6, 5, "pdp_navigation_tab", "navigation");

    /* compiled from: NavigationTab.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static e1 a(int i10) {
            e1 e1Var;
            boolean z10;
            e1[] values = e1.values();
            int length = values.length;
            int i11 = 0;
            while (true) {
                if (i11 < length) {
                    e1Var = values[i11];
                    if (e1Var.getIndex() == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i11++;
                } else {
                    e1Var = null;
                    break;
                }
            }
            if (e1Var == null) {
                return e1.HOME;
            }
            return e1Var;
        }
    }

    private static final /* synthetic */ e1[] $values() {
        return new e1[]{HOME, MEMBERSHIP, WISHLIST, NOTIFICATION, Default, NAVIGATION, PDP_NAVIGATION};
    }

    static {
        e1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private e1(String str, int i10, int i11, String str2, String str3) {
        this.index = i11;
        this.tag = str2;
        this.firebaseAnalyticsLabel = str3;
    }

    @NotNull
    public static fs.a<e1> getEntries() {
        return $ENTRIES;
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) $VALUES.clone();
    }

    @NotNull
    public final String getFirebaseAnalyticsLabel() {
        return this.firebaseAnalyticsLabel;
    }

    public final int getIndex() {
        return this.index;
    }

    @NotNull
    public final String getTag() {
        return this.tag;
    }
}
