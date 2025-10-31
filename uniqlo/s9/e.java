package s9;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardFragment.kt */
/* loaded from: classes.dex */
public final class e extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentCardFragment f30592a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f30593b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(PaymentCardFragment paymentCardFragment, String str) {
        super(0);
        this.f30592a = paymentCardFragment;
        this.f30593b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        k kVar = this.f30592a.f8290i0;
        if (kVar != null) {
            kVar.D(this.f30593b);
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
