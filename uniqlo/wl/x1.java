package wl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class x1 extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34799a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(i1 i1Var) {
        super(1);
        this.f34799a = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        wm.e it = eVar;
        Intrinsics.checkNotNullParameter(it, "it");
        wm.e b9 = wm.e.b(it, null, 3);
        i1 i1Var = this.f34799a;
        i1Var.f34643z0 = b9;
        i1Var.f34636y.k5(b9.f34814b);
        return Unit.f21786a;
    }
}
