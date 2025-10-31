package s9;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CardViewMode.kt */
/* loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a MODE_LOADING = new a("MODE_LOADING", 0);
    public static final a MODE_PAY_UNREGISTERED = new a("MODE_PAY_UNREGISTERED", 1);
    public static final a MODE_PAY_UNREGISTERED_MAINTENANCE = new a("MODE_PAY_UNREGISTERED_MAINTENANCE", 2);
    public static final a MODE_PAYMENT_NOT_SET = new a("MODE_PAYMENT_NOT_SET", 3);
    public static final a MODE_PAYMENT_FEATURE_DISABLE = new a("MODE_PAYMENT_FEATURE_DISABLE", 4);
    public static final a MODE_PAYMENT_ERROR = new a("MODE_PAYMENT_ERROR", 5);
    public static final a MODE_PAYMENT_CARD_EXPIRED = new a("MODE_PAYMENT_CARD_EXPIRED", 6);
    public static final a MODE_PAYMENT_NETWORK_ERROR = new a("MODE_PAYMENT_NETWORK_ERROR", 7);
    public static final a MODE_QR = new a("MODE_QR", 8);
    public static final a MODE_MAINTENANCE = new a("MODE_MAINTENANCE", 9);
    public static final a MODE_PAYMENT_REGISTRATION_BLOCKED = new a("MODE_PAYMENT_REGISTRATION_BLOCKED", 10);
    public static final a MODE_SYSTEM_ERROR = new a("MODE_SYSTEM_ERROR", 11);

    private static final /* synthetic */ a[] $values() {
        return new a[]{MODE_LOADING, MODE_PAY_UNREGISTERED, MODE_PAY_UNREGISTERED_MAINTENANCE, MODE_PAYMENT_NOT_SET, MODE_PAYMENT_FEATURE_DISABLE, MODE_PAYMENT_ERROR, MODE_PAYMENT_CARD_EXPIRED, MODE_PAYMENT_NETWORK_ERROR, MODE_QR, MODE_MAINTENANCE, MODE_PAYMENT_REGISTRATION_BLOCKED, MODE_SYSTEM_ERROR};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a(String str, int i10) {
    }

    @NotNull
    public static fs.a<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
    }
}
