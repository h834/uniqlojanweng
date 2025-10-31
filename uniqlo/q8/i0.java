package q8;

import an.s1;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import r7.c;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28217a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28218b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28219c;

    public /* synthetic */ i0(int i10, Object obj, Object obj2) {
        this.f28217a = i10;
        this.f28218b = obj;
        this.f28219c = obj2;
    }

    @Override // yq.a
    public final void run() {
        String trackingId;
        String customerId;
        String str;
        String str2;
        String str3;
        int i10 = this.f28217a;
        Object obj = this.f28219c;
        Object obj2 = this.f28218b;
        switch (i10) {
            case 0:
                t0 this$0 = (t0) obj2;
                x0 status = (x0) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(status, "$status");
                this$0.f28267a.a0(status);
                return;
            case 1:
                r8.s0 this$02 = (r8.s0) obj2;
                List syncedCollectionIds = (List) obj;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(syncedCollectionIds, "$syncedCollectionIds");
                QueryBuilder<ProductCache> i11 = this$02.f29391a.i();
                QueryBuilder<TARGET> j10 = i11.j(com.fastretailing.data.product.entity.local.h.f8110s);
                Intrinsics.checkNotNullExpressionValue(j10, "link(...)");
                io.objectbox.f<ProductSkuCache> l2Id = com.fastretailing.data.product.entity.local.l.f8126d;
                Intrinsics.checkNotNullExpressionValue(l2Id, "l2Id");
                ArrayList arrayList = new ArrayList();
                Iterator it = syncedCollectionIds.iterator();
                while (it.hasNext()) {
                    String str4 = ((c8.d0) it.next()).f7235e;
                    if (str4 != null) {
                        arrayList.add(str4);
                    }
                }
                j10.h(l2Id, (String[]) arrayList.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
                Intrinsics.checkNotNullExpressionValue(j10, "`in`(property, values, stringOrder)");
                List<ProductCache> M = i11.a().M();
                Intrinsics.checkNotNullExpressionValue(M, "find(...)");
                Iterator<T> it2 = M.iterator();
                while (it2.hasNext()) {
                    ToMany<ProductSkuCache> toMany = ((ProductCache) it2.next()).skus;
                    if (toMany != null) {
                        for (ProductSkuCache productSkuCache : toMany) {
                            if (productSkuCache.i() != null) {
                                io.objectbox.a<ProductSkuCache> aVar = this$02.f29392b;
                                QueryBuilder<ProductSkuCache> i12 = aVar.i();
                                i12.e(com.fastretailing.data.product.entity.local.l.f8126d, productSkuCache.i(), QueryBuilder.b.CASE_INSENSITIVE);
                                List<ProductSkuCache> M2 = i12.a().M();
                                Intrinsics.checkNotNullExpressionValue(M2, "find(...)");
                                for (ProductSkuCache productSkuCache2 : M2) {
                                    productSkuCache2.M(Boolean.TRUE);
                                    productSkuCache2.N(null);
                                }
                                aVar.h(M2);
                            }
                        }
                    }
                }
                return;
            case 2:
                hj.f this$03 = (hj.f) obj2;
                r7.a certonaData = (r7.a) obj;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(certonaData, "$certonaData");
                String u = this$03.f15944b.u();
                if (u == null) {
                    trackingId = "";
                } else {
                    trackingId = u;
                }
                a aVar2 = this$03.f15944b;
                String i13 = lj.o0.i(aVar2.e());
                if (i13 == null) {
                    customerId = aVar2.E();
                } else {
                    customerId = i13;
                }
                String appId = this$03.f15945c.C();
                r7.c cVar = this$03.f15943a;
                cVar.getClass();
                Intrinsics.checkNotNullParameter(appId, "appId");
                Intrinsics.checkNotNullParameter(trackingId, "trackingId");
                Intrinsics.checkNotNullParameter(customerId, "customerId");
                Intrinsics.checkNotNullParameter(certonaData, "certonaData");
                c.a aVar3 = cVar.f29126a;
                String str5 = certonaData.f29122a;
                if (str5 == null) {
                    str = "";
                } else {
                    str = str5;
                }
                String str6 = certonaData.f29123b;
                if (str6 == null) {
                    str2 = "";
                } else {
                    str2 = str6;
                }
                String str7 = certonaData.f29124c;
                if (str7 == null) {
                    str3 = "";
                } else {
                    str3 = str7;
                }
                aVar3.a(appId, trackingId, str, customerId, str2, str3).C(new hj.e());
                vt.a.f33658a.a("sendData : " + certonaData.f29122a, new Object[0]);
                return;
            case 3:
                jk.j this$04 = (jk.j) obj2;
                List<String> usedList = (List) obj;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intrinsics.checkNotNullParameter(usedList, "$usedList");
                this$04.f20352l.h(usedList);
                return;
            case 4:
                ok.d this$05 = (ok.d) obj2;
                gk.k it3 = (gk.k) obj;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                Intrinsics.checkNotNullParameter(it3, "$it");
                hj.a.b(this$05.f25871r, "Products", "Delete_WishlistProduct", null, 0L, it3.f14832e, null, null, null, null, null, null, null, null, null, 131004);
                return;
            default:
                fm.b this$06 = (fm.b) obj2;
                s1 region = (s1) obj;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                Intrinsics.checkNotNullParameter(region, "$region");
                this$06.f14011g.b(region.getCode());
                return;
        }
    }
}
