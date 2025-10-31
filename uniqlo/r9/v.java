package r9;

import android.app.Dialog;
import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMSAuthPhoneNumberErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class v extends o9.k {

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ int f29579x0 = 0;

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        Integer num;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(g0().getString(R.string.text_uqpay_error_sms_authentication_description));
        sb2.append("(code ");
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            num = Integer.valueOf(bundle2.getInt("code"));
        } else {
            num = null;
        }
        if (num != null) {
            sb2.append(num.intValue());
            sb2.append(')');
            return o9.k.C0(this, sb2.toString());
        }
        throw new IllegalStateException("Required value was null.".toString());
    }
}
