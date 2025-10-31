package pm;

import an.o1;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class e1 extends ms.j implements Function1<Pair<? extends o1, ? extends mm.e>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27615a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(l0 l0Var) {
        super(1);
        this.f27615a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends o1, ? extends mm.e> pair) {
        Pair<? extends o1, ? extends mm.e> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f27615a.f27673t0.c(it.f21785b);
        return Unit.f21786a;
    }
}
