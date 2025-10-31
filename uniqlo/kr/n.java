package kr;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: SingleScheduler.java */
/* loaded from: classes2.dex */
public final class n extends wq.o {

    /* renamed from: d, reason: collision with root package name */
    public static final i f21965d;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<ScheduledExecutorService> f21966c;

    /* compiled from: SingleScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends o.c {

        /* renamed from: a, reason: collision with root package name */
        public final ScheduledExecutorService f21967a;

        /* renamed from: b, reason: collision with root package name */
        public final xq.a f21968b = new xq.a();

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f21969c;

        public a(ScheduledExecutorService scheduledExecutorService) {
            this.f21967a = scheduledExecutorService;
        }

        @Override // wq.o.c
        public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            Future<?> schedule;
            if (this.f21969c) {
                return zq.c.INSTANCE;
            }
            Objects.requireNonNull(runnable, "run is null");
            l lVar = new l(runnable, this.f21968b);
            this.f21968b.b(lVar);
            try {
                if (j10 <= 0) {
                    schedule = this.f21967a.submit((Callable) lVar);
                } else {
                    schedule = this.f21967a.schedule((Callable) lVar, j10, timeUnit);
                }
                lVar.a(schedule);
                return lVar;
            } catch (RejectedExecutionException e10) {
                dispose();
                rr.a.a(e10);
                return zq.c.INSTANCE;
            }
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f21969c) {
                this.f21969c = true;
                this.f21968b.dispose();
            }
        }
    }

    static {
        Executors.newScheduledThreadPool(0).shutdown();
        f21965d = new i("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.single-priority", 5).intValue())), true);
    }

    public n() {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f21966c = atomicReference;
        boolean z10 = m.f21961a;
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, f21965d);
        if (m.f21961a && (newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            m.f21964d.put((ScheduledThreadPoolExecutor) newScheduledThreadPool, newScheduledThreadPool);
        }
        atomicReference.lazySet(newScheduledThreadPool);
    }

    @Override // wq.o
    public final o.c a() {
        return new a(this.f21966c.get());
    }

    @Override // wq.o
    public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        Future<?> schedule;
        Objects.requireNonNull(runnable, "run is null");
        k kVar = new k(runnable, true);
        AtomicReference<ScheduledExecutorService> atomicReference = this.f21966c;
        try {
            if (j10 <= 0) {
                schedule = atomicReference.get().submit(kVar);
            } else {
                schedule = atomicReference.get().schedule(kVar, j10, timeUnit);
            }
            kVar.a(schedule);
            return kVar;
        } catch (RejectedExecutionException e10) {
            rr.a.a(e10);
            return zq.c.INSTANCE;
        }
    }

    @Override // wq.o
    public final xq.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Future<?> schedule;
        Objects.requireNonNull(runnable, "run is null");
        AtomicReference<ScheduledExecutorService> atomicReference = this.f21966c;
        if (j11 <= 0) {
            ScheduledExecutorService scheduledExecutorService = atomicReference.get();
            e eVar = new e(runnable, scheduledExecutorService);
            try {
                if (j10 <= 0) {
                    schedule = scheduledExecutorService.submit(eVar);
                } else {
                    schedule = scheduledExecutorService.schedule(eVar, j10, timeUnit);
                }
                eVar.a(schedule);
                return eVar;
            } catch (RejectedExecutionException e10) {
                rr.a.a(e10);
                return zq.c.INSTANCE;
            }
        }
        j jVar = new j(runnable, true);
        try {
            jVar.a(atomicReference.get().scheduleAtFixedRate(jVar, j10, j11, timeUnit));
            return jVar;
        } catch (RejectedExecutionException e11) {
            rr.a.a(e11);
            return zq.c.INSTANCE;
        }
    }
}
