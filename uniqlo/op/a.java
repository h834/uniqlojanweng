package op;

import aj.t;
import java.io.IOException;
import java.net.Socket;
import mt.b0;
import mt.e0;
import np.u2;
import op.b;

/* compiled from: AsyncSink.java */
/* loaded from: classes2.dex */
public final class a implements b0 {

    /* renamed from: c, reason: collision with root package name */
    public final u2 f26752c;

    /* renamed from: d, reason: collision with root package name */
    public final b.a f26753d;

    /* renamed from: e, reason: collision with root package name */
    public final int f26754e;

    /* renamed from: q, reason: collision with root package name */
    public b0 f26758q;

    /* renamed from: r, reason: collision with root package name */
    public Socket f26759r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f26760s;

    /* renamed from: t, reason: collision with root package name */
    public int f26761t;
    public int u;

    /* renamed from: a, reason: collision with root package name */
    public final Object f26750a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final mt.g f26751b = new mt.g();

    /* renamed from: f, reason: collision with root package name */
    public boolean f26755f = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f26756i = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f26757p = false;

    /* compiled from: AsyncSink.java */
    /* renamed from: op.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0351a extends e {
        public C0351a() {
            super();
            aq.b.b();
        }

        @Override // op.a.e
        public final void a() {
            a aVar;
            int i10;
            mt.g gVar = new mt.g();
            aq.b.c();
            try {
                aq.a aVar2 = aq.b.f6223a;
                aVar2.getClass();
                synchronized (a.this.f26750a) {
                    mt.g gVar2 = a.this.f26751b;
                    gVar.A(gVar2, gVar2.h0());
                    aVar = a.this;
                    aVar.f26755f = false;
                    i10 = aVar.u;
                }
                aVar.f26758q.A(gVar, gVar.f23741b);
                synchronized (a.this.f26750a) {
                    a.this.u -= i10;
                }
                aVar2.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes2.dex */
    public class b extends e {
        public b() {
            super();
            aq.b.b();
        }

        @Override // op.a.e
        public final void a() {
            a aVar;
            mt.g gVar = new mt.g();
            aq.b.c();
            try {
                aq.a aVar2 = aq.b.f6223a;
                aVar2.getClass();
                synchronized (a.this.f26750a) {
                    mt.g gVar2 = a.this.f26751b;
                    gVar.A(gVar2, gVar2.f23741b);
                    aVar = a.this;
                    aVar.f26756i = false;
                }
                aVar.f26758q.A(gVar, gVar.f23741b);
                a.this.f26758q.flush();
                aVar2.getClass();
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            try {
                b0 b0Var = aVar.f26758q;
                if (b0Var != null) {
                    mt.g gVar = aVar.f26751b;
                    long j10 = gVar.f23741b;
                    if (j10 > 0) {
                        b0Var.A(gVar, j10);
                    }
                }
            } catch (IOException e10) {
                aVar.f26753d.a(e10);
            }
            mt.g gVar2 = aVar.f26751b;
            b.a aVar2 = aVar.f26753d;
            gVar2.getClass();
            try {
                b0 b0Var2 = aVar.f26758q;
                if (b0Var2 != null) {
                    b0Var2.close();
                }
            } catch (IOException e11) {
                aVar2.a(e11);
            }
            try {
                Socket socket = aVar.f26759r;
                if (socket != null) {
                    socket.close();
                }
            } catch (IOException e12) {
                aVar2.a(e12);
            }
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes2.dex */
    public class d extends op.c {
        public d(pp.c cVar) {
            super(cVar);
        }

        @Override // pp.c
        public final void Z(int i10, pp.a aVar) {
            a.this.f26761t++;
            this.f26771a.Z(i10, aVar);
        }

        @Override // pp.c
        public final void g(int i10, int i11, boolean z10) {
            if (z10) {
                a.this.f26761t++;
            }
            this.f26771a.g(i10, i11, z10);
        }

        @Override // pp.c
        public final void q(pp.i iVar) {
            a.this.f26761t++;
            this.f26771a.q(iVar);
        }
    }

    /* compiled from: AsyncSink.java */
    /* loaded from: classes2.dex */
    public abstract class e implements Runnable {
        public e() {
        }

        public abstract void a();

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = a.this;
            try {
                if (aVar.f26758q != null) {
                    a();
                    return;
                }
                throw new IOException("Unable to perform write due to unavailable sink.");
            } catch (Exception e10) {
                aVar.f26753d.a(e10);
            }
        }
    }

    public a(u2 u2Var, b.a aVar) {
        t.t(u2Var, "executor");
        this.f26752c = u2Var;
        t.t(aVar, "exceptionHandler");
        this.f26753d = aVar;
        this.f26754e = 10000;
    }

    @Override // mt.b0
    public final void A(mt.g gVar, long j10) {
        t.t(gVar, "source");
        if (!this.f26757p) {
            aq.b.c();
            try {
                synchronized (this.f26750a) {
                    this.f26751b.A(gVar, j10);
                    int i10 = this.u + this.f26761t;
                    this.u = i10;
                    boolean z10 = false;
                    this.f26761t = 0;
                    if (!this.f26760s && i10 > this.f26754e) {
                        this.f26760s = true;
                        z10 = true;
                    } else if (!this.f26755f && !this.f26756i && this.f26751b.h0() > 0) {
                        this.f26755f = true;
                    }
                    if (z10) {
                        try {
                            this.f26759r.close();
                        } catch (IOException e10) {
                            this.f26753d.a(e10);
                        }
                    } else {
                        this.f26752c.execute(new C0351a());
                    }
                }
                aq.b.f6223a.getClass();
                return;
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        throw new IOException("closed");
    }

    public final void a(mt.d dVar, Socket socket) {
        boolean z10;
        if (this.f26758q == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        t.D("AsyncSink's becomeConnected should only be called once.", z10);
        this.f26758q = dVar;
        this.f26759r = socket;
    }

    @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f26757p) {
            return;
        }
        this.f26757p = true;
        this.f26752c.execute(new c());
    }

    @Override // mt.b0
    public final e0 e() {
        return e0.f23736d;
    }

    @Override // mt.b0, java.io.Flushable
    public final void flush() {
        if (!this.f26757p) {
            aq.b.c();
            try {
                synchronized (this.f26750a) {
                    if (!this.f26756i) {
                        this.f26756i = true;
                        this.f26752c.execute(new b());
                    }
                }
                aq.b.f6223a.getClass();
                return;
            } catch (Throwable th2) {
                try {
                    aq.b.f6223a.getClass();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        throw new IOException("closed");
    }
}
