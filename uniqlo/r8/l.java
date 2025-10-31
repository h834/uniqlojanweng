package r8;

import com.fastretailing.data.product.entity.Product;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.local.ProductCache;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class l<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29262a;

    public l(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar) {
        this.f29262a = nVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        String str;
        Product it = (Product) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar = this.f29262a;
        nVar.getClass();
        ProductResult result = it.getResult();
        ProductCache productCache = null;
        if (result != null) {
            str = result.getProductId();
        } else {
            str = null;
        }
        if (str != null) {
            productCache = com.fastretailing.data.product.entity.local.g.d(result);
        }
        if (productCache != null) {
            nVar.f29288a.o(productCache);
        }
    }
}
