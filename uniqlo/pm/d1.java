package pm;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class d1 extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27610a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(l0 l0Var) {
        super(1);
        this.f27610a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        o1 it = o1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        l0 l0Var = this.f27610a;
        l0Var.B0.s(false);
        l0Var.f27674u0.c(o1.f1589a);
        return Unit.f21786a;
    }
}
