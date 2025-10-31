package d8;

import com.fastretailing.data.history.entity.SearchHistory;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import yq.j;

/* compiled from: QueryHistoryDataManagerImpl.kt */
/* loaded from: classes.dex */
public final class c<T, R> implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d<T> f11794a;

    public c(d<T> dVar) {
        this.f11794a = dVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List<SearchHistory> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f11794a.f11796b.a(it);
    }
}
