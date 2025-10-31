package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f29362a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s0 f29363b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29364c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29365d = false;

    public /* synthetic */ p0(List list, s0 s0Var, boolean z10) {
        this.f29362a = list;
        this.f29363b = s0Var;
        this.f29364c = z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d4 A[LOOP:2: B:18:0x0083->B:39:0x00d4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d7 A[EDGE_INSN: B:40:0x00d7->B:41:0x00d7 BREAK  A[LOOP:2: B:18:0x0083->B:39:0x00d4], SYNTHETIC] */
    @Override // yq.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        List list;
        List M;
        Integer num;
        Object obj;
        ProductSkuCache productSkuCache;
        Iterator it;
        Integer num2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        List ids = this.f29362a;
        Intrinsics.checkNotNullParameter(ids, "$ids");
        s0 this$0 = this.f29363b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List list2 = ids;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            String str = ((c8.d0) it2.next()).f7231a;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        String[] strArr = (String[]) arrayList2.toArray(new String[0]);
        QueryBuilder<ProductCache> i10 = this$0.f29391a.i();
        Intrinsics.checkNotNullExpressionValue(i10, "query(...)");
        io.objectbox.f<ProductCache> l1Id = com.fastretailing.data.product.entity.local.h.f8107p;
        Intrinsics.checkNotNullExpressionValue(l1Id, "l1Id");
        i10.h(l1Id, strArr, QueryBuilder.b.CASE_INSENSITIVE);
        Intrinsics.checkNotNullExpressionValue(i10, "`in`(property, values, stringOrder)");
        List<ProductCache> M2 = i10.a().M();
        Intrinsics.checkNotNullExpressionValue(M2, "find(...)");
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = list2.iterator();
        int i11 = 0;
        while (it3.hasNext()) {
            Object next = it3.next();
            int i12 = i11 + 1;
            if (i11 >= 0) {
                c8.d0 d0Var = (c8.d0) next;
                Iterator<T> it4 = M2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        obj = it4.next();
                        ProductCache productCache = (ProductCache) obj;
                        if (Intrinsics.a(productCache.o(), d0Var.f7231a)) {
                            ToMany<ProductSkuCache> toMany = productCache.skus;
                            if (toMany != null) {
                                if (!toMany.isEmpty()) {
                                    Iterator<ProductSkuCache> it5 = toMany.iterator();
                                    while (it5.hasNext()) {
                                        if (Intrinsics.a(it5.next().i(), d0Var.f7235e)) {
                                            z13 = true;
                                            break;
                                        }
                                    }
                                }
                                z13 = false;
                                if (z13) {
                                    z12 = true;
                                    if (z12) {
                                        z11 = true;
                                        if (!z11) {
                                            break;
                                        }
                                    }
                                }
                            }
                            z12 = false;
                            if (z12) {
                            }
                        }
                        z11 = false;
                        if (!z11) {
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                ProductCache productCache2 = (ProductCache) obj;
                if (productCache2 != null) {
                    ToMany<ProductSkuCache> toMany2 = productCache2.skus;
                    if (toMany2 != null) {
                        for (ProductSkuCache productSkuCache2 : toMany2) {
                            if (Intrinsics.a(productSkuCache2.i(), d0Var.f7235e)) {
                                boolean u = productSkuCache2.u();
                                boolean z14 = this.f29364c;
                                it = it3;
                                Boolean bool = d0Var.f7236f;
                                if (u != z14 || !Intrinsics.a(Boolean.valueOf(productSkuCache2.w()), bool)) {
                                    if (z14) {
                                        productSkuCache2.z();
                                    } else if (!z14) {
                                        productSkuCache2.y();
                                    }
                                }
                                if (bool != null) {
                                    z10 = bool.booleanValue();
                                } else {
                                    z10 = false;
                                }
                                productSkuCache2.K(z10);
                                productSkuCache2.E(z14);
                                productSkuCache2.M(Boolean.valueOf(this.f29365d));
                                productSkuCache2.L(Integer.valueOf(i11));
                                arrayList3.add(productSkuCache2);
                            } else {
                                it = it3;
                                if (productSkuCache2.u()) {
                                    Integer s10 = productSkuCache2.s();
                                    if (s10 != null) {
                                        num2 = Integer.valueOf(ids.size() + s10.intValue());
                                    } else {
                                        num2 = null;
                                    }
                                    productSkuCache2.L(num2);
                                    arrayList3.add(productSkuCache2);
                                }
                            }
                            it3 = it;
                        }
                        Iterator it6 = it3;
                        Iterator<ProductSkuCache> it7 = toMany2.iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                ProductSkuCache next2 = it7.next();
                                if (Intrinsics.a(next2.i(), d0Var.f7235e)) {
                                    productSkuCache = next2;
                                    break;
                                }
                            } else {
                                productSkuCache = null;
                                break;
                            }
                        }
                        if (productSkuCache != null) {
                            i11 = i12;
                            it3 = it6;
                        }
                    }
                    throw new IllegalStateException("Sku data could not be found in local database for product with " + d0Var);
                }
                throw new IllegalStateException("Favorite data could not be found in local database for product with L1ID=" + d0Var.f7231a + ", L2ID=" + d0Var.f7235e);
            }
            zr.p.h();
            throw null;
        }
        ArrayList arrayList4 = new ArrayList(zr.q.i(list2));
        Iterator it8 = list2.iterator();
        while (it8.hasNext()) {
            arrayList4.add(((c8.d0) it8.next()).f7231a);
        }
        ArrayList arrayList5 = new ArrayList(zr.q.i(list2));
        Iterator it9 = list2.iterator();
        while (it9.hasNext()) {
            arrayList5.add(((c8.d0) it9.next()).f7235e);
        }
        io.objectbox.a<ProductCache> aVar = this$0.f29391a;
        QueryBuilder<ProductCache> i13 = aVar.i();
        i2.e eVar = new i2.e(3, arrayList4, arrayList5);
        if (!i13.f17421g) {
            if (i13.f17420f == null) {
                i13.f17420f = eVar;
                QueryBuilder<TARGET> j10 = i13.j(com.fastretailing.data.product.entity.local.h.f8110s);
                j10.f(com.fastretailing.data.product.entity.local.l.f8127e, true);
                j10.c(QueryBuilder.a.OR);
                j10.f(com.fastretailing.data.product.entity.local.l.f8128f, false);
                List<ProductCache> M3 = i13.a().M();
                Intrinsics.checkNotNullExpressionValue(M3, "find(...)");
                List<ProductCache> list3 = M3;
                Iterator<T> it10 = list3.iterator();
                while (it10.hasNext()) {
                    ToMany<ProductSkuCache> toMany3 = ((ProductCache) it10.next()).skus;
                    if (toMany3 != null) {
                        arrayList = new ArrayList();
                        for (ProductSkuCache productSkuCache3 : toMany3) {
                            if (productSkuCache3.u()) {
                                arrayList.add(productSkuCache3);
                            }
                        }
                        Iterator it11 = arrayList.iterator();
                        while (it11.hasNext()) {
                            ProductSkuCache productSkuCache4 = (ProductSkuCache) it11.next();
                            Integer s11 = productSkuCache4.s();
                            if (s11 != null) {
                                num = Integer.valueOf(ids.size() + s11.intValue());
                            } else {
                                num = null;
                            }
                            productSkuCache4.L(num);
                        }
                    } else {
                        arrayList = null;
                    }
                    if (arrayList != null && (M = zr.z.M(arrayList)) != null) {
                        list = M;
                    } else {
                        list = zr.b0.f39229a;
                    }
                    arrayList3.addAll(list);
                }
                this$0.f29392b.h(arrayList3);
                aVar.h(zr.z.D(list3, M2));
                return;
            }
            throw new IllegalStateException("A filter was already defined, you can only assign one filter");
        }
        throw new IllegalStateException("This call is not supported on sub query builders (links)");
    }
}
