package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductLocalV2.kt */
/* loaded from: classes.dex */
public final class v0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f29459a;

    public v0(s0 s0Var) {
        this.f29459a = s0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List products = (List) obj;
        Intrinsics.checkNotNullParameter(products, "products");
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            s0.p(this.f29459a, (ProductCache) it.next());
        }
        return c8.h.d(products);
    }
}
