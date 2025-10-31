package np;

import com.google.android.gms.common.api.a;
import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import mp.a;
import np.b2;
import np.c1;
import np.p1;
import np.v;

/* compiled from: CallCredentialsApplyingTransportFactory.java */
/* loaded from: classes2.dex */
public final class l implements v {

    /* renamed from: a, reason: collision with root package name */
    public final v f24977a;

    /* renamed from: b, reason: collision with root package name */
    public final mp.a f24978b;

    /* renamed from: c, reason: collision with root package name */
    public final Executor f24979c;

    /* compiled from: CallCredentialsApplyingTransportFactory.java */
    /* loaded from: classes2.dex */
    public class a extends p0 {

        /* renamed from: a, reason: collision with root package name */
        public final x f24980a;

        /* renamed from: c, reason: collision with root package name */
        public volatile mp.l0 f24982c;

        /* renamed from: d, reason: collision with root package name */
        public mp.l0 f24983d;

        /* renamed from: e, reason: collision with root package name */
        public mp.l0 f24984e;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicInteger f24981b = new AtomicInteger(-2147483647);

        /* renamed from: f, reason: collision with root package name */
        public final C0336a f24985f = new C0336a();

        /* compiled from: CallCredentialsApplyingTransportFactory.java */
        /* renamed from: np.l$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0336a implements b2.a {
            public C0336a() {
            }
        }

        /* compiled from: CallCredentialsApplyingTransportFactory.java */
        /* loaded from: classes2.dex */
        public class b extends a.b {
        }

        public a(x xVar, String str) {
            aj.t.t(xVar, "delegate");
            this.f24980a = xVar;
            aj.t.t(str, "authority");
        }

        public static void b(a aVar) {
            synchronized (aVar) {
                if (aVar.f24981b.get() == 0) {
                    mp.l0 l0Var = aVar.f24983d;
                    mp.l0 l0Var2 = aVar.f24984e;
                    aVar.f24983d = null;
                    aVar.f24984e = null;
                    if (l0Var != null) {
                        super.h(l0Var);
                    }
                    if (l0Var2 != null) {
                        super.d(l0Var2);
                    }
                }
            }
        }

        @Override // np.p0
        public final x a() {
            return this.f24980a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v2, types: [mp.a] */
        @Override // np.u
        public final s c(mp.g0<?, ?> g0Var, mp.f0 f0Var, io.grpc.b bVar, io.grpc.c[] cVarArr) {
            mp.z iVar;
            boolean z10;
            s sVar;
            Executor executor;
            mp.a aVar = bVar.f17183d;
            if (aVar == null) {
                iVar = l.this.f24978b;
            } else {
                mp.a aVar2 = l.this.f24978b;
                iVar = aVar;
                if (aVar2 != null) {
                    iVar = new mp.i(aVar2, aVar);
                }
            }
            if (iVar != 0) {
                b2 b2Var = new b2(this.f24980a, this.f24985f, cVarArr);
                if (this.f24981b.incrementAndGet() > 0) {
                    a aVar3 = a.this;
                    if (aVar3.f24981b.decrementAndGet() == 0) {
                        b(aVar3);
                    }
                    return new l0(this.f24982c, cVarArr);
                }
                b bVar2 = new b();
                try {
                    if (!(iVar instanceof mp.z) || !iVar.a() || (executor = bVar.f17181b) == null) {
                        executor = l.this.f24979c;
                    }
                    iVar.a(bVar2, executor, b2Var);
                } catch (Throwable th2) {
                    mp.l0 g4 = mp.l0.f23504j.h("Credentials should use fail() instead of throwing exceptions").g(th2);
                    boolean z11 = true;
                    aj.t.n("Cannot fail with OK status", !g4.f());
                    aj.t.D("apply() or fail() already called", !b2Var.f24671e);
                    l0 l0Var = new l0(v0.g(g4), b2Var.f24668b);
                    aj.t.D("already finalized", !b2Var.f24671e);
                    b2Var.f24671e = true;
                    synchronized (b2Var.f24669c) {
                        if (b2Var.f24670d == null) {
                            b2Var.f24670d = l0Var;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            a aVar4 = a.this;
                            if (aVar4.f24981b.decrementAndGet() == 0) {
                                b(aVar4);
                            }
                        } else {
                            if (b2Var.f24672f == null) {
                                z11 = false;
                            }
                            aj.t.D("delayedStream is null", z11);
                            h0 k10 = b2Var.f24672f.k(l0Var);
                            if (k10 != null) {
                                k10.run();
                            }
                            a aVar5 = a.this;
                            if (aVar5.f24981b.decrementAndGet() == 0) {
                                b(aVar5);
                            }
                        }
                    }
                }
                synchronized (b2Var.f24669c) {
                    s sVar2 = b2Var.f24670d;
                    sVar = sVar2;
                    if (sVar2 == null) {
                        g0 g0Var2 = new g0();
                        b2Var.f24672f = g0Var2;
                        b2Var.f24670d = g0Var2;
                        sVar = g0Var2;
                    }
                }
                return sVar;
            }
            if (this.f24981b.get() >= 0) {
                return new l0(this.f24982c, cVarArr);
            }
            return this.f24980a.c(g0Var, f0Var, bVar, cVarArr);
        }

        @Override // np.p0, np.y1
        public final void d(mp.l0 l0Var) {
            aj.t.t(l0Var, "status");
            synchronized (this) {
                if (this.f24981b.get() < 0) {
                    this.f24982c = l0Var;
                    this.f24981b.addAndGet(a.e.API_PRIORITY_OTHER);
                } else if (this.f24984e != null) {
                    return;
                }
                if (this.f24981b.get() != 0) {
                    this.f24984e = l0Var;
                } else {
                    super.d(l0Var);
                }
            }
        }

        @Override // np.p0, np.y1
        public final void h(mp.l0 l0Var) {
            aj.t.t(l0Var, "status");
            synchronized (this) {
                if (this.f24981b.get() < 0) {
                    this.f24982c = l0Var;
                    this.f24981b.addAndGet(a.e.API_PRIORITY_OTHER);
                    if (this.f24981b.get() != 0) {
                        this.f24983d = l0Var;
                    } else {
                        super.h(l0Var);
                    }
                }
            }
        }
    }

    public l(v vVar, mp.a aVar, p1.g gVar) {
        aj.t.t(vVar, "delegate");
        this.f24977a = vVar;
        this.f24978b = aVar;
        this.f24979c = gVar;
    }

    @Override // np.v
    public final Collection<Class<? extends SocketAddress>> E0() {
        return this.f24977a.E0();
    }

    @Override // np.v
    public final x L(SocketAddress socketAddress, v.a aVar, c1.f fVar) {
        return new a(this.f24977a.L(socketAddress, aVar, fVar), aVar.f25279a);
    }

    @Override // np.v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f24977a.close();
    }

    @Override // np.v
    public final ScheduledExecutorService q0() {
        return this.f24977a.q0();
    }
}
