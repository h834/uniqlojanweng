package v8;

import com.fastretailing.data.search.entity.RecommendedStoresResponseV1;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SearchDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class c<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b<Object, Object, Object, Object> f33107a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f33108b;

    public c(b<Object, Object, Object, Object> bVar, String str) {
        this.f33107a = bVar;
        this.f33108b = str;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        RecommendedStoresResponseV1 it = (RecommendedStoresResponseV1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        b<Object, Object, Object, Object> bVar = this.f33107a;
        bVar.f33062l.c(new Pair<>(this.f33108b, bVar.f33058g.a(it)));
    }
}
