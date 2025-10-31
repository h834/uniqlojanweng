package u9;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AccountNumberError.kt */
/* loaded from: classes.dex */
public final class a {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    private final int resId;
    public static final a NONE = new a("NONE", 0, R.string.lib_payment_bank_input_form_account_number_error_none);
    public static final a MISSING_DIGITS = new a("MISSING_DIGITS", 1, R.string.text_uqpay_error_bank_account_number_01);
    public static final a NO_CONFIRMATION = new a("NO_CONFIRMATION", 2, R.string.text_uqpay_error_bank_account_number_02);

    private static final /* synthetic */ a[] $values() {
        return new a[]{NONE, MISSING_DIGITS, NO_CONFIRMATION};
    }

    static {
        a[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a(String str, int i10, int i11) {
        this.resId = i11;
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

    public final int getResId() {
        return this.resId;
    }
}
