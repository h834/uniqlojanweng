package qo;

import am.e;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<Map<e.d, ? extends h1.n>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28751a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a aVar) {
        super(1);
        this.f28751a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<e.d, ? extends h1.n> map) {
        em.c cVar = em.c.PRICE;
        int i10 = a.I0;
        a aVar = this.f28751a;
        c0 D0 = aVar.D0(cVar);
        Intrinsics.d(D0, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterPriceSectionCell");
        t0 t0Var = (t0) D0;
        List<e.d> items = zr.z.M(map.keySet());
        Intrinsics.checkNotNullParameter(items, "items");
        t0Var.f28753j = items;
        t0Var.B();
        em.b bVar = em.b.PRICE;
        a.B0(aVar, bVar, aVar.E0(bVar).y());
        return Unit.f21786a;
    }
}
