package ts;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: KVariance.kt */
/* loaded from: classes2.dex */
public final class i {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ i[] $VALUES;
    public static final i INVARIANT = new i("INVARIANT", 0);
    public static final i IN = new i("IN", 1);
    public static final i OUT = new i("OUT", 2);

    private static final /* synthetic */ i[] $values() {
        return new i[]{INVARIANT, IN, OUT};
    }

    static {
        i[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private i(String str, int i10) {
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
}
