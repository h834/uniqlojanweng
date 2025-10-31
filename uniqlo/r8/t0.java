package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.relation.ToOne;
import kotlin.jvm.functions.Function1;

/* compiled from: ProductLocalV2.kt */
/* loaded from: classes.dex */
public final class t0 extends ms.j implements Function1<ProductSkuCache, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public static final t0 f29448a = new t0();

    public t0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ProductSkuCache productSkuCache) {
        Long l10;
        boolean z10;
        ToOne<ProductCache> toOne = productSkuCache.product;
        if (toOne != null) {
            l10 = Long.valueOf(toOne.a());
        } else {
            l10 = null;
        }
        if (l10 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
