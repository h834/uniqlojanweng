package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class v1 extends ms.j implements Function1<yr.l<? extends em.f, ? extends b, ? extends am.g>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f38970a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(m1 m1Var) {
        super(1);
        this.f38970a = m1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(yr.l<? extends em.f, ? extends b, ? extends am.g> lVar) {
        yr.l<? extends em.f, ? extends b, ? extends am.g> lVar2 = lVar;
        Intrinsics.checkNotNullParameter(lVar2, "<name for destructuring parameter 0>");
        em.f fVar = (em.f) lVar2.f37747a;
        b bVar = (b) lVar2.f37748b;
        am.g gVar = (am.g) lVar2.f37749c;
        m1 m1Var = this.f38970a;
        m1Var.I0.s(gVar.f1265a);
        m1Var.U.c(new yr.l<>(fVar, bVar, gVar));
        h1.n nVar = m1Var.O0;
        if (nVar.f15069b) {
            m1Var.N0.s(false);
            nVar.s(false);
        }
        return Unit.f21786a;
    }
}
