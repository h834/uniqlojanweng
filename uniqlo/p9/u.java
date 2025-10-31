package p9;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardListViewModel.kt */
/* loaded from: classes.dex */
public final class u<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f27348a;

    public u(t tVar) {
        this.f27348a = tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        n9.j jVar = (n9.j) pair.f21784a;
        n9.b bVar = (n9.b) pair.f21785b;
        boolean z10 = false;
        vt.a.f33658a.a("featureEnabled = " + jVar + ", cardList = " + bVar.f24307a.size(), new Object[0]);
        if (jVar == n9.j.ENABLE) {
            z10 = true;
        }
        t tVar = this.f27348a;
        tVar.G.s(bVar.b().size());
        tVar.H.s(bVar.a().size());
        h1.n nVar = tVar.I;
        ArrayList arrayList = bVar.f24307a;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof n9.g) {
                arrayList2.add(next);
            }
        }
        nVar.s(true ^ arrayList2.isEmpty());
        tVar.J.s(z10);
        if (!z10) {
            return q.MODE_PAYMENT_FEATURE_DISABLE;
        }
        if (arrayList.isEmpty()) {
            return q.MODE_REGISTER;
        }
        return q.MODE_NORMAL;
    }
}
