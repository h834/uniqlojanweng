package qo;

import am.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<Map<e.f, ? extends h1.n>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28736a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(a aVar) {
        super(1);
        this.f28736a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<e.f, ? extends h1.n> map) {
        Map<e.f, ? extends h1.n> map2 = map;
        Intrinsics.c(map2);
        ArrayList arrayList = new ArrayList(map2.size());
        Iterator<Map.Entry<e.f, ? extends h1.n>> it = map2.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            a aVar = this.f28736a;
            if (hasNext) {
                Map.Entry<e.f, ? extends h1.n> next = it.next();
                e.f key = next.getKey();
                h1.n value = next.getValue();
                dm.y yVar = aVar.B0;
                if (yVar != null) {
                    arrayList.add(new v0(key, value, yVar));
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            } else {
                em.c cVar = em.c.SIZE;
                int i10 = a.I0;
                c0 D0 = aVar.D0(cVar);
                Intrinsics.d(D0, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterSizeSectionCell");
                ((w0) D0).A(arrayList);
                em.b bVar = em.b.SIZE;
                a.B0(aVar, bVar, aVar.E0(bVar).y());
                return Unit.f21786a;
            }
        }
    }
}
