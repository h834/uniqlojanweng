package s9;

import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardFragment.kt */
/* loaded from: classes.dex */
public final class f extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaymentCardFragment f30597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f30598b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(PaymentCardFragment paymentCardFragment, String str) {
        super(0);
        this.f30597a = paymentCardFragment;
        this.f30598b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        k kVar = this.f30597a.f8290i0;
        if (kVar != null) {
            String id2 = this.f30598b;
            Intrinsics.checkNotNullParameter(id2, "id");
            kVar.F.add(id2);
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
