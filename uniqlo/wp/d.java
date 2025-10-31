package wp;

import ac.g;
import io.objectbox.BoxStore;
import io.objectbox.e;
import io.objectbox.query.Query;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import xp.f;

/* compiled from: QueryPublisher.java */
/* loaded from: classes2.dex */
public final class d<T> implements xp.b<List<T>>, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final Query<T> f34865a;

    /* renamed from: b, reason: collision with root package name */
    public final io.objectbox.a<T> f34866b;

    /* renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArraySet f34867c = new CopyOnWriteArraySet();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f34868d = new ArrayDeque();

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f34869e = false;

    /* renamed from: f, reason: collision with root package name */
    public final a<T> f34870f = new a<>();

    /* renamed from: i, reason: collision with root package name */
    public c f34871i;

    /* renamed from: p, reason: collision with root package name */
    public xp.c f34872p;

    /* compiled from: QueryPublisher.java */
    /* loaded from: classes2.dex */
    public static class a<T> implements xp.a<List<T>> {
        @Override // xp.a
        public final /* bridge */ /* synthetic */ void b(Object obj) {
        }
    }

    public d(Query<T> query, io.objectbox.a<T> aVar) {
        this.f34865a = query;
        this.f34866b = aVar;
    }

    @Override // xp.b
    public final synchronized void a(xp.a<List<T>> aVar, Object obj) {
        g.z(this.f34867c, aVar);
        if (this.f34867c.isEmpty()) {
            ((xp.d) this.f34872p).a();
            this.f34872p = null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [wp.c] */
    @Override // xp.b
    public final synchronized void b(xp.a<List<T>> aVar, Object obj) {
        BoxStore boxStore = this.f34866b.f17323a;
        if (this.f34871i == null) {
            this.f34871i = new xp.a() { // from class: wp.c
                @Override // xp.a
                public final void b(Object obj2) {
                    d dVar = d.this;
                    dVar.c(dVar.f34870f);
                }
            };
        }
        if (this.f34867c.isEmpty()) {
            if (this.f34872p == null) {
                Class<T> cls = this.f34866b.f17324b;
                boxStore.d0();
                e eVar = boxStore.f17311s;
                f fVar = new f(this.f34871i);
                xp.d dVar = new xp.d(eVar, cls, fVar);
                fVar.f36363b = dVar;
                eVar.b(fVar, cls);
                this.f34872p = dVar;
            } else {
                throw new IllegalStateException("Existing subscription found");
            }
        }
        this.f34867c.add(aVar);
    }

    public final void c(xp.a<List<T>> aVar) {
        synchronized (this.f34868d) {
            this.f34868d.add(aVar);
            if (!this.f34869e) {
                this.f34869e = true;
                this.f34866b.f17323a.f17310r.submit(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        while (true) {
            try {
                ArrayList arrayList = new ArrayList();
                synchronized (this.f34868d) {
                    z10 = false;
                    while (true) {
                        xp.a aVar = (xp.a) this.f34868d.poll();
                        if (aVar == null) {
                            break;
                        } else if (this.f34870f.equals(aVar)) {
                            z10 = true;
                        } else {
                            arrayList.add(aVar);
                        }
                    }
                    if (!z10 && arrayList.isEmpty()) {
                        this.f34869e = false;
                        return;
                    }
                }
                List<T> M = this.f34865a.M();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((xp.a) it.next()).b(M);
                }
                if (z10) {
                    Iterator it2 = this.f34867c.iterator();
                    while (it2.hasNext()) {
                        ((xp.a) it2.next()).b(M);
                    }
                }
            } finally {
                this.f34869e = false;
            }
        }
    }
}
