package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class e0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29174a;

    public e0(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar) {
        this.f29174a = tVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        ProductCache it = (ProductCache) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return this.f29174a.f29404f.a(it);
    }
}
