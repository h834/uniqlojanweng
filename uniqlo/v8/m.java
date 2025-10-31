package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.search.entity.SearchRecommendedStore;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class m<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Object, Object, Object, Object> f33174a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33175b;

    public m(l<Object, Object, Object, Object> lVar, String str) {
        this.f33174a = lVar;
        this.f33175b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        SPAResponseT<List<SearchRecommendedStore>> it = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        l<Object, Object, Object, Object> lVar = this.f33174a;
        lVar.f33138p.c(new Pair<>(this.f33175b, lVar.h.a(it)));
    }
}
