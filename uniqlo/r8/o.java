package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29353a;

    public o(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar) {
        this.f29353a = nVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        ProductCache it = (ProductCache) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f29353a.f29291d.a(it);
    }
}
