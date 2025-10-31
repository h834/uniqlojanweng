package c8;

import com.fastretailing.data.product.entity.DualDisplayOriginalPrice;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteProductListHelperV1.kt */
/* loaded from: classes.dex */
public final class f {
    public static void a(ProductCache productCache, ArrayList arrayList, int i10) {
        ToMany<ProductColorCache> toMany = productCache.colors;
        ProductColorCache productColorCache = null;
        if (toMany != null) {
            Iterator<ProductColorCache> it = toMany.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ProductColorCache next = it.next();
                if (Intrinsics.a(next.b(), productCache.G())) {
                    productColorCache = next;
                    break;
                }
            }
            productColorCache = productColorCache;
        }
        if (productColorCache != null) {
            productColorCache.o(Integer.valueOf(i10));
        }
        arrayList.add(productCache);
    }

    public static boolean b(ProductColorCache productColorCache, ArrayList arrayList, ProductCache productCache, ProductColorCache productColorCache2, ProductCache productCache2, int i10) {
        boolean z10;
        boolean z11;
        if (productColorCache != null) {
            z10 = Intrinsics.a(productColorCache.j(), Boolean.FALSE);
        } else {
            z10 = false;
        }
        if (z10) {
            a(productCache, arrayList, i10);
            return true;
        }
        if (productColorCache2 != null) {
            z11 = Intrinsics.a(productColorCache2.i(), Boolean.TRUE);
        } else {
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
        ProductColorCache productColorCache;
        ToMany<ProductColorCache> toMany;
        ProductColorCache productColorCache2;
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList();
        Iterator it = products.iterator();
        while (it.hasNext()) {
            ProductCache productCache = (ProductCache) it.next();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (Intrinsics.a(((ProductCache) obj).A(), productCache.A())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ProductCache productCache2 = (ProductCache) obj;
            if (productCache2 != null) {
                ToMany<ProductColorCache> toMany2 = productCache.colors;
                if (toMany2 != null) {
                    for (ProductColorCache productColorCache3 : toMany2) {
                        ToMany<ProductColorCache> toMany3 = productCache2.colors;
                        if (toMany3 != null) {
                            Iterator<ProductColorCache> it3 = toMany3.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    productColorCache2 = it3.next();
                                    if (Intrinsics.a(productColorCache2.b(), productColorCache3.b())) {
                                        break;
                                    }
                                } else {
                                    productColorCache2 = null;
                                    break;
                                }
                            }
                            productColorCache = productColorCache2;
                        } else {
                            productColorCache = null;
                        }
                        if (productColorCache == null && (toMany = productCache2.colors) != null) {
                            toMany.add(productColorCache3);
                        }
                    }
                }
            } else {
                productCache.c0(zr.b0.f39229a);
                arrayList.add(productCache);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016a  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList d(@NotNull List products) {
        boolean z10;
        List<ProductFlag> list;
        ToMany<ProductColorCache> toMany;
        ProductSkuCache productSkuCache;
        String str;
        float f10;
        String str2;
        boolean z11;
        Intrinsics.checkNotNullParameter(products, "products");
        ArrayList arrayList = new ArrayList();
        Iterator it = products.iterator();
        while (it.hasNext()) {
            ProductCache productCache = (ProductCache) it.next();
            ToMany<ProductColorCache> toMany2 = productCache.colors;
            if (toMany2 != null) {
                for (ProductColorCache productColorCache : toMany2) {
                    boolean z12 = false;
                    if (productColorCache != null) {
                        z10 = Intrinsics.a(productColorCache.i(), Boolean.TRUE);
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        if (productColorCache != null) {
                            z11 = Intrinsics.a(productColorCache.j(), Boolean.FALSE);
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                        }
                    }
                    Intrinsics.c(productColorCache);
                    ProductCache productCache2 = null;
                    DualDisplayOriginalPrice dualDisplayOriginalPrice = null;
                    SalesPriceSummary salesPriceSummary = null;
                    productCache2 = null;
                    if (productCache.A() != null && productCache.o() != null) {
                        ToMany<ProductSkuCache> toMany3 = productCache.skus;
                        if (toMany3 != null) {
                            Iterator<ProductSkuCache> it2 = toMany3.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    productSkuCache = it2.next();
                                    ProductColor d5 = productSkuCache.d();
                                    if (d5 != null) {
                                        str2 = d5.getCode();
                                    } else {
                                        str2 = null;
                                    }
                                    if (Intrinsics.a(str2, productColorCache.a())) {
                                        break;
                                    }
                                } else {
                                    productSkuCache = null;
                                    break;
                                }
                            }
                            ProductSkuCache productSkuCache2 = productSkuCache;
                            if (productSkuCache2 != null) {
                                list = productSkuCache2.g();
                                ProductSalesPrice m4 = productSkuCache2.m();
                                if (m4 != null) {
                                    str = m4.getCurrency();
                                } else {
                                    str = null;
                                }
                                ProductSalesPrice m7 = productSkuCache2.m();
                                if (m7 != null) {
                                    f10 = (float) m7.getPrice();
                                } else {
                                    f10 = 0.0f;
                                }
                                float f11 = f10;
                                ProductSalesPrice m10 = productSkuCache2.m();
                                if (m10 != null) {
                                    dualDisplayOriginalPrice = m10.getDualDisplayOriginalPrice();
                                }
                                DualDisplayOriginalPrice dualDisplayOriginalPrice2 = dualDisplayOriginalPrice;
                                ProductSalesPrice m11 = productSkuCache2.m();
                                if (m11 != null) {
                                    z12 = m11.getDiscountFlag();
                                }
                                salesPriceSummary = new SalesPriceSummary(str, f11, z12, 0L, dualDisplayOriginalPrice2, false, null);
                                String A = productCache.A();
                                Intrinsics.c(A);
                                String o10 = productCache.o();
                                Intrinsics.c(o10);
                                ProductListImage r10 = productCache.r();
                                String v4 = productCache.v();
                                if (salesPriceSummary == null) {
                                    salesPriceSummary = productCache.z();
                                }
                                SalesPriceSummary salesPriceSummary2 = salesPriceSummary;
                                List<ProductSize> P = productCache.P();
                                ProductSize K = productCache.K();
                                ProductPld J = productCache.J();
                                if (list == null) {
                                    list = productCache.k();
                                }
                                productCache2 = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, list, null, null, null, false, null, salesPriceSummary2, K, J, null, false, 0L, A, null, null, o10, v4, null, null, productColorCache.b(), null, r10, false, productCache.j(), P, productCache.x(), null, null, null, null, null, null, null, null, null, null, -1284376577, 32738, null);
                                toMany = productCache2.colors;
                                if (toMany != null) {
                                    toMany.add(productColorCache);
                                }
                            }
                        }
                        list = null;
                        String A2 = productCache.A();
                        Intrinsics.c(A2);
                        String o102 = productCache.o();
                        Intrinsics.c(o102);
                        ProductListImage r102 = productCache.r();
                        String v42 = productCache.v();
                        if (salesPriceSummary == null) {
                        }
                        SalesPriceSummary salesPriceSummary22 = salesPriceSummary;
                        List<ProductSize> P2 = productCache.P();
                        ProductSize K2 = productCache.K();
                        ProductPld J2 = productCache.J();
                        if (list == null) {
                        }
                        productCache2 = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, list, null, null, null, false, null, salesPriceSummary22, K2, J2, null, false, 0L, A2, null, null, o102, v42, null, null, productColorCache.b(), null, r102, false, productCache.j(), P2, productCache.x(), null, null, null, null, null, null, null, null, null, null, -1284376577, 32738, null);
                        toMany = productCache2.colors;
                        if (toMany != null) {
                        }
                    }
                    if (productCache2 != null) {
                        arrayList.add(productCache2);
                    }
                }
            }
        }
        e comparator = new e();
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        zr.t.k(arrayList, new p2.j(comparator, 1));
        return arrayList;
    }
}
