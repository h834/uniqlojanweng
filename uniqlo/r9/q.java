package r9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SMSAuthCodeTripleInputErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class q extends o9.k implements j9.c {

    /* renamed from: x0, reason: collision with root package name */
    public r0.b f29551x0;

    /* renamed from: y0, reason: collision with root package name */
    public w f29552y0;

    /* compiled from: SMSAuthCodeTripleInputErrorDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            w wVar = q.this.f29552y0;
            if (wVar != null) {
                wVar.f29587x.s(0);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f29551x0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f29552y0 = (w) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, w.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return A0(R.string.text_uqpay_error_title, R.string.text_uqpay_error_sms_authentication_try_again_description, R.string.text_ok, new a());
    }
}
