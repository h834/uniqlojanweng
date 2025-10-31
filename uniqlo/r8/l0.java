package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.relation.ToOne;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductLocalV1.kt */
/* loaded from: classes.dex */
public final class l0 extends ms.j implements Function1<ProductColorCache, Long> {

    /* renamed from: a, reason: collision with root package name */
    public static final l0 f29263a = new l0();

    public l0() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Long invoke(ProductColorCache productColorCache) {
        Long l10;
        ToOne<ProductCache> toOne = productColorCache.product;
        if (toOne != null) {
            l10 = Long.valueOf(toOne.a());
        } else {
            l10 = null;
        }
        Intrinsics.c(l10);
        return l10;
    }
}
