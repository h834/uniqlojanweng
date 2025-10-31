package u9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BankInputFormViewModel.kt */
/* loaded from: classes.dex */
public final class r extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f32442a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(i0 i0Var) {
        super(1);
        this.f32442a = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        i0 i0Var = this.f32442a;
        i0Var.getClass();
        i0Var.s(new y9.b(g9.b.w(it), 13));
        i0Var.u();
        i0Var.F.s(false);
        return Unit.f21786a;
    }
}
