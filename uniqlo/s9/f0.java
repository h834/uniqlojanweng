package s9;

import android.app.Dialog;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentUserBlockedDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class f0 extends o9.k implements j9.c {
    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        this.f3500l0 = false;
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return o9.k.B0(this, R.string.text_uqpay_info, R.string.text_uqpay_error_usage_restrictions_description, R.string.text_close);
    }
}
