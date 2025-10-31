package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.relation.ToOne;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductLocalV2.kt */
/* loaded from: classes.dex */
public final class u0 extends ms.j implements Function1<ProductSkuCache, Long> {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f29456a = new u0();

    public u0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Long invoke(ProductSkuCache productSkuCache) {
        Long l10;
        ToOne<ProductCache> toOne = productSkuCache.product;
        if (toOne != null) {
            l10 = Long.valueOf(toOne.a());
        } else {
            l10 = null;
        }
        Intrinsics.c(l10);
        return l10;
    }
}
