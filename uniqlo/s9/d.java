package s9;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import kotlin.jvm.internal.Intrinsics;
import o9.r;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentCardFragment.kt */
/* loaded from: classes.dex */
public final class d implements r.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentCardFragment f30588a;

    public d(PaymentCardFragment paymentCardFragment) {
        this.f30588a = paymentCardFragment;
    }

    @Override // o9.r.a
    public final void a(@NotNull CharSequence errString) {
        Intrinsics.checkNotNullParameter(errString, "errString");
        vt.a.f33658a.a("PaymentCardFragment\u3000onAuthenticationError", new Object[0]);
        k kVar = this.f30588a.f8290i0;
        if (kVar != null) {
            kVar.E(false);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // o9.r.a
    public final void b() {
        vt.a.f33658a.a("PaymentCardFragment onAuthenticationFailed", new Object[0]);
        k kVar = this.f30588a.f8290i0;
        if (kVar != null) {
            kVar.E(false);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // o9.r.a
    public final void c(@NotNull r.r result) {
        Intrinsics.checkNotNullParameter(result, "result");
        vt.a.f33658a.a("PaymentCardFragment onAuthenticationSucceeded", new Object[0]);
        PaymentCardFragment paymentCardFragment = this.f30588a;
        paymentCardFragment.f8297p0 = true;
        k kVar = paymentCardFragment.f8290i0;
        if (kVar != null) {
            kVar.E(true);
            k kVar2 = paymentCardFragment.f8290i0;
            if (kVar2 != null) {
                kVar2.H(true);
                return;
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
