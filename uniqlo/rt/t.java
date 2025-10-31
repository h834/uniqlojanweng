package rt;

import java.util.Iterator;

/* compiled from: ParameterHandler.java */
/* loaded from: classes2.dex */
public final class t extends v<Iterable<Object>> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f30131a;

    public t(v vVar) {
        this.f30131a = vVar;
    }

    @Override // rt.v
    public final void a(x xVar, Iterable<Object> iterable) {
        Iterable<Object> iterable2 = iterable;
        if (iterable2 != null) {
            Iterator<Object> it = iterable2.iterator();
            while (it.hasNext()) {
                this.f30131a.a(xVar, it.next());
            }
        }
    }
}
