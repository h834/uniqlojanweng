package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RankingProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class o3 extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p3 f38843a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var) {
        super(1);
        this.f38843a = p3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f38843a.X(it);
        return Unit.f21786a;
    }
}
