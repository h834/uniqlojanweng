package ko;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import zl.k3;

/* compiled from: RankingListTabFragment.kt */
/* loaded from: classes2.dex */
public final class l0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f21684a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(f0 f0Var) {
        super(0);
        this.f21684a = f0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        k3 k3Var = this.f21684a.f21561v0;
        if (k3Var != null) {
            k3Var.C.c(o1.f1589a);
            return Unit.f21786a;
        }
        Intrinsics.k("tabListVm");
        throw null;
    }
}
