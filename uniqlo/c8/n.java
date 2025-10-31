package c8;

import com.fastretailing.data.collection.entity.ProductCollection;
import com.fastretailing.data.collection.entity.ProductCollectionItem;
import com.fastretailing.data.collection.entity.ProductCollectionResult;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k<Object, Object> f7253a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f7254b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7255c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List<ProductCache> f7256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f7257e;

    public n(k<Object, Object> kVar, int i10, int i11, List<ProductCache> list, boolean z10) {
        this.f7253a = kVar;
        this.f7254b = i10;
        this.f7255c = i11;
        this.f7256d = list;
        this.f7257e = z10;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        int i10;
        List serverList;
        boolean z10;
        ProductColorCache productColorCache;
        ProductColorCache productColorCache2;
        int i11;
        String str;
        String str2;
        boolean z11;
        boolean z12;
        ProductColorCache productColorCache3;
        ProductColorCache productColorCache4;
        T t7;
        Unit unit;
        boolean z13;
        List<ProductCollectionItem> items;
        ProductCollection serverList2 = (ProductCollection) obj;
        Intrinsics.checkNotNullParameter(serverList2, "serverList");
        ProductCollectionResult result = serverList2.getResult();
        if (result != null) {
            i10 = result.getTotal();
        } else {
            i10 = 0;
        }
        k<Object, Object> kVar = this.f7253a;
        kVar.f7245f = i10;
        Intrinsics.checkNotNullParameter(serverList2, "<this>");
        ProductCollectionResult result2 = serverList2.getResult();
        if (result2 != null && (items = result2.getItems()) != null) {
            serverList = us.p.e(us.p.c(us.p.b(zr.z.o(items), com.fastretailing.data.product.entity.local.e.f8098a), com.fastretailing.data.product.entity.local.f.f8099a));
        } else {
            serverList = null;
        }
        if (serverList == null) {
            serverList = zr.b0.f39229a;
        }
        int i12 = this.f7255c;
        if (i12 == 0) {
            i12 = 1;
        }
        int i13 = (this.f7254b / i12) * 999;
        List<ProductCache> localList = this.f7256d;
        Intrinsics.checkNotNullParameter(localList, "localList");
        Intrinsics.checkNotNullParameter(serverList, "serverList");
        ArrayList arrayList = new ArrayList();
        if (this.f7257e) {
            List<ProductCache> list = serverList;
            ArrayList arrayList2 = new ArrayList(zr.q.i(list));
            for (ProductCache productCache : list) {
                Iterator<T> it = localList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        t7 = it.next();
                        ProductCache productCache2 = (ProductCache) t7;
                        if (Intrinsics.a(productCache2.o(), productCache.o()) && Intrinsics.a(productCache2.q(), productCache.q())) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            break;
                        }
                    } else {
                        t7 = (T) null;
                        break;
                    }
                }
                ProductCache productCache3 = t7;
                if (productCache3 != null) {
                    productCache.E0(productCache3.M());
                    productCache.K0(productCache3.S());
                    unit = Unit.f21786a;
                } else {
                    unit = null;
                }
                arrayList2.add(unit);
            }
        }
        ArrayList d5 = f.d(serverList);
        ArrayList d10 = f.d(localList);
        int i14 = 0;
        int i15 = 0;
        while (true) {
            if (i14 >= 0 && i14 < d5.size()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i16 = i13 + i15;
                ProductCache productCache4 = (ProductCache) d5.get(i14);
                if (d10.size() <= i15) {
                    f.a(productCache4, arrayList, i16);
                } else {
                    ProductCache productCache5 = (ProductCache) d10.get(i15);
                    ToMany<ProductColorCache> toMany = productCache5.colors;
                    if (toMany != null) {
                        Iterator<ProductColorCache> it2 = toMany.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                productColorCache4 = it2.next();
                                if (Intrinsics.a(productColorCache4.b(), productCache5.G())) {
                                    break;
                                }
                            } else {
                                productColorCache4 = null;
                                break;
                            }
                        }
                        productColorCache = productColorCache4;
                    } else {
                        productColorCache = null;
                    }
                    ToMany<ProductColorCache> toMany2 = productCache4.colors;
                    if (toMany2 != null) {
                        Iterator<ProductColorCache> it3 = toMany2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                productColorCache3 = it3.next();
                                if (Intrinsics.a(productColorCache3.b(), productCache4.G())) {
                                    break;
                                }
                            } else {
                                productColorCache3 = null;
                                break;
                            }
                        }
                        productColorCache2 = productColorCache3;
                    } else {
                        productColorCache2 = null;
                    }
                    if (Intrinsics.a(productCache5.A(), productCache4.A())) {
                        if (productColorCache != null) {
                            str = productColorCache.a();
                        } else {
                            str = null;
                        }
                        if (productColorCache2 != null) {
                            str2 = productColorCache2.a();
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.a(str, str2)) {
                            if (productColorCache != null) {
                                z11 = Intrinsics.a(productColorCache.i(), Boolean.TRUE);
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                if (productColorCache2 != null) {
                                    z12 = Intrinsics.a(productColorCache2.i(), Boolean.TRUE);
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    f.a(productCache4, arrayList, i16);
                                }
                            }
                            i11 = i15;
                            f.b(productColorCache, arrayList, productCache5, productColorCache2, productCache4, i16);
                            i15 = i11 + 1;
                            i14++;
                        }
                    }
                    i11 = i15;
                    if (f.b(productColorCache, arrayList, productCache5, productColorCache2, productCache4, i16)) {
                        i14--;
                    }
                    i15 = i11 + 1;
                    i14++;
                }
                i11 = i15;
                i15 = i11 + 1;
                i14++;
            } else {
                return kVar.f7240a.b(localList, arrayList);
            }
        }
    }
}
