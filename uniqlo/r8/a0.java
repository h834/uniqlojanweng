package r8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.local.ProductCache;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class a0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> f29127a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f29128b;

    public a0(t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar, String str) {
        this.f29127a = tVar;
        this.f29128b = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001d, code lost:
    
        if ((!r1.isEmpty()) == true) goto L10;
     */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        SPAResponseT product = (SPAResponseT) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        ProductDetailResult productDetailResult = (ProductDetailResult) product.getResult();
        if (productDetailResult != null && (r1 = productDetailResult.getL2s()) != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            t<Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object, Object> tVar = this.f29127a;
            w7.x<Object, ProductCache> xVar = tVar.f29403e;
            String str = this.f29128b;
            Object a10 = xVar.a(com.fastretailing.data.product.entity.local.g.b(productDetailResult, str, null));
            ProductCache M = t.M(tVar, product, str, null);
            if (M != null) {
                tVar.f29399a.o(M);
            }
            tVar.L.c(a10);
        }
        return Unit.f21786a;
    }
}
