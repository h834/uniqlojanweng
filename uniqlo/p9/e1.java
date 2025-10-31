package p9;

import com.uniqlo.sg.catalogue.R;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PaymentMethod.kt */
/* loaded from: classes.dex */
public final class e1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ e1[] $VALUES;
    public static final e1 BANK = new e1("BANK", 0, 0, R.drawable.lib_payment_ic_banc_account_payment, R.string.text_uqpay_payment_bank, R.string.text_uqpay_payment_bank_description);
    public static final e1 CREDITCARD = new e1("CREDITCARD", 1, 1, R.drawable.lib_payment_ic_creditcard_account_payment, R.string.text_uqpay_payment_creditcard, R.string.text_uqpay_payment_creditcard_description);
    public static final e1 DPAY = new e1("DPAY", 2, 2, R.drawable.lib_payment_ic_dpay_account_payment, R.string.text_d_pay, R.string.text_uqpay_payment_d_pay_description);
    private final int description;
    private final int image;
    private final int index;
    private final int title;

    private static final /* synthetic */ e1[] $values() {
        return new e1[]{BANK, CREDITCARD, DPAY};
    }

    static {
        e1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private e1(String str, int i10, int i11, int i12, int i13, int i14) {
        this.index = i11;
        this.image = i12;
        this.title = i13;
        this.description = i14;
    }

    @NotNull
    public static fs.a<e1> getEntries() {
        return $ENTRIES;
    }

    public static e1 valueOf(String str) {
        return (e1) Enum.valueOf(e1.class, str);
    }

    public static e1[] values() {
        return (e1[]) $VALUES.clone();
    }

    public final int getDescription() {
        return this.description;
    }

    public final int getImage() {
        return this.image;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getTitle() {
        return this.title;
    }
}
