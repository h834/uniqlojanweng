package kr;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: ScheduledDirectTask.java */
/* loaded from: classes2.dex */
public final class k extends a implements Callable<Void> {
    public k(Runnable runnable, boolean z10) {
        super(runnable, z10);
    }

    @Override // java.util.concurrent.Callable
    public final Void call() {
        FutureTask<Void> futureTask = a.f21884d;
        this.f21888c = Thread.currentThread();
        try {
            try {
                this.f21886a.run();
                return null;
            } finally {
                lazySet(futureTask);
                this.f21888c = null;
            }
        } catch (Throwable th2) {
            rr.a.a(th2);
            throw th2;
        }
    }
}
