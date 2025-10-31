package gk;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ReviewType.kt */
/* loaded from: classes2.dex */
public final class e0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e0[] $VALUES;
    public static final e0 TOP = new e0("TOP", 0);
    public static final e0 BOTTOM = new e0("BOTTOM", 1);

    private static final /* synthetic */ e0[] $values() {
        return new e0[]{TOP, BOTTOM};
    }

    static {
        e0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private e0(String str, int i10) {
    }

    @NotNull
    public static fs.a<e0> getEntries() {
        return $ENTRIES;
    }

    public static e0 valueOf(String str) {
        return (e0) Enum.valueOf(e0.class, str);
    }

    public static e0[] values() {
        return (e0[]) $VALUES.clone();
    }
}
