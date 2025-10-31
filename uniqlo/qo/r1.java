package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class r1 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f28745a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(h1 h1Var) {
        super(1);
        this.f28745a = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(an.o1 o1Var) {
        h1 h1Var = this.f28745a;
        fn.a aVar = h1Var.f28685f0;
        if (aVar != null) {
            aVar.N(h1Var, y8.c.O2O);
            return Unit.f21786a;
        }
        Intrinsics.k("navigator");
        throw null;
    }
}
