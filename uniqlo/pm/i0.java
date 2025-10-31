package pm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class i0 implements yq.j, yq.k {

    /* renamed from: a, reason: collision with root package name */
    public static final i0 f27631a = new i0();

    /* renamed from: b, reason: collision with root package name */
    public static final i0 f27632b = new i0();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0052 A[SYNTHETIC] */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        boolean z10;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Pair pair2 = (Pair) pair.f21784a;
        jm.b bVar = (jm.b) pair.f21785b;
        Map<String, uk.c> map = ((uk.d) pair2.f21785b).f32671a;
        List<jm.a> list = bVar.f20431b;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (jm.a aVar : list) {
            uk.c cVar = map.get(aVar.f20420a);
            if (cVar == null) {
                cVar = aVar.f20423d;
            }
            arrayList.add(jm.a.a(aVar, cVar, false, 1015));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            uk.c cVar2 = ((jm.a) next).f20423d;
            if (cVar2 != null) {
                gk.x xVar = gk.x.NG_STORE;
                gk.x xVar2 = cVar2.f32669b;
                if (xVar2 != xVar && xVar2 != gk.x.EMPTY) {
                    z10 = true;
                    if (!z10) {
                        arrayList2.add(next);
                    }
                }
            }
            z10 = false;
            if (!z10) {
            }
        }
        return new jm.b(arrayList2);
    }

    @Override // yq.k
    public boolean test(Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((!it.isEmpty()) && it.get(0) != null) {
            return true;
        }
        return false;
    }
}
