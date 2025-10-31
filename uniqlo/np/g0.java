package np;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import np.c3;
import np.t;

/* compiled from: DelayedStream.java */
/* loaded from: classes2.dex */
public class g0 implements s {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f24847a;

    /* renamed from: b, reason: collision with root package name */
    public t f24848b;

    /* renamed from: c, reason: collision with root package name */
    public s f24849c;

    /* renamed from: d, reason: collision with root package name */
    public mp.l0 f24850d;

    /* renamed from: f, reason: collision with root package name */
    public n f24852f;

    /* renamed from: i, reason: collision with root package name */
    public long f24853i;

    /* renamed from: p, reason: collision with root package name */
    public long f24854p;

    /* renamed from: e, reason: collision with root package name */
    public List<Runnable> f24851e = new ArrayList();

    /* renamed from: q, reason: collision with root package name */
    public ArrayList f24855q = new ArrayList();

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24856a;

        public a(int i10) {
            this.f24856a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.a(this.f24856a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.x();
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.j f24859a;

        public c(mp.j jVar) {
            this.f24859a = jVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.c(this.f24859a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f24861a;

        public d(boolean z10) {
            this.f24861a = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.z(this.f24861a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class e implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.q f24863a;

        public e(mp.q qVar) {
            this.f24863a = qVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.p(this.f24863a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class f implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24865a;

        public f(int i10) {
            this.f24865a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.h(this.f24865a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f24867a;

        public g(int i10) {
            this.f24867a = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.i(this.f24867a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class h implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.o f24869a;

        public h(mp.o oVar) {
            this.f24869a = oVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.j(this.f24869a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class i implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f24871a;

        public i(String str) {
            this.f24871a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.m(this.f24871a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class j implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InputStream f24873a;

        public j(InputStream inputStream) {
            this.f24873a = inputStream;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.s(this.f24873a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.flush();
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class l implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.l0 f24876a;

        public l(mp.l0 l0Var) {
            this.f24876a = l0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.q(this.f24876a);
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g0.this.f24849c.n();
        }
    }

    /* compiled from: DelayedStream.java */
    /* loaded from: classes2.dex */
    public static class n implements t {

        /* renamed from: a, reason: collision with root package name */
        public final t f24879a;

        /* renamed from: b, reason: collision with root package name */
        public volatile boolean f24880b;

        /* renamed from: c, reason: collision with root package name */
        public List<Runnable> f24881c = new ArrayList();

        /* compiled from: DelayedStream.java */
        /* loaded from: classes2.dex */
        public class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ c3.a f24882a;

            public a(c3.a aVar) {
                this.f24882a = aVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n.this.f24879a.a(this.f24882a);
            }
        }

        /* compiled from: DelayedStream.java */
        /* loaded from: classes2.dex */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                n.this.f24879a.d();
            }
        }

        /* compiled from: DelayedStream.java */
        /* loaded from: classes2.dex */
        public class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.f0 f24885a;

            public c(mp.f0 f0Var) {
                this.f24885a = f0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n.this.f24879a.b(this.f24885a);
            }
        }

        /* compiled from: DelayedStream.java */
        /* loaded from: classes2.dex */
        public class d implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.l0 f24887a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t.a f24888b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ mp.f0 f24889c;

            public d(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
                this.f24887a = l0Var;
                this.f24888b = aVar;
                this.f24889c = f0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                n.this.f24879a.c(this.f24887a, this.f24888b, this.f24889c);
            }
        }

        public n(t tVar) {
            this.f24879a = tVar;
        }

        @Override // np.c3
        public final void a(c3.a aVar) {
            if (this.f24880b) {
                this.f24879a.a(aVar);
            } else {
                e(new a(aVar));
            }
        }

        @Override // np.t
        public final void b(mp.f0 f0Var) {
            e(new c(f0Var));
        }

        @Override // np.t
        public final void c(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
            e(new d(l0Var, aVar, f0Var));
        }

        @Override // np.c3
        public final void d() {
            if (this.f24880b) {
                this.f24879a.d();
            } else {
                e(new b());
            }
        }

        public final void e(Runnable runnable) {
            synchronized (this) {
                if (!this.f24880b) {
                    this.f24881c.add(runnable);
                } else {
                    runnable.run();
                }
            }
        }
    }

    @Override // np.b3
    public final void a(int i10) {
        boolean z10;
        if (this.f24848b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called after start", z10);
        if (this.f24847a) {
            this.f24849c.a(i10);
        } else {
            d(new a(i10));
        }
    }

    @Override // np.b3
    public final boolean b() {
        if (this.f24847a) {
            return this.f24849c.b();
        }
        return false;
    }

    @Override // np.b3
    public final void c(mp.j jVar) {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        aj.t.t(jVar, "compressor");
        this.f24855q.add(new c(jVar));
    }

    public final void d(Runnable runnable) {
        boolean z10;
        if (this.f24848b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called after start", z10);
        synchronized (this) {
            if (!this.f24847a) {
                this.f24851e.add(runnable);
            } else {
                runnable.run();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x005c, code lost:
    
        if (r0.hasNext() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005e, code lost:
    
        ((java.lang.Runnable) r0.next()).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0054, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x004e A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        n nVar;
        List list;
        List list2;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                if (this.f24851e.isEmpty()) {
                    break;
                }
                list2 = this.f24851e;
                this.f24851e = arrayList;
            }
            if (nVar == null) {
                List arrayList2 = new ArrayList();
                while (true) {
                    synchronized (nVar) {
                        if (nVar.f24881c.isEmpty()) {
                            nVar.f24881c = null;
                            nVar.f24880b = true;
                            return;
                        } else {
                            list = nVar.f24881c;
                            nVar.f24881c = arrayList2;
                        }
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    list.clear();
                    arrayList2 = list;
                }
            } else {
                return;
            }
            list2.clear();
            arrayList = list2;
        }
        this.f24851e = null;
        this.f24847a = true;
        nVar = this.f24852f;
        if (nVar == null) {
        }
    }

    public final void f(t tVar) {
        Iterator it = this.f24855q.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f24855q = null;
        this.f24849c.v(tVar);
    }

    @Override // np.b3
    public final void flush() {
        boolean z10;
        if (this.f24848b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called after start", z10);
        if (this.f24847a) {
            this.f24849c.flush();
        } else {
            d(new k());
        }
    }

    @Override // np.s
    public final void h(int i10) {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        this.f24855q.add(new f(i10));
    }

    @Override // np.s
    public final void i(int i10) {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        this.f24855q.add(new g(i10));
    }

    @Override // np.s
    public final void j(mp.o oVar) {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        this.f24855q.add(new h(oVar));
    }

    public final h0 k(s sVar) {
        boolean z10;
        synchronized (this) {
            if (this.f24849c != null) {
                return null;
            }
            aj.t.t(sVar, "stream");
            s sVar2 = this.f24849c;
            if (sVar2 == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.B(sVar2, "realStream already set to %s", z10);
            this.f24849c = sVar;
            this.f24854p = System.nanoTime();
            t tVar = this.f24848b;
            if (tVar == null) {
                this.f24851e = null;
                this.f24847a = true;
            }
            if (tVar == null) {
                return null;
            }
            f(tVar);
            return new h0(this);
        }
    }

    @Override // np.s
    public final void m(String str) {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        aj.t.t(str, "authority");
        this.f24855q.add(new i(str));
    }

    @Override // np.s
    public final void n() {
        boolean z10;
        if (this.f24848b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called after start", z10);
        d(new m());
    }

    @Override // np.s
    public final void p(mp.q qVar) {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        aj.t.t(qVar, "decompressorRegistry");
        this.f24855q.add(new e(qVar));
    }

    @Override // np.s
    public void q(mp.l0 l0Var) {
        boolean z10;
        boolean z11 = true;
        if (this.f24848b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called after start", z10);
        aj.t.t(l0Var, "reason");
        synchronized (this) {
            try {
                s sVar = this.f24849c;
                if (sVar == null) {
                    a7.g gVar = a7.g.f357x;
                    if (sVar != null) {
                        z11 = false;
                    }
                    aj.t.B(sVar, "realStream already set to %s", z11);
                    this.f24849c = gVar;
                    this.f24854p = System.nanoTime();
                    this.f24850d = l0Var;
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            d(new l(l0Var));
            return;
        }
        e();
        g(l0Var);
        this.f24848b.c(l0Var, t.a.PROCESSED, new mp.f0());
    }

    @Override // np.b3
    public final void s(InputStream inputStream) {
        boolean z10;
        if (this.f24848b != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called after start", z10);
        aj.t.t(inputStream, "message");
        if (this.f24847a) {
            this.f24849c.s(inputStream);
        } else {
            d(new j(inputStream));
        }
    }

    @Override // np.s
    public void u(yb.x1 x1Var) {
        synchronized (this) {
            if (this.f24848b == null) {
                return;
            }
            if (this.f24849c != null) {
                x1Var.g(Long.valueOf(this.f24854p - this.f24853i), "buffered_nanos");
                this.f24849c.u(x1Var);
            } else {
                x1Var.g(Long.valueOf(System.nanoTime() - this.f24853i), "buffered_nanos");
                x1Var.f("waiting_for_connection");
            }
        }
    }

    @Override // np.s
    public final void v(t tVar) {
        boolean z10;
        mp.l0 l0Var;
        boolean z11;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("already started", z10);
        synchronized (this) {
            l0Var = this.f24850d;
            z11 = this.f24847a;
            if (!z11) {
                n nVar = new n(tVar);
                this.f24852f = nVar;
                tVar = nVar;
            }
            this.f24848b = tVar;
            this.f24853i = System.nanoTime();
        }
        if (l0Var != null) {
            tVar.c(l0Var, t.a.PROCESSED, new mp.f0());
        } else if (z11) {
            f(tVar);
        }
    }

    @Override // np.b3
    public final void x() {
        boolean z10;
        if (this.f24848b == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("May only be called before start", z10);
        this.f24855q.add(new b());
    }

    @Override // np.s
    public final void z(boolean z10) {
        boolean z11;
        if (this.f24848b == null) {
            z11 = true;
        } else {
            z11 = false;
        }
        aj.t.D("May only be called before start", z11);
        this.f24855q.add(new d(z10));
    }

    public void g(mp.l0 l0Var) {
    }
}
