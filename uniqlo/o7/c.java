package o7;

import an.a0;
import an.l;
import android.content.SharedPreferences;
import c8.d0;
import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.personalcheckout.DuplicateItemException;
import com.fastretailing.data.personalcheckout.OverMaxSizeException;
import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.h;
import h9.q;
import h9.s0;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import n9.j;
import p8.f;
import q8.t0;
import r8.o0;
import wl.e0;
import wm.i;
import zr.p;
import zr.z;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25629a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25630b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25631c;

    public /* synthetic */ c(int i10, Object obj, Object obj2) {
        this.f25629a = i10;
        this.f25630b = obj;
        this.f25631c = obj2;
    }

    @Override // yq.a
    public final void run() {
        String str;
        wq.b d5;
        Object obj;
        String str2;
        int i10 = this.f25629a;
        boolean z10 = false;
        int i11 = 0;
        Object obj2 = this.f25631c;
        Object obj3 = this.f25630b;
        switch (i10) {
            case 0:
                d this$0 = (d) obj3;
                BarcodeHistory product = (BarcodeHistory) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(product, "$product");
                List list = (List) this$0.f25634c.getValue();
                Iterator it = list.iterator();
                int i12 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (!Intrinsics.a(((BarcodeHistory) it.next()).getL3Id(), product.getL3Id())) {
                            i12++;
                        }
                    } else {
                        i12 = -1;
                    }
                }
                if (i12 != -1) {
                    list.remove(i12);
                }
                list.add(0, product);
                if (list.size() > 99) {
                    for (int d10 = p.d(list); 98 < d10; d10--) {
                        list.remove(d10);
                    }
                }
                String j10 = this$0.f25633b.j((List) this$0.f25634c.getValue());
                Intrinsics.checkNotNullExpressionValue(j10, "toJson(...)");
                a0.a.r(this$0.f25632a, "barcode_reader_products", j10);
                return;
            case 1:
                f this$02 = (f) obj3;
                ScanProduct product2 = (ScanProduct) obj2;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(product2, "$product");
                List<ScanProduct> e10 = this$02.e();
                if (e10.size() < 99) {
                    Iterator<ScanProduct> it2 = e10.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!Intrinsics.a(it2.next().getEpc(), product2.getEpc())) {
                                i11++;
                            }
                        } else {
                            i11 = -1;
                        }
                    }
                    if (i11 == -1) {
                        e10.add(product2);
                        this$02.f(this$02.e());
                        return;
                    }
                    throw new DuplicateItemException("Same EPC " + product2.getEpc() + " is about to be added.", 2);
                }
                throw new OverMaxSizeException("Exceed 100 items.", 2);
            case 2:
                t0 this$03 = (t0) obj3;
                IqChatSetting value = (IqChatSetting) obj2;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                Intrinsics.checkNotNullParameter(value, "$value");
                this$03.f28267a.S(value);
                return;
            case 3:
                o0 this$04 = (o0) obj3;
                List syncedCollectionIds = (List) obj2;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Intrinsics.checkNotNullParameter(syncedCollectionIds, "$syncedCollectionIds");
                QueryBuilder<ProductCache> i13 = this$04.f29354a.i();
                Intrinsics.checkNotNullExpressionValue(i13, "query(...)");
                io.objectbox.f<ProductCache> l1Id = h.f8107p;
                Intrinsics.checkNotNullExpressionValue(l1Id, "l1Id");
                List list2 = syncedCollectionIds;
                ArrayList arrayList = new ArrayList();
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    String str3 = ((d0) it3.next()).f7231a;
                    if (str3 != null) {
                        arrayList.add(str3);
                    }
                }
                i13.h(l1Id, (String[]) arrayList.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
                Intrinsics.checkNotNullExpressionValue(i13, "`in`(property, values, stringOrder)");
                List<ProductCache> M = i13.a().M();
                Intrinsics.checkNotNullExpressionValue(M, "find(...)");
                for (ProductCache productCache : M) {
                    ToMany<ProductColorCache> toMany = productCache.colors;
                    if (toMany != null) {
                        for (ProductColorCache productColorCache : toMany) {
                            Iterator it4 = list2.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    obj = it4.next();
                                    if (Intrinsics.a(((d0) obj).f7231a, productCache.o())) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            d0 d0Var = (d0) obj;
                            String a10 = productColorCache.a();
                            if (d0Var != null) {
                                str2 = d0Var.f7232b;
                            } else {
                                str2 = null;
                            }
                            if (Intrinsics.a(a10, str2)) {
                                productColorCache.p(Boolean.TRUE);
                                productColorCache.q(null);
                            }
                            this$04.f29355b.g(productColorCache);
                        }
                    }
                }
                return;
            case 4:
                String id2 = (String) obj3;
                q this$05 = (q) obj2;
                Intrinsics.checkNotNullParameter(id2, "$id");
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                vt.a.f33658a.a(a0.a.k("[PaymentDataManager] putDefaultCardId id = ", id2), new Object[0]);
                s0 s0Var = this$05.f15698i;
                if (s0Var != null) {
                    Intrinsics.checkNotNullParameter(id2, "id");
                    SharedPreferences sharedPreferences = s0Var.f15730a;
                    if (sharedPreferences != null) {
                        a0.a.r(sharedPreferences, "designated_id", id2);
                        return;
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                }
                Intrinsics.k("local");
                throw null;
            case 5:
                q this$06 = (q) obj3;
                j payStatus = (j) obj2;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                Intrinsics.checkNotNullParameter(payStatus, "$payStatus");
                s0 s0Var2 = this$06.f15698i;
                if (s0Var2 != null) {
                    s0Var2.d(payStatus.getText());
                    return;
                } else {
                    Intrinsics.k("local");
                    throw null;
                }
            default:
                e0 this$07 = (e0) obj3;
                i styleHintFilter = (i) obj2;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                Intrinsics.checkNotNullParameter(styleHintFilter, "$styleHintFilter");
                u8.a<hm.b, hm.c> aVar = this$07.f34407k;
                String str4 = this$07.C;
                if (str4 != null) {
                    dr.p l10 = aVar.d(str4, 2, 0, true).l();
                    Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
                    gk.a.G5(this$07, l10, null, 3);
                    String str5 = this$07.C;
                    if (str5 != null) {
                        gk.a.G5(this$07, this$07.h.b(null, str5, this$07.D, true), null, 3);
                        a0 a0Var = this$07.f34417v;
                        if (a0Var.d0()) {
                            or.a.a(or.c.h(this$07.f34404g.i(), null, null, new wl.t0(this$07, styleHintFilter), 3), this$07.f14805f);
                            return;
                        }
                        String str6 = this$07.E;
                        if (str6 == null || n.k(str6)) {
                            z10 = true;
                        }
                        this$07.G = z10;
                        if (a0Var.x() == l.V2 || !this$07.G) {
                            String str7 = this$07.C;
                            if (str7 != null) {
                                String str8 = this$07.E;
                                List<String> list3 = this$07.F;
                                if (list3 != null) {
                                    str = z.z(list3, ",", null, null, null, 62);
                                } else {
                                    str = null;
                                }
                                d5 = this$07.A.d(str7, str8, 20, str, true);
                                dr.p l11 = d5.l();
                                Intrinsics.checkNotNullExpressionValue(l11, "onErrorComplete(...)");
                                gk.a.G5(this$07, l11, null, 3);
                                return;
                            }
                            Intrinsics.k("productId");
                            throw null;
                        }
                        return;
                    }
                    Intrinsics.k("productId");
                    throw null;
                }
                Intrinsics.k("productId");
                throw null;
        }
    }
}
