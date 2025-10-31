package u9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class b0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32360a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(i0 i0Var) {
        super(0);
        this.f32360a = i0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        i0 i0Var = this.f32360a;
        i0Var.F.s(false);
        i0Var.J.c(y9.g.f36739a);
        i0Var.f32404p.I(i0Var.N, n9.c.BANK_ACCOUNT);
        return Unit.f21786a;
    }
}
