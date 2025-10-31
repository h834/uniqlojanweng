package np;

import io.grpc.h;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.o0;
import np.e2;
import wd.h;
import xd.t;

/* compiled from: PickFirstLeafLoadBalancer.java */
/* loaded from: classes2.dex */
public final class e2 extends io.grpc.h {

    /* renamed from: o, reason: collision with root package name */
    public static final Logger f24763o = Logger.getLogger(e2.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public final h.e f24764f;
    public d h;

    /* renamed from: k, reason: collision with root package name */
    public o0.b f24768k;

    /* renamed from: l, reason: collision with root package name */
    public mp.l f24769l;

    /* renamed from: m, reason: collision with root package name */
    public mp.l f24770m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f24771n;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f24765g = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public int f24766i = 0;

    /* renamed from: j, reason: collision with root package name */
    public boolean f24767j = true;

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24772a;

        static {
            int[] iArr = new int[mp.l.values().length];
            f24772a = iArr;
            try {
                iArr[mp.l.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24772a[mp.l.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24772a[mp.l.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24772a[mp.l.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24772a[mp.l.SHUTDOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            e2 e2Var = e2.this;
            e2Var.f24768k = null;
            if (e2Var.h.b()) {
                e2Var.e();
            }
        }
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public final class c implements h.k {

        /* renamed from: a, reason: collision with root package name */
        public mp.m f24774a = mp.m.a(mp.l.IDLE);

        /* renamed from: b, reason: collision with root package name */
        public h f24775b;

        public c() {
        }

        @Override // io.grpc.h.k
        public final void a(mp.m mVar) {
            e2.f24763o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{mVar, this.f24775b.f24784a});
            this.f24774a = mVar;
            e2 e2Var = e2.this;
            if (e2Var.h.c() && ((h) e2Var.f24765g.get(e2Var.h.a())).f24786c == this) {
                e2Var.j(this.f24775b);
            }
        }
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public List<io.grpc.d> f24777a;

        /* renamed from: b, reason: collision with root package name */
        public int f24778b;

        /* renamed from: c, reason: collision with root package name */
        public int f24779c;

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.util.List] */
        public d(xd.n0 n0Var) {
            this.f24777a = n0Var == null ? Collections.emptyList() : n0Var;
        }

        public final SocketAddress a() {
            if (c()) {
                return this.f24777a.get(this.f24778b).f17204a.get(this.f24779c);
            }
            throw new IllegalStateException("Index is past the end of the address group list");
        }

        public final boolean b() {
            if (!c()) {
                return false;
            }
            io.grpc.d dVar = this.f24777a.get(this.f24778b);
            int i10 = this.f24779c + 1;
            this.f24779c = i10;
            if (i10 < dVar.f17204a.size()) {
                return true;
            }
            int i11 = this.f24778b + 1;
            this.f24778b = i11;
            this.f24779c = 0;
            if (i11 >= this.f24777a.size()) {
                return false;
            }
            return true;
        }

        public final boolean c() {
            if (this.f24778b < this.f24777a.size()) {
                return true;
            }
            return false;
        }

        public final boolean d(SocketAddress socketAddress) {
            for (int i10 = 0; i10 < this.f24777a.size(); i10++) {
                int indexOf = this.f24777a.get(i10).f17204a.indexOf(socketAddress);
                if (indexOf != -1) {
                    this.f24778b = i10;
                    this.f24779c = indexOf;
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class e {
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class f extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final h.f f24780a;

        public f(h.f fVar) {
            aj.t.t(fVar, "result");
            this.f24780a = fVar;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            return this.f24780a;
        }

        public final String toString() {
            h.a aVar = new h.a(f.class.getSimpleName());
            aVar.b(this.f24780a, "result");
            return aVar.toString();
        }
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public final class g extends h.j {

        /* renamed from: a, reason: collision with root package name */
        public final e2 f24781a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicBoolean f24782b = new AtomicBoolean(false);

        public g(e2 e2Var) {
            aj.t.t(e2Var, "pickFirstLeafLoadBalancer");
            this.f24781a = e2Var;
        }

        @Override // io.grpc.h.j
        public final h.f a(h.g gVar) {
            if (this.f24782b.compareAndSet(false, true)) {
                mp.o0 d5 = e2.this.f24764f.d();
                e2 e2Var = this.f24781a;
                Objects.requireNonNull(e2Var);
                d5.execute(new n1.g(e2Var, 28));
            }
            return h.f.f17227e;
        }
    }

    /* compiled from: PickFirstLeafLoadBalancer.java */
    /* loaded from: classes2.dex */
    public static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final h.i f24784a;

        /* renamed from: b, reason: collision with root package name */
        public mp.l f24785b;

        /* renamed from: c, reason: collision with root package name */
        public final c f24786c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f24787d = false;

        public h(h.i iVar, mp.l lVar, c cVar) {
            this.f24784a = iVar;
            this.f24785b = lVar;
            this.f24786c = cVar;
        }

        public static void a(h hVar, mp.l lVar) {
            hVar.f24785b = lVar;
            if (lVar != mp.l.READY && lVar != mp.l.TRANSIENT_FAILURE) {
                if (lVar == mp.l.IDLE) {
                    hVar.f24787d = false;
                    return;
                }
                return;
            }
            hVar.f24787d = true;
        }
    }

    public e2(h.e eVar) {
        boolean z10 = false;
        mp.l lVar = mp.l.IDLE;
        this.f24769l = lVar;
        this.f24770m = lVar;
        Logger logger = v0.f25283a;
        String str = System.getenv("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS");
        str = str == null ? System.getProperty("GRPC_EXPERIMENTAL_XDS_DUALSTACK_ENDPOINTS") : str;
        if (!wd.j.a(str) && Boolean.parseBoolean(str)) {
            z10 = true;
        }
        this.f24771n = z10;
        aj.t.t(eVar, "helper");
        this.f24764f = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.grpc.h
    public final mp.l0 a(h.C0244h c0244h) {
        List<io.grpc.d> emptyList;
        List<io.grpc.d> emptyList2;
        mp.l lVar;
        if (this.f24769l == mp.l.SHUTDOWN) {
            return mp.l0.f23506l.h("Already shut down");
        }
        List<io.grpc.d> list = c0244h.f17232a;
        boolean isEmpty = list.isEmpty();
        io.grpc.a aVar = c0244h.f17233b;
        if (isEmpty) {
            mp.l0 h10 = mp.l0.f23508n.h("NameResolver returned no usable address. addrs=" + list + ", attrs=" + aVar);
            c(h10);
            return h10;
        }
        Iterator<io.grpc.d> it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                mp.l0 h11 = mp.l0.f23508n.h("NameResolver returned address list with null endpoint. addrs=" + list + ", attrs=" + aVar);
                c(h11);
                return h11;
            }
        }
        this.f24767j = true;
        Object obj = c0244h.f17234c;
        if (obj instanceof e) {
            ((e) obj).getClass();
        }
        t.b bVar = xd.t.f35504b;
        t.a aVar2 = new t.a();
        aVar2.d(list);
        xd.n0 e10 = aVar2.e();
        d dVar = this.h;
        if (dVar == null) {
            this.h = new d(e10);
        } else if (this.f24769l == mp.l.READY) {
            SocketAddress a10 = dVar.a();
            d dVar2 = this.h;
            if (e10 != null) {
                emptyList2 = e10;
            } else {
                dVar2.getClass();
                emptyList2 = Collections.emptyList();
            }
            dVar2.f24777a = emptyList2;
            dVar2.f24778b = 0;
            dVar2.f24779c = 0;
            if (this.h.d(a10)) {
                return mp.l0.f23500e;
            }
            d dVar3 = this.h;
            dVar3.f24778b = 0;
            dVar3.f24779c = 0;
        } else {
            if (e10 != null) {
                emptyList = e10;
            } else {
                emptyList = Collections.emptyList();
            }
            dVar.f24777a = emptyList;
            dVar.f24778b = 0;
            dVar.f24779c = 0;
        }
        HashMap hashMap = this.f24765g;
        HashSet hashSet = new HashSet(hashMap.keySet());
        HashSet hashSet2 = new HashSet();
        t.b listIterator = e10.listIterator(0);
        while (listIterator.hasNext()) {
            hashSet2.addAll(((io.grpc.d) listIterator.next()).f17204a);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            SocketAddress socketAddress = (SocketAddress) it2.next();
            if (!hashSet2.contains(socketAddress)) {
                ((h) hashMap.remove(socketAddress)).f24784a.g();
            }
        }
        if (hashSet.size() != 0 && (lVar = this.f24769l) != mp.l.CONNECTING && lVar != mp.l.READY) {
            mp.l lVar2 = mp.l.IDLE;
            if (lVar == lVar2) {
                i(lVar2, new g(this));
            } else if (lVar == mp.l.TRANSIENT_FAILURE) {
                g();
                e();
            }
        } else {
            mp.l lVar3 = mp.l.CONNECTING;
            this.f24769l = lVar3;
            i(lVar3, new f(h.f.f17227e));
            g();
            e();
        }
        return mp.l0.f23500e;
    }

    @Override // io.grpc.h
    public final void c(mp.l0 l0Var) {
        HashMap hashMap = this.f24765g;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).f24784a.g();
        }
        hashMap.clear();
        i(mp.l.TRANSIENT_FAILURE, new f(h.f.a(l0Var)));
    }

    @Override // io.grpc.h
    public final void e() {
        h.i iVar;
        d dVar = this.h;
        if (dVar != null && dVar.c() && this.f24769l != mp.l.SHUTDOWN) {
            SocketAddress a10 = this.h.a();
            HashMap hashMap = this.f24765g;
            boolean containsKey = hashMap.containsKey(a10);
            Logger logger = f24763o;
            if (containsKey) {
                iVar = ((h) hashMap.get(a10)).f24784a;
            } else {
                c cVar = new c();
                h.b.a aVar = new h.b.a();
                aVar.b(xd.c0.c(new io.grpc.d(a10)));
                aVar.a(cVar);
                final h.i a11 = this.f24764f.a(new h.b(aVar.f17222a, aVar.f17223b, aVar.f17224c));
                if (a11 != null) {
                    h hVar = new h(a11, mp.l.IDLE, cVar);
                    cVar.f24775b = hVar;
                    hashMap.put(a10, hVar);
                    if (a11.c().a(io.grpc.h.f17216d) == null) {
                        cVar.f24774a = mp.m.a(mp.l.READY);
                    }
                    a11.h(new h.k() { // from class: np.d2
                        /* JADX WARN: Removed duplicated region for block: B:47:0x00c4  */
                        /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
                        @Override // io.grpc.h.k
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final void a(mp.m mVar) {
                            h.i iVar2;
                            boolean z10;
                            int i10;
                            int i11;
                            e2 e2Var = e2.this;
                            e2Var.getClass();
                            mp.l lVar = mVar.f23515a;
                            HashMap hashMap2 = e2Var.f24765g;
                            h.i iVar3 = a11;
                            e2.h hVar2 = (e2.h) hashMap2.get(iVar3.a().f17204a.get(0));
                            if (hVar2 != null && (iVar2 = hVar2.f24784a) == iVar3 && lVar != mp.l.SHUTDOWN) {
                                mp.l lVar2 = mp.l.IDLE;
                                h.e eVar = e2Var.f24764f;
                                if (lVar == lVar2) {
                                    eVar.e();
                                }
                                e2.h.a(hVar2, lVar);
                                mp.l lVar3 = e2Var.f24769l;
                                mp.l lVar4 = mp.l.TRANSIENT_FAILURE;
                                if (lVar3 == lVar4 || e2Var.f24770m == lVar4) {
                                    if (lVar != mp.l.CONNECTING) {
                                        if (lVar == lVar2) {
                                            e2Var.e();
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                }
                                int i12 = e2.a.f24772a[lVar.ordinal()];
                                if (i12 != 1) {
                                    if (i12 != 2) {
                                        if (i12 != 3) {
                                            if (i12 == 4) {
                                                if (e2Var.h.c() && ((e2.h) hashMap2.get(e2Var.h.a())).f24784a == iVar3 && e2Var.h.b()) {
                                                    e2Var.g();
                                                    e2Var.e();
                                                }
                                                e2.d dVar2 = e2Var.h;
                                                if (dVar2 != null && !dVar2.c()) {
                                                    int size = hashMap2.size();
                                                    List<io.grpc.d> list = e2Var.h.f24777a;
                                                    if (list != null) {
                                                        i11 = list.size();
                                                    } else {
                                                        i11 = 0;
                                                    }
                                                    if (size >= i11) {
                                                        Iterator it = hashMap2.values().iterator();
                                                        while (it.hasNext()) {
                                                            if (!((e2.h) it.next()).f24787d) {
                                                            }
                                                        }
                                                        z10 = true;
                                                        if (!z10) {
                                                            mp.l lVar5 = mp.l.TRANSIENT_FAILURE;
                                                            e2Var.f24769l = lVar5;
                                                            e2Var.i(lVar5, new e2.f(h.f.a(mVar.f23516b)));
                                                            int i13 = e2Var.f24766i + 1;
                                                            e2Var.f24766i = i13;
                                                            List<io.grpc.d> list2 = e2Var.h.f24777a;
                                                            if (list2 != null) {
                                                                i10 = list2.size();
                                                            } else {
                                                                i10 = 0;
                                                            }
                                                            if (i13 >= i10 || e2Var.f24767j) {
                                                                e2Var.f24767j = false;
                                                                e2Var.f24766i = 0;
                                                                eVar.e();
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                }
                                                z10 = false;
                                                if (!z10) {
                                                }
                                            } else {
                                                throw new IllegalArgumentException("Unsupported state:" + lVar);
                                            }
                                        } else {
                                            e2Var.g();
                                            for (e2.h hVar3 : hashMap2.values()) {
                                                if (!hVar3.f24784a.equals(iVar2)) {
                                                    hVar3.f24784a.g();
                                                }
                                            }
                                            hashMap2.clear();
                                            mp.l lVar6 = mp.l.READY;
                                            e2.h.a(hVar2, lVar6);
                                            hashMap2.put(iVar2.a().f17204a.get(0), hVar2);
                                            e2Var.h.d(iVar3.a().f17204a.get(0));
                                            e2Var.f24769l = lVar6;
                                            e2Var.j(hVar2);
                                        }
                                    } else {
                                        mp.l lVar7 = mp.l.CONNECTING;
                                        e2Var.f24769l = lVar7;
                                        e2Var.i(lVar7, new e2.f(h.f.f17227e));
                                    }
                                } else {
                                    e2.d dVar3 = e2Var.h;
                                    dVar3.f24778b = 0;
                                    dVar3.f24779c = 0;
                                    e2Var.f24769l = lVar2;
                                    e2Var.i(lVar2, new e2.g(e2Var));
                                }
                            }
                        }
                    });
                    iVar = a11;
                } else {
                    logger.warning("Was not able to create subchannel for " + a10);
                    throw new IllegalStateException("Can't create subchannel");
                }
            }
            int i10 = a.f24772a[((h) hashMap.get(a10)).f24785b.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            this.h.b();
                            e();
                            return;
                        }
                        return;
                    }
                    logger.warning("Requesting a connection even though we have a READY subchannel");
                    return;
                }
                if (this.f24771n) {
                    h();
                    return;
                } else {
                    iVar.f();
                    return;
                }
            }
            iVar.f();
            h.a((h) hashMap.get(a10), mp.l.CONNECTING);
            h();
        }
    }

    @Override // io.grpc.h
    public final void f() {
        Level level = Level.FINE;
        HashMap hashMap = this.f24765g;
        f24763o.log(level, "Shutting down, currently have {} subchannels created", Integer.valueOf(hashMap.size()));
        mp.l lVar = mp.l.SHUTDOWN;
        this.f24769l = lVar;
        this.f24770m = lVar;
        g();
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((h) it.next()).f24784a.g();
        }
        hashMap.clear();
    }

    public final void g() {
        o0.b bVar = this.f24768k;
        if (bVar != null) {
            bVar.a();
            this.f24768k = null;
        }
    }

    public final void h() {
        boolean z10;
        if (this.f24771n) {
            o0.b bVar = this.f24768k;
            if (bVar != null) {
                o0.a aVar = bVar.f23540a;
                if (!aVar.f23539c && !aVar.f23538b) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return;
                }
            }
            h.e eVar = this.f24764f;
            this.f24768k = eVar.d().c(eVar.c(), new b(), 250L, TimeUnit.MILLISECONDS);
        }
    }

    public final void i(mp.l lVar, h.j jVar) {
        if (lVar == this.f24770m && (lVar == mp.l.IDLE || lVar == mp.l.CONNECTING)) {
            return;
        }
        this.f24770m = lVar;
        this.f24764f.f(lVar, jVar);
    }

    public final void j(h hVar) {
        mp.l lVar = hVar.f24785b;
        mp.l lVar2 = mp.l.READY;
        if (lVar != lVar2) {
            return;
        }
        mp.m mVar = hVar.f24786c.f24774a;
        mp.l lVar3 = mVar.f23515a;
        if (lVar3 == lVar2) {
            i(lVar2, new h.d(h.f.b(hVar.f24784a, null)));
            return;
        }
        mp.l lVar4 = mp.l.TRANSIENT_FAILURE;
        if (lVar3 == lVar4) {
            i(lVar4, new f(h.f.a(mVar.f23516b)));
        } else if (this.f24770m != lVar4) {
            i(lVar3, new f(h.f.f17227e));
        }
    }
}
