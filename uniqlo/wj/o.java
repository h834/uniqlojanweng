package wj;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BarcodeReaderViewModel.kt */
/* loaded from: classes2.dex */
public final class o<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f34341a;

    public o(y yVar) {
        this.f34341a = yVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "pair");
        Iterable iterable = (Iterable) pair.f21785b;
        ArrayList arrayList = new ArrayList();
        for (T t7 : iterable) {
            if (!kotlin.text.n.k(((xj.a) t7).f35750b)) {
                arrayList.add(t7);
            }
        }
        ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            xj.a aVar = (xj.a) it.next();
            y yVar = this.f34341a;
            yVar.f34355v.e();
            arrayList2.add(y.y(yVar, aVar, ((nk.e) pair.f21784a).a()));
        }
        return arrayList2;
    }
}
