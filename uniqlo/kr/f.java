package kr;

import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: IoScheduler.java */
/* loaded from: classes2.dex */
public final class f extends wq.o {

    /* renamed from: d, reason: collision with root package name */
    public static final i f21931d;

    /* renamed from: e, reason: collision with root package name */
    public static final i f21932e;
    public static final c h;

    /* renamed from: i, reason: collision with root package name */
    public static final boolean f21935i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f21936j;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicReference<a> f21937c;

    /* renamed from: g, reason: collision with root package name */
    public static final TimeUnit f21934g = TimeUnit.SECONDS;

    /* renamed from: f, reason: collision with root package name */
    public static final long f21933f = Long.getLong("rx3.io-keep-alive-time", 60).longValue();

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final long f21938a;

        /* renamed from: b, reason: collision with root package name */
        public final ConcurrentLinkedQueue<c> f21939b;

        /* renamed from: c, reason: collision with root package name */
        public final xq.a f21940c;

        /* renamed from: d, reason: collision with root package name */
        public final ScheduledExecutorService f21941d;

        /* renamed from: e, reason: collision with root package name */
        public final ScheduledFuture f21942e;

        /* renamed from: f, reason: collision with root package name */
        public final ThreadFactory f21943f;

        public a(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            long j11;
            ScheduledExecutorService scheduledExecutorService;
            ScheduledFuture<?> scheduledFuture;
            if (timeUnit != null) {
                j11 = timeUnit.toNanos(j10);
            } else {
                j11 = 0;
            }
            long j12 = j11;
            this.f21938a = j12;
            this.f21939b = new ConcurrentLinkedQueue<>();
            this.f21940c = new xq.a();
            this.f21943f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, f.f21932e);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j12, j12, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorService = null;
                scheduledFuture = null;
            }
            this.f21941d = scheduledExecutorService;
            this.f21942e = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = this.f21939b;
            if (!concurrentLinkedQueue.isEmpty()) {
                long nanoTime = System.nanoTime();
                Iterator<c> it = concurrentLinkedQueue.iterator();
                while (it.hasNext()) {
                    c next = it.next();
                    if (next.f21948c <= nanoTime) {
                        if (concurrentLinkedQueue.remove(next)) {
                            this.f21940c.c(next);
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b extends o.c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        public final a f21945b;

        /* renamed from: c, reason: collision with root package name */
        public final c f21946c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f21947d = new AtomicBoolean();

        /* renamed from: a, reason: collision with root package name */
        public final xq.a f21944a = new xq.a();

        public b(a aVar) {
            c cVar;
            c cVar2;
            this.f21945b = aVar;
            if (aVar.f21940c.f36365b) {
                cVar2 = f.h;
                this.f21946c = cVar2;
            }
            while (true) {
                if (!aVar.f21939b.isEmpty()) {
                    cVar = aVar.f21939b.poll();
                    if (cVar != null) {
                        break;
                    }
                } else {
                    cVar = new c(aVar.f21943f);
                    aVar.f21940c.b(cVar);
                    break;
                }
            }
            cVar2 = cVar;
            this.f21946c = cVar2;
        }

        @Override // wq.o.c
        public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f21944a.f36365b) {
                return zq.c.INSTANCE;
            }
            return this.f21946c.e(runnable, j10, timeUnit, this.f21944a);
        }

        @Override // xq.b
        public final void dispose() {
            if (this.f21947d.compareAndSet(false, true)) {
                this.f21944a.dispose();
                if (f.f21935i) {
                    this.f21946c.e(this, 0L, TimeUnit.NANOSECONDS, null);
                    return;
                }
                a aVar = this.f21945b;
                aVar.getClass();
                long nanoTime = System.nanoTime() + aVar.f21938a;
                c cVar = this.f21946c;
                cVar.f21948c = nanoTime;
                aVar.f21939b.offer(cVar);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            a aVar = this.f21945b;
            aVar.getClass();
            long nanoTime = System.nanoTime() + aVar.f21938a;
            c cVar = this.f21946c;
            cVar.f21948c = nanoTime;
            aVar.f21939b.offer(cVar);
        }
    }

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends h {

        /* renamed from: c, reason: collision with root package name */
        public long f21948c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f21948c = 0L;
        }
    }

    static {
        c cVar = new c(new i("RxCachedThreadSchedulerShutdown"));
        h = cVar;
        cVar.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx3.io-priority", 5).intValue()));
        i iVar = new i("RxCachedThreadScheduler", max, false);
        f21931d = iVar;
        f21932e = new i("RxCachedWorkerPoolEvictor", max, false);
        f21935i = Boolean.getBoolean("rx3.io-scheduled-release");
        a aVar = new a(0L, null, iVar);
        f21936j = aVar;
        aVar.f21940c.dispose();
        ScheduledFuture scheduledFuture = aVar.f21942e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f21941d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public f() {
        boolean z10;
        a aVar = f21936j;
        this.f21937c = new AtomicReference<>(aVar);
        a aVar2 = new a(f21933f, f21934g, f21931d);
        while (true) {
            AtomicReference<a> atomicReference = this.f21937c;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != aVar) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            aVar2.f21940c.dispose();
            ScheduledFuture scheduledFuture = aVar2.f21942e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = aVar2.f21941d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    @Override // wq.o
    public final o.c a() {
        return new b(this.f21937c.get());
    }
}
