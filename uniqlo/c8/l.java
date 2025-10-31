package c8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class l<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object, Object> f7250a;

    public l(k<Object, Object> kVar) {
        this.f7250a = kVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List products = (List) obj;
        Intrinsics.checkNotNullParameter(products, "products");
        boolean isEmpty = products.isEmpty();
        k<Object, Object> kVar = this.f7250a;
        if (isEmpty) {
            kVar.f7245f = 0;
            return kVar.f7242c.a(new com.fastretailing.data.product.entity.local.a(0, 0, products));
        }
        return kVar.f7242c.a(new com.fastretailing.data.product.entity.local.a(kVar.f7245f, kVar.f7240a.k(), products));
    }
}
