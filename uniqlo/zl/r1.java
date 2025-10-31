package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class r1 extends ms.j implements Function1<em.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f38911a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(m1 m1Var) {
        super(1);
        this.f38911a = m1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(em.f fVar) {
        em.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f38911a.T.c(it);
        return Unit.f21786a;
    }
}
