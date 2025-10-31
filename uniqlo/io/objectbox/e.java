package io.objectbox;

import ac.g;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import pt.c;

/* compiled from: ObjectClassPublisher.java */
/* loaded from: classes2.dex */
public final class e implements xp.b<Class>, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final BoxStore f17361a;

    /* renamed from: b, reason: collision with root package name */
    public final pt.c<Integer, xp.a<Class>> f17362b = new pt.c<>(new HashMap(), c.b.THREAD_SAFE);

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f17363c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public volatile boolean f17364d;

    /* compiled from: ObjectClassPublisher.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final xp.a<Class> f17365a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f17366b;

        public a(xp.a<Class> aVar, int[] iArr) {
            this.f17365a = aVar;
            this.f17366b = iArr;
        }
    }

    public e(BoxStore boxStore) {
        this.f17361a = boxStore;
    }

    @Override // xp.b
    public final void a(xp.a<Class> aVar, Object obj) {
        Collection collection;
        Collection collection2;
        BoxStore boxStore = this.f17361a;
        if (obj != null) {
            int i02 = boxStore.i0((Class) obj);
            pt.c<Integer, xp.a<Class>> cVar = this.f17362b;
            Integer valueOf = Integer.valueOf(i02);
            synchronized (cVar) {
                collection2 = (Collection) cVar.f27966a.get(valueOf);
            }
            g.z((Set) collection2, aVar);
            return;
        }
        for (int i10 : boxStore.f17307i) {
            pt.c<Integer, xp.a<Class>> cVar2 = this.f17362b;
            Integer valueOf2 = Integer.valueOf(i10);
            synchronized (cVar2) {
                collection = (Collection) cVar2.f27966a.get(valueOf2);
            }
            g.z((Set) collection, aVar);
        }
    }

    @Override // xp.b
    public final void b(xp.a<Class> aVar, Object obj) {
        pt.c<Integer, xp.a<Class>> cVar = this.f17362b;
        BoxStore boxStore = this.f17361a;
        if (obj == null) {
            for (int i10 : boxStore.f17307i) {
                cVar.d(Integer.valueOf(i10), aVar);
            }
            return;
        }
        cVar.d(Integer.valueOf(boxStore.i0((Class) obj)), aVar);
    }

    public final void c(xp.a<Class> aVar, int[] iArr) {
        synchronized (this.f17363c) {
            this.f17363c.add(new a(aVar, iArr));
            if (!this.f17364d) {
                this.f17364d = true;
                this.f17361a.f17310r.submit(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        a aVar;
        Collection collection;
        Collection collection2;
        while (true) {
            try {
            } finally {
            }
            synchronized (this.f17363c) {
                aVar = (a) this.f17363c.pollFirst();
                if (aVar == null) {
                    this.f17364d = false;
                    return;
                }
                this.f17364d = false;
            }
            for (int i10 : aVar.f17366b) {
                xp.a<Class> aVar2 = aVar.f17365a;
                if (aVar2 != null) {
                    collection2 = Collections.singletonList(aVar2);
                } else {
                    pt.c<Integer, xp.a<Class>> cVar = this.f17362b;
                    Integer valueOf = Integer.valueOf(i10);
                    synchronized (cVar) {
                        collection = (Collection) cVar.f27966a.get(valueOf);
                    }
                    collection2 = collection;
                }
                if (collection2 != null && !collection2.isEmpty()) {
                    Class<?> h02 = this.f17361a.h0(i10);
                    try {
                        Iterator it = collection2.iterator();
                        while (it.hasNext()) {
                            ((xp.a) it.next()).b(h02);
                        }
                    } catch (RuntimeException unused) {
                        RuntimeException runtimeException = new RuntimeException("Observer failed while processing data for " + h02 + ". Consider using an ErrorObserver");
                        runtimeException.printStackTrace();
                        throw runtimeException;
                    }
                }
            }
        }
    }
}
