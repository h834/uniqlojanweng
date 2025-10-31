package p9;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardDeletionConfirmationDialogFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class i extends o9.k implements j9.c {
    public static final /* synthetic */ int A0 = 0;

    /* renamed from: x0, reason: collision with root package name */
    public g9.h f27264x0;

    /* renamed from: y0, reason: collision with root package name */
    public r0.b f27265y0;

    /* renamed from: z0, reason: collision with root package name */
    public t f27266z0;

    /* compiled from: CardDeletionConfirmationDialogFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            i iVar = i.this;
            g9.h hVar = iVar.f27264x0;
            Serializable serializable = null;
            if (hVar != null) {
                hVar.c("UqpayDeletePayment");
                t tVar = iVar.f27266z0;
                if (tVar != null) {
                    Bundle bundle = iVar.f3302i;
                    if (bundle != null) {
                        serializable = bundle.getSerializable("account");
                    }
                    Intrinsics.d(serializable, "null cannot be cast to non-null type com.fastretailing.uqpay.model.Account");
                    n9.a account = (n9.a) serializable;
                    Intrinsics.checkNotNullParameter(account, "account");
                    tVar.F.c(Boolean.TRUE);
                    dr.p l10 = new ir.i(new ir.c(tVar.f27324p.j(), new l7.q(tVar, 5)), new w(account, tVar)).k(vq.b.a()).o(sr.a.f31337c).g(new x(tVar)).l();
                    cr.f fVar = new cr.f(new l7.b(tVar, 5));
                    l10.b(fVar);
                    Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
                    or.a.a(fVar, tVar.f14664d);
                    return Unit.f21786a;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f27265y0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27266z0 = (t) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, t.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        return o9.k.F0(this, R.string.text_uqpay_remove_payment_method_title, R.string.text_uqpay_remove_payment_method_description, R.string.text_uqpay_remove, new a(), null, 96);
    }
}
