package y9;

import com.google.android.gms.common.api.a;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: Failure.kt */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ d[] $VALUES;
    private final int value;
    public static final d DEFAULT = new d("DEFAULT", 0, 0);
    public static final d PAYMENT_REGISTRATION_BLOCKED = new d("PAYMENT_REGISTRATION_BLOCKED", 1, 1);
    public static final d PAYMENT_NETWORK_NOT_AVAILABLE = new d("PAYMENT_NETWORK_NOT_AVAILABLE", 2, 2);
    public static final d PAYMENT_UNLINKED = new d("PAYMENT_UNLINKED", 3, 3);
    public static final d PAYMENT_INFORMATION_MISSING = new d("PAYMENT_INFORMATION_MISSING", 4, 4);
    public static final d COUPON_DISTRIBUTION_MAX_PER_CUSTOMER = new d("COUPON_DISTRIBUTION_MAX_PER_CUSTOMER", 5, 5);
    public static final d OTHER_API_ERROR = new d("OTHER_API_ERROR", 6, a.e.API_PRIORITY_OTHER);

    private static final /* synthetic */ d[] $values() {
        return new d[]{DEFAULT, PAYMENT_REGISTRATION_BLOCKED, PAYMENT_NETWORK_NOT_AVAILABLE, PAYMENT_UNLINKED, PAYMENT_INFORMATION_MISSING, COUPON_DISTRIBUTION_MAX_PER_CUSTOMER, OTHER_API_ERROR};
    }

    static {
        d[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private d(String str, int i10, int i11) {
        this.value = i11;
    }

    @NotNull
    public static fs.a<d> getEntries() {
        return $ENTRIES;
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
