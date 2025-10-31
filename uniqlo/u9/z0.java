package u9;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BranchCodeError.kt */
/* loaded from: classes.dex */
public final class z0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ z0[] $VALUES;
    private final int resId;
    public static final z0 NONE = new z0("NONE", 0, R.string.lib_payment_bank_input_form_branch_code_error_none);
    public static final z0 MISSING_DIGITS = new z0("MISSING_DIGITS", 1, R.string.text_uqpay_error_branch_code);
    public static final z0 NO_CONFIRMATION = new z0("NO_CONFIRMATION", 2, R.string.lib_payment_bank_input_form_branch_code_error_no_confirmation);

    private static final /* synthetic */ z0[] $values() {
        return new z0[]{NONE, MISSING_DIGITS, NO_CONFIRMATION};
    }

    static {
        z0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private z0(String str, int i10, int i11) {
        this.resId = i11;
    }

    @NotNull
    public static fs.a<z0> getEntries() {
        return $ENTRIES;
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) $VALUES.clone();
    }

    public final int getResId() {
        return this.resId;
    }
}
