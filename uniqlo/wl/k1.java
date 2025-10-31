package wl;

import com.uniqlo.sg.catalogue.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class k1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34728a;

    public k1(i1 i1Var) {
        this.f34728a = i1Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List list;
        Iterator<T> it;
        String str;
        xl.y product = (xl.y) obj;
        Intrinsics.checkNotNullParameter(product, "product");
        String str2 = (String) product.T.getValue();
        Map<String, xl.u> map = product.D;
        LinkedHashMap linkedHashMap = new LinkedHashMap(zr.k0.a(map.size()));
        Iterator<T> it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            ArrayList methods = zr.z.O(((xl.u) entry.getValue()).f36138e);
            int size = methods.size();
            String str3 = "";
            i1 i1Var = this.f34728a;
            if (size == 0) {
                String name = i1Var.J.getString(R.string.text_yes);
                Intrinsics.checkNotNullParameter(name, "name");
                it = it2;
                if (str2 == null) {
                    str = "";
                } else {
                    str = str2;
                }
                xl.w wVar = new xl.w(str, 0.0f, null);
                zr.b0 b0Var = zr.b0.f39229a;
                xl.v vVar = new xl.v(0, name, "", wVar, b0Var);
                String name2 = i1Var.J.getString(R.string.text_none);
                Intrinsics.checkNotNullParameter(name2, "name");
                if (str2 != null) {
                    str3 = str2;
                }
                methods.addAll(zr.p.e(new xl.v(0, name2, "", new xl.w(str3, 0.0f, null), b0Var), vVar));
            } else {
                it = it2;
                if (methods.size() >= 1 && !((xl.u) entry.getValue()).f36137d) {
                    String name3 = i1Var.J.getString(R.string.text_none);
                    Intrinsics.checkNotNullParameter(name3, "name");
                    if (str2 != null) {
                        str3 = str2;
                    }
                    methods.add(0, new xl.v(0, name3, "", new xl.w(str3, 0.0f, null), zr.b0.f39229a));
                }
            }
            xl.u uVar = (xl.u) entry.getValue();
            String groupId = uVar.f36134a;
            String positionName = uVar.f36135b;
            String unit = uVar.f36136c;
            boolean z10 = uVar.f36137d;
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(positionName, "positionName");
            Intrinsics.checkNotNullParameter(unit, "unit");
            Intrinsics.checkNotNullParameter(methods, "methods");
            linkedHashMap.put(key, new xl.u(groupId, positionName, unit, z10, methods));
            it2 = it;
        }
        List<xl.y0> list2 = product.f36184m;
        if (list2 != null) {
            list = zr.z.G(new j1(), list2);
        } else {
            list = null;
        }
        return xl.y.a(product, list, null, linkedHashMap, false, -536875009, 8191);
    }
}
