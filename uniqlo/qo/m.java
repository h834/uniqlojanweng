package qo;

import am.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<e.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28716a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a aVar) {
        super(1);
        this.f28716a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(e.g gVar) {
        e.g gVar2 = gVar;
        em.c cVar = em.c.STORE;
        int i10 = a.I0;
        c0 D0 = this.f28716a.D0(cVar);
        Intrinsics.d(D0, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterStoreSectionCell");
        Intrinsics.c(gVar2);
        ((x0) D0).B(gVar2);
        return Unit.f21786a;
    }
}
