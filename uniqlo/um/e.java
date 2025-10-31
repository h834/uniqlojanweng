package um;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class e<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final e<T, R> f32732a = new e<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0094 A[SYNTHETIC] */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        uk.c cVar;
        boolean z11;
        gk.x xVar;
        Boolean bool;
        Map<String, uk.c> map;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        qm.f fVar = (qm.f) pair.f21784a;
        jm.b bVar = (jm.b) pair.f21785b;
        HashMap hashMap = new HashMap();
        ArrayList<qm.h> a10 = fVar.a();
        if (a10 != null) {
            for (qm.h hVar : a10) {
                String str = hVar.f28595r;
                if (str != null && (xVar = hVar.f28589l) != null && (bool = hVar.f28590m) != null) {
                    hashMap.put(str, new uk.c(bool.booleanValue(), xVar, false));
                    uk.d dVar = hVar.f28591n;
                    if (dVar != null && (map = dVar.f32671a) != null) {
                        hashMap.putAll(map);
                    }
                }
            }
        }
        List<jm.a> list = bVar.f20431b;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (jm.a aVar : list) {
            uk.c cVar2 = (uk.c) hashMap.get(aVar.f20422c);
            if (cVar2 == null) {
                cVar = aVar.f20423d;
            } else {
                cVar = cVar2;
            }
            if (cVar2 != null) {
                z11 = cVar2.f32668a;
            } else {
                z11 = aVar.f20427i;
            }
            arrayList.add(jm.a.a(aVar, cVar, z11, 759));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            uk.c cVar3 = ((jm.a) next).f20423d;
            if (cVar3 != null) {
                gk.x xVar2 = gk.x.NG_STORE;
                gk.x xVar3 = cVar3.f32669b;
                if (xVar3 != xVar2 && xVar3 != gk.x.EMPTY) {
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
        vt.a.f33658a.a("recommended : " + arrayList2, new Object[0]);
        return new jm.b(arrayList2);
    }
}
