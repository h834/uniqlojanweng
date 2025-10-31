package s9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class n extends ms.j implements Function1<String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30621a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(k kVar) {
        super(1);
        this.f30621a = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a("PaymentCardViewModel::getMemberId : ." + it + '.', new Object[0]);
        k kVar = this.f30621a;
        if (!Intrinsics.a(it, kVar.f30613x.f15070b)) {
            kVar.f30613x.s(it);
            kVar.H(true);
        }
        return Unit.f21786a;
    }
}
