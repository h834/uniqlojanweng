package zl;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class u1 extends ms.j implements Function1<Pair<? extends em.f, ? extends Boolean>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f38948a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(m1 m1Var) {
        super(1);
        this.f38948a = m1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends em.f, ? extends Boolean> pair) {
        boolean z10;
        Pair<? extends em.f, ? extends Boolean> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        em.f fVar = (em.f) pair2.f21784a;
        Boolean bool = (Boolean) pair2.f21785b;
        boolean f10 = lj.o0.f(fVar.f13316b);
        String str = fVar.f13320f;
        String str2 = fVar.f13318d;
        if (f10 && lj.o0.f(str2) && lj.o0.f(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        Intrinsics.c(bool);
        boolean booleanValue = bool.booleanValue();
        m1 m1Var = this.f38948a;
        if (booleanValue && z10) {
            i0 i0Var = m1Var.f38774p;
            i0Var.j1(fVar.f13316b, str2, str);
            hr.h0 r10 = i0Var.i5().r(m1Var.f38789x);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new n1(m1Var), 3), m1Var.f29715i);
        } else {
            m1Var.R.c(b.f38525b);
        }
        return Unit.f21786a;
    }
}
