package p9;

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

/* compiled from: PaymentDeactivationErrorDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class d1 extends o9.k implements j9.c {

    /* renamed from: x0, reason: collision with root package name */
    public r0.b f27240x0;

    /* renamed from: y0, reason: collision with root package name */
    public h f27241y0;

    /* compiled from: PaymentDeactivationErrorDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            h hVar = d1.this.f27241y0;
            if (hVar != null) {
                if (!aj.t.U()) {
                    hVar.u.c(y9.g.f36739a);
                }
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
        r0.b bVar = this.f27240x0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27241y0 = (h) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, h.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return o9.k.F0(this, R.string.text_app_error_occuerred, R.string.text_withdraw_from_app_membership_error02, R.string.text_try_again, new a(), null, 96);
    }
}
