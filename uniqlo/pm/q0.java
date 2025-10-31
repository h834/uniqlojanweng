package pm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class q0 extends ms.j implements Function1<mm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27712a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(l0 l0Var) {
        super(1);
        this.f27712a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(mm.a aVar) {
        mm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f27712a.f27678w0.c(it);
        return Unit.f21786a;
    }
}
