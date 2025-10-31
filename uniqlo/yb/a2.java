package yb;

import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class a2 extends y2 {

    /* renamed from: t, reason: collision with root package name */
    public static final AtomicLong f36757t = new AtomicLong(Long.MIN_VALUE);

    /* renamed from: d, reason: collision with root package name */
    public e2 f36758d;

    /* renamed from: e, reason: collision with root package name */
    public e2 f36759e;

    /* renamed from: f, reason: collision with root package name */
    public final PriorityBlockingQueue<b2<?>> f36760f;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedBlockingQueue f36761i;

    /* renamed from: p, reason: collision with root package name */
    public final c2 f36762p;

    /* renamed from: q, reason: collision with root package name */
    public final c2 f36763q;

    /* renamed from: r, reason: collision with root package name */
    public final Object f36764r;

    /* renamed from: s, reason: collision with root package name */
    public final Semaphore f36765s;

    public a2(d2 d2Var) {
        super(d2Var);
        this.f36764r = new Object();
        this.f36765s = new Semaphore(2);
        this.f36760f = new PriorityBlockingQueue<>();
        this.f36761i = new LinkedBlockingQueue();
        this.f36762p = new c2(this, "Thread death: Uncaught exception on worker thread");
        this.f36763q = new c2(this, "Thread death: Uncaught exception on network thread");
    }

    @Override // hb.b
    public final void i() {
        if (Thread.currentThread() == this.f36758d) {
        } else {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // yb.y2
    public final boolean l() {
        return false;
    }

    public final <T> T m(AtomicReference<T> atomicReference, long j10, String str, Runnable runnable) {
        synchronized (atomicReference) {
            zzl().r(runnable);
            try {
                atomicReference.wait(j10);
            } catch (InterruptedException unused) {
                zzj().f37407r.a("Interrupted waiting for ".concat(str));
                return null;
            }
        }
        T t7 = atomicReference.get();
        if (t7 == null) {
            zzj().f37407r.a("Timed out waiting for ".concat(str));
        }
        return t7;
    }

    public final b2 n(Callable callable) {
        j();
        b2<?> b2Var = new b2<>(this, callable, false);
        if (Thread.currentThread() == this.f36758d) {
            if (!this.f36760f.isEmpty()) {
                zzj().f37407r.a("Callable skipped the worker queue.");
            }
            b2Var.run();
        } else {
            p(b2Var);
        }
        return b2Var;
    }

    public final void o(Runnable runnable) {
        j();
        b2 b2Var = new b2(this, runnable, false, "Task exception on network thread");
        synchronized (this.f36764r) {
            this.f36761i.add(b2Var);
            e2 e2Var = this.f36759e;
            if (e2Var == null) {
                e2 e2Var2 = new e2(this, "Measurement Network", this.f36761i);
                this.f36759e = e2Var2;
                e2Var2.setUncaughtExceptionHandler(this.f36763q);
                this.f36759e.start();
            } else {
                synchronized (e2Var.f36911a) {
                    e2Var.f36911a.notifyAll();
                }
            }
        }
    }

    public final void p(b2<?> b2Var) {
        synchronized (this.f36764r) {
            this.f36760f.add(b2Var);
            e2 e2Var = this.f36758d;
            if (e2Var == null) {
                e2 e2Var2 = new e2(this, "Measurement Worker", this.f36760f);
                this.f36758d = e2Var2;
                e2Var2.setUncaughtExceptionHandler(this.f36762p);
                this.f36758d.start();
            } else {
                synchronized (e2Var.f36911a) {
                    e2Var.f36911a.notifyAll();
                }
            }
        }
    }

    public final b2 q(Callable callable) {
        j();
        b2<?> b2Var = new b2<>(this, callable, true);
        if (Thread.currentThread() == this.f36758d) {
            b2Var.run();
        } else {
            p(b2Var);
        }
        return b2Var;
    }

    public final void r(Runnable runnable) {
        j();
        com.google.android.gms.common.internal.r.j(runnable);
        p(new b2<>(this, runnable, false, "Task exception on worker thread"));
    }

    public final void s(Runnable runnable) {
        j();
        p(new b2<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean t() {
        if (Thread.currentThread() == this.f36758d) {
            return true;
        }
        return false;
    }

    public final void u() {
        if (Thread.currentThread() == this.f36759e) {
        } else {
            throw new IllegalStateException("Call expected from network thread");
        }
    }
}
