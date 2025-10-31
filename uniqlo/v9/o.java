package v9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class o extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33247a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(d0 d0Var) {
        super(0);
        this.f33247a = d0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        d0 d0Var = this.f33247a;
        d0Var.L.s(false);
        d0Var.O.c(d0Var.V);
        d0Var.f33205p.I(d0Var.V, n9.c.CREDIT_CARD);
        d0Var.B();
        return Unit.f21786a;
    }
}
