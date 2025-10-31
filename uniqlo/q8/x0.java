package q8;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CommonPreferences.kt */
/* loaded from: classes.dex */
public final class x0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ x0[] $VALUES;
    public static final x0 DEFAULT = new x0("DEFAULT", 0);
    public static final x0 FIRST_TIME = new x0("FIRST_TIME", 1);
    public static final x0 NORMAL = new x0("NORMAL", 2);

    private static final /* synthetic */ x0[] $values() {
        return new x0[]{DEFAULT, FIRST_TIME, NORMAL};
    }

    static {
        x0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private x0(String str, int i10) {
    }

    @NotNull
    public static fs.a<x0> getEntries() {
        return $ENTRIES;
    }

    public static x0 valueOf(String str) {
        return (x0) Enum.valueOf(x0.class, str);
    }

    public static x0[] values() {
        return (x0[]) $VALUES.clone();
    }
}
