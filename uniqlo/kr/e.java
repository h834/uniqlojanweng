package kr;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: InstantPeriodicTask.java */
/* loaded from: classes2.dex */
public final class e implements Callable<Void>, xq.b {

    /* renamed from: f, reason: collision with root package name */
    public static final FutureTask<Void> f21925f = new FutureTask<>(ar.a.f6227b, null);

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f21926a;

    /* renamed from: d, reason: collision with root package name */
    public final ExecutorService f21929d;

    /* renamed from: e, reason: collision with root package name */
    public Thread f21930e;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<Future<?>> f21928c = new AtomicReference<>();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference<Future<?>> f21927b = new AtomicReference<>();

    public e(Runnable runnable, ScheduledExecutorService scheduledExecutorService) {
        this.f21926a = runnable;
        this.f21929d = scheduledExecutorService;
    }

    public final void a(Future<?> future) {
        boolean z10;
        do {
            AtomicReference<Future<?>> atomicReference = this.f21928c;
            Future<?> future2 = atomicReference.get();
            z10 = false;
            if (future2 == f21925f) {
                if (this.f21930e != Thread.currentThread()) {
                    z10 = true;
                }
                future.cancel(z10);
                return;
            }
            while (true) {
                if (atomicReference.compareAndSet(future2, future)) {
                    z10 = true;
                    break;
                } else if (atomicReference.get() != future2) {
                    break;
                }
            }
        } while (!z10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0028, code lost:
    
        if (r7.f21930e == java.lang.Thread.currentThread()) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x002a, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x002b, code lost:
    
        r1.cancel(r5);
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Void call() {
        this.f21930e = Thread.currentThread();
        try {
            this.f21926a.run();
            this.f21930e = null;
            Future<?> submit = this.f21929d.submit(this);
            while (true) {
                AtomicReference<Future<?>> atomicReference = this.f21927b;
                Future<?> future = atomicReference.get();
                boolean z10 = false;
                if (future == f21925f) {
                    break;
                }
                while (true) {
                    if (atomicReference.compareAndSet(future, submit)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReference.get() != future) {
                        break;
                    }
                }
                if (z10) {
                    break;
                }
            }
            return null;
        } catch (Throwable th2) {
            this.f21930e = null;
            rr.a.a(th2);
            throw th2;
        }
    }

    @Override // xq.b
    public final void dispose() {
        boolean z10;
        AtomicReference<Future<?>> atomicReference = this.f21928c;
        FutureTask<Void> futureTask = f21925f;
        Future<?> andSet = atomicReference.getAndSet(futureTask);
        boolean z11 = true;
        if (andSet != null && andSet != futureTask) {
            if (this.f21930e != Thread.currentThread()) {
                z10 = true;
            } else {
                z10 = false;
            }
            andSet.cancel(z10);
        }
        Future<?> andSet2 = this.f21927b.getAndSet(futureTask);
        if (andSet2 != null && andSet2 != futureTask) {
            if (this.f21930e == Thread.currentThread()) {
                z11 = false;
            }
            andSet2.cancel(z11);
        }
    }
}
