package wl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class o1 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34755a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(i1 i1Var) {
        super(1);
        this.f34755a = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        String str;
        an.o1 it = o1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        i1 i1Var = this.f34755a;
        if (!i1Var.C1()) {
            i1Var.B.I0();
            y8.a P = i1Var.E.P();
            String str2 = P.f36720a;
            y8.a aVar = i1Var.U;
            if (aVar != null) {
                str = aVar.f36720a;
            } else {
                str = null;
            }
            Intrinsics.a(str2, str);
            i1Var.U = P;
            if (lj.o0.f(P.f36720a)) {
                i1Var.f34556h2 = true;
                i1Var.f34636y.Y0(i1Var.U);
            } else {
                i1Var.f34556h2 = false;
            }
        }
        return Unit.f21786a;
    }
}
