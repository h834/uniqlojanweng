package qo;

import am.e;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28760a;

    public u(a aVar) {
        this.f28760a = aVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        Map map = (Map) obj;
        Intrinsics.c(map);
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            dm.y yVar = this.f28760a.B0;
            if (yVar != null) {
                arrayList.add(new h0(yVar, (e.b) entry.getKey(), (h1.n) entry.getValue()));
            } else {
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
        }
        return arrayList;
    }
}
