package tl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeViewModel.kt */
/* loaded from: classes2.dex */
public final class r<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31763a;

    public r(j jVar) {
        this.f31763a = jVar;
    }

    @Override // yq.j
    public final Object apply(Object obj) {
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        j jVar = this.f31763a;
        jVar.f31742r.e();
        List list2 = list;
        ArrayList arrayList = new ArrayList(zr.q.i(list2));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(j.x(jVar, (ul.b) it.next()));
        }
        return arrayList;
    }
}
