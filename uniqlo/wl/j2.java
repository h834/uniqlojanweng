package wl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SizeChartKind.kt */
/* loaded from: classes2.dex */
public final class j2 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ j2[] $VALUES;

    @NotNull
    private final String label;
    public static final j2 TOP = new j2("TOP", 0, "top");
    public static final j2 BOTTOM = new j2("BOTTOM", 1, "bottom");

    private static final /* synthetic */ j2[] $values() {
        return new j2[]{TOP, BOTTOM};
    }

    static {
        j2[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private j2(String str, int i10, String str2) {
        this.label = str2;
    }

    @NotNull
    public static fs.a<j2> getEntries() {
        return $ENTRIES;
    }

    public static j2 valueOf(String str) {
        return (j2) Enum.valueOf(j2.class, str);
    }

    public static j2[] values() {
        return (j2[]) $VALUES.clone();
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }
}
