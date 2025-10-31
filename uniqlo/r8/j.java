package r8;

import com.fastretailing.data.product.entity.Product;
import com.fastretailing.data.product.entity.ProductResult;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class j<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29242a;

    public j(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar) {
        this.f29242a = nVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Product product = (Product) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        ProductResult result = product.getResult();
        if (result != null) {
            n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar = this.f29242a;
            nVar.f29308w.c(nVar.f29291d.a(com.fastretailing.data.product.entity.local.g.d(result)));
            return Unit.f21786a;
        }
        dr.g i10 = wq.b.i(new IllegalArgumentException("product result is null"));
        Intrinsics.checkNotNullExpressionValue(i10, "error(...)");
        return i10;
    }
}
