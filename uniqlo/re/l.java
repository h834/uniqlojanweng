package re;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* compiled from: EventBus.java */
/* loaded from: classes2.dex */
public final class l implements nf.d, nf.c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f29648a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public ArrayDeque f29649b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public final Executor f29650c;

    public l(Executor executor) {
        this.f29650c = executor;
    }

    @Override // nf.d
    public final void a(nf.b bVar) {
        b(this.f29650c, bVar);
    }

    @Override // nf.d
    public final synchronized void b(Executor executor, nf.b bVar) {
        executor.getClass();
        if (!this.f29648a.containsKey(fe.b.class)) {
            this.f29648a.put(fe.b.class, new ConcurrentHashMap());
        }
        ((ConcurrentHashMap) this.f29648a.get(fe.b.class)).put(bVar, executor);
    }
}
