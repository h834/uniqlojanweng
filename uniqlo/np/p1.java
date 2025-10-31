package np;

import io.grpc.a;
import io.grpc.b;
import io.grpc.g;
import io.grpc.h;
import io.grpc.l;
import java.lang.Thread;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import mp.c;
import mp.d;
import mp.o;
import mp.o0;
import mp.v;
import np.c1;
import np.d3;
import np.i;
import np.j;
import np.k0;
import np.m2;
import np.n2;
import np.q;
import np.r2;
import np.v0;
import np.v2;
import np.x1;
import np.y1;
import wd.h;

/* compiled from: ManagedChannelImpl.java */
/* loaded from: classes2.dex */
public final class p1 extends mp.d0 implements mp.x<Object> {

    /* renamed from: c0, reason: collision with root package name */
    public static final Logger f25116c0 = Logger.getLogger(p1.class.getName());

    /* renamed from: d0, reason: collision with root package name */
    public static final Pattern f25117d0 = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");
    public static final mp.l0 e0;

    /* renamed from: f0, reason: collision with root package name */
    public static final mp.l0 f25118f0;
    public static final x1 g0;

    /* renamed from: h0, reason: collision with root package name */
    public static final a f25119h0;

    /* renamed from: i0, reason: collision with root package name */
    public static final c f25120i0;
    public final HashSet A;
    public Collection<l.e<?, ?>> B;
    public final Object C;
    public final HashSet D;
    public final f0 E;
    public final p F;
    public final AtomicBoolean G;
    public boolean H;
    public volatile boolean I;
    public final CountDownLatch J;
    public final q1 K;
    public final np.m L;
    public final np.p M;
    public final np.n N;
    public final mp.w O;
    public final l P;
    public m Q;
    public x1 R;
    public boolean S;
    public final boolean T;
    public final n2.s U;
    public final long V;
    public final long W;
    public final boolean X;
    public final o.a Y;
    public final h Z;

    /* renamed from: a, reason: collision with root package name */
    public final mp.y f25121a;

    /* renamed from: a0, reason: collision with root package name */
    public final d f25122a0;

    /* renamed from: b, reason: collision with root package name */
    public final String f25123b;

    /* renamed from: b0, reason: collision with root package name */
    public final m2 f25124b0;

    /* renamed from: c, reason: collision with root package name */
    public final io.grpc.n f25125c;

    /* renamed from: d, reason: collision with root package name */
    public final l.a f25126d;

    /* renamed from: e, reason: collision with root package name */
    public final np.i f25127e;

    /* renamed from: f, reason: collision with root package name */
    public final np.l f25128f;

    /* renamed from: g, reason: collision with root package name */
    public final n f25129g;
    public final Executor h;

    /* renamed from: i, reason: collision with root package name */
    public final y2 f25130i;

    /* renamed from: j, reason: collision with root package name */
    public final g f25131j;

    /* renamed from: k, reason: collision with root package name */
    public final g f25132k;

    /* renamed from: l, reason: collision with root package name */
    public final d3 f25133l;

    /* renamed from: m, reason: collision with root package name */
    public final mp.o0 f25134m;

    /* renamed from: n, reason: collision with root package name */
    public final mp.q f25135n;

    /* renamed from: o, reason: collision with root package name */
    public final mp.k f25136o;

    /* renamed from: p, reason: collision with root package name */
    public final wd.r<wd.q> f25137p;

    /* renamed from: q, reason: collision with root package name */
    public final long f25138q;

    /* renamed from: r, reason: collision with root package name */
    public final y f25139r;

    /* renamed from: s, reason: collision with root package name */
    public final j.a f25140s;

    /* renamed from: t, reason: collision with root package name */
    public final mp.b f25141t;
    public final ArrayList u;

    /* renamed from: v, reason: collision with root package name */
    public s0 f25142v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f25143w;

    /* renamed from: x, reason: collision with root package name */
    public j f25144x;

    /* renamed from: y, reason: collision with root package name */
    public volatile h.j f25145y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f25146z;

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public class a extends io.grpc.g {
        @Override // io.grpc.g
        public final g.a a() {
            throw new IllegalStateException("Resolution is pending");
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public class b implements Thread.UncaughtExceptionHandler {
        public b() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th2) {
            Logger logger = p1.f25116c0;
            Level level = Level.SEVERE;
            StringBuilder sb2 = new StringBuilder("[");
            p1 p1Var = p1.this;
            sb2.append(p1Var.f25121a);
            sb2.append("] Uncaught exception in the SynchronizationContext. Panic!");
            logger.log(level, sb2.toString(), th2);
            if (!p1Var.f25146z) {
                p1Var.f25146z = true;
                m2 m2Var = p1Var.f25124b0;
                m2Var.f25020f = false;
                ScheduledFuture<?> scheduledFuture = m2Var.f25021g;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                    m2Var.f25021g = null;
                }
                p1Var.m(false);
                r1 r1Var = new r1(th2);
                p1Var.f25145y = r1Var;
                p1Var.E.i(r1Var);
                p1Var.P.j(null);
                p1Var.N.a(c.a.ERROR, "PANIC! Entering TRANSIENT_FAILURE");
                p1Var.f25139r.a(mp.l.TRANSIENT_FAILURE);
            }
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class d implements q.c {

        /* renamed from: a, reason: collision with root package name */
        public volatile n2.b0 f25148a;

        public d() {
        }

        public final u a(h2 h2Var) {
            h.j jVar = p1.this.f25145y;
            if (p1.this.G.get()) {
                return p1.this.E;
            }
            if (jVar == null) {
                p1.this.f25134m.execute(new s1(this));
                return p1.this.E;
            }
            u e10 = v0.e(jVar.a(h2Var), Boolean.TRUE.equals(h2Var.f24905a.h));
            if (e10 != null) {
                return e10;
            }
            return p1.this.E;
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public static final class e<ReqT, RespT> extends mp.s<ReqT, RespT> {

        /* renamed from: a, reason: collision with root package name */
        public final io.grpc.g f25150a;

        /* renamed from: b, reason: collision with root package name */
        public final mp.b f25151b;

        /* renamed from: c, reason: collision with root package name */
        public final Executor f25152c;

        /* renamed from: d, reason: collision with root package name */
        public final mp.g0<ReqT, RespT> f25153d;

        /* renamed from: e, reason: collision with root package name */
        public final mp.n f25154e;

        /* renamed from: f, reason: collision with root package name */
        public io.grpc.b f25155f;

        /* renamed from: g, reason: collision with root package name */
        public mp.d<ReqT, RespT> f25156g;

        public e(io.grpc.g gVar, l.a aVar, Executor executor, mp.g0 g0Var, io.grpc.b bVar) {
            this.f25150a = gVar;
            this.f25151b = aVar;
            this.f25153d = g0Var;
            Executor executor2 = bVar.f17181b;
            executor = executor2 != null ? executor2 : executor;
            this.f25152c = executor;
            b.a b9 = io.grpc.b.b(bVar);
            b9.f17190b = executor;
            this.f25155f = new io.grpc.b(b9);
            this.f25154e = mp.n.b();
        }

        @Override // mp.h0, mp.d
        public final void a(String str, Throwable th2) {
            mp.d<ReqT, RespT> dVar = this.f25156g;
            if (dVar != null) {
                dVar.a(str, th2);
            }
        }

        @Override // mp.d
        public final void e(d.a<RespT> aVar, mp.f0 f0Var) {
            io.grpc.b bVar = this.f25155f;
            mp.g0<ReqT, RespT> g0Var = this.f25153d;
            aj.t.t(g0Var, "method");
            aj.t.t(f0Var, "headers");
            aj.t.t(bVar, "callOptions");
            g.a a10 = this.f25150a.a();
            mp.l0 l0Var = a10.f17211a;
            if (!l0Var.f()) {
                this.f25152c.execute(new u1(this, aVar, v0.g(l0Var)));
                this.f25156g = p1.f25120i0;
                return;
            }
            x1 x1Var = (x1) a10.f17212b;
            x1Var.getClass();
            x1.a aVar2 = x1Var.f25376b.get(g0Var.f23488b);
            if (aVar2 == null) {
                aVar2 = x1Var.f25377c.get(g0Var.f23489c);
            }
            if (aVar2 == null) {
                aVar2 = x1Var.f25375a;
            }
            if (aVar2 != null) {
                this.f25155f = this.f25155f.c(x1.a.f25381g, aVar2);
            }
            mp.b bVar2 = this.f25151b;
            mp.e eVar = a10.f17213c;
            if (eVar != null) {
                this.f25156g = eVar.a(g0Var, this.f25155f, bVar2);
            } else {
                this.f25156g = bVar2.b(g0Var, this.f25155f);
            }
            this.f25156g.e(aVar, f0Var);
        }

        @Override // mp.h0
        public final mp.d<ReqT, RespT> f() {
            return this.f25156g;
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public static final class g implements Executor {

        /* renamed from: a, reason: collision with root package name */
        public final c2<? extends Executor> f25158a;

        /* renamed from: b, reason: collision with root package name */
        public Executor f25159b;

        public g(y2 y2Var) {
            this.f25158a = y2Var;
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            Executor executor;
            synchronized (this) {
                if (this.f25159b == null) {
                    Executor b9 = this.f25158a.b();
                    aj.t.u("%s.getObject()", b9, this.f25159b);
                    this.f25159b = b9;
                }
                executor = this.f25159b;
            }
            executor.execute(runnable);
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class h extends be.a {
        public h() {
            super(1);
        }

        @Override // be.a
        public final void a() {
            p1.this.j();
        }

        @Override // be.a
        public final void c() {
            p1 p1Var = p1.this;
            if (p1Var.G.get()) {
                return;
            }
            p1Var.l();
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            p1 p1Var = p1.this;
            if (p1Var.f25144x == null) {
                return;
            }
            boolean z10 = true;
            p1Var.m(true);
            f0 f0Var = p1Var.E;
            f0Var.i(null);
            p1Var.N.a(c.a.INFO, "Entering IDLE state");
            p1Var.f25139r.a(mp.l.IDLE);
            Object[] objArr = {p1Var.C, f0Var};
            h hVar = p1Var.Z;
            hVar.getClass();
            int i10 = 0;
            while (true) {
                if (i10 < 2) {
                    if (((Set) hVar.f6727b).contains(objArr[i10])) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (z10) {
                p1Var.j();
            }
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class j extends h.e {

        /* renamed from: a, reason: collision with root package name */
        public i.a f25162a;

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                p1 p1Var = p1.this;
                p1Var.f25134m.d();
                if (p1Var.f25143w) {
                    p1Var.f25142v.b();
                }
            }
        }

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h.j f25165a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ mp.l f25166b;

            public b(h.j jVar, mp.l lVar) {
                this.f25165a = jVar;
                this.f25166b = lVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                j jVar = j.this;
                p1 p1Var = p1.this;
                if (jVar != p1Var.f25144x) {
                    return;
                }
                h.j jVar2 = this.f25165a;
                p1Var.f25145y = jVar2;
                p1Var.E.i(jVar2);
                mp.l lVar = mp.l.SHUTDOWN;
                mp.l lVar2 = this.f25166b;
                if (lVar2 != lVar) {
                    p1.this.N.b(c.a.INFO, "Entering {0} state with picker: {1}", lVar2, jVar2);
                    p1.this.f25139r.a(lVar2);
                }
            }
        }

        public j() {
        }

        @Override // io.grpc.h.e
        public final h.i a(h.b bVar) {
            p1 p1Var = p1.this;
            p1Var.f25134m.d();
            aj.t.D("Channel is being terminated", !p1Var.H);
            return new o(bVar);
        }

        @Override // io.grpc.h.e
        public final mp.c b() {
            return p1.this.N;
        }

        @Override // io.grpc.h.e
        public final ScheduledExecutorService c() {
            return p1.this.f25129g;
        }

        @Override // io.grpc.h.e
        public final mp.o0 d() {
            return p1.this.f25134m;
        }

        @Override // io.grpc.h.e
        public final void e() {
            p1 p1Var = p1.this;
            p1Var.f25134m.d();
            p1Var.f25134m.execute(new a());
        }

        @Override // io.grpc.h.e
        public final void f(mp.l lVar, h.j jVar) {
            p1 p1Var = p1.this;
            p1Var.f25134m.d();
            aj.t.t(lVar, "newState");
            aj.t.t(jVar, "newPicker");
            p1Var.f25134m.execute(new b(jVar, lVar));
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class k extends l.d {

        /* renamed from: a, reason: collision with root package name */
        public final j f25168a;

        /* renamed from: b, reason: collision with root package name */
        public final io.grpc.l f25169b;

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.l0 f25171a;

            public a(mp.l0 l0Var) {
                this.f25171a = l0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                k kVar = k.this;
                kVar.getClass();
                Logger logger = p1.f25116c0;
                Level level = Level.WARNING;
                p1 p1Var = p1.this;
                mp.l0 l0Var = this.f25171a;
                logger.log(level, "[{0}] Failed to resolve name. status={1}", new Object[]{p1Var.f25121a, l0Var});
                l lVar = p1Var.P;
                if (lVar.f25175a.get() == p1.f25119h0) {
                    lVar.j(null);
                }
                m mVar = p1Var.Q;
                m mVar2 = m.ERROR;
                if (mVar != mVar2) {
                    p1Var.N.b(c.a.WARNING, "Failed to resolve name: {0}", l0Var);
                    p1Var.Q = mVar2;
                }
                j jVar = p1Var.f25144x;
                j jVar2 = kVar.f25168a;
                if (jVar2 == jVar) {
                    jVar2.f25162a.f24911b.c(l0Var);
                }
            }
        }

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ l.e f25173a;

            public b(l.e eVar) {
                this.f25173a = eVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                x1 x1Var;
                mp.l0 l0Var;
                x1 x1Var2;
                String str;
                mp.l0 l0Var2;
                Object obj;
                k kVar = k.this;
                p1 p1Var = p1.this;
                if (p1Var.f25142v != kVar.f25169b) {
                    return;
                }
                l.e eVar = this.f25173a;
                List<io.grpc.d> list = eVar.f17250a;
                np.n nVar = p1Var.N;
                c.a aVar = c.a.DEBUG;
                nVar.b(aVar, "Resolved address: {0}, config={1}", list, eVar.f17251b);
                p1 p1Var2 = p1.this;
                m mVar = p1Var2.Q;
                m mVar2 = m.SUCCESS;
                if (mVar != mVar2) {
                    p1Var2.N.b(c.a.INFO, "Address resolved: {0}", list);
                    p1.this.Q = mVar2;
                }
                l.e eVar2 = this.f25173a;
                l.b bVar = eVar2.f17252c;
                r2.b bVar2 = (r2.b) eVar2.f17251b.a(r2.f25253d);
                io.grpc.a aVar2 = this.f25173a.f17251b;
                a.b<io.grpc.g> bVar3 = io.grpc.g.f17210a;
                io.grpc.g gVar = (io.grpc.g) aVar2.a(bVar3);
                if (bVar != null && (obj = bVar.f17249b) != null) {
                    x1Var = (x1) obj;
                } else {
                    x1Var = null;
                }
                if (bVar != null) {
                    l0Var = bVar.f17248a;
                } else {
                    l0Var = null;
                }
                p1 p1Var3 = p1.this;
                if (!p1Var3.T) {
                    if (x1Var != null) {
                        p1Var3.N.a(c.a.INFO, "Service config from name resolver discarded by channel settings");
                    }
                    p1.this.getClass();
                    x1Var2 = p1.g0;
                    if (gVar != null) {
                        p1.this.N.a(c.a.INFO, "Config selector from name resolver discarded by channel settings");
                    }
                    p1.this.P.j(x1Var2.b());
                } else {
                    if (x1Var != null) {
                        if (gVar != null) {
                            p1Var3.P.j(gVar);
                            if (x1Var.b() != null) {
                                p1.this.N.a(aVar, "Method configs in service config will be discarded due to presence ofconfig-selector");
                            }
                        } else {
                            p1Var3.P.j(x1Var.b());
                        }
                    } else if (l0Var != null) {
                        if (!p1Var3.S) {
                            p1Var3.N.a(c.a.INFO, "Fallback to error due to invalid first service config without default config");
                            k.this.a(bVar.f17248a);
                            if (bVar2 != null) {
                                bVar2.a(bVar.f17248a);
                                return;
                            }
                            return;
                        }
                        x1Var = p1Var3.R;
                    } else {
                        x1Var = p1.g0;
                        p1Var3.P.j(null);
                    }
                    if (!x1Var.equals(p1.this.R)) {
                        np.n nVar2 = p1.this.N;
                        c.a aVar3 = c.a.INFO;
                        Object[] objArr = new Object[1];
                        if (x1Var == p1.g0) {
                            str = " to empty";
                        } else {
                            str = "";
                        }
                        objArr[0] = str;
                        nVar2.b(aVar3, "Service config changed{0}", objArr);
                        p1 p1Var4 = p1.this;
                        p1Var4.R = x1Var;
                        p1Var4.f25122a0.f25148a = x1Var.f25378d;
                    }
                    try {
                        p1.this.S = true;
                    } catch (RuntimeException e10) {
                        p1.f25116c0.log(Level.WARNING, "[" + p1.this.f25121a + "] Unexpected exception from parsing service config", (Throwable) e10);
                    }
                    x1Var2 = x1Var;
                }
                io.grpc.a aVar4 = this.f25173a.f17251b;
                k kVar2 = k.this;
                if (kVar2.f25168a == p1.this.f25144x) {
                    aVar4.getClass();
                    a.C0241a c0241a = new a.C0241a(aVar4);
                    c0241a.b(bVar3);
                    Map<String, ?> map = x1Var2.f25380f;
                    if (map != null) {
                        c0241a.c(io.grpc.h.f17214b, map);
                        c0241a.a();
                    }
                    io.grpc.a a10 = c0241a.a();
                    i.a aVar5 = k.this.f25168a.f25162a;
                    io.grpc.a aVar6 = io.grpc.a.f17174b;
                    Object obj2 = x1Var2.f25379e;
                    aj.t.t(list, "addresses");
                    List unmodifiableList = Collections.unmodifiableList(new ArrayList(list));
                    aj.t.t(a10, "attributes");
                    aVar5.getClass();
                    v2.b bVar4 = (v2.b) obj2;
                    h.e eVar3 = aVar5.f24910a;
                    if (bVar4 == null) {
                        try {
                            np.i iVar = np.i.this;
                            bVar4 = new v2.b(np.i.a(iVar, iVar.f24909b), null);
                        } catch (i.e e11) {
                            eVar3.f(mp.l.TRANSIENT_FAILURE, new i.c(mp.l0.f23507m.h(e11.getMessage())));
                            aVar5.f24911b.f();
                            aVar5.f24912c = null;
                            aVar5.f24911b = new i.d();
                            l0Var2 = mp.l0.f23500e;
                        }
                    }
                    io.grpc.i iVar2 = aVar5.f24912c;
                    io.grpc.i iVar3 = bVar4.f25328a;
                    if (iVar2 == null || !iVar3.b().equals(aVar5.f24912c.b())) {
                        eVar3.f(mp.l.CONNECTING, new i.b());
                        aVar5.f24911b.f();
                        aVar5.f24912c = iVar3;
                        io.grpc.h hVar = aVar5.f24911b;
                        aVar5.f24911b = iVar3.a(eVar3);
                        eVar3.b().b(c.a.INFO, "Load balancer changed from {0} to {1}", hVar.getClass().getSimpleName(), aVar5.f24911b.getClass().getSimpleName());
                    }
                    Object obj3 = bVar4.f25329b;
                    if (obj3 != null) {
                        eVar3.b().b(c.a.DEBUG, "Load-balancing config: {0}", bVar4.f25329b);
                    }
                    l0Var2 = aVar5.f24911b.a(new h.C0244h(unmodifiableList, a10, obj3));
                    if (bVar2 != null) {
                        bVar2.a(l0Var2);
                    }
                }
            }
        }

        public k(j jVar, io.grpc.l lVar) {
            this.f25168a = jVar;
            aj.t.t(lVar, "resolver");
            this.f25169b = lVar;
        }

        @Override // io.grpc.l.d
        public final void a(mp.l0 l0Var) {
            aj.t.n("the error status must not be OK", !l0Var.f());
            p1.this.f25134m.execute(new a(l0Var));
        }

        @Override // io.grpc.l.d
        public final void b(l.e eVar) {
            p1.this.f25134m.execute(new b(eVar));
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public enum m {
        NO_RESOLUTION,
        SUCCESS,
        ERROR
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public static final class n implements ScheduledExecutorService {

        /* renamed from: a, reason: collision with root package name */
        public final ScheduledExecutorService f25191a;

        public n(ScheduledExecutorService scheduledExecutorService) {
            aj.t.t(scheduledExecutorService, "delegate");
            this.f25191a = scheduledExecutorService;
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f25191a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f25191a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) {
            return this.f25191a.invokeAll(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> T invokeAny(Collection<? extends Callable<T>> collection) {
            return (T) this.f25191a.invokeAny(collection);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f25191a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f25191a.isTerminated();
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final <V> ScheduledFuture<V> schedule(Callable<V> callable, long j10, TimeUnit timeUnit) {
            return this.f25191a.schedule(callable, j10, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            return this.f25191a.scheduleAtFixedRate(runnable, j10, j11, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            return this.f25191a.scheduleWithFixedDelay(runnable, j10, j11, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public final List<Runnable> shutdownNow() {
            throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> Future<T> submit(Callable<T> callable) {
            return this.f25191a.submit(callable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
            return this.f25191a.invokeAll(collection, j10, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> T invokeAny(Collection<? extends Callable<T>> collection, long j10, TimeUnit timeUnit) {
            return (T) this.f25191a.invokeAny(collection, j10, timeUnit);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public final ScheduledFuture<?> schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            return this.f25191a.schedule(runnable, j10, timeUnit);
        }

        @Override // java.util.concurrent.ExecutorService
        public final Future<?> submit(Runnable runnable) {
            return this.f25191a.submit(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final <T> Future<T> submit(Runnable runnable, T t7) {
            return this.f25191a.submit(runnable, t7);
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class o extends np.e {

        /* renamed from: a, reason: collision with root package name */
        public final h.b f25192a;

        /* renamed from: b, reason: collision with root package name */
        public final mp.y f25193b;

        /* renamed from: c, reason: collision with root package name */
        public final np.n f25194c;

        /* renamed from: d, reason: collision with root package name */
        public final np.p f25195d;

        /* renamed from: e, reason: collision with root package name */
        public List<io.grpc.d> f25196e;

        /* renamed from: f, reason: collision with root package name */
        public c1 f25197f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f25198g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public o0.b f25199i;

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class a extends c1.c {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ h.k f25201a;

            public a(h.k kVar) {
                this.f25201a = kVar;
            }
        }

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                c1 c1Var = o.this.f25197f;
                mp.l0 l0Var = p1.f25118f0;
                c1Var.getClass();
                c1Var.f24687l.execute(new g1(c1Var, l0Var));
            }
        }

        public o(h.b bVar) {
            List<io.grpc.d> list = bVar.f17219a;
            this.f25196e = list;
            Logger logger = p1.f25116c0;
            p1.this.getClass();
            this.f25192a = bVar;
            mp.y yVar = new mp.y("Subchannel", p1.this.a(), mp.y.f23607d.incrementAndGet());
            this.f25193b = yVar;
            d3 d3Var = p1.this.f25133l;
            np.p pVar = new np.p(yVar, d3Var.a(), "Subchannel for " + list);
            this.f25195d = pVar;
            this.f25194c = new np.n(pVar, d3Var);
        }

        @Override // io.grpc.h.i
        public final List<io.grpc.d> b() {
            p1.this.f25134m.d();
            aj.t.D("not started", this.f25198g);
            return this.f25196e;
        }

        @Override // io.grpc.h.i
        public final io.grpc.a c() {
            return this.f25192a.f17220b;
        }

        @Override // io.grpc.h.i
        public final mp.c d() {
            return this.f25194c;
        }

        @Override // io.grpc.h.i
        public final Object e() {
            aj.t.D("Subchannel is not started", this.f25198g);
            return this.f25197f;
        }

        @Override // io.grpc.h.i
        public final void f() {
            p1.this.f25134m.d();
            aj.t.D("not started", this.f25198g);
            this.f25197f.a();
        }

        @Override // io.grpc.h.i
        public final void g() {
            o0.b bVar;
            p1 p1Var = p1.this;
            p1Var.f25134m.d();
            if (this.f25197f == null) {
                this.h = true;
                return;
            }
            if (this.h) {
                if (p1Var.H && (bVar = this.f25199i) != null) {
                    bVar.a();
                    this.f25199i = null;
                } else {
                    return;
                }
            } else {
                this.h = true;
            }
            if (!p1Var.H) {
                this.f25199i = p1Var.f25134m.c(p1Var.f25128f.q0(), new n1(new b()), 5L, TimeUnit.SECONDS);
                return;
            }
            c1 c1Var = this.f25197f;
            mp.l0 l0Var = p1.e0;
            c1Var.getClass();
            c1Var.f24687l.execute(new g1(c1Var, l0Var));
        }

        @Override // io.grpc.h.i
        public final void h(h.k kVar) {
            p1 p1Var = p1.this;
            p1Var.f25134m.d();
            aj.t.D("already started", !this.f25198g);
            aj.t.D("already shutdown", !this.h);
            aj.t.D("Channel is being terminated", !p1Var.H);
            this.f25198g = true;
            List<io.grpc.d> list = this.f25192a.f17219a;
            String a10 = p1Var.a();
            j.a aVar = p1Var.f25140s;
            np.l lVar = p1Var.f25128f;
            c1 c1Var = new c1(list, a10, aVar, lVar, lVar.q0(), p1Var.f25137p, p1Var.f25134m, new a(kVar), p1Var.O, new np.m(p1Var.K.f25247a), this.f25195d, this.f25193b, this.f25194c, p1Var.u);
            v.a aVar2 = v.a.CT_INFO;
            Long valueOf = Long.valueOf(p1Var.f25133l.a());
            aj.t.t(aVar2, "severity");
            aj.t.t(valueOf, "timestampNanos");
            p1Var.M.b(new mp.v("Child Subchannel started", aVar2, valueOf.longValue(), c1Var));
            this.f25197f = c1Var;
            mp.w.a(p1Var.O.f23605b, c1Var);
            p1Var.A.add(c1Var);
        }

        @Override // io.grpc.h.i
        public final void i(List<io.grpc.d> list) {
            p1.this.f25134m.d();
            this.f25196e = list;
            c1 c1Var = this.f25197f;
            c1Var.getClass();
            Iterator<io.grpc.d> it = list.iterator();
            while (it.hasNext()) {
                aj.t.t(it.next(), "newAddressGroups contains null entry");
            }
            aj.t.n("newAddressGroups is empty", !list.isEmpty());
            c1Var.f24687l.execute(new f1(c1Var, Collections.unmodifiableList(new ArrayList(list))));
        }

        public final String toString() {
            return this.f25193b.toString();
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class p {

        /* renamed from: a, reason: collision with root package name */
        public final Object f25204a = new Object();

        /* renamed from: b, reason: collision with root package name */
        public HashSet f25205b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        public mp.l0 f25206c;

        public p() {
        }
    }

    static {
        mp.l0 l0Var = mp.l0.f23508n;
        l0Var.h("Channel shutdownNow invoked");
        e0 = l0Var.h("Channel shutdown invoked");
        f25118f0 = l0Var.h("Subchannel shutdown invoked");
        g0 = new x1(null, new HashMap(), new HashMap(), null, null, null);
        f25119h0 = new a();
        f25120i0 = new c();
    }

    public p1(v1 v1Var, v vVar, k0.a aVar, y2 y2Var, v0.d dVar, ArrayList arrayList) {
        d3.a aVar2 = d3.f24758a;
        mp.o0 o0Var = new mp.o0(new b());
        this.f25134m = o0Var;
        this.f25139r = new y();
        this.A = new HashSet(16, 0.75f);
        this.C = new Object();
        this.D = new HashSet(1, 0.75f);
        this.F = new p();
        this.G = new AtomicBoolean(false);
        this.J = new CountDownLatch(1);
        this.Q = m.NO_RESOLUTION;
        this.R = g0;
        this.S = false;
        this.U = new n2.s();
        this.Y = mp.o.f23527d;
        f fVar = new f();
        this.Z = new h();
        this.f25122a0 = new d();
        String str = v1Var.f25308f;
        aj.t.t(str, "target");
        this.f25123b = str;
        mp.y yVar = new mp.y("Channel", str, mp.y.f23607d.incrementAndGet());
        this.f25121a = yVar;
        this.f25133l = aVar2;
        y2 y2Var2 = v1Var.f25303a;
        aj.t.t(y2Var2, "executorPool");
        this.f25130i = y2Var2;
        Executor executor = (Executor) y2Var2.b();
        aj.t.t(executor, "executor");
        this.h = executor;
        y2 y2Var3 = v1Var.f25304b;
        aj.t.t(y2Var3, "offloadExecutorPool");
        g gVar = new g(y2Var3);
        this.f25132k = gVar;
        np.l lVar = new np.l(vVar, v1Var.f25309g, gVar);
        this.f25128f = lVar;
        n nVar = new n(lVar.q0());
        this.f25129g = nVar;
        np.p pVar = new np.p(yVar, aVar2.a(), a0.f.i("Channel for '", str, "'"));
        this.M = pVar;
        np.n nVar2 = new np.n(pVar, aVar2);
        this.N = nVar2;
        i2 i2Var = v0.f25294m;
        boolean z10 = v1Var.f25317p;
        this.X = z10;
        np.i iVar = new np.i(v1Var.h);
        this.f25127e = iVar;
        io.grpc.n nVar3 = v1Var.f25306d;
        this.f25125c = nVar3;
        s2 s2Var = new s2(z10, v1Var.f25313l, v1Var.f25314m, iVar);
        Integer valueOf = Integer.valueOf(v1Var.f25325y.a());
        i2Var.getClass();
        l.a aVar3 = new l.a(valueOf, i2Var, o0Var, s2Var, nVar, nVar2, gVar, null);
        this.f25126d = aVar3;
        this.f25142v = k(str, nVar3, aVar3, lVar.E0());
        this.f25131j = new g(y2Var);
        f0 f0Var = new f0(executor, o0Var);
        this.E = f0Var;
        f0Var.f(fVar);
        this.f25140s = aVar;
        boolean z11 = v1Var.f25319r;
        this.T = z11;
        l lVar2 = new l(this.f25142v.a());
        this.P = lVar2;
        this.f25141t = mp.f.a(lVar2, arrayList);
        this.u = new ArrayList(v1Var.f25307e);
        aj.t.t(dVar, "stopwatchSupplier");
        this.f25137p = dVar;
        long j10 = v1Var.f25312k;
        if (j10 == -1) {
            this.f25138q = j10;
        } else {
            aj.t.m("invalid idleTimeoutMillis %s", j10, j10 >= v1.B);
            this.f25138q = j10;
        }
        this.f25124b0 = new m2(new i(), o0Var, lVar.q0(), new wd.q());
        mp.q qVar = v1Var.f25310i;
        aj.t.t(qVar, "decompressorRegistry");
        this.f25135n = qVar;
        mp.k kVar = v1Var.f25311j;
        aj.t.t(kVar, "compressorRegistry");
        this.f25136o = kVar;
        this.W = v1Var.f25315n;
        this.V = v1Var.f25316o;
        this.K = new q1();
        this.L = new np.m(aVar2);
        mp.w wVar = v1Var.f25318q;
        wVar.getClass();
        this.O = wVar;
        mp.w.a(wVar.f23604a, this);
        if (!z11) {
            this.S = true;
        }
    }

    public static void i(p1 p1Var) {
        if (!p1Var.I && p1Var.G.get() && p1Var.A.isEmpty() && p1Var.D.isEmpty()) {
            p1Var.N.a(c.a.INFO, "Terminated");
            mp.w.b(p1Var.O.f23604a, p1Var);
            p1Var.f25130i.a(p1Var.h);
            g gVar = p1Var.f25131j;
            synchronized (gVar) {
                Executor executor = gVar.f25159b;
                if (executor != null) {
                    gVar.f25158a.a(executor);
                    gVar.f25159b = null;
                }
            }
            g gVar2 = p1Var.f25132k;
            synchronized (gVar2) {
                Executor executor2 = gVar2.f25159b;
                if (executor2 != null) {
                    gVar2.f25158a.a(executor2);
                    gVar2.f25159b = null;
                }
            }
            p1Var.f25128f.close();
            p1Var.I = true;
            p1Var.J.countDown();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s0 k(String str, io.grpc.n nVar, l.a aVar, Collection collection) {
        URI uri;
        io.grpc.m mVar;
        String str2;
        String str3;
        String str4;
        xd.u<String, io.grpc.m> uVar;
        xd.u<String, io.grpc.m> uVar2;
        StringBuilder sb2 = new StringBuilder();
        io.grpc.m mVar2 = null;
        try {
            uri = new URI(str);
        } catch (URISyntaxException e10) {
            sb2.append(e10.getMessage());
            uri = null;
        }
        if (uri != null) {
            String scheme = uri.getScheme();
            if (scheme == null) {
                nVar.getClass();
            } else {
                synchronized (nVar) {
                    uVar2 = nVar.f17257c;
                }
                mVar = (io.grpc.m) ((xd.o0) uVar2).get(scheme.toLowerCase(Locale.US));
                if (mVar == null && !f25117d0.matcher(str).matches()) {
                    try {
                        synchronized (nVar) {
                            str4 = nVar.f17255a;
                        }
                        uri = new URI(str4, "", "/" + str, null);
                        String scheme2 = uri.getScheme();
                        if (scheme2 != null) {
                            synchronized (nVar) {
                                uVar = nVar.f17257c;
                            }
                            mVar2 = (io.grpc.m) ((xd.o0) uVar).get(scheme2.toLowerCase(Locale.US));
                        }
                        mVar = mVar2;
                    } catch (URISyntaxException e11) {
                        throw new IllegalArgumentException(e11);
                    }
                }
                if (mVar != null) {
                    Object[] objArr = new Object[2];
                    objArr[0] = str;
                    if (sb2.length() > 0) {
                        str3 = " (" + ((Object) sb2) + ")";
                    } else {
                        str3 = "";
                    }
                    objArr[1] = str3;
                    throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", objArr));
                }
                if (collection != null && !collection.containsAll(mVar.c())) {
                    throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
                }
                i0 b9 = mVar.b(uri, aVar);
                if (b9 != null) {
                    k0.a aVar2 = new k0.a();
                    ScheduledExecutorService scheduledExecutorService = aVar.f17245e;
                    if (scheduledExecutorService != null) {
                        mp.o0 o0Var = aVar.f17243c;
                        return new r2(b9, new np.k(aVar2, scheduledExecutorService, o0Var), o0Var);
                    }
                    throw new IllegalStateException("ScheduledExecutorService not set in Builder");
                }
                Object[] objArr2 = new Object[2];
                objArr2[0] = str;
                if (sb2.length() > 0) {
                    str2 = " (" + ((Object) sb2) + ")";
                } else {
                    str2 = "";
                }
                objArr2[1] = str2;
                throw new IllegalArgumentException(String.format("cannot create a NameResolver for %s%s", objArr2));
            }
        }
        mVar = null;
        if (mVar == null) {
            synchronized (nVar) {
            }
        }
        if (mVar != null) {
        }
    }

    @Override // mp.b
    public final String a() {
        return this.f25141t.a();
    }

    @Override // mp.b
    public final <ReqT, RespT> mp.d<ReqT, RespT> b(mp.g0<ReqT, RespT> g0Var, io.grpc.b bVar) {
        return this.f25141t.b(g0Var, bVar);
    }

    @Override // mp.x
    public final mp.y g() {
        return this.f25121a;
    }

    public final void j() {
        this.f25134m.d();
        if (!this.G.get() && !this.f25146z) {
            if (!((Set) this.Z.f6727b).isEmpty()) {
                this.f25124b0.f25020f = false;
            } else {
                l();
            }
            if (this.f25144x != null) {
                return;
            }
            this.N.a(c.a.INFO, "Exiting idle mode");
            j jVar = new j();
            np.i iVar = this.f25127e;
            iVar.getClass();
            jVar.f25162a = new i.a(jVar);
            this.f25144x = jVar;
            this.f25142v.d(new k(jVar, this.f25142v));
            this.f25143w = true;
        }
    }

    public final void l() {
        long j10 = this.f25138q;
        if (j10 == -1) {
            return;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        m2 m2Var = this.f25124b0;
        m2Var.getClass();
        long nanos = timeUnit.toNanos(j10);
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long a10 = m2Var.f25018d.a(timeUnit2) + nanos;
        m2Var.f25020f = true;
        if (a10 - m2Var.f25019e < 0 || m2Var.f25021g == null) {
            ScheduledFuture<?> scheduledFuture = m2Var.f25021g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            m2Var.f25021g = m2Var.f25015a.schedule(new m2.b(), nanos, timeUnit2);
        }
        m2Var.f25019e = a10;
    }

    public final void m(boolean z10) {
        boolean z11;
        this.f25134m.d();
        if (z10) {
            aj.t.D("nameResolver is not started", this.f25143w);
            if (this.f25144x != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            aj.t.D("lbHelper is null", z11);
        }
        s0 s0Var = this.f25142v;
        if (s0Var != null) {
            s0Var.c();
            this.f25143w = false;
            if (z10) {
                this.f25142v = k(this.f25123b, this.f25125c, this.f25126d, this.f25128f.E0());
            } else {
                this.f25142v = null;
            }
        }
        j jVar = this.f25144x;
        if (jVar != null) {
            i.a aVar = jVar.f25162a;
            aVar.f24911b.f();
            aVar.f24911b = null;
            this.f25144x = null;
        }
        this.f25145y = null;
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.a(this.f25121a.f23610c, "logId");
        c10.b(this.f25123b, "target");
        return c10.toString();
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public class l extends mp.b {

        /* renamed from: b, reason: collision with root package name */
        public final String f25176b;

        /* renamed from: a, reason: collision with root package name */
        public final AtomicReference<io.grpc.g> f25175a = new AtomicReference<>(p1.f25119h0);

        /* renamed from: c, reason: collision with root package name */
        public final a f25177c = new a();

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public class a extends mp.b {
            public a() {
            }

            @Override // mp.b
            public final String a() {
                return l.this.f25176b;
            }

            @Override // mp.b
            public final <RequestT, ResponseT> mp.d<RequestT, ResponseT> b(mp.g0<RequestT, ResponseT> g0Var, io.grpc.b bVar) {
                Executor executor;
                ScheduledExecutorService q02;
                p1 p1Var = p1.this;
                Logger logger = p1.f25116c0;
                p1Var.getClass();
                Executor executor2 = bVar.f17181b;
                if (executor2 == null) {
                    executor = p1Var.h;
                } else {
                    executor = executor2;
                }
                p1 p1Var2 = p1.this;
                d dVar = p1Var2.f25122a0;
                if (p1Var2.I) {
                    q02 = null;
                } else {
                    q02 = p1.this.f25128f.q0();
                }
                q qVar = new q(g0Var, executor, bVar, dVar, q02, p1.this.L);
                p1.this.getClass();
                qVar.f25231q = false;
                p1 p1Var3 = p1.this;
                qVar.f25232r = p1Var3.f25135n;
                qVar.f25233s = p1Var3.f25136o;
                return qVar;
            }
        }

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                p1.this.j();
            }
        }

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f25181a;

            public d(e eVar) {
                this.f25181a = eVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                l lVar = l.this;
                io.grpc.g gVar = lVar.f25175a.get();
                a aVar = p1.f25119h0;
                e<?, ?> eVar = this.f25181a;
                if (gVar == aVar) {
                    p1 p1Var = p1.this;
                    if (p1Var.B == null) {
                        p1Var.B = new LinkedHashSet();
                        p1Var.Z.d(p1Var.C, true);
                    }
                    p1Var.B.add(eVar);
                    return;
                }
                eVar.j();
            }
        }

        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public final class e<ReqT, RespT> extends d0<ReqT, RespT> {

            /* renamed from: k, reason: collision with root package name */
            public final mp.n f25183k;

            /* renamed from: l, reason: collision with root package name */
            public final mp.g0<ReqT, RespT> f25184l;

            /* renamed from: m, reason: collision with root package name */
            public final io.grpc.b f25185m;

            /* renamed from: n, reason: collision with root package name */
            public final long f25186n;

            /* compiled from: ManagedChannelImpl.java */
            /* loaded from: classes2.dex */
            public class a implements Runnable {

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Runnable f25188a;

                public a(b0 b0Var) {
                    this.f25188a = b0Var;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f25188a.run();
                    e eVar = e.this;
                    p1.this.f25134m.execute(new b());
                }
            }

            /* compiled from: ManagedChannelImpl.java */
            /* loaded from: classes2.dex */
            public final class b implements Runnable {
                public b() {
                }

                @Override // java.lang.Runnable
                public final void run() {
                    e eVar = e.this;
                    Collection<e<?, ?>> collection = p1.this.B;
                    if (collection != null) {
                        collection.remove(eVar);
                        if (p1.this.B.isEmpty()) {
                            p1 p1Var = p1.this;
                            p1Var.Z.d(p1Var.C, false);
                            p1 p1Var2 = p1.this;
                            p1Var2.B = null;
                            if (p1Var2.G.get()) {
                                p pVar = p1.this.F;
                                mp.l0 l0Var = p1.e0;
                                synchronized (pVar.f25204a) {
                                    if (pVar.f25206c == null) {
                                        pVar.f25206c = l0Var;
                                        boolean isEmpty = pVar.f25205b.isEmpty();
                                        if (isEmpty) {
                                            p1.this.E.h(l0Var);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public e(mp.n nVar, mp.g0<ReqT, RespT> g0Var, io.grpc.b bVar) {
                super(r1, r4.f25129g, bVar.f17180a);
                p1 p1Var = p1.this;
                Logger logger = p1.f25116c0;
                p1Var.getClass();
                Executor executor = bVar.f17181b;
                executor = executor == null ? p1Var.h : executor;
                p1 p1Var2 = p1.this;
                this.f25183k = nVar;
                this.f25184l = g0Var;
                this.f25185m = bVar;
                p1Var2.Y.getClass();
                this.f25186n = System.nanoTime();
            }

            @Override // np.d0
            public final void f() {
                p1.this.f25134m.execute(new b());
            }

            public final void j() {
                boolean z10;
                b0 b0Var;
                mp.n a10 = this.f25183k.a();
                try {
                    io.grpc.b bVar = this.f25185m;
                    b.C0242b<Long> c0242b = io.grpc.c.f17199b;
                    p1.this.Y.getClass();
                    mp.d<ReqT, RespT> i10 = l.this.i(this.f25184l, bVar.c(c0242b, Long.valueOf(System.nanoTime() - this.f25186n)));
                    synchronized (this) {
                        try {
                            mp.d<ReqT, RespT> dVar = this.f24731f;
                            if (dVar != null) {
                                b0Var = null;
                            } else {
                                if (dVar == null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                aj.t.B(dVar, "realCall already set to %s", z10);
                                ScheduledFuture<?> scheduledFuture = this.f24726a;
                                if (scheduledFuture != null) {
                                    scheduledFuture.cancel(false);
                                }
                                this.f24731f = i10;
                                b0Var = new b0(this, this.f24728c);
                            }
                        } finally {
                        }
                    }
                    if (b0Var == null) {
                        p1.this.f25134m.execute(new b());
                        return;
                    }
                    p1 p1Var = p1.this;
                    io.grpc.b bVar2 = this.f25185m;
                    p1Var.getClass();
                    Executor executor = bVar2.f17181b;
                    if (executor == null) {
                        executor = p1Var.h;
                    }
                    executor.execute(new a(b0Var));
                } finally {
                    this.f25183k.c(a10);
                }
            }
        }

        public l(String str) {
            aj.t.t(str, "authority");
            this.f25176b = str;
        }

        @Override // mp.b
        public final String a() {
            return this.f25176b;
        }

        @Override // mp.b
        public final <ReqT, RespT> mp.d<ReqT, RespT> b(mp.g0<ReqT, RespT> g0Var, io.grpc.b bVar) {
            AtomicReference<io.grpc.g> atomicReference = this.f25175a;
            io.grpc.g gVar = atomicReference.get();
            a aVar = p1.f25119h0;
            if (gVar != aVar) {
                return i(g0Var, bVar);
            }
            p1 p1Var = p1.this;
            p1Var.f25134m.execute(new b());
            if (atomicReference.get() != aVar) {
                return i(g0Var, bVar);
            }
            if (p1Var.G.get()) {
                return new c();
            }
            e eVar = new e(mp.n.b(), g0Var, bVar);
            p1Var.f25134m.execute(new d(eVar));
            return eVar;
        }

        public final <ReqT, RespT> mp.d<ReqT, RespT> i(mp.g0<ReqT, RespT> g0Var, io.grpc.b bVar) {
            io.grpc.g gVar = this.f25175a.get();
            a aVar = this.f25177c;
            if (gVar == null) {
                return aVar.b(g0Var, bVar);
            }
            if (gVar instanceof x1.b) {
                x1 x1Var = ((x1.b) gVar).f25388b;
                x1Var.getClass();
                x1.a aVar2 = x1Var.f25376b.get(g0Var.f23488b);
                if (aVar2 == null) {
                    aVar2 = x1Var.f25377c.get(g0Var.f23489c);
                }
                if (aVar2 == null) {
                    aVar2 = x1Var.f25375a;
                }
                if (aVar2 != null) {
                    bVar = bVar.c(x1.a.f25381g, aVar2);
                }
                return aVar.b(g0Var, bVar);
            }
            return new e(gVar, aVar, p1.this.h, g0Var, bVar);
        }

        public final void j(io.grpc.g gVar) {
            Collection<e<?, ?>> collection;
            AtomicReference<io.grpc.g> atomicReference = this.f25175a;
            io.grpc.g gVar2 = atomicReference.get();
            atomicReference.set(gVar);
            if (gVar2 == p1.f25119h0 && (collection = p1.this.B) != null) {
                Iterator<e<?, ?>> it = collection.iterator();
                while (it.hasNext()) {
                    it.next().j();
                }
            }
        }

        /* JADX INFO: Add missing generic type declarations: [ReqT, RespT] */
        /* compiled from: ManagedChannelImpl.java */
        /* loaded from: classes2.dex */
        public class c<ReqT, RespT> extends mp.d<ReqT, RespT> {
            @Override // mp.d
            public final void e(d.a<RespT> aVar, mp.f0 f0Var) {
                aVar.a(new mp.f0(), p1.e0);
            }

            @Override // mp.d
            public final void b() {
            }

            @Override // mp.d
            public final void c(int i10) {
            }

            @Override // mp.d
            public final void d(ReqT reqt) {
            }

            @Override // mp.d
            public final void a(String str, Throwable th2) {
            }
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public class c extends mp.d<Object, Object> {
        @Override // mp.d
        public final void b() {
        }

        @Override // mp.d
        public final void c(int i10) {
        }

        @Override // mp.d
        public final void d(Object obj) {
        }

        @Override // mp.d
        public final void a(String str, Throwable th2) {
        }

        @Override // mp.d
        public final void e(d.a<Object> aVar, mp.f0 f0Var) {
        }
    }

    /* compiled from: ManagedChannelImpl.java */
    /* loaded from: classes2.dex */
    public final class f implements y1.a {
        public f() {
        }

        @Override // np.y1.a
        public final void c() {
            p1 p1Var = p1.this;
            aj.t.D("Channel must have been shut down", p1Var.G.get());
            p1Var.H = true;
            p1Var.m(false);
            p1.i(p1Var);
        }

        @Override // np.y1.a
        public final void d(boolean z10) {
            p1 p1Var = p1.this;
            p1Var.Z.d(p1Var.E, z10);
        }

        @Override // np.y1.a
        public final void e(mp.l0 l0Var) {
            aj.t.D("Channel must have been shut down", p1.this.G.get());
        }

        @Override // np.y1.a
        public final void b() {
        }

        @Override // np.y1.a
        public final io.grpc.a a(io.grpc.a aVar) {
            return aVar;
        }
    }
}
