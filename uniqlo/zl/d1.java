package zl;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final d1<T, R> f38554a = new d1<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        boolean z10;
        T t7;
        boolean z11;
        boolean z12;
        boolean z13;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        am.f fVar = (am.f) lVar.f37747a;
        nk.a aVar = (nk.a) lVar.f37748b;
        List list = (List) lVar.f37749c;
        List<am.h> list2 = fVar.f1263f;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                for (am.c cVar : ((am.h) it.next()).f1268b) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        z10 = true;
                        if (it2.hasNext()) {
                            t7 = it2.next();
                            nk.c cVar2 = (nk.c) t7;
                            if (!cVar2.H ? !(!Intrinsics.a(cVar.f1215g, cVar2.f24487c) || !Intrinsics.a(cVar.f1218k, cVar2.f24495l)) : !(!Intrinsics.a(cVar.h, cVar2.f24489e) || !cVar2.B)) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                break;
                            }
                        } else {
                            t7 = (T) null;
                            break;
                        }
                    }
                    nk.c cVar3 = t7;
                    if (cVar3 != null) {
                        z11 = cVar3.f24508z;
                    } else {
                        z11 = false;
                    }
                    List<String> list3 = aVar.f24460a;
                    if (list3 != null) {
                        z12 = zr.z.p(list3, cVar.h);
                    } else {
                        z12 = false;
                    }
                    if (!z11 && !z12) {
                        z10 = false;
                    }
                    cVar.f1224q = z10;
                    cVar.f1229w.s(z10);
                }
            }
        }
        return fVar;
    }
}
