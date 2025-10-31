package im;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.search.entity.BusinessStatus;
import com.fastretailing.data.search.entity.SearchRecommendedStore;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.x;
import zr.b0;
import zr.q;

/* compiled from: RecommendedStoresMapperV2.kt */
/* loaded from: classes2.dex */
public final class d implements x<jm.b, SPAResponseT<List<? extends SearchRecommendedStore>>> {
    @Override // w7.x
    public final jm.b a(SPAResponseT<List<? extends SearchRecommendedStore>> sPAResponseT) {
        SPAResponseT<List<? extends SearchRecommendedStore>> entity = sPAResponseT;
        Intrinsics.checkNotNullParameter(entity, "entity");
        List<? extends SearchRecommendedStore> result = entity.getResult();
        if (result == null) {
            result = b0.f39229a;
        }
        List<? extends SearchRecommendedStore> list = result;
        ArrayList arrayList = new ArrayList(q.i(list));
        for (SearchRecommendedStore searchRecommendedStore : list) {
            arrayList.add(new jm.a(searchRecommendedStore.getStoreId(), searchRecommendedStore.getStoreName(), searchRecommendedStore.getG1ImsStoreId6(), searchRecommendedStore.getBusinessStatusComment(), searchRecommendedStore.getIrregularOpenTimeComment(), BusinessStatus.Companion.fromValue(searchRecommendedStore.getBusinessStatus()), searchRecommendedStore.getOrderAndPickFlag(), searchRecommendedStore.isAlsoRecommendedStore(), 16));
        }
        return new jm.b(arrayList);
    }

    @Override // w7.x
    @NotNull
    public final List<jm.b> b(@NotNull List<? extends SPAResponseT<List<? extends SearchRecommendedStore>>> list) {
        throw a0.a.p(list, "entities", "undefined");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w7.x
    public final List c(j8.a aVar) {
        SPAResponseT entity = (SPAResponseT) aVar;
        Intrinsics.checkNotNullParameter(entity, "entity");
        throw new UnsupportedOperationException("undefined");
    }
}
