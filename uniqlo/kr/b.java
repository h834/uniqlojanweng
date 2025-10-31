package kr;

import java.util.Objects;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ComputationScheduler.java */
/* loaded from: classes2.dex */
public final class b extends wq.o {

    /* renamed from: d, reason: collision with root package name */
    public static final C0284b f21889d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f21890e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f21891f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f21892g;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<C0284b> f21893c;

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a extends o.c {

        /* renamed from: a, reason: collision with root package name */
        public final zq.d f21894a;

        /* renamed from: b, reason: collision with root package name */
        public final xq.a f21895b;

        /* renamed from: c, reason: collision with root package name */
        public final zq.d f21896c;

        /* renamed from: d, reason: collision with root package name */
        public final c f21897d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f21898e;

        public a(c cVar) {
            this.f21897d = cVar;
            zq.d dVar = new zq.d();
            this.f21894a = dVar;
            xq.a aVar = new xq.a();
            this.f21895b = aVar;
            zq.d dVar2 = new zq.d();
            this.f21896c = dVar2;
            dVar2.b(dVar);
            dVar2.b(aVar);
        }

        @Override // wq.o.c
        public final xq.b b(Runnable runnable) {
            if (this.f21898e) {
                return zq.c.INSTANCE;
            }
            return this.f21897d.e(runnable, 0L, TimeUnit.MILLISECONDS, this.f21894a);
        }

        @Override // wq.o.c
        public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f21898e) {
                return zq.c.INSTANCE;
            }
            return this.f21897d.e(runnable, j10, timeUnit, this.f21895b);
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f21898e) {
                this.f21898e = true;
                this.f21896c.dispose();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* renamed from: kr.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0284b {

        /* renamed from: a, reason: collision with root package name */
        public final int f21899a;

        /* renamed from: b, reason: collision with root package name */
        public final c[] f21900b;

        /* renamed from: c, reason: collision with root package name */
        public long f21901c;

        public C0284b(ThreadFactory threadFactory, int i10) {
            this.f21899a = i10;
            this.f21900b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f21900b[i11] = new c(threadFactory);
            }
        }

        public final c a() {
            int i10 = this.f21899a;
            if (i10 == 0) {
                return b.f21892g;
            }
            long j10 = this.f21901c;
            this.f21901c = 1 + j10;
            return this.f21900b[(int) (j10 % i10)];
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends h {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx3.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        f21891f = availableProcessors;
        c cVar = new c(new i("RxComputationShutdown"));
        f21892g = cVar;
        cVar.dispose();
        i iVar = new i("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx3.computation-priority", 5).intValue())), true);
        f21890e = iVar;
        C0284b c0284b = new C0284b(iVar, 0);
        f21889d = c0284b;
        for (c cVar2 : c0284b.f21900b) {
            cVar2.dispose();
        }
    }

    public b() {
        int i10;
        boolean z10;
        C0284b c0284b = f21889d;
        this.f21893c = new AtomicReference<>(c0284b);
        C0284b c0284b2 = new C0284b(f21890e, f21891f);
        while (true) {
            AtomicReference<C0284b> atomicReference = this.f21893c;
            if (atomicReference.compareAndSet(c0284b, c0284b2)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != c0284b) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            for (c cVar : c0284b2.f21900b) {
                cVar.dispose();
            }
        }
    }

    @Override // wq.o
    public final o.c a() {
        return new a(this.f21893c.get().a());
    }

    @Override // wq.o
    public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        Future<?> schedule;
        c a10 = this.f21893c.get().a();
        a10.getClass();
        Objects.requireNonNull(runnable, "run is null");
        k kVar = new k(runnable, true);
        ScheduledExecutorService scheduledExecutorService = a10.f21951a;
        try {
            if (j10 <= 0) {
                schedule = scheduledExecutorService.submit(kVar);
            } else {
                schedule = scheduledExecutorService.schedule(kVar, j10, timeUnit);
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
        c a10 = this.f21893c.get().a();
        a10.getClass();
        Objects.requireNonNull(runnable, "run is null");
        if (j11 <= 0) {
            ScheduledExecutorService scheduledExecutorService = a10.f21951a;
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
            jVar.a(a10.f21951a.scheduleAtFixedRate(jVar, j10, j11, timeUnit));
            return jVar;
        } catch (RejectedExecutionException e11) {
            rr.a.a(e11);
            return zq.c.INSTANCE;
        }
    }
}
