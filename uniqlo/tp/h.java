package tp;

import aj.t;
import io.grpc.a;
import io.grpc.h;
import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.l0;
import np.g2;
import xd.t;

/* compiled from: MultiChildLoadBalancer.java */
/* loaded from: classes2.dex */
public abstract class h extends io.grpc.h {

    /* renamed from: k, reason: collision with root package name */
    public static final Logger f31830k = Logger.getLogger(h.class.getName());

    /* renamed from: g, reason: collision with root package name */
    public final h.e f31832g;
    public boolean h;

    /* renamed from: j, reason: collision with root package name */
    public mp.l f31834j;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f31831f = new LinkedHashMap();

    /* renamed from: i, reason: collision with root package name */
    public final g2 f31833i = new g2();

    /* compiled from: MultiChildLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final l0 f31835a;

        /* renamed from: b, reason: collision with root package name */
        public final List<b> f31836b;

        public a(l0 l0Var, ArrayList arrayList) {
            this.f31835a = l0Var;
            this.f31836b = arrayList;
        }
    }

    /* compiled from: MultiChildLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        public final Object f31837a;

        /* renamed from: c, reason: collision with root package name */
        public final e f31839c;

        /* renamed from: d, reason: collision with root package name */
        public final io.grpc.i f31840d;

        /* renamed from: e, reason: collision with root package name */
        public mp.l f31841e;

        /* renamed from: f, reason: collision with root package name */
        public h.j f31842f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f31843g = false;

        /* renamed from: b, reason: collision with root package name */
        public final Object f31838b = null;

        /* compiled from: MultiChildLoadBalancer.java */
        /* loaded from: classes2.dex */
        public final class a extends tp.c {
            public a() {
            }

            @Override // tp.c, io.grpc.h.e
            public final void f(mp.l lVar, h.j jVar) {
                b bVar = b.this;
                if (!h.this.f31831f.containsKey(bVar.f31837a)) {
                    return;
                }
                bVar.f31841e = lVar;
                bVar.f31842f = jVar;
                if (!bVar.f31843g) {
                    h hVar = h.this;
                    if (!hVar.h) {
                        if (lVar == mp.l.IDLE) {
                            bVar.f31839c.e();
                        }
                        hVar.i();
                    }
                }
            }

            @Override // tp.c
            public final h.e g() {
                return h.this.f31832g;
            }
        }

        public b(c cVar, g2 g2Var, h.d dVar) {
            this.f31837a = cVar;
            this.f31840d = g2Var;
            this.f31842f = dVar;
            e eVar = new e(new a());
            this.f31839c = eVar;
            this.f31841e = mp.l.CONNECTING;
            eVar.i(g2Var);
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder("Address = ");
            sb2.append(this.f31837a);
            sb2.append(", state = ");
            sb2.append(this.f31841e);
            sb2.append(", picker type: ");
            sb2.append(this.f31842f.getClass());
            sb2.append(", lb: ");
            sb2.append(this.f31839c.g().getClass());
            if (this.f31843g) {
                str = ", deactivated";
            } else {
                str = "";
            }
            sb2.append(str);
            return sb2.toString();
        }
    }

    /* compiled from: MultiChildLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final String[] f31845a;

        /* renamed from: b, reason: collision with root package name */
        public final int f31846b;

        public c(io.grpc.d dVar) {
            t.t(dVar, "eag");
            List<SocketAddress> list = dVar.f17204a;
            this.f31845a = new String[list.size()];
            Iterator<SocketAddress> it = list.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                this.f31845a[i10] = it.next().toString();
                i10++;
            }
            Arrays.sort(this.f31845a);
            this.f31846b = Arrays.hashCode(this.f31845a);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (cVar.f31846b == this.f31846b) {
                String[] strArr = cVar.f31845a;
                int length = strArr.length;
                String[] strArr2 = this.f31845a;
                if (length == strArr2.length) {
                    return Arrays.equals(strArr, strArr2);
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f31846b;
        }

        public final String toString() {
            return Arrays.toString(this.f31845a);
        }
    }

    public h(h.e eVar) {
        t.t(eVar, "helper");
        this.f31832g = eVar;
        f31830k.log(Level.FINE, "Created");
    }

    @Override // io.grpc.h
    public final l0 a(h.C0244h c0244h) {
        try {
            this.h = true;
            a g4 = g(c0244h);
            l0 l0Var = g4.f31835a;
            if (!l0Var.f()) {
                return l0Var;
            }
            i();
            for (b bVar : g4.f31836b) {
                bVar.f31839c.f();
                bVar.f31841e = mp.l.SHUTDOWN;
                f31830k.log(Level.FINE, "Child balancer {0} deleted", bVar.f31837a);
            }
            return l0Var;
        } finally {
            this.h = false;
        }
    }

    @Override // io.grpc.h
    public final void c(l0 l0Var) {
        if (this.f31834j != mp.l.READY) {
            this.f31832g.f(mp.l.TRANSIENT_FAILURE, new h.d(h.f.a(l0Var)));
        }
    }

    @Override // io.grpc.h
    public final void f() {
        Level level = Level.FINE;
        Logger logger = f31830k;
        logger.log(level, "Shutdown");
        LinkedHashMap linkedHashMap = this.f31831f;
        for (b bVar : linkedHashMap.values()) {
            bVar.f31839c.f();
            bVar.f31841e = mp.l.SHUTDOWN;
            logger.log(Level.FINE, "Child balancer {0} deleted", bVar.f31837a);
        }
        linkedHashMap.clear();
    }

    public final a g(h.C0244h c0244h) {
        LinkedHashMap linkedHashMap;
        c cVar;
        io.grpc.d dVar;
        Level level = Level.FINE;
        Logger logger = f31830k;
        logger.log(level, "Received resolution result: {0}", c0244h);
        HashMap hashMap = new HashMap();
        List<io.grpc.d> list = c0244h.f17232a;
        Iterator<io.grpc.d> it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            linkedHashMap = this.f31831f;
            if (!hasNext) {
                break;
            }
            c cVar2 = new c(it.next());
            b bVar = (b) linkedHashMap.get(cVar2);
            if (bVar != null) {
                hashMap.put(cVar2, bVar);
            } else {
                hashMap.put(cVar2, new b(cVar2, this.f31833i, new h.d(h.f.f17227e)));
            }
        }
        if (hashMap.isEmpty()) {
            l0 h = l0.f23508n.h("NameResolver returned no usable address. " + c0244h);
            c(h);
            return new a(h, null);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            Object key = entry.getKey();
            io.grpc.i iVar = ((b) entry.getValue()).f31840d;
            Object obj = ((b) entry.getValue()).f31838b;
            if (!linkedHashMap.containsKey(key)) {
                linkedHashMap.put(key, (b) entry.getValue());
            } else {
                b bVar2 = (b) linkedHashMap.get(key);
                if (bVar2.f31843g) {
                    bVar2.f31843g = false;
                }
            }
            b bVar3 = (b) linkedHashMap.get(key);
            if (key instanceof io.grpc.d) {
                cVar = new c((io.grpc.d) key);
            } else {
                t.n("key is wrong type", key instanceof c);
                cVar = (c) key;
            }
            Iterator<io.grpc.d> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    dVar = it2.next();
                    if (cVar.equals(new c(dVar))) {
                        break;
                    }
                } else {
                    dVar = null;
                    break;
                }
            }
            t.t(dVar, key + " no longer present in load balancer children");
            io.grpc.a aVar = io.grpc.a.f17174b;
            List singletonList = Collections.singletonList(dVar);
            io.grpc.a aVar2 = io.grpc.a.f17174b;
            a.b<Boolean> bVar4 = io.grpc.h.f17217e;
            Boolean bool = Boolean.TRUE;
            IdentityHashMap identityHashMap = new IdentityHashMap(1);
            identityHashMap.put(bVar4, bool);
            for (Map.Entry<a.b<?>, Object> entry2 : aVar2.f17175a.entrySet()) {
                if (!identityHashMap.containsKey(entry2.getKey())) {
                    identityHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            h.C0244h c0244h2 = new h.C0244h(singletonList, new io.grpc.a(identityHashMap), obj);
            ((b) linkedHashMap.get(key)).getClass();
            if (!bVar3.f31843g) {
                bVar3.f31839c.d(c0244h2);
            }
        }
        ArrayList arrayList = new ArrayList();
        t.b listIterator = xd.t.q(linkedHashMap.keySet()).listIterator(0);
        while (listIterator.hasNext()) {
            Object next = listIterator.next();
            if (!hashMap.containsKey(next)) {
                b bVar5 = (b) linkedHashMap.get(next);
                if (!bVar5.f31843g) {
                    LinkedHashMap linkedHashMap2 = h.this.f31831f;
                    Object obj2 = bVar5.f31837a;
                    linkedHashMap2.remove(obj2);
                    bVar5.f31843g = true;
                    logger.log(Level.FINE, "Child balancer {0} deactivated", obj2);
                }
                arrayList.add(bVar5);
            }
        }
        return new a(l0.f23500e, arrayList);
    }

    public abstract h.j h();

    public void i() {
        HashMap hashMap = new HashMap();
        mp.l lVar = null;
        for (b bVar : this.f31831f.values()) {
            if (!bVar.f31843g) {
                hashMap.put(bVar.f31837a, bVar.f31842f);
                mp.l lVar2 = bVar.f31841e;
                if (lVar == null) {
                    lVar = lVar2;
                } else {
                    mp.l lVar3 = mp.l.READY;
                    if (lVar == lVar3 || lVar2 == lVar3 || lVar == (lVar3 = mp.l.CONNECTING) || lVar2 == lVar3 || lVar == (lVar3 = mp.l.IDLE) || lVar2 == lVar3) {
                        lVar = lVar3;
                    }
                }
            }
        }
        if (lVar != null) {
            this.f31832g.f(lVar, h());
            this.f31834j = lVar;
        }
    }
}
