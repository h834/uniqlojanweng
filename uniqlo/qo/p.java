package qo;

import am.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function1<e.c, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28731a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a aVar) {
        super(1);
        this.f28731a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(e.c cVar) {
        e.c cVar2 = cVar;
        em.c cVar3 = em.c.INVENTORY_CONDITION;
        int i10 = a.I0;
        a aVar = this.f28731a;
        c0 D0 = aVar.D0(cVar3);
        Intrinsics.d(D0, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterStoreSectionCell");
        Intrinsics.c(cVar2);
        ((x0) D0).A(cVar2);
        em.b bVar = em.b.STORE;
        a.B0(aVar, bVar, aVar.E0(bVar).y());
        return Unit.f21786a;
    }
}
