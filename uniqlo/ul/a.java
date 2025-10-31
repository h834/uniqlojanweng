package ul;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PersonalCheckoutFailureType.kt */
/* loaded from: classes2.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a REQUIRE_LOGIN = new a("REQUIRE_LOGIN", 0);
    public static final a PAYMENT_AMOUNT = new a("PAYMENT_AMOUNT", 1);
    public static final a PRODUCT_QUANTITY = new a("PRODUCT_QUANTITY", 2);
    public static final a UQ_PAY_STATUS = new a("UQ_PAY_STATUS", 3);
    public static final a DEFAULT = new a("DEFAULT", 4);

    private static final /* synthetic */ a[] $values() {
        return new a[]{REQUIRE_LOGIN, PAYMENT_AMOUNT, PRODUCT_QUANTITY, UQ_PAY_STATUS, DEFAULT};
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
