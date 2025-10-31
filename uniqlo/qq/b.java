package qq;

import bq.p;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: IoScheduler.java */
/* loaded from: classes2.dex */
public final class b extends p {

    /* renamed from: b, reason: collision with root package name */
    public static final e f28820b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f28821c;

    /* renamed from: d, reason: collision with root package name */
    public static final TimeUnit f28822d = TimeUnit.SECONDS;

    /* renamed from: e, reason: collision with root package name */
    public static final c f28823e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f28824f;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<a> f28825a;

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final long f28826a;

        /* renamed from: b, reason: collision with root package name */
        public final ConcurrentLinkedQueue<c> f28827b;

        /* renamed from: c, reason: collision with root package name */
        public final dq.a f28828c;

        /* renamed from: d, reason: collision with root package name */
        public final ScheduledExecutorService f28829d;

        /* renamed from: e, reason: collision with root package name */
        public final ScheduledFuture f28830e;

        /* renamed from: f, reason: collision with root package name */
        public final ThreadFactory f28831f;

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
            this.f28826a = j12;
            this.f28827b = new ConcurrentLinkedQueue<>();
            this.f28828c = new dq.a();
            this.f28831f = threadFactory;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, b.f28821c);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j12, j12, TimeUnit.NANOSECONDS);
            } else {
                scheduledExecutorService = null;
                scheduledFuture = null;
            }
            this.f28829d = scheduledExecutorService;
            this.f28830e = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ConcurrentLinkedQueue<c> concurrentLinkedQueue = this.f28827b;
            if (!concurrentLinkedQueue.isEmpty()) {
                long nanoTime = System.nanoTime();
                Iterator<c> it = concurrentLinkedQueue.iterator();
                while (it.hasNext()) {
                    c next = it.next();
                    if (next.f28836c <= nanoTime) {
                        if (concurrentLinkedQueue.remove(next)) {
                            this.f28828c.b(next);
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    /* compiled from: IoScheduler.java */
    /* renamed from: qq.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0394b extends p.b {

        /* renamed from: b, reason: collision with root package name */
        public final a f28833b;

        /* renamed from: c, reason: collision with root package name */
        public final c f28834c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f28835d = new AtomicBoolean();

        /* renamed from: a, reason: collision with root package name */
        public final dq.a f28832a = new dq.a();

        public C0394b(a aVar) {
            c cVar;
            c cVar2;
            this.f28833b = aVar;
            if (aVar.f28828c.f12247b) {
                cVar2 = b.f28823e;
                this.f28834c = cVar2;
            }
            while (true) {
                if (!aVar.f28827b.isEmpty()) {
                    cVar = aVar.f28827b.poll();
                    if (cVar != null) {
                        break;
                    }
                } else {
                    cVar = new c(aVar.f28831f);
                    aVar.f28828c.a(cVar);
                    break;
                }
            }
            cVar2 = cVar;
            this.f28834c = cVar2;
        }

        @Override // bq.p.b
        public final dq.b a(Runnable runnable, TimeUnit timeUnit) {
            if (this.f28832a.f12247b) {
                return gq.c.INSTANCE;
            }
            return this.f28834c.c(runnable, timeUnit, this.f28832a);
        }

        @Override // dq.b
        public final void dispose() {
            if (this.f28835d.compareAndSet(false, true)) {
                this.f28832a.dispose();
                a aVar = this.f28833b;
                aVar.getClass();
                long nanoTime = System.nanoTime() + aVar.f28826a;
                c cVar = this.f28834c;
                cVar.f28836c = nanoTime;
                aVar.f28827b.offer(cVar);
            }
        }
    }

    /* compiled from: IoScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends d {

        /* renamed from: c, reason: collision with root package name */
        public long f28836c;

        public c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f28836c = 0L;
        }
    }

    static {
        c cVar = new c(new e("RxCachedThreadSchedulerShutdown"));
        f28823e = cVar;
        cVar.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        e eVar = new e("RxCachedThreadScheduler", max, false);
        f28820b = eVar;
        f28821c = new e("RxCachedWorkerPoolEvictor", max, false);
        a aVar = new a(0L, null, eVar);
        f28824f = aVar;
        aVar.f28828c.dispose();
        ScheduledFuture scheduledFuture = aVar.f28830e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        ScheduledExecutorService scheduledExecutorService = aVar.f28829d;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
        }
    }

    public b() {
        boolean z10;
        a aVar = f28824f;
        this.f28825a = new AtomicReference<>(aVar);
        a aVar2 = new a(60L, f28822d, f28820b);
        while (true) {
            AtomicReference<a> atomicReference = this.f28825a;
            if (atomicReference.compareAndSet(aVar, aVar2)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != aVar) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            aVar2.f28828c.dispose();
            ScheduledFuture scheduledFuture = aVar2.f28830e;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = aVar2.f28829d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    @Override // bq.p
    public final p.b a() {
        return new C0394b(this.f28825a.get());
    }
}
