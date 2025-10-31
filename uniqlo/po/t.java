package po;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchSuggestionFragment.kt */
/* loaded from: classes2.dex */
public final class t {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    public static final t KEYWORDS = new t("KEYWORDS", 0);
    public static final t CATEGORY = new t("CATEGORY", 1);
    public static final t FEATURES = new t("FEATURES", 2);

    private static final /* synthetic */ t[] $values() {
        return new t[]{KEYWORDS, CATEGORY, FEATURES};
    }

    static {
        t[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private t(String str, int i10) {
    }

    @NotNull
    public static fs.a<t> getEntries() {
        return $ENTRIES;
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
