package im;

import com.fastretailing.data.search.entity.RecommendedStoresResponseV1;
import com.fastretailing.data.search.entity.SearchRecommendedStore;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;
import zr.q;

/* compiled from: RecommendedStoresMapperV1.kt */
/* loaded from: classes2.dex */
public final class c implements x<jm.b, RecommendedStoresResponseV1> {
    @Override // w7.x
    public final jm.b a(RecommendedStoresResponseV1 recommendedStoresResponseV1) {
        RecommendedStoresResponseV1 entity = recommendedStoresResponseV1;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<SearchRecommendedStore> result = entity.getResult();
        if (result == null) {
            result = b0.f39229a;
        }
        List<SearchRecommendedStore> list = result;
        ArrayList arrayList = new ArrayList(q.i(list));
        for (SearchRecommendedStore searchRecommendedStore : list) {
            arrayList.add(new jm.a(searchRecommendedStore.getStoreId(), searchRecommendedStore.getStoreName(), searchRecommendedStore.getG1ImsStoreId6(), null, null, null, false, false, 1008));
        }
        return new jm.b(arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<jm.b> b(@NotNull List<? extends RecommendedStoresResponseV1> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        RecommendedStoresResponseV1 entity = (RecommendedStoresResponseV1) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
