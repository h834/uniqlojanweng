package c8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.relation.ToMany;
import java.util.Comparator;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class g<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t7, T t10) {
        Integer num;
        ProductSkuCache productSkuCache;
        ProductSkuCache productSkuCache2;
        ToMany<ProductSkuCache> toMany = ((ProductCache) t7).skus;
        Integer num2 = null;
        if (toMany != null && (productSkuCache2 = (ProductSkuCache) zr.z.v(toMany)) != null) {
            num = productSkuCache2.s();
        } else {
            num = null;
        }
        ToMany<ProductSkuCache> toMany2 = ((ProductCache) t10).skus;
        if (toMany2 != null && (productSkuCache = (ProductSkuCache) zr.z.v(toMany2)) != null) {
            num2 = productSkuCache.s();
        }
        return bs.a.a(num, num2);
    }
}
