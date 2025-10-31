package em;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FilterType.kt */
/* loaded from: classes2.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;
    public static final c STORE = new c("STORE", 0);
    public static final c INVENTORY_CONDITION = new c("INVENTORY_CONDITION", 1);
    public static final c SIZE = new c("SIZE", 2);
    public static final c COLOR = new c("COLOR", 3);
    public static final c GENDER = new c("GENDER", 4);
    public static final c CATEGORY = new c("CATEGORY", 5);
    public static final c SUBCATEGORY = new c("SUBCATEGORY", 6);
    public static final c PRICE = new c("PRICE", 7);
    public static final c OTHER = new c("OTHER", 8);

    private static final /* synthetic */ c[] $values() {
        return new c[]{STORE, INVENTORY_CONDITION, SIZE, COLOR, GENDER, CATEGORY, SUBCATEGORY, PRICE, OTHER};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private c(String str, int i10) {
    }

    @NotNull
    public static fs.a<c> getEntries() {
        return $ENTRIES;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
