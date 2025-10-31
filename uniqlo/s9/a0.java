package s9;

import android.app.Dialog;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentErrorLockDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class a0 extends o9.k {
    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        androidx.appcompat.app.b A0;
        A0 = A0(R.string.text_uqpay_error_title, R.string.text_uqpay_error_cvv_input_5_times_description, R.string.text_ok, o9.g.f25735a);
        return A0;
    }
}
