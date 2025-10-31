package qo;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<List<? extends e0>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28746a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(a aVar) {
        super(1);
        this.f28746a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends e0> list) {
        List<? extends e0> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        em.c cVar = em.c.COLOR;
        int i10 = a.I0;
        a aVar = this.f28746a;
        c0 D0 = aVar.D0(cVar);
        Intrinsics.d(D0, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.productsearch.filter.FilterColorSectionCell");
        ((g0) D0).A(it);
        em.b bVar = em.b.COLOR;
        a.B0(aVar, bVar, aVar.E0(bVar).y());
        return Unit.f21786a;
    }
}
