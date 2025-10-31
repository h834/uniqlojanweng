package qq;

import bq.p;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: NewThreadWorker.java */
/* loaded from: classes2.dex */
public class d extends p.b {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f28839a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f28840b;

    public d(ThreadFactory threadFactory) {
        boolean z10 = h.f28853a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, threadFactory);
        if (h.f28853a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            h.f28856d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        this.f28839a = newScheduledThreadPool;
    }

    @Override // bq.p.b
    public final dq.b a(Runnable runnable, TimeUnit timeUnit) {
        if (this.f28840b) {
            return gq.c.INSTANCE;
        }
        return c(runnable, timeUnit, null);
    }

    @Override // bq.p.b
    public final void b(Runnable runnable) {
        a(runnable, null);
    }

    public final g c(Runnable runnable, TimeUnit timeUnit, gq.a aVar) {
        uq.a.c(runnable);
        g gVar = new g(runnable, aVar);
        if (aVar != null && !aVar.a(gVar)) {
            return gVar;
        }
        try {
            gVar.a(this.f28839a.submit((Callable) gVar));
        } catch (RejectedExecutionException e10) {
            if (aVar != null) {
                aVar.b(gVar);
            }
            uq.a.b(e10);
        }
        return gVar;
    }

    @Override // dq.b
    public final void dispose() {
        if (!this.f28840b) {
            this.f28840b = true;
            this.f28839a.shutdownNow();
        }
    }
}
