package mp;

import java.lang.Thread;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SynchronizationContext.java */
/* loaded from: classes2.dex */
public final class o0 implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f23534a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f23535b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<Thread> f23536c = new AtomicReference<>();

    /* compiled from: SynchronizationContext.java */
    /* loaded from: classes2.dex */
    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f23537a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f23538b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f23539c;

        public a(Runnable runnable) {
            this.f23537a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f23538b) {
                this.f23539c = true;
                this.f23537a.run();
            }
        }
    }

    /* compiled from: SynchronizationContext.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final a f23540a;

        /* renamed from: b, reason: collision with root package name */
        public final ScheduledFuture<?> f23541b;

        public b(a aVar, ScheduledFuture scheduledFuture) {
            this.f23540a = aVar;
            aj.t.t(scheduledFuture, "future");
            this.f23541b = scheduledFuture;
        }

        public final void a() {
            this.f23540a.f23538b = true;
            this.f23541b.cancel(false);
        }
    }

    public o0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f23534a = uncaughtExceptionHandler;
    }

    public final void a() {
        boolean z10;
        ConcurrentLinkedQueue concurrentLinkedQueue;
        do {
            AtomicReference<Thread> atomicReference = this.f23536c;
            Thread currentThread = Thread.currentThread();
            while (true) {
                if (atomicReference.compareAndSet(null, currentThread)) {
                    z10 = true;
                    break;
                } else if (atomicReference.get() != null) {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                return;
            }
            while (true) {
                concurrentLinkedQueue = this.f23535b;
                try {
                    Runnable runnable = (Runnable) concurrentLinkedQueue.poll();
                    if (runnable == null) {
                        break;
                    }
                    try {
                        runnable.run();
                    } catch (Throwable th2) {
                        this.f23534a.uncaughtException(Thread.currentThread(), th2);
                    }
                } catch (Throwable th3) {
                    atomicReference.set(null);
                    throw th3;
                }
            }
            atomicReference.set(null);
        } while (!concurrentLinkedQueue.isEmpty());
    }

    public final void b(Runnable runnable) {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f23535b;
        aj.t.t(runnable, "runnable is null");
        concurrentLinkedQueue.add(runnable);
    }

    public final b c(ScheduledExecutorService scheduledExecutorService, Runnable runnable, long j10, TimeUnit timeUnit) {
        a aVar = new a(runnable);
        return new b(aVar, scheduledExecutorService.schedule(new m0(this, aVar, runnable), j10, timeUnit));
    }

    public final void d() {
        boolean z10;
        if (Thread.currentThread() == this.f23536c.get()) {
            z10 = true;
        } else {
            z10 = false;
        }
        aj.t.D("Not called from the SynchronizationContext", z10);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b(runnable);
        a();
    }
}
