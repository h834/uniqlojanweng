package w7;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Flag.kt */
/* loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ t[] $VALUES;
    private final boolean enabled;

    @kh.b("1")
    public static final t ENABLE = new t("ENABLE", 0, true);

    @kh.b("0")
    public static final t DISABLE = new t("DISABLE", 1, false);

    private static final /* synthetic */ t[] $values() {
        return new t[]{ENABLE, DISABLE};
    }

    static {
        t[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private t(String str, int i10, boolean z10) {
        this.enabled = z10;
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

    public final boolean getEnabled() {
        return this.enabled;
    }
}
