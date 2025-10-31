package fo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class y0 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14398a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(t0 t0Var) {
        super(1);
        this.f14398a = t0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        wl.i1 i1Var = this.f14398a.A0;
        if (i1Var != null) {
            i1Var.J1();
            return Unit.f21786a;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }
}
