package k9;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PayBankType.kt */
/* loaded from: classes.dex */
public final class s {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;

    @kh.b("1")
    public static final s MEGABANK = new s("MEGABANK", 0);

    @kh.b("2")
    public static final s LOCALBANK = new s("LOCALBANK", 1);

    private static final /* synthetic */ s[] $values() {
        return new s[]{MEGABANK, LOCALBANK};
    }

    static {
        s[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private s(String str, int i10) {
    }

    @NotNull
    public static fs.a<s> getEntries() {
        return $ENTRIES;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }
}
