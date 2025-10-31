package qo;

import am.e;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class t1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f28759a;

    public t1(h1 h1Var) {
        this.f28759a = h1Var;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Map map = (Map) obj;
        Intrinsics.c(map);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            e.a aVar = (e.a) entry.getKey();
            h1.n nVar = (h1.n) entry.getValue();
            dm.y yVar = this.f28759a.f28687i0;
            if (yVar != null) {
                arrayList.add(new e0(aVar, nVar, yVar));
            } else {
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
        }
        return arrayList;
    }
}
