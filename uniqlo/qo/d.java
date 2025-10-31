package qo;

import am.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function1<List<? extends e.h>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28648a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(1);
        this.f28648a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends e.h> list) {
        List<? extends e.h> list2 = list;
        em.c cVar = em.c.SUBCATEGORY;
        int i10 = a.I0;
        a aVar = this.f28648a;
        c0 D0 = aVar.D0(cVar);
        Intrinsics.d(D0, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterTaxonomySectionCell");
        g1 g1Var = (g1) D0;
        Intrinsics.c(list2);
        dm.y yVar = aVar.B0;
        Integer num = null;
        if (yVar != null) {
            e.h hVar = yVar.f12112h0;
            if (hVar != null) {
                num = Integer.valueOf(hVar.f1256a);
            }
            g1Var.D(num, list2);
            em.b bVar = em.b.TAXONOMY;
            a.B0(aVar, bVar, aVar.E0(bVar).y());
            return Unit.f21786a;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
