package fo;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class d1 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14056a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(t0 t0Var) {
        super(0);
        this.f14056a = t0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        t0 t0Var = this.f14056a;
        if (!t0Var.Q0) {
            t0Var.Q0 = true;
            t0Var.N0();
        }
        t0Var.L0();
        return Unit.f21786a;
    }
}
