package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductLocalV1.kt */
/* loaded from: classes.dex */
public final class m0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f29276a;

    public m0(o0 o0Var) {
        this.f29276a = o0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List products = (List) obj;
        Intrinsics.checkNotNullParameter(products, "products");
        Iterator<T> it = products.iterator();
        while (it.hasNext()) {
            o0.p(this.f29276a, (ProductCache) it.next());
        }
        return c8.f.d(products);
    }
}
