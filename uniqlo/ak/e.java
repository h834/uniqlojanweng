package ak;

import ak.d;
import gk.c0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ls.o;
import zr.b0;
import zr.q;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends ms.j implements Function1<yr.l<? extends em.j, ? extends Integer, ? extends Integer>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1164a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o<List<? extends em.a>, Boolean, Integer, Integer, Integer> f1165b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, h hVar) {
        super(1);
        this.f1164a = dVar;
        this.f1165b = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(yr.l<? extends em.j, ? extends Integer, ? extends Integer> lVar) {
        yr.l<? extends em.j, ? extends Integer, ? extends Integer> lVar2 = lVar;
        em.j jVar = (em.j) lVar2.f37747a;
        Integer num = (Integer) lVar2.f37748b;
        int intValue = ((Number) lVar2.f37749c).intValue();
        List<em.a> list = jVar.f13337a.get(c0.GENDER);
        if (list == null) {
            list = b0.f39229a;
        }
        d dVar = this.f1164a;
        Boolean valueOf = Boolean.valueOf(dVar.B.isEmpty());
        Intrinsics.c(num);
        int intValue2 = this.f1165b.j(list, valueOf, num, Integer.valueOf(intValue)).intValue();
        List<em.a> list2 = list;
        ArrayList arrayList = new ArrayList(q.i(list2));
        for (em.a aVar : list2) {
            arrayList.add(new d.c(aVar.f13284a, aVar.f13285b));
        }
        dVar.B = arrayList;
        dVar.f1153v.c(new Pair<>(jVar, Integer.valueOf(intValue2)));
        return Unit.f21786a;
    }
}
