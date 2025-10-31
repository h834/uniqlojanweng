package kr;

import ar.a;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: AbstractDirectTask.java */
/* loaded from: classes2.dex */
public abstract class a extends AtomicReference<Future<?>> implements xq.b {

    /* renamed from: d, reason: collision with root package name */
    public static final FutureTask<Void> f21884d;

    /* renamed from: e, reason: collision with root package name */
    public static final FutureTask<Void> f21885e;

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f21886a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21887b;

    /* renamed from: c, reason: collision with root package name */
    public Thread f21888c;

    static {
        a.j jVar = ar.a.f6227b;
        f21884d = new FutureTask<>(jVar, null);
        f21885e = new FutureTask<>(jVar, null);
    }

    public a(Runnable runnable, boolean z10) {
        this.f21886a = runnable;
        this.f21887b = z10;
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 != f21884d) {
                if (future2 == f21885e) {
                    if (this.f21888c == Thread.currentThread()) {
                        future.cancel(false);
                        return;
                    } else {
                        future.cancel(this.f21887b);
                        return;
                    }
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // xq.b
    public final void dispose() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future != f21884d && future != (futureTask = f21885e) && compareAndSet(future, futureTask) && future != null) {
            if (this.f21888c == Thread.currentThread()) {
                future.cancel(false);
            } else {
                future.cancel(this.f21887b);
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Future<?> future = get();
        if (future == f21884d) {
            str = "Finished";
        } else if (future == f21885e) {
            str = "Disposed";
        } else if (this.f21888c != null) {
            str = "Running on " + this.f21888c;
        } else {
            str = "Waiting";
        }
        return getClass().getSimpleName() + "[" + str + "]";
    }
}
