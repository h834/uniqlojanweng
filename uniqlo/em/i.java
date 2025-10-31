package em;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchHistoryBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    private final int value;
    public static final i KEYWORD = new i("KEYWORD", 0, 0);
    public static final i CATEGORY = new i("CATEGORY", 1, 1);
    public static final i FEATURE = new i("FEATURE", 2, 2);
    public static final i NEWCATEGORY = new i("NEWCATEGORY", 3, 3);

    private static final /* synthetic */ i[] $values() {
        return new i[]{KEYWORD, CATEGORY, FEATURE, NEWCATEGORY};
    }

    static {
        i[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private i(String str, int i10, int i11) {
        this.value = i11;
    }

    @NotNull
    public static fs.a<i> getEntries() {
        return $ENTRIES;
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
