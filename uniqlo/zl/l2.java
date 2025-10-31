package zl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductRankingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final l2<T, R> f38746a = new l2<>();

    @Override // yq.j
    public final Object apply(Object obj) {
        em.j it = (em.j) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<em.a> list = it.f13337a.get(gk.c0.GENDER);
        if (list == null) {
            list = zr.b0.f39229a;
        }
        List<em.a> list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        for (em.a aVar : list2) {
            Intrinsics.d(aVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productsearch.businessmodel.GenderBusinessModel");
            arrayList.add((em.d) aVar);
        }
        return arrayList;
    }
}
