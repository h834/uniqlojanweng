package c8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class x<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object> f7295a;

    public x(t<Object, Object> tVar) {
        this.f7295a = tVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List products = (List) obj;
        Intrinsics.checkNotNullParameter(products, "products");
        boolean isEmpty = products.isEmpty();
        t<Object, Object> tVar = this.f7295a;
        if (isEmpty) {
            tVar.f7280g = 0;
            return tVar.f7276c.a(new com.fastretailing.data.product.entity.local.a(0, 0, products));
        }
        return tVar.f7276c.a(new com.fastretailing.data.product.entity.local.a(tVar.f7280g, tVar.f7274a.k(), products));
    }
}
