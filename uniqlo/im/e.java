package im;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SearchKind.kt */
/* loaded from: classes2.dex */
public final class e {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;
    public static final e Keyword = new e("Keyword", 0);
    public static final e HistoryKeyword = new e("HistoryKeyword", 1);
    public static final e HistoryCategory = new e("HistoryCategory", 2);
    public static final e Category = new e("Category", 3);
    public static final e SuggestCategory = new e("SuggestCategory", 4);
    public static final e Other = new e("Other", 5);

    private static final /* synthetic */ e[] $values() {
        return new e[]{Keyword, HistoryKeyword, HistoryCategory, Category, SuggestCategory, Other};
    }

    static {
        e[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private e(String str, int i10) {
    }

    @NotNull
    public static fs.a<e> getEntries() {
        return $ENTRIES;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
