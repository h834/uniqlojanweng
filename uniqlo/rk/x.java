package rk;

import an.o1;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class x extends ms.j implements Function1<zm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29883a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(u0 u0Var) {
        super(1);
        this.f29883a = u0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(zm.a aVar) {
        List<String> list;
        boolean z10;
        zm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z11 = it.f39073z;
        u0 u0Var = this.f29883a;
        u0Var.getClass();
        qm.a aVar2 = (qm.a) new jh.h().d(qm.a.class, it.A);
        if (aVar2 == null || (list = aVar2.a()) == null) {
            list = zr.b0.f39229a;
        }
        u0Var.L = list;
        if (it.L && u0Var.F.U0()) {
            z10 = true;
        } else {
            z10 = false;
        }
        u0Var.M = z10;
        u0Var.f29844p0.c(o1.f1589a);
        u0Var.f29849y.w5(new w(u0Var));
        return Unit.f21786a;
    }
}
