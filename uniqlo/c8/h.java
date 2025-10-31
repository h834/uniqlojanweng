package c8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteProductListHelperV2.kt */
/* loaded from: classes.dex */
public final class h {
    public static void a(ProductCache productCache, ArrayList arrayList, int i10) {
        ProductSkuCache productSkuCache;
        ToMany<ProductSkuCache> toMany = productCache.skus;
        if (toMany != null) {
            productSkuCache = (ProductSkuCache) zr.z.t(toMany);
        } else {
            productSkuCache = null;
        }
        if (productSkuCache != null) {
            productSkuCache.L(Integer.valueOf(i10));
        }
        arrayList.add(productCache);
    }

    public static boolean b(ProductSkuCache productSkuCache, ArrayList arrayList, ProductCache productCache, ProductSkuCache productSkuCache2, ProductCache productCache2, int i10) {
        boolean z10;
        if (productSkuCache != null) {
            z10 = Intrinsics.a(productSkuCache.x(), Boolean.FALSE);
        } else {
            z10 = false;
        }
        boolean z11 = true;
        if (z10) {
            a(productCache, arrayList, i10);
            return true;
        }
        if (productSkuCache2 == null || !productSkuCache2.u()) {
            z11 = false;
        }
        if (!z11) {
            return false;
        }
        a(productCache2, arrayList, i10);
        return false;
    }

    @NotNull
    public static ArrayList c(@NotNull List products) {
        Object obj;
        ProductSkuCache productSkuCache;
        ToMany<ProductSkuCache> toMany;
        ProductSkuCache productSkuCache2;
        boolean z10;
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList();
        Iterator it = products.iterator();
        while (it.hasNext()) {
            ProductCache productCache = (ProductCache) it.next();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    ProductCache productCache2 = (ProductCache) obj;
                    if (Intrinsics.a(productCache2.A(), productCache.A()) && Intrinsics.a(productCache2.y(), productCache.y())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ProductCache productCache3 = (ProductCache) obj;
            if (productCache3 != null) {
                ToMany<ProductSkuCache> toMany2 = productCache.skus;
                if (toMany2 != null) {
                    for (ProductSkuCache productSkuCache3 : toMany2) {
                        ToMany<ProductSkuCache> toMany3 = productCache3.skus;
                        if (toMany3 != null) {
                            Iterator<ProductSkuCache> it3 = toMany3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    productSkuCache2 = it3.next();
                                    if (Intrinsics.a(productSkuCache2.i(), productSkuCache3.i())) {
                                        break;
                                    }
                                } else {
                                    productSkuCache2 = null;
                                    break;
                                }
                            }
                            productSkuCache = productSkuCache2;
                        } else {
                            productSkuCache = null;
                        }
                        if (productSkuCache == null && (toMany = productCache3.skus) != null) {
                            toMany.add(productSkuCache3);
                        }
                    }
                }
            } else {
                arrayList.add(productCache);
            }
        }
        return arrayList;
    }

    @NotNull
    public static ArrayList d(@NotNull List products) {
        boolean z10;
        ProductCache productCache;
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList();
        Iterator it = products.iterator();
        while (it.hasNext()) {
            ProductCache productCache2 = (ProductCache) it.next();
            ToMany<ProductSkuCache> toMany = productCache2.skus;
            if (toMany != null) {
                for (ProductSkuCache productSkuCache : toMany) {
                    boolean z11 = false;
                    if (productSkuCache != null && productSkuCache.u()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        if (productSkuCache != null) {
                            z11 = Intrinsics.a(productSkuCache.x(), Boolean.FALSE);
                        }
                        if (z11) {
                        }
                    }
                    Intrinsics.c(productSkuCache);
                    if (productCache2.A() != null && productCache2.o() != null) {
                        productCache = ProductCache.a(productCache2, productSkuCache.q(), productSkuCache.l());
                        ToMany<ProductSkuCache> toMany2 = productCache.skus;
                        if (toMany2 != null) {
                            toMany2.add(productSkuCache);
                        }
                    } else {
                        productCache = null;
                    }
                    if (productCache != null) {
                        arrayList.add(productCache);
                    }
                }
            }
        }
        g comparator = new g();
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        zr.t.k(arrayList, new p2.j(comparator, 1));
        return arrayList;
    }
}
