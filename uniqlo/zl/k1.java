package zl;

import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class k1<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final k1<T, R> f38717a = new k1<>();

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        if (r6.B != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        r6 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r2.f1218k, r6.f24495l) != false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r2.f1219l, r6.f24494k) != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        boolean z10;
        T t7;
        boolean z11;
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        am.f fVar = (am.f) pair.f21784a;
        List list = (List) pair.f21785b;
        Iterator it = fVar.b().iterator();
        while (it.hasNext()) {
            am.c cVar = (am.c) it.next();
            Iterator<T> it2 = list.iterator();
            while (true) {
                z10 = false;
                if (it2.hasNext()) {
                    t7 = it2.next();
                    nk.c cVar2 = (nk.c) t7;
                    if (cVar2.H) {
                        if (Intrinsics.a(cVar.h, cVar2.f24489e)) {
                        }
                        z11 = false;
                    } else {
                        String str = cVar.f1215g;
                        String str2 = cVar2.f24487c;
                        if (Intrinsics.a(str, str2)) {
                        }
                        if (Intrinsics.a(cVar.f1215g, str2)) {
                        }
                        z11 = false;
                    }
                    if (z11) {
                        break;
                    }
                } else {
                    t7 = (T) null;
                    break;
                }
            }
            nk.c cVar3 = t7;
            if (cVar3 != null) {
                z10 = cVar3.f24508z;
            }
            cVar.f1224q = z10;
        }
        return fVar;
    }
}
