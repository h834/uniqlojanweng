package v9;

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

/* compiled from: CardErrorLockDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class d extends o9.k implements j9.c {

    /* renamed from: x0, reason: collision with root package name */
    public r0.b f33202x0;

    /* renamed from: y0, reason: collision with root package name */
    public d0 f33203y0;

    /* compiled from: CardErrorLockDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            d0 d0Var = d.this.f33203y0;
            if (d0Var != null) {
                d0Var.T.c(y9.g.f36739a);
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
        r0.b bVar = this.f33202x0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f33203y0 = (d0) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, d0.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return A0(R.string.text_uqpay_error_title, R.string.text_uqpay_error_cvv_input_5_times_description, R.string.text_ok, new a());
    }
}
