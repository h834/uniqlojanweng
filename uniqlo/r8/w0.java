package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductLocalV2.kt */
/* loaded from: classes.dex */
public final class w0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f29463a;

    public w0(s0 s0Var) {
        this.f29463a = s0Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Object t7 = zr.z.t(it);
        Intrinsics.checkNotNullExpressionValue(t7, "first(...)");
        ProductCache productCache = (ProductCache) t7;
        s0.p(this.f29463a, productCache);
        return productCache;
    }
}
