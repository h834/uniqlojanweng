package c8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.relation.ToMany;
import java.util.Comparator;

/* compiled from: Comparisons.kt */
/* loaded from: classes.dex */
public final class e<T> implements Comparator {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(T t7, T t10) {
        Integer num;
        ProductColorCache productColorCache;
        ProductColorCache productColorCache2;
        ToMany<ProductColorCache> toMany = ((ProductCache) t7).colors;
        Integer num2 = null;
        if (toMany != null && (productColorCache2 = (ProductColorCache) zr.z.v(toMany)) != null) {
            num = productColorCache2.g();
        } else {
            num = null;
        }
        ToMany<ProductColorCache> toMany2 = ((ProductCache) t10).colors;
        if (toMany2 != null && (productColorCache = (ProductColorCache) zr.z.v(toMany2)) != null) {
            num2 = productColorCache.g();
        }
        return bs.a.a(num, num2);
    }
}
