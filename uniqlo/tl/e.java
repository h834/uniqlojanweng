package tl;

import com.fastretailing.data.personalcheckout.entity.PersonalCheckoutBasketRequest;
import com.fastretailing.data.preferences.entity.StoreMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ul.b;
import xl.d0;
import xl.s0;
import xl.w0;
import zr.z;

/* compiled from: StoreModeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final e<T, R> f31734a = new e<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        String str;
        String str2;
        String str3;
        s0 s0Var;
        w0 w0Var;
        d0 d0Var;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        StoreMode storeMode = (StoreMode) pair.f21784a;
        List list = (List) pair.f21785b;
        String storeId = storeMode.getStoreId();
        String storeName = storeMode.getStoreName();
        Intrinsics.c(list);
        List<ul.b> list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        for (ul.b bVar : list2) {
            String str4 = bVar.f32688r;
            String str5 = bVar.f32689s;
            int i10 = bVar.f32687q;
            String str6 = bVar.h;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = null;
            List<d0> list3 = bVar.f32682l;
            if (list3 != null && (d0Var = (d0) z.t(list3)) != null) {
                str = d0Var.f35847d;
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            List<w0> list4 = bVar.f32683m;
            if (list4 != null && (w0Var = (w0) z.t(list4)) != null) {
                str2 = w0Var.f36162c;
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "";
            }
            List<s0> list5 = bVar.f32684n;
            if (list5 != null && (s0Var = (s0) z.t(list5)) != null) {
                str7 = s0Var.f36073c;
            }
            if (str7 == null) {
                str3 = "";
            } else {
                str3 = str7;
            }
            List<b.a> list6 = bVar.f32690t;
            ArrayList arrayList2 = new ArrayList(zr.q.i(list6));
            for (b.a aVar : list6) {
                arrayList2.add(new PersonalCheckoutBasketRequest.Item.PluInfo(aVar.f32691a, aVar.f32692b));
            }
            arrayList.add(new PersonalCheckoutBasketRequest.Item(str4, str5, i10, str6, str, str2, str3, arrayList2));
        }
        return new PersonalCheckoutBasketRequest(storeId, storeName, arrayList);
    }
}
