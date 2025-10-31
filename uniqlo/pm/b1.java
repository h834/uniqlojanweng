package pm;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class b1 extends ms.j implements Function1<Pair<? extends Double, ? extends Double>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27601a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(l0 l0Var) {
        super(1);
        this.f27601a = l0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Double, ? extends Double> pair) {
        Pair<? extends Double, ? extends Double> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        l0 l0Var = this.f27601a;
        l0Var.Q = it;
        String str = l0Var.V;
        if (str != null) {
            l0Var.y(str);
            return Unit.f21786a;
        }
        Intrinsics.k("skuCode");
        throw null;
    }
}
