package p9;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentDeactivationDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class c1 extends o9.k implements j9.c {

    /* renamed from: z0, reason: collision with root package name */
    public static final /* synthetic */ int f27234z0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public r0.b f27235x0;

    /* renamed from: y0, reason: collision with root package name */
    public h f27236y0;

    /* compiled from: PaymentDeactivationDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            h hVar = c1.this.f27236y0;
            if (hVar != null) {
                dr.o k10 = hVar.f27256r.b().c(a.C0288a.a(hVar.f27255q, false, true, true, false, 9)).o(sr.a.f31337c).k(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                or.a.a(or.c.f(k10, new d(hVar), new e(hVar)), hVar.f14664d);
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
        r0.b bVar = this.f27235x0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27236y0 = (h) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, h.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        androidx.appcompat.app.b F0 = o9.k.F0(this, R.string.text_uqpay_withdrawal_confirmation_title, R.string.text_uqpay_withdrawal_confirmation_description, R.string.text_uqpay_withdrawal, new a(), null, 96);
        F0.setOnShowListener(new DialogInterface.OnShowListener() { // from class: p9.b1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i10 = c1.f27234z0;
                c1 this$0 = c1.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.c(dialogInterface);
                y9.a.a(dialogInterface);
                Intrinsics.checkNotNullParameter(dialogInterface, "<this>");
                boolean z10 = dialogInterface instanceof androidx.appcompat.app.b;
                if (z10) {
                    ((androidx.appcompat.app.b) dialogInterface).e(-2).setAllCaps(false);
                }
                if (z10) {
                    ((androidx.appcompat.app.b) dialogInterface).e(-1).setTextColor(j0.a.getColor(this$0.g0(), R.color.lib_payment_error_red));
                }
            }
        });
        return F0;
    }
}
