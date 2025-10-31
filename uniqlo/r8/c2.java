package r8;

import com.fastretailing.data.product.entity.ProductStyleResultV1;
import com.fastretailing.data.product.entity.ProductStylesResponseV1;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductStylesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class c2<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k2<Object> f29154a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29155b;

    public c2(k2<Object> k2Var, String str) {
        this.f29154a = k2Var;
        this.f29155b = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        ProductStylesResponseV1 productStylesResponseV1 = (ProductStylesResponseV1) pair.f21784a;
        ProductStylesResponseV1 productStylesResponseV12 = (ProductStylesResponseV1) pair.f21785b;
        k2<Object> k2Var = this.f29154a;
        k2Var.f29260d.c(new Pair<>(this.f29155b, k2Var.f29258b.a(new ProductStyleResultV1(productStylesResponseV1.getResult().getDefaultStyles(), productStylesResponseV12.getResult().getUserStyles()))));
        return dr.f.f12276a;
    }
}
