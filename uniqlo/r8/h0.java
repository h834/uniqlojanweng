package r8;

import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f29218a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o0 f29219b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f29220c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f29221d;

    public /* synthetic */ h0(List list, o0 o0Var, boolean z10, boolean z11) {
        this.f29218a = list;
        this.f29219b = o0Var;
        this.f29220c = z10;
        this.f29221d = z11;
    }

    @Override // yq.a
    public final void run() {
        List list;
        List M;
        Integer num;
        Object obj;
        ProductColorCache productColorCache;
        int i10;
        Integer num2;
        List ids = this.f29218a;
        Intrinsics.checkNotNullParameter(ids, "$ids");
        o0 this$0 = this.f29219b;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List list2 = ids;
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            String str = ((c8.d0) it.next()).f7231a;
            if (str != null) {
                arrayList.add(str);
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        QueryBuilder<ProductCache> i11 = this$0.f29354a.i();
        Intrinsics.checkNotNullExpressionValue(i11, "query(...)");
        io.objectbox.f<ProductCache> l1Id = com.fastretailing.data.product.entity.local.h.f8107p;
        Intrinsics.checkNotNullExpressionValue(l1Id, "l1Id");
        i11.h(l1Id, strArr, QueryBuilder.b.CASE_INSENSITIVE);
        Intrinsics.checkNotNullExpressionValue(i11, "`in`(property, values, stringOrder)");
        List<ProductCache> M2 = i11.a().M();
        Intrinsics.checkNotNullExpressionValue(M2, "find(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list2.iterator();
        int i12 = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i13 = i12 + 1;
            if (i12 >= 0) {
                c8.d0 d0Var = (c8.d0) next;
                Iterator<T> it3 = M2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj = it3.next();
                        if (Intrinsics.a(((ProductCache) obj).o(), d0Var.f7231a)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                ProductCache productCache = (ProductCache) obj;
                if (productCache != null) {
                    ToMany<ProductColorCache> toMany = productCache.colors;
                    if (toMany != null) {
                        for (ProductColorCache productColorCache2 : toMany) {
                            Iterator it4 = it2;
                            if (Intrinsics.a(productColorCache2.a(), d0Var.f7232b)) {
                                Boolean i14 = productColorCache2.i();
                                boolean z10 = this.f29220c;
                                i10 = i13;
                                if (!Intrinsics.a(i14, Boolean.valueOf(z10))) {
                                    if (z10) {
                                        productColorCache2.l();
                                    } else if (!z10) {
                                        productColorCache2.k();
                                    }
                                }
                                productColorCache2.m(Boolean.valueOf(z10));
                                productColorCache2.p(Boolean.valueOf(this.f29221d));
                                productColorCache2.o(Integer.valueOf(i12));
                            } else {
                                i10 = i13;
                                Integer g4 = productColorCache2.g();
                                if (g4 != null) {
                                    num2 = Integer.valueOf(ids.size() + g4.intValue());
                                } else {
                                    num2 = null;
                                }
                                productColorCache2.o(num2);
                            }
                            arrayList2.add(productColorCache2);
                            it2 = it4;
                            i13 = i10;
                        }
                        Iterator it5 = it2;
                        int i15 = i13;
                        Iterator<ProductColorCache> it6 = toMany.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                ProductColorCache next2 = it6.next();
                                if (Intrinsics.a(next2.a(), d0Var.f7232b)) {
                                    productColorCache = next2;
                                    break;
                                }
                            } else {
                                productColorCache = null;
                                break;
                            }
                        }
                        if (productColorCache != null) {
                            M2.add(productCache);
                            it2 = it5;
                            i12 = i15;
                        }
                    }
                    throw new IllegalStateException("Color data could not be found in local database for product with L1ID " + d0Var.f7231a + " and color with code " + d0Var.f7232b);
                }
                throw new IllegalStateException("Favorite data could not be found in local database for product with L1ID " + d0Var.f7231a);
            }
            zr.p.h();
            throw null;
        }
        ArrayList arrayList3 = new ArrayList(zr.q.i(list2));
        Iterator it7 = list2.iterator();
        while (it7.hasNext()) {
            arrayList3.add(((c8.d0) it7.next()).f7231a);
        }
        io.objectbox.a<ProductCache> aVar = this$0.f29354a;
        QueryBuilder<ProductCache> i16 = aVar.i();
        h2.e0 e0Var = new h2.e0(arrayList3);
        if (!i16.f17421g) {
            if (i16.f17420f == null) {
                i16.f17420f = e0Var;
                QueryBuilder<TARGET> j10 = i16.j(com.fastretailing.data.product.entity.local.h.f8109r);
                j10.f(com.fastretailing.data.product.entity.local.i.f8114d, true);
                j10.c(QueryBuilder.a.OR);
                j10.f(com.fastretailing.data.product.entity.local.i.f8115e, false);
                List<ProductCache> M3 = i16.a().M();
                Intrinsics.checkNotNullExpressionValue(M3, "find(...)");
                List<ProductCache> list3 = M3;
                Iterator<T> it8 = list3.iterator();
                while (it8.hasNext()) {
                    ToMany<ProductColorCache> toMany2 = ((ProductCache) it8.next()).colors;
                    if (toMany2 != null) {
                        for (ProductColorCache productColorCache3 : toMany2) {
                            Integer g10 = productColorCache3.g();
                            if (g10 != null) {
                                num = Integer.valueOf(ids.size() + g10.intValue());
                            } else {
                                num = null;
                            }
                            productColorCache3.o(num);
                        }
                    } else {
                        toMany2 = null;
                    }
                    if (toMany2 != null && (M = zr.z.M(toMany2)) != null) {
                        list = M;
                    } else {
                        list = zr.b0.f39229a;
                    }
                    arrayList2.addAll(list);
                }
                this$0.f29355b.h(arrayList2);
                aVar.h(zr.z.D(list3, M2));
                return;
            }
            throw new IllegalStateException("A filter was already defined, you can only assign one filter");
        }
        throw new IllegalStateException("This call is not supported on sub query builders (links)");
    }
}
