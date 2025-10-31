package rk;

import ak.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class r0 extends ms.j implements Function1<Pair<? extends em.j, ? extends Integer>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29825a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(u0 u0Var) {
        super(1);
        this.f29825a = u0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List<ak.d$c>] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends em.j, ? extends Integer> pair) {
        ?? r1;
        Pair<? extends em.j, ? extends Integer> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        em.j jVar = (em.j) pair2.f21784a;
        Integer num = (Integer) pair2.f21785b;
        List<em.a> list = jVar.f13337a.get(gk.c0.GENDER);
        if (list != null) {
            List<em.a> list2 = list;
            r1 = new ArrayList(zr.q.i(list2));
            for (em.a aVar : list2) {
                r1.add(new d.c(aVar.f13284a, aVar.f13285b));
            }
        } else {
            r1 = zr.b0.f39229a;
        }
        this.f29825a.e0 = r1;
        lj.h.a((Collection) r1, new q0(num));
        return Unit.f21786a;
    }
}
