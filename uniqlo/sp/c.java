package sp;

import aj.t;
import ce.a;
import io.grpc.StatusException;
import io.grpc.StatusRuntimeException;
import io.grpc.b;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.d;
import mp.f0;
import mp.l0;
import wd.h;
import wd.j;

/* compiled from: ClientCalls.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f31312a = Logger.getLogger(c.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f31313b;

    /* renamed from: c, reason: collision with root package name */
    public static final b.C0242b<EnumC0437c> f31314c;

    /* compiled from: ClientCalls.java */
    /* loaded from: classes2.dex */
    public static final class a<RespT> extends ce.a<RespT> {

        /* renamed from: p, reason: collision with root package name */
        public final mp.d<?, RespT> f31315p;

        public a(mp.d<?, RespT> dVar) {
            this.f31315p = dVar;
        }

        @Override // ce.a
        public final void h() {
            this.f31315p.a("GrpcFuture was cancelled", null);
        }

        @Override // ce.a
        public final String i() {
            h.a c10 = h.c(this);
            c10.b(this.f31315p, "clientCall");
            return c10.toString();
        }

        public final boolean k(RespT respt) {
            if (respt == null) {
                respt = (RespT) ce.a.f7349i;
            }
            if (!ce.a.f7348f.b(this, null, respt)) {
                return false;
            }
            ce.a.e(this, false);
            return true;
        }

        public final boolean l(Throwable th2) {
            if (!ce.a.f7348f.b(this, null, new a.c(th2))) {
                return false;
            }
            ce.a.e(this, false);
            return true;
        }
    }

    /* compiled from: ClientCalls.java */
    /* loaded from: classes2.dex */
    public static abstract class b<T> extends d.a<T> {
        public b(int i10) {
        }
    }

    /* compiled from: ClientCalls.java */
    /* renamed from: sp.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public enum EnumC0437c {
        BLOCKING,
        FUTURE,
        ASYNC
    }

    /* compiled from: ClientCalls.java */
    /* loaded from: classes2.dex */
    public static final class d extends ConcurrentLinkedQueue<Runnable> implements Executor {

        /* renamed from: b, reason: collision with root package name */
        public static final Logger f31316b = Logger.getLogger(d.class.getName());

        /* renamed from: c, reason: collision with root package name */
        public static final Object f31317c = new Object();

        /* renamed from: a, reason: collision with root package name */
        public volatile Object f31318a;

        public final void a() {
            if (!Thread.interrupted()) {
                Runnable poll = poll();
                if (poll == null) {
                    this.f31318a = Thread.currentThread();
                    do {
                        try {
                            Runnable poll2 = poll();
                            if (poll2 == null) {
                                LockSupport.park(this);
                            } else {
                                this.f31318a = null;
                                poll = poll2;
                            }
                        } catch (Throwable th2) {
                            this.f31318a = null;
                            throw th2;
                        }
                    } while (!Thread.interrupted());
                    throw new InterruptedException();
                }
                do {
                    try {
                        poll.run();
                    } catch (Throwable th3) {
                        f31316b.log(Level.WARNING, "Runnable threw exception", th3);
                    }
                    poll = poll();
                } while (poll != null);
                return;
            }
            throw new InterruptedException();
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            add(runnable);
            Object obj = this.f31318a;
            if (obj != f31317c) {
                LockSupport.unpark((Thread) obj);
            } else if (remove(runnable) && c.f31313b) {
                throw new RejectedExecutionException();
            }
        }

        public final void shutdown() {
            this.f31318a = f31317c;
            while (true) {
                Runnable poll = poll();
                if (poll != null) {
                    try {
                        poll.run();
                    } catch (Throwable th2) {
                        f31316b.log(Level.WARNING, "Runnable threw exception", th2);
                    }
                } else {
                    return;
                }
            }
        }
    }

    static {
        boolean z10;
        if (!j.a(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            z10 = true;
        } else {
            z10 = false;
        }
        f31313b = z10;
        f31314c = new b.C0242b<>("internal-stub-type");
    }

    public static void a(mp.d dVar, Throwable th2) {
        try {
            dVar.a(null, th2);
        } catch (Error | RuntimeException e10) {
            f31312a.log(Level.SEVERE, "RuntimeException encountered while closing call", e10);
        }
        if (!(th2 instanceof RuntimeException)) {
            if (th2 instanceof Error) {
                throw ((Error) th2);
            }
            throw new AssertionError(th2);
        }
        throw ((RuntimeException) th2);
    }

    public static a b(mp.d dVar, rh.d dVar2) {
        a aVar = new a(dVar);
        e eVar = new e(aVar);
        dVar.e(eVar, new f0());
        eVar.f31319a.f31315p.c(2);
        try {
            dVar.d(dVar2);
            dVar.b();
            return aVar;
        } catch (Error | RuntimeException e10) {
            a(dVar, e10);
            throw null;
        }
    }

    public static Object c(a aVar) {
        try {
            return aVar.get();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            throw l0.f23501f.h("Thread interrupted").g(e10).a();
        } catch (ExecutionException e11) {
            Throwable cause = e11.getCause();
            t.t(cause, "t");
            for (Throwable th2 = cause; th2 != null; th2 = th2.getCause()) {
                if (!(th2 instanceof StatusException)) {
                    if (th2 instanceof StatusRuntimeException) {
                        StatusRuntimeException statusRuntimeException = (StatusRuntimeException) th2;
                        throw new StatusRuntimeException(statusRuntimeException.f17172b, statusRuntimeException.f17171a);
                    }
                } else {
                    StatusException statusException = (StatusException) th2;
                    throw new StatusRuntimeException(statusException.f17169b, statusException.f17168a);
                }
            }
            throw l0.f23502g.h("unexpected exception").g(cause).a();
        }
    }

    /* compiled from: ClientCalls.java */
    /* loaded from: classes2.dex */
    public static final class e<RespT> extends b<RespT> {

        /* renamed from: a, reason: collision with root package name */
        public final a<RespT> f31319a;

        /* renamed from: b, reason: collision with root package name */
        public RespT f31320b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f31321c;

        public e(a<RespT> aVar) {
            super(0);
            this.f31321c = false;
            this.f31319a = aVar;
        }

        @Override // mp.d.a
        public final void a(f0 f0Var, l0 l0Var) {
            boolean f10 = l0Var.f();
            a<RespT> aVar = this.f31319a;
            if (f10) {
                if (!this.f31321c) {
                    aVar.l(new StatusRuntimeException(f0Var, l0.f23507m.h("No value received for unary call")));
                }
                aVar.k(this.f31320b);
                return;
            }
            aVar.l(new StatusRuntimeException(f0Var, l0Var));
        }

        @Override // mp.d.a
        public final void c(RespT respt) {
            if (!this.f31321c) {
                this.f31320b = respt;
                this.f31321c = true;
                return;
            }
            throw l0.f23507m.h("More than one value received for unary call").a();
        }

        @Override // mp.d.a
        public final void b(f0 f0Var) {
        }
    }
}
