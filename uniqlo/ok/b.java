package ok;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import yq.k;

/* compiled from: FavoriteActionMenuUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b implements yq.j, k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f25867a;

    @Override // yq.j
    public Object apply(Object obj) {
        nk.e it = (nk.e) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList a10 = it.a();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = a10.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (Intrinsics.a(((nk.c) next).f24485a, this.f25867a)) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // yq.k
    public boolean test(Object obj) {
        return Intrinsics.a(((Pair) obj).f21784a, this.f25867a);
    }
}
