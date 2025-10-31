package r9;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: SMSAuthAvailabilityStatus.kt */
/* loaded from: classes.dex */
public final class o {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ o[] $VALUES;
    public static final o OK = new o("OK", 0);
    public static final o BLOCKED = new o("BLOCKED", 1);

    private static final /* synthetic */ o[] $values() {
        return new o[]{OK, BLOCKED};
    }

    static {
        o[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private o(String str, int i10) {
    }

    @NotNull
    public static fs.a<o> getEntries() {
        return $ENTRIES;
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) $VALUES.clone();
    }
}
