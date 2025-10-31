package io.grpc;

import aj.t;
import io.grpc.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import np.g2;

/* compiled from: LoadBalancerRegistry.java */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static final Logger f17236c;

    /* renamed from: d, reason: collision with root package name */
    public static j f17237d;

    /* renamed from: e, reason: collision with root package name */
    public static final List f17238e;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet<i> f17239a = new LinkedHashSet<>();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap<String, i> f17240b = new LinkedHashMap<>();

    /* compiled from: LoadBalancerRegistry.java */
    /* loaded from: classes2.dex */
    public static final class a implements q.a<i> {
        @Override // io.grpc.q.a
        public final boolean a(i iVar) {
            return iVar.d();
        }

        @Override // io.grpc.q.a
        public final int b(i iVar) {
            return iVar.c();
        }
    }

    static {
        Logger logger = Logger.getLogger(j.class.getName());
        f17236c = logger;
        ArrayList arrayList = new ArrayList();
        try {
            boolean z10 = g2.f24893b;
            arrayList.add(g2.class);
        } catch (ClassNotFoundException e10) {
            logger.log(Level.WARNING, "Unable to find pick-first LoadBalancer", (Throwable) e10);
        }
        try {
            int i10 = tp.l.f31908b;
            arrayList.add(tp.l.class);
        } catch (ClassNotFoundException e11) {
            logger.log(Level.FINE, "Unable to find round-robin LoadBalancer", (Throwable) e11);
        }
        f17238e = Collections.unmodifiableList(arrayList);
    }

    public static synchronized j a() {
        j jVar;
        synchronized (j.class) {
            if (f17237d == null) {
                List<i> a10 = q.a(i.class, f17238e, i.class.getClassLoader(), new a());
                f17237d = new j();
                for (i iVar : a10) {
                    f17236c.fine("Service loader found " + iVar);
                    j jVar2 = f17237d;
                    synchronized (jVar2) {
                        t.n("isAvailable() returned false", iVar.d());
                        jVar2.f17239a.add(iVar);
                    }
                }
                f17237d.c();
            }
            jVar = f17237d;
        }
        return jVar;
    }

    public final synchronized i b(String str) {
        LinkedHashMap<String, i> linkedHashMap;
        linkedHashMap = this.f17240b;
        t.t(str, "policy");
        return linkedHashMap.get(str);
    }

    public final synchronized void c() {
        this.f17240b.clear();
        Iterator<i> it = this.f17239a.iterator();
        while (it.hasNext()) {
            i next = it.next();
            String b9 = next.b();
            i iVar = this.f17240b.get(b9);
            if (iVar == null || iVar.c() < next.c()) {
                this.f17240b.put(b9, next);
            }
        }
    }
}
