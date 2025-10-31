package np;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: SerializingExecutor.java */
/* loaded from: classes2.dex */
public final class u2 implements Executor, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f25273d = Logger.getLogger(u2.class.getName());

    /* renamed from: e, reason: collision with root package name */
    public static final a f25274e;

    /* renamed from: a, reason: collision with root package name */
    public final Executor f25275a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f25276b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public volatile int f25277c = 0;

    /* compiled from: SerializingExecutor.java */
    /* loaded from: classes2.dex */
    public static abstract class a {
        public abstract boolean a(u2 u2Var);

        public abstract void b(u2 u2Var);
    }

    /* compiled from: SerializingExecutor.java */
    /* loaded from: classes2.dex */
    public static final class b extends a {

        /* renamed from: a, reason: collision with root package name */
        public final AtomicIntegerFieldUpdater<u2> f25278a;

        public b(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            this.f25278a = atomicIntegerFieldUpdater;
        }

        @Override // np.u2.a
        public final boolean a(u2 u2Var) {
            return this.f25278a.compareAndSet(u2Var, 0, -1);
        }

        @Override // np.u2.a
        public final void b(u2 u2Var) {
            this.f25278a.set(u2Var, 0);
        }
    }

    /* compiled from: SerializingExecutor.java */
    /* loaded from: classes2.dex */
    public static final class c extends a {
        @Override // np.u2.a
        public final boolean a(u2 u2Var) {
            synchronized (u2Var) {
                if (u2Var.f25277c == 0) {
                    u2Var.f25277c = -1;
                    return true;
                }
                return false;
            }
        }

        @Override // np.u2.a
        public final void b(u2 u2Var) {
            synchronized (u2Var) {
                u2Var.f25277c = 0;
            }
        }
    }

    static {
        a cVar;
        try {
            cVar = new b(AtomicIntegerFieldUpdater.newUpdater(u2.class, "c"));
        } catch (Throwable th2) {
            f25273d.log(Level.SEVERE, "FieldUpdaterAtomicHelper failed", th2);
            cVar = new c();
        }
        f25274e = cVar;
    }

    public u2(Executor executor) {
        aj.t.t(executor, "'executor' must not be null.");
        this.f25275a = executor;
    }

    public final void a(Runnable runnable) {
        a aVar = f25274e;
        if (aVar.a(this)) {
            try {
                this.f25275a.execute(this);
            } catch (Throwable th2) {
                if (runnable != null) {
                    this.f25276b.remove(runnable);
                }
                aVar.b(this);
                throw th2;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f25276b;
        aj.t.t(runnable, "'r' must not be null.");
        concurrentLinkedQueue.add(runnable);
        a(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        a aVar = f25274e;
        while (true) {
            concurrentLinkedQueue = this.f25276b;
            try {
                Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                if (runnable == null) {
                    break;
                }
                try {
                    runnable.run();
                } catch (RuntimeException e10) {
                    f25273d.log(Level.SEVERE, "Exception while executing runnable " + runnable, (Throwable) e10);
                }
            } catch (Throwable th2) {
                aVar.b(this);
                throw th2;
            }
        }
        aVar.b(this);
        if (!concurrentLinkedQueue.isEmpty()) {
            a(null);
        }
    }
}
