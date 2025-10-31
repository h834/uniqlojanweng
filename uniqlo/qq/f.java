package qq;

import hq.a;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ScheduledDirectTask.java */
/* loaded from: classes2.dex */
public final class f extends AtomicReference<Future<?>> implements Callable<Void>, dq.b {

    /* renamed from: c, reason: collision with root package name */
    public static final FutureTask<Void> f28844c;

    /* renamed from: d, reason: collision with root package name */
    public static final FutureTask<Void> f28845d;

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f28846a;

    /* renamed from: b, reason: collision with root package name */
    public Thread f28847b;

    static {
        a.d dVar = hq.a.f16136b;
        f28844c = new FutureTask<>(dVar, null);
        f28845d = new FutureTask<>(dVar, null);
    }

    public f(Runnable runnable) {
        this.f28846a = runnable;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        boolean z10;
        do {
            future2 = get();
            if (future2 != f28844c) {
                if (future2 == f28845d) {
                    if (this.f28847b != Thread.currentThread()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    future.cancel(z10);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        FutureTask<Void> futureTask = f28844c;
        this.f28847b = Thread.currentThread();
        try {
            this.f28846a.run();
            return null;
        } finally {
            lazySet(futureTask);
            this.f28847b = null;
        }
    }

    @Override // dq.b
    public final void dispose() {
        FutureTask<Void> futureTask;
        boolean z10;
        Future<?> future = get();
        if (future != f28844c && future != (futureTask = f28845d) && compareAndSet(future, futureTask) && future != null) {
            if (this.f28847b != Thread.currentThread()) {
                z10 = true;
            } else {
                z10 = false;
            }
            future.cancel(z10);
        }
    }
}
