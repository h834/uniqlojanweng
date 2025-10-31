package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.relation.ToOne;
import kotlin.jvm.functions.Function1;

/* compiled from: ProductLocalV1.kt */
/* loaded from: classes.dex */
public final class k0 extends ms.j implements Function1<ProductColorCache, Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public static final k0 f29254a = new k0();

    public k0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(ProductColorCache productColorCache) {
        Long l10;
        boolean z10;
        ToOne<ProductCache> toOne = productColorCache.product;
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
