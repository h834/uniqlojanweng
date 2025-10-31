package np;

import io.grpc.h;
import java.net.SocketAddress;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import mp.c;
import mp.o0;
import np.j;
import np.k0;
import np.p1;
import np.t;
import np.v;
import np.y1;
import wd.h;

/* compiled from: InternalSubchannel.java */
/* loaded from: classes2.dex */
public final class c1 implements mp.x<Object>, f3 {

    /* renamed from: a, reason: collision with root package name */
    public final mp.y f24677a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24678b;

    /* renamed from: c, reason: collision with root package name */
    public final String f24679c;

    /* renamed from: d, reason: collision with root package name */
    public final j.a f24680d;

    /* renamed from: e, reason: collision with root package name */
    public final c f24681e;

    /* renamed from: f, reason: collision with root package name */
    public final v f24682f;

    /* renamed from: g, reason: collision with root package name */
    public final ScheduledExecutorService f24683g;
    public final mp.w h;

    /* renamed from: i, reason: collision with root package name */
    public final m f24684i;

    /* renamed from: j, reason: collision with root package name */
    public final mp.c f24685j;

    /* renamed from: k, reason: collision with root package name */
    public final List<mp.g> f24686k;

    /* renamed from: l, reason: collision with root package name */
    public final mp.o0 f24687l;

    /* renamed from: m, reason: collision with root package name */
    public final d f24688m;

    /* renamed from: n, reason: collision with root package name */
    public volatile List<io.grpc.d> f24689n;

    /* renamed from: o, reason: collision with root package name */
    public j f24690o;

    /* renamed from: p, reason: collision with root package name */
    public final wd.q f24691p;

    /* renamed from: q, reason: collision with root package name */
    public o0.b f24692q;

    /* renamed from: r, reason: collision with root package name */
    public o0.b f24693r;

    /* renamed from: s, reason: collision with root package name */
    public y1 f24694s;

    /* renamed from: v, reason: collision with root package name */
    public x f24696v;

    /* renamed from: w, reason: collision with root package name */
    public volatile y1 f24697w;

    /* renamed from: y, reason: collision with root package name */
    public mp.l0 f24699y;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f24695t = new ArrayList();
    public final a u = new a();

    /* renamed from: x, reason: collision with root package name */
    public volatile mp.m f24698x = mp.m.a(mp.l.IDLE);

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public class a extends be.a {
        public a() {
            super(1);
        }

        @Override // be.a
        public final void a() {
            c1 c1Var = c1.this;
            p1.this.Z.d(c1Var, true);
        }

        @Override // be.a
        public final void c() {
            c1 c1Var = c1.this;
            p1.this.Z.d(c1Var, false);
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public static final class b extends p0 {

        /* renamed from: a, reason: collision with root package name */
        public final x f24701a;

        /* renamed from: b, reason: collision with root package name */
        public final m f24702b;

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes2.dex */
        public class a extends n0 {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ s f24703a;

            /* compiled from: InternalSubchannel.java */
            /* renamed from: np.c1$b$a$a, reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            public class C0334a extends o0 {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ t f24705a;

                public C0334a(t tVar) {
                    this.f24705a = tVar;
                }

                @Override // np.t
                public final void c(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
                    m mVar = b.this.f24702b;
                    if (l0Var.f()) {
                        mVar.f24997c.b();
                    } else {
                        mVar.f24998d.b();
                    }
                    this.f24705a.c(l0Var, aVar, f0Var);
                }
            }

            public a(s sVar) {
                this.f24703a = sVar;
            }

            @Override // np.s
            public final void v(t tVar) {
                m mVar = b.this.f24702b;
                mVar.f24996b.b();
                mVar.f24995a.a();
                this.f24703a.v(new C0334a(tVar));
            }
        }

        public b(x xVar, m mVar) {
            this.f24701a = xVar;
            this.f24702b = mVar;
        }

        @Override // np.p0
        public final x a() {
            return this.f24701a;
        }

        @Override // np.u
        public final s c(mp.g0<?, ?> g0Var, mp.f0 f0Var, io.grpc.b bVar, io.grpc.c[] cVarArr) {
            return new a(a().c(g0Var, f0Var, bVar, cVarArr));
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public static abstract class c {
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public List<io.grpc.d> f24707a;

        /* renamed from: b, reason: collision with root package name */
        public int f24708b;

        /* renamed from: c, reason: collision with root package name */
        public int f24709c;

        public d(List<io.grpc.d> list) {
            this.f24707a = list;
        }

        public final void a() {
            this.f24708b = 0;
            this.f24709c = 0;
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public class e implements y1.a {

        /* renamed from: a, reason: collision with root package name */
        public final x f24710a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f24711b = false;

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z10;
                e eVar = e.this;
                c1 c1Var = c1.this;
                c1Var.f24690o = null;
                if (c1Var.f24699y != null) {
                    if (c1Var.f24697w == null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    aj.t.D("Unexpected non-null activeTransport", z10);
                    e eVar2 = e.this;
                    eVar2.f24710a.h(c1.this.f24699y);
                    return;
                }
                x xVar = c1Var.f24696v;
                x xVar2 = eVar.f24710a;
                if (xVar == xVar2) {
                    c1Var.f24697w = xVar2;
                    c1 c1Var2 = c1.this;
                    c1Var2.f24696v = null;
                    c1.b(c1Var2, mp.l.READY);
                }
            }
        }

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.l0 f24714a;

            public b(mp.l0 l0Var) {
                this.f24714a = l0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z10;
                boolean z11;
                if (c1.this.f24698x.f23515a == mp.l.SHUTDOWN) {
                    return;
                }
                y1 y1Var = c1.this.f24697w;
                e eVar = e.this;
                x xVar = eVar.f24710a;
                if (y1Var == xVar) {
                    c1.this.f24697w = null;
                    c1.this.f24688m.a();
                    c1.b(c1.this, mp.l.IDLE);
                    return;
                }
                c1 c1Var = c1.this;
                if (c1Var.f24696v == xVar) {
                    boolean z12 = true;
                    if (c1Var.f24698x.f23515a == mp.l.CONNECTING) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    aj.t.B(c1.this.f24698x.f23515a, "Expected state is CONNECTING, actual state is %s", z10);
                    d dVar = c1.this.f24688m;
                    io.grpc.d dVar2 = dVar.f24707a.get(dVar.f24708b);
                    int i10 = dVar.f24709c + 1;
                    dVar.f24709c = i10;
                    if (i10 >= dVar2.f17204a.size()) {
                        dVar.f24708b++;
                        dVar.f24709c = 0;
                    }
                    d dVar3 = c1.this.f24688m;
                    if (dVar3.f24708b < dVar3.f24707a.size()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        c1 c1Var2 = c1.this;
                        c1Var2.f24696v = null;
                        c1Var2.f24688m.a();
                        c1 c1Var3 = c1.this;
                        mp.l0 l0Var = this.f24714a;
                        c1Var3.f24687l.d();
                        aj.t.n("The error status must not be OK", !l0Var.f());
                        c1Var3.j(new mp.m(mp.l.TRANSIENT_FAILURE, l0Var));
                        if (c1Var3.f24690o == null) {
                            ((k0.a) c1Var3.f24680d).getClass();
                            c1Var3.f24690o = new k0();
                        }
                        long a10 = ((k0) c1Var3.f24690o).a();
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        long a11 = a10 - c1Var3.f24691p.a(timeUnit);
                        c1Var3.f24685j.b(c.a.INFO, "TRANSIENT_FAILURE ({0}). Will reconnect after {1} ns", c1.k(l0Var), Long.valueOf(a11));
                        if (c1Var3.f24692q != null) {
                            z12 = false;
                        }
                        aj.t.D("previous reconnectTask is not done", z12);
                        c1Var3.f24692q = c1Var3.f24687l.c(c1Var3.f24683g, new d1(c1Var3), a11, timeUnit);
                        return;
                    }
                    c1.i(c1.this);
                }
            }
        }

        /* compiled from: InternalSubchannel.java */
        /* loaded from: classes2.dex */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                e eVar = e.this;
                c1.this.f24695t.remove(eVar.f24710a);
                if (c1.this.f24698x.f23515a == mp.l.SHUTDOWN && c1.this.f24695t.isEmpty()) {
                    c1 c1Var = c1.this;
                    c1Var.getClass();
                    c1Var.f24687l.execute(new h1(c1Var));
                }
            }
        }

        public e(b bVar) {
            this.f24710a = bVar;
        }

        @Override // np.y1.a
        public final io.grpc.a a(io.grpc.a aVar) {
            for (mp.g gVar : c1.this.f24686k) {
                gVar.getClass();
                aj.t.u("Filter %s returned null", aVar, gVar);
            }
            return aVar;
        }

        @Override // np.y1.a
        public final void b() {
            c1 c1Var = c1.this;
            c1Var.f24685j.a(c.a.INFO, "READY");
            c1Var.f24687l.execute(new a());
        }

        @Override // np.y1.a
        public final void c() {
            aj.t.D("transportShutdown() must be called before transportTerminated().", this.f24711b);
            c1 c1Var = c1.this;
            mp.c cVar = c1Var.f24685j;
            c.a aVar = c.a.INFO;
            x xVar = this.f24710a;
            cVar.b(aVar, "{0} Terminated", xVar.g());
            mp.w.b(c1Var.h.f23606c, xVar);
            i1 i1Var = new i1(c1Var, xVar, false);
            mp.o0 o0Var = c1Var.f24687l;
            o0Var.execute(i1Var);
            for (mp.g gVar : c1Var.f24686k) {
                xVar.getAttributes();
                gVar.getClass();
            }
            o0Var.execute(new c());
        }

        @Override // np.y1.a
        public final void d(boolean z10) {
            c1 c1Var = c1.this;
            c1Var.getClass();
            c1Var.f24687l.execute(new i1(c1Var, this.f24710a, z10));
        }

        @Override // np.y1.a
        public final void e(mp.l0 l0Var) {
            c1 c1Var = c1.this;
            c1Var.f24685j.b(c.a.INFO, "{0} SHUTDOWN with {1}", this.f24710a.g(), c1.k(l0Var));
            this.f24711b = true;
            c1Var.f24687l.execute(new b(l0Var));
        }
    }

    /* compiled from: InternalSubchannel.java */
    /* loaded from: classes2.dex */
    public static final class f extends mp.c {

        /* renamed from: a, reason: collision with root package name */
        public mp.y f24717a;

        @Override // mp.c
        public final void a(c.a aVar, String str) {
            mp.y yVar = this.f24717a;
            Level c10 = n.c(aVar);
            if (p.f25112c.isLoggable(c10)) {
                p.a(yVar, c10, str);
            }
        }

        @Override // mp.c
        public final void b(c.a aVar, String str, Object... objArr) {
            mp.y yVar = this.f24717a;
            Level c10 = n.c(aVar);
            if (p.f25112c.isLoggable(c10)) {
                p.a(yVar, c10, MessageFormat.format(str, objArr));
            }
        }
    }

    public c1(List list, String str, j.a aVar, l lVar, ScheduledExecutorService scheduledExecutorService, wd.r rVar, mp.o0 o0Var, p1.o.a aVar2, mp.w wVar, m mVar, p pVar, mp.y yVar, n nVar, ArrayList arrayList) {
        aj.t.t(list, "addressGroups");
        aj.t.n("addressGroups is empty", !list.isEmpty());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            aj.t.t(it.next(), "addressGroups contains null entry");
        }
        List<io.grpc.d> unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.f24689n = unmodifiableList;
        this.f24688m = new d(unmodifiableList);
        this.f24678b = str;
        this.f24679c = null;
        this.f24680d = aVar;
        this.f24682f = lVar;
        this.f24683g = scheduledExecutorService;
        this.f24691p = (wd.q) rVar.get();
        this.f24687l = o0Var;
        this.f24681e = aVar2;
        this.h = wVar;
        this.f24684i = mVar;
        aj.t.t(pVar, "channelTracer");
        aj.t.t(yVar, "logId");
        this.f24677a = yVar;
        aj.t.t(nVar, "channelLogger");
        this.f24685j = nVar;
        this.f24686k = arrayList;
    }

    public static void b(c1 c1Var, mp.l lVar) {
        c1Var.f24687l.d();
        c1Var.j(mp.m.a(lVar));
    }

    public static void i(c1 c1Var) {
        boolean z10;
        boolean z11;
        SocketAddress socketAddress;
        mp.u uVar;
        mp.o0 o0Var = c1Var.f24687l;
        o0Var.d();
        if (c1Var.f24692q == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Should have no reconnectTask scheduled", z10);
        d dVar = c1Var.f24688m;
        if (dVar.f24708b == 0 && dVar.f24709c == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            wd.q qVar = c1Var.f24691p;
            qVar.f34199b = false;
            qVar.b();
        }
        SocketAddress socketAddress2 = dVar.f24707a.get(dVar.f24708b).f17204a.get(dVar.f24709c);
        if (socketAddress2 instanceof mp.u) {
            uVar = (mp.u) socketAddress2;
            socketAddress = uVar.f23594b;
        } else {
            socketAddress = socketAddress2;
            uVar = null;
        }
        io.grpc.a aVar = dVar.f24707a.get(dVar.f24708b).f17205b;
        String str = (String) aVar.a(io.grpc.d.f17203d);
        v.a aVar2 = new v.a();
        if (str == null) {
            str = c1Var.f24678b;
        }
        aj.t.t(str, "authority");
        aVar2.f25279a = str;
        aVar2.f25280b = aVar;
        aVar2.f25281c = c1Var.f24679c;
        aVar2.f25282d = uVar;
        f fVar = new f();
        fVar.f24717a = c1Var.f24677a;
        b bVar = new b(c1Var.f24682f.L(socketAddress, aVar2, fVar), c1Var.f24684i);
        fVar.f24717a = bVar.g();
        mp.w.a(c1Var.h.f23606c, bVar);
        c1Var.f24696v = bVar;
        c1Var.f24695t.add(bVar);
        Runnable f10 = bVar.f(new e(bVar));
        if (f10 != null) {
            o0Var.b(f10);
        }
        c1Var.f24685j.b(c.a.INFO, "Started transport {0}", fVar.f24717a);
    }

    public static String k(mp.l0 l0Var) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(l0Var.f23511a);
        String str = l0Var.f23512b;
        if (str != null) {
            a2.p.q(sb2, "(", str, ")");
        }
        Throwable th2 = l0Var.f23513c;
        if (th2 != null) {
            sb2.append("[");
            sb2.append(th2);
            sb2.append("]");
        }
        return sb2.toString();
    }

    @Override // np.f3
    public final y1 a() {
        y1 y1Var = this.f24697w;
        if (y1Var != null) {
            return y1Var;
        }
        this.f24687l.execute(new e1(this));
        return null;
    }

    @Override // mp.x
    public final mp.y g() {
        return this.f24677a;
    }

    public final void j(mp.m mVar) {
        boolean z10;
        this.f24687l.d();
        if (this.f24698x.f23515a != mVar.f23515a) {
            boolean z11 = true;
            if (this.f24698x.f23515a != mp.l.SHUTDOWN) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("Cannot transition out of SHUTDOWN to " + mVar, z10);
            this.f24698x = mVar;
            h.k kVar = ((p1.o.a) this.f24681e).f25201a;
            if (kVar == null) {
                z11 = false;
            }
            aj.t.D("listener is null", z11);
            kVar.a(mVar);
        }
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.a(this.f24677a.f23610c, "logId");
        c10.b(this.f24689n, "addressGroups");
        return c10.toString();
    }
}
