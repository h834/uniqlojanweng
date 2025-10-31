package s9;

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

/* compiled from: PaymentReleaseConfirmDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class d0 extends o9.k implements j9.c {

    /* renamed from: x0, reason: collision with root package name */
    public r0.b f30589x0;

    /* renamed from: y0, reason: collision with root package name */
    public k f30590y0;

    /* compiled from: PaymentReleaseConfirmDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            d0 d0Var = d0.this;
            k kVar = d0Var.f30590y0;
            if (kVar != null) {
                kVar.F();
                k kVar2 = d0Var.f30590y0;
                if (kVar2 != null) {
                    kVar2.Z = false;
                    return Unit.f21786a;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f30589x0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f30590y0 = (k) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, k.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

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
        return A0(R.string.text_uqpay_model_change_old_title, R.string.text_uqpay_model_change_old_description, R.string.text_ok, new a());
    }
}
