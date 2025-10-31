package r8;

import com.fastretailing.data.product.entity.ProductBarcodeReader;
import com.fastretailing.data.product.entity.ProductBarcodeReaderResult;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.relation.ToMany;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29173a;

    public e(n<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> nVar) {
        this.f29173a = nVar;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        ProductBarcodeReader it = (ProductBarcodeReader) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ProductBarcodeReaderResult result = it.getResult();
        if (result != null) {
            Intrinsics.checkNotNullParameter(result, "<this>");
            ProductCache productCache = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
            productCache.c0(result.getFlags());
            productCache.r0(result.getPrices());
            productCache.i0(result.getL2Id());
            productCache.s0(result.getProductId());
            productCache.q0(result.getPriceGroupSequence());
            productCache.g0(result.getL1Id());
            productCache.n0(result.getName());
            productCache.d0(result.getGenderName());
            productCache.J0(result.getTopCategories());
            productCache.y0(result.getRepColorDisplayCode());
            productCache.z0(result.getRepSku());
            productCache.j0(result.getListImages());
            List<ProductColor> colors = result.getColors();
            if (colors != null) {
                for (ProductColor productColor : colors) {
                    ToMany<ProductColorCache> toMany = productCache.colors;
                    if (toMany != null) {
                        toMany.add(com.fastretailing.data.product.entity.local.g.f(productColor, productCache, false));
                    }
                }
            }
            productCache.A0(result.getSalesAvailable());
            productCache.b0(result.getDisplayAvailable());
            productCache.H0(result.getSizes());
            productCache.p0(result.getPlds());
            this.f29173a.f29288a.o(productCache);
        }
    }
}
