package qq;

import bq.p;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleScheduler.java */
/* loaded from: classes2.dex */
public final class i extends p {

    /* renamed from: b, reason: collision with root package name */
    public static final e f28857b;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<ScheduledExecutorService> f28858a;

    /* compiled from: SingleScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends p.b {

        /* renamed from: a, reason: collision with root package name */
        public final ScheduledExecutorService f28859a;

        /* renamed from: b, reason: collision with root package name */
        public final dq.a f28860b = new dq.a();

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f28861c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f28859a = scheduledExecutorService;
        }

        @Override // bq.p.b
        public final dq.b a(Runnable runnable, TimeUnit timeUnit) {
            if (this.f28861c) {
                return gq.c.INSTANCE;
            }
            uq.a.c(runnable);
            g gVar = new g(runnable, this.f28860b);
            this.f28860b.a(gVar);
            try {
                gVar.a(this.f28859a.submit((Callable) gVar));
                return gVar;
            } catch (RejectedExecutionException e10) {
                dispose();
                uq.a.b(e10);
                return gq.c.INSTANCE;
            }
        }

        @Override // dq.b
        public final void dispose() {
            if (!this.f28861c) {
                this.f28861c = true;
                this.f28860b.dispose();
            }
        }
    }

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        f28857b = new e("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public i() {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f28858a = atomicReference;
        boolean z10 = h.f28853a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, f28857b);
        if (h.f28853a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            h.f28856d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        atomicReference.lazySet(newScheduledThreadPool);
    }

    @Override // bq.p
    public final p.b a() {
        return new a(this.f28858a.get());
    }

    @Override // bq.p
    public final dq.b c(Runnable runnable, TimeUnit timeUnit) {
        uq.a.c(runnable);
        f fVar = new f(runnable);
        try {
            fVar.a(this.f28858a.get().submit(fVar));
            return fVar;
        } catch (RejectedExecutionException e10) {
            uq.a.b(e10);
            return gq.c.INSTANCE;
        }
    }
}
