package fo;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductImageFragment.kt */
/* loaded from: classes2.dex */
public final class r1 implements ls.n<Integer, Integer, Float, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f14215a;

    public r1(o1 o1Var) {
        this.f14215a = o1Var;
    }

    @Override // ls.n
    public final Unit a(Integer num, Integer num2, Float f10) {
        boolean z10;
        num.intValue();
        num2.intValue();
        if (f10.floatValue() == 0.0f) {
            z10 = true;
        } else {
            z10 = false;
        }
        o1 o1Var = this.f14215a;
        if (z10) {
            yl.a aVar = o1Var.g0;
            if (aVar != null) {
                aVar.s(true);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        } else {
            yl.a aVar2 = o1Var.g0;
            if (aVar2 != null) {
                aVar2.s(false);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
