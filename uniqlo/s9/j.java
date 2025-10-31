package s9;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardFragment.kt */
/* loaded from: classes.dex */
public final class j extends ms.j implements Function1<Long, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentCardFragment f30603a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(PaymentCardFragment paymentCardFragment) {
        super(1);
        this.f30603a = paymentCardFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l10) {
        Long it = l10;
        Intrinsics.checkNotNullParameter(it, "it");
        PaymentCardFragment paymentCardFragment = this.f30603a;
        if (!paymentCardFragment.f8297p0) {
            k kVar = paymentCardFragment.f8290i0;
            if (kVar != null) {
                kVar.A();
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        k kVar2 = paymentCardFragment.f8290i0;
        if (kVar2 != null) {
            kVar2.H(true);
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
