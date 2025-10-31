package r9;

import android.app.Dialog;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMSAuthCodeUnMatchErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class r extends o9.k {
    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        androidx.appcompat.app.b A0;
        A0 = A0(R.string.text_uqpay_error_title, R.string.text_uqpay_error_sms_authentication_code_disagreement, R.string.text_ok, o9.g.f25735a);
        return A0;
    }
}
