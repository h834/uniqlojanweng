package n9;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Account.kt */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ c[] $VALUES;

    @NotNull
    private final String code;
    public static final c CREDIT_CARD = new c("CREDIT_CARD", 0, "01");
    public static final c BANK_ACCOUNT = new c("BANK_ACCOUNT", 1, "02");
    public static final c D_PAY = new c("D_PAY", 2, "11");
    public static final c UNKNOWN = new c("UNKNOWN", 3, "00");

    private static final /* synthetic */ c[] $values() {
        return new c[]{CREDIT_CARD, BANK_ACCOUNT, D_PAY, UNKNOWN};
    }

    static {
        c[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private c(String str, int i10, String str2) {
        this.code = str2;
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

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
