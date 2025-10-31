package s9;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardFragment.kt */
/* loaded from: classes.dex */
public final class h extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentCardFragment f30601a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(PaymentCardFragment paymentCardFragment) {
        super(0);
        this.f30601a = paymentCardFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        k kVar = this.f30601a.f8290i0;
        if (kVar != null) {
            kVar.y();
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
