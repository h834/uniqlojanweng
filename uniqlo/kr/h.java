package kr;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import wq.o;

/* compiled from: NewThreadWorker.java */
/* loaded from: classes2.dex */
public class h extends o.c {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f21951a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f21952b;

    public h(ThreadFactory threadFactory) {
        boolean z10 = m.f21961a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (m.f21961a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            m.f21964d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        this.f21951a = newScheduledThreadPool;
    }

    @Override // wq.o.c
    public final xq.b b(Runnable runnable) {
        return c(runnable, 0L, null);
    }

    @Override // wq.o.c
    public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (this.f21952b) {
            return zq.c.INSTANCE;
        }
        return e(runnable, j10, timeUnit, null);
    }

    @Override // xq.b
    public final void dispose() {
        if (!this.f21952b) {
            this.f21952b = true;
            this.f21951a.shutdownNow();
        }
    }

    public final l e(Runnable runnable, long j10, TimeUnit timeUnit, xq.c cVar) {
        Future<?> schedule;
        Objects.requireNonNull(runnable, "run is null");
        l lVar = new l(runnable, cVar);
        if (cVar != null && !cVar.b(lVar)) {
            return lVar;
        }
        ScheduledExecutorService scheduledExecutorService = this.f21951a;
        try {
            if (j10 <= 0) {
                schedule = scheduledExecutorService.submit((Callable) lVar);
            } else {
                schedule = scheduledExecutorService.schedule((Callable) lVar, j10, timeUnit);
            }
            lVar.a(schedule);
        } catch (RejectedExecutionException e10) {
            if (cVar != null) {
                cVar.c(lVar);
            }
            rr.a.a(e10);
        }
        return lVar;
    }
}
