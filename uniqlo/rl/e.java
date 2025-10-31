package rl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e[] $VALUES;

    @NotNull
    public static final a Companion;

    @NotNull
    private final String apiVal;
    public static final e LAWSON = new e("LAWSON", 0, "LAWSON");
    public static final e FAMILY_MART = new e("FAMILY_MART", 1, "FAMILY_MART");
    public static final e SEVEN_ELEVEN = new e("SEVEN_ELEVEN", 2, "SEVEN_ELEVEN");
    public static final e UNDEFINED = new e("UNDEFINED", 3, "");

    /* compiled from: OrderStatusBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    private static final /* synthetic */ e[] $values() {
        return new e[]{LAWSON, FAMILY_MART, SEVEN_ELEVEN, UNDEFINED};
    }

    static {
        e[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
        Companion = new a();
    }

    private e(String str, int i10, String str2) {
        this.apiVal = str2;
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
