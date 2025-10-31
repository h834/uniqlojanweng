package u9;

import com.uniqlo.sg.catalogue.R;
import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: DepositType.kt */
/* loaded from: classes.dex */
public final class a1 implements Serializable {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a1[] $VALUES;

    @NotNull
    private final String codeBFF;

    @NotNull
    private final String codeCSP;
    private final int resId;
    public static final a1 NONE = new a1("NONE", 0, R.string.lib_payment_bank_input_form_deposit_type_none, "", "");
    public static final a1 SAVINGS = new a1("SAVINGS", 1, R.string.text_uqpay_deposit_type_ordinary_deposit_label, "1", "SAVINGS_ACCOUNT");
    public static final a1 CHECKING = new a1("CHECKING", 2, R.string.text_uqpay_deposit_type_current_account, "2", "CHECKING_ACCOUNT");

    private static final /* synthetic */ a1[] $values() {
        return new a1[]{NONE, SAVINGS, CHECKING};
    }

    static {
        a1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a1(String str, int i10, int i11, String str2, String str3) {
        this.resId = i11;
        this.codeCSP = str2;
        this.codeBFF = str3;
    }

    @NotNull
    public static fs.a<a1> getEntries() {
        return $ENTRIES;
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) $VALUES.clone();
    }

    @NotNull
    public final String getCodeBFF() {
        return this.codeBFF;
    }

    @NotNull
    public final String getCodeCSP() {
        return this.codeCSP;
    }

    public final int getResId() {
        return this.resId;
    }
}
