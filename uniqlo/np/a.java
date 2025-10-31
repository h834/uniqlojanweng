package np;

import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import mp.f0;
import mp.h;
import mp.q;
import np.a2;
import np.d;
import np.t;
import op.i;

/* compiled from: AbstractClientStream.java */
/* loaded from: classes2.dex */
public abstract class a extends d implements s, a2.c {

    /* renamed from: i, reason: collision with root package name */
    public static final Logger f24616i = Logger.getLogger(a.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final g3 f24617a;

    /* renamed from: b, reason: collision with root package name */
    public final t0 f24618b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f24619c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f24620d;

    /* renamed from: e, reason: collision with root package name */
    public mp.f0 f24621e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f24622f;

    /* compiled from: AbstractClientStream.java */
    /* loaded from: classes2.dex */
    public static abstract class b extends d.a {
        public final a3 h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f24628i;

        /* renamed from: j, reason: collision with root package name */
        public t f24629j;

        /* renamed from: k, reason: collision with root package name */
        public boolean f24630k;

        /* renamed from: l, reason: collision with root package name */
        public mp.q f24631l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f24632m;

        /* renamed from: n, reason: collision with root package name */
        public RunnableC0333a f24633n;

        /* renamed from: o, reason: collision with root package name */
        public volatile boolean f24634o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f24635p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f24636q;

        /* compiled from: AbstractClientStream.java */
        /* renamed from: np.a$b$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class RunnableC0333a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ mp.l0 f24637a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ t.a f24638b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ mp.f0 f24639c;

            public RunnableC0333a(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
                this.f24637a = l0Var;
                this.f24638b = aVar;
                this.f24639c = f0Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.g(this.f24637a, this.f24638b, this.f24639c);
            }
        }

        public b(int i10, a3 a3Var, g3 g3Var) {
            super(i10, a3Var, g3Var);
            this.f24631l = mp.q.f23545d;
            this.f24632m = false;
            this.h = a3Var;
        }

        public final void g(mp.l0 l0Var, t.a aVar, mp.f0 f0Var) {
            if (!this.f24628i) {
                this.f24628i = true;
                a3 a3Var = this.h;
                if (a3Var.f24658b.compareAndSet(false, true)) {
                    for (androidx.datastore.preferences.protobuf.f fVar : a3Var.f24657a) {
                        fVar.c0(l0Var);
                    }
                }
                if (this.f24720c != null) {
                    l0Var.f();
                }
                this.f24629j.c(l0Var, aVar, f0Var);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0092  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(mp.f0 f0Var) {
            boolean z10;
            String str;
            boolean z11;
            boolean z12;
            aj.t.D("Received headers on closed stream", !this.f24635p);
            for (androidx.datastore.preferences.protobuf.f fVar : this.h.f24657a) {
                ((io.grpc.c) fVar).f0();
            }
            String str2 = (String) f0Var.c(v0.f25288f);
            boolean z13 = this.f24630k;
            h.b bVar = h.b.f23495a;
            mp.p pVar = null;
            if (z13 && str2 != null) {
                if (str2.equalsIgnoreCase("gzip")) {
                    w0 w0Var = new w0();
                    z1 z1Var = this.f24721d;
                    if (z1Var.f25406e == bVar) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    aj.t.D("per-message decompressor already set", z11);
                    if (z1Var.f25407f == null) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    aj.t.D("full stream decompressor already set", z12);
                    z1Var.f25407f = w0Var;
                    z1Var.u = null;
                    y0 y0Var = (y0) this;
                    this.f24718a = new f(y0Var, y0Var, z1Var);
                    z10 = true;
                    str = (String) f0Var.c(v0.f25286d);
                    if (str != null) {
                        q.a aVar = this.f24631l.f23546a.get(str);
                        if (aVar != null) {
                            pVar = aVar.f23548a;
                        }
                        if (pVar == null) {
                            ((i.b) this).e(mp.l0.f23507m.h(String.format("Can't find decompressor for %s", str)).a());
                            return;
                        } else if (pVar != bVar) {
                            if (z10) {
                                ((i.b) this).e(mp.l0.f23507m.h("Full stream and gRPC message encoding cannot both be set").a());
                                return;
                            }
                            this.f24718a.d0(pVar);
                        }
                    }
                    this.f24629j.b(f0Var);
                }
                if (!str2.equalsIgnoreCase("identity")) {
                    ((i.b) this).e(mp.l0.f23507m.h(String.format("Can't find full stream decompressor for %s", str2)).a());
                    return;
                }
            }
            z10 = false;
            str = (String) f0Var.c(v0.f25286d);
            if (str != null) {
            }
            this.f24629j.b(f0Var);
        }

        public final void i(mp.f0 f0Var, mp.l0 l0Var, boolean z10) {
            j(l0Var, t.a.PROCESSED, z10, f0Var);
        }

        public final void j(mp.l0 l0Var, t.a aVar, boolean z10, mp.f0 f0Var) {
            aj.t.t(l0Var, "status");
            if (this.f24635p && !z10) {
                return;
            }
            this.f24635p = true;
            this.f24636q = l0Var.f();
            synchronized (this.f24719b) {
                this.f24724g = true;
            }
            if (this.f24632m) {
                this.f24633n = null;
                g(l0Var, aVar, f0Var);
                return;
            }
            this.f24633n = new RunnableC0333a(l0Var, aVar, f0Var);
            if (z10) {
                this.f24718a.close();
            } else {
                this.f24718a.M();
            }
        }
    }

    public a(a7.g gVar, a3 a3Var, g3 g3Var, mp.f0 f0Var, io.grpc.b bVar, boolean z10) {
        aj.t.t(f0Var, "headers");
        aj.t.t(g3Var, "transportTracer");
        this.f24617a = g3Var;
        this.f24619c = !Boolean.TRUE.equals(bVar.a(v0.f25295n));
        this.f24620d = z10;
        if (!z10) {
            this.f24618b = new a2(this, gVar, a3Var);
            this.f24621e = f0Var;
        } else {
            this.f24618b = new C0332a(f0Var, a3Var);
        }
    }

    @Override // np.b3
    public final boolean b() {
        boolean z10;
        d.a e10 = e();
        synchronized (e10.f24719b) {
            if (e10.f24723f && e10.f24722e < 32768 && !e10.f24724g) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        if (z10 && !this.f24622f) {
            return true;
        }
        return false;
    }

    @Override // np.a2.c
    public final void d(h3 h3Var, boolean z10, boolean z11, int i10) {
        boolean z12;
        mt.g gVar;
        if (h3Var == null && !z10) {
            z12 = false;
        } else {
            z12 = true;
        }
        aj.t.n("null frame before EOS", z12);
        i.a f10 = f();
        f10.getClass();
        aq.b.c();
        try {
            if (h3Var == null) {
                gVar = op.i.f26813x;
            } else {
                gVar = ((op.p) h3Var).f26879a;
                int i11 = (int) gVar.f23741b;
                if (i11 > 0) {
                    i.b bVar = op.i.this.f26818t;
                    synchronized (bVar.f24719b) {
                        bVar.f24722e += i11;
                    }
                }
            }
            synchronized (op.i.this.f26818t.f26823x) {
                i.b.n(op.i.this.f26818t, gVar, z10, z11);
                g3 g3Var = op.i.this.f24617a;
                if (i10 == 0) {
                    g3Var.getClass();
                } else {
                    g3Var.getClass();
                    g3Var.f24895a.a();
                }
            }
            aq.b.f6223a.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public abstract i.a f();

    @Override // np.d
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public abstract i.b e();

    @Override // np.s
    public final void h(int i10) {
        e().f24718a.h(i10);
    }

    @Override // np.s
    public final void i(int i10) {
        this.f24618b.i(i10);
    }

    @Override // np.s
    public final void j(mp.o oVar) {
        mp.f0 f0Var = this.f24621e;
        f0.b bVar = v0.f25285c;
        f0Var.a(bVar);
        this.f24621e.e(bVar, Long.valueOf(Math.max(0L, oVar.h(TimeUnit.NANOSECONDS))));
    }

    @Override // np.s
    public final void n() {
        if (!e().f24634o) {
            e().f24634o = true;
            this.f24618b.close();
        }
    }

    @Override // np.s
    public final void p(mp.q qVar) {
        boolean z10;
        i.b e10 = e();
        if (e10.f24629j == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Already called start", z10);
        aj.t.t(qVar, "decompressorRegistry");
        e10.f24631l = qVar;
    }

    @Override // np.s
    public final void q(mp.l0 l0Var) {
        aj.t.n("Should not cancel with OK status", !l0Var.f());
        this.f24622f = true;
        i.a f10 = f();
        f10.getClass();
        aq.b.c();
        try {
            synchronized (op.i.this.f26818t.f26823x) {
                op.i.this.f26818t.o(null, l0Var, true);
            }
            aq.b.f6223a.getClass();
        } catch (Throwable th2) {
            try {
                aq.b.f6223a.getClass();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // np.s
    public final void u(yb.x1 x1Var) {
        x1Var.g(((op.i) this).f26819v.a(io.grpc.f.f17207a), "remote_addr");
    }

    @Override // np.s
    public final void v(t tVar) {
        boolean z10;
        i.b e10 = e();
        if (e10.f24629j == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Already called setListener", z10);
        e10.f24629j = tVar;
        if (!this.f24620d) {
            f().a(this.f24621e, null);
            this.f24621e = null;
        }
    }

    @Override // np.s
    public final void z(boolean z10) {
        e().f24630k = z10;
    }

    /* compiled from: AbstractClientStream.java */
    /* renamed from: np.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0332a implements t0 {

        /* renamed from: a, reason: collision with root package name */
        public mp.f0 f24623a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f24624b;

        /* renamed from: c, reason: collision with root package name */
        public final a3 f24625c;

        /* renamed from: d, reason: collision with root package name */
        public byte[] f24626d;

        public C0332a(mp.f0 f0Var, a3 a3Var) {
            aj.t.t(f0Var, "headers");
            this.f24623a = f0Var;
            this.f24625c = a3Var;
        }

        @Override // np.t0
        public final void close() {
            boolean z10 = true;
            this.f24624b = true;
            if (this.f24626d == null) {
                z10 = false;
            }
            aj.t.D("Lack of request message. GET request is only supported for unary requests", z10);
            a.this.f().a(this.f24623a, this.f24626d);
            this.f24626d = null;
            this.f24623a = null;
        }

        @Override // np.t0
        public final void d(InputStream inputStream) {
            boolean z10;
            if (this.f24626d == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            aj.t.D("writePayload should not be called multiple times", z10);
            try {
                this.f24626d = yd.a.b(inputStream);
                a3 a3Var = this.f24625c;
                for (androidx.datastore.preferences.protobuf.f fVar : a3Var.f24657a) {
                    fVar.Y(0);
                }
                byte[] bArr = this.f24626d;
                long length = bArr.length;
                long length2 = bArr.length;
                for (androidx.datastore.preferences.protobuf.f fVar2 : a3Var.f24657a) {
                    fVar2.Z(length, 0, length2);
                }
                long length3 = this.f24626d.length;
                androidx.datastore.preferences.protobuf.f[] fVarArr = a3Var.f24657a;
                for (androidx.datastore.preferences.protobuf.f fVar3 : fVarArr) {
                    fVar3.a0(length3);
                }
                long length4 = this.f24626d.length;
                for (androidx.datastore.preferences.protobuf.f fVar4 : fVarArr) {
                    fVar4.b0(length4);
                }
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // np.t0
        public final boolean isClosed() {
            return this.f24624b;
        }

        @Override // np.t0
        public final void flush() {
        }

        @Override // np.t0
        public final t0 c(mp.j jVar) {
            return this;
        }

        @Override // np.t0
        public final void i(int i10) {
        }
    }
}
