package kr;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ExecutorScheduler.java */
/* loaded from: classes2.dex */
public final class d extends wq.o {

    /* renamed from: f, reason: collision with root package name */
    public static final n f21903f = sr.a.f31335a;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f21904c = true;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f21905d = true;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f21906e;

    /* compiled from: ExecutorScheduler.java */
    /* loaded from: classes2.dex */
    public final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final b f21907a;

        public a(b bVar) {
            this.f21907a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            b bVar = this.f21907a;
            zq.e eVar = bVar.f21910b;
            xq.b b9 = d.this.b(bVar);
            eVar.getClass();
            zq.b.replace(eVar, b9);
        }
    }

    /* compiled from: ExecutorScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b extends AtomicReference<Runnable> implements Runnable, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final zq.e f21909a;

        /* renamed from: b, reason: collision with root package name */
        public final zq.e f21910b;

        public b(Runnable runnable) {
            super(runnable);
            this.f21909a = new zq.e();
            this.f21910b = new zq.e();
        }

        @Override // xq.b
        public final void dispose() {
            if (getAndSet(null) != null) {
                zq.e eVar = this.f21909a;
                eVar.getClass();
                zq.b.dispose(eVar);
                zq.e eVar2 = this.f21910b;
                eVar2.getClass();
                zq.b.dispose(eVar2);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            zq.e eVar = this.f21910b;
            zq.e eVar2 = this.f21909a;
            Runnable runnable = get();
            if (runnable != null) {
                try {
                    try {
                        runnable.run();
                        lazySet(null);
                        zq.b bVar = zq.b.DISPOSED;
                        eVar2.lazySet(bVar);
                        eVar.lazySet(bVar);
                    } catch (Throwable th2) {
                        lazySet(null);
                        eVar2.lazySet(zq.b.DISPOSED);
                        eVar.lazySet(zq.b.DISPOSED);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    rr.a.a(th3);
                    throw th3;
                }
            }
        }
    }

    /* compiled from: ExecutorScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends o.c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f21911a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f21912b;

        /* renamed from: c, reason: collision with root package name */
        public final Executor f21913c;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f21915e;

        /* renamed from: f, reason: collision with root package name */
        public final AtomicInteger f21916f = new AtomicInteger();

        /* renamed from: i, reason: collision with root package name */
        public final xq.a f21917i = new xq.a();

        /* renamed from: d, reason: collision with root package name */
        public final jr.a<Runnable> f21914d = new jr.a<>();

        /* compiled from: ExecutorScheduler.java */
        /* loaded from: classes2.dex */
        public static final class a extends AtomicBoolean implements Runnable, xq.b {

            /* renamed from: a, reason: collision with root package name */
            public final Runnable f21918a;

            public a(Runnable runnable) {
                this.f21918a = runnable;
            }

            @Override // xq.b
            public final void dispose() {
                lazySet(true);
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get()) {
                    return;
                }
                try {
                    this.f21918a.run();
                } finally {
                }
            }
        }

        /* compiled from: ExecutorScheduler.java */
        /* loaded from: classes2.dex */
        public static final class b extends AtomicInteger implements Runnable, xq.b {

            /* renamed from: a, reason: collision with root package name */
            public final Runnable f21919a;

            /* renamed from: b, reason: collision with root package name */
            public final xq.c f21920b;

            /* renamed from: c, reason: collision with root package name */
            public volatile Thread f21921c;

            public b(Runnable runnable, xq.a aVar) {
                this.f21919a = runnable;
                this.f21920b = aVar;
            }

            @Override // xq.b
            public final void dispose() {
                while (true) {
                    int i10 = get();
                    if (i10 < 2) {
                        if (i10 == 0) {
                            if (compareAndSet(0, 4)) {
                                xq.c cVar = this.f21920b;
                                if (cVar != null) {
                                    cVar.a(this);
                                    return;
                                }
                                return;
                            }
                        } else if (compareAndSet(1, 3)) {
                            Thread thread = this.f21921c;
                            if (thread != null) {
                                thread.interrupt();
                                this.f21921c = null;
                            }
                            set(4);
                            xq.c cVar2 = this.f21920b;
                            if (cVar2 != null) {
                                cVar2.a(this);
                                return;
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (get() == 0) {
                    this.f21921c = Thread.currentThread();
                    if (compareAndSet(0, 1)) {
                        try {
                            this.f21919a.run();
                            this.f21921c = null;
                            if (compareAndSet(1, 2)) {
                                xq.c cVar = this.f21920b;
                                if (cVar != null) {
                                    cVar.a(this);
                                    return;
                                }
                                return;
                            }
                            while (get() == 3) {
                                Thread.yield();
                            }
                            Thread.interrupted();
                            return;
                        } catch (Throwable th2) {
                            try {
                                rr.a.a(th2);
                                throw th2;
                            } catch (Throwable th3) {
                                this.f21921c = null;
                                if (!compareAndSet(1, 2)) {
                                    while (get() == 3) {
                                        Thread.yield();
                                    }
                                    Thread.interrupted();
                                } else {
                                    xq.c cVar2 = this.f21920b;
                                    if (cVar2 != null) {
                                        cVar2.a(this);
                                    }
                                }
                                throw th3;
                            }
                        }
                    }
                    this.f21921c = null;
                }
            }
        }

        /* compiled from: ExecutorScheduler.java */
        /* renamed from: kr.d$c$c, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC0285c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final zq.e f21922a;

            /* renamed from: b, reason: collision with root package name */
            public final Runnable f21923b;

            public RunnableC0285c(zq.e eVar, Runnable runnable) {
                this.f21922a = eVar;
                this.f21923b = runnable;
            }

            @Override // java.lang.Runnable
            public final void run() {
                xq.b b9 = c.this.b(this.f21923b);
                zq.e eVar = this.f21922a;
                eVar.getClass();
                zq.b.replace(eVar, b9);
            }
        }

        public c(Executor executor, boolean z10, boolean z11) {
            this.f21913c = executor;
            this.f21911a = z10;
            this.f21912b = z11;
        }

        @Override // wq.o.c
        public final xq.b b(Runnable runnable) {
            xq.b aVar;
            if (this.f21915e) {
                return zq.c.INSTANCE;
            }
            Objects.requireNonNull(runnable, "run is null");
            if (this.f21911a) {
                aVar = new b(runnable, this.f21917i);
                this.f21917i.b(aVar);
            } else {
                aVar = new a(runnable);
            }
            this.f21914d.offer(aVar);
            if (this.f21916f.getAndIncrement() == 0) {
                try {
                    this.f21913c.execute(this);
                } catch (RejectedExecutionException e10) {
                    this.f21915e = true;
                    this.f21914d.clear();
                    rr.a.a(e10);
                    return zq.c.INSTANCE;
                }
            }
            return aVar;
        }

        @Override // wq.o.c
        public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (j10 <= 0) {
                return b(runnable);
            }
            if (this.f21915e) {
                return zq.c.INSTANCE;
            }
            zq.e eVar = new zq.e();
            zq.e eVar2 = new zq.e(eVar);
            Objects.requireNonNull(runnable, "run is null");
            l lVar = new l(new RunnableC0285c(eVar2, runnable), this.f21917i);
            this.f21917i.b(lVar);
            Executor executor = this.f21913c;
            if (executor instanceof ScheduledExecutorService) {
                try {
                    lVar.a(((ScheduledExecutorService) executor).schedule((Callable) lVar, j10, timeUnit));
                } catch (RejectedExecutionException e10) {
                    this.f21915e = true;
                    rr.a.a(e10);
                    return zq.c.INSTANCE;
                }
            } else {
                lVar.a(new kr.c(d.f21903f.c(lVar, j10, timeUnit)));
            }
            zq.b.replace(eVar, lVar);
            return eVar2;
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f21915e) {
                this.f21915e = true;
                this.f21917i.dispose();
                if (this.f21916f.getAndIncrement() == 0) {
                    this.f21914d.clear();
                }
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f21912b) {
                jr.a<Runnable> aVar = this.f21914d;
                if (this.f21915e) {
                    aVar.clear();
                    return;
                }
                aVar.poll().run();
                if (this.f21915e) {
                    aVar.clear();
                    return;
                } else {
                    if (this.f21916f.decrementAndGet() != 0) {
                        this.f21913c.execute(this);
                        return;
                    }
                    return;
                }
            }
            jr.a<Runnable> aVar2 = this.f21914d;
            int i10 = 1;
            while (!this.f21915e) {
                do {
                    Runnable poll = aVar2.poll();
                    if (poll == null) {
                        if (this.f21915e) {
                            aVar2.clear();
                            return;
                        } else {
                            i10 = this.f21916f.addAndGet(-i10);
                            if (i10 == 0) {
                                return;
                            }
                        }
                    } else {
                        poll.run();
                    }
                } while (!this.f21915e);
                aVar2.clear();
                return;
            }
            aVar2.clear();
        }
    }

    public d(Executor executor) {
        this.f21906e = executor;
    }

    @Override // wq.o
    public final o.c a() {
        return new c(this.f21906e, this.f21904c, this.f21905d);
    }

    @Override // wq.o
    public final xq.b b(Runnable runnable) {
        Executor executor = this.f21906e;
        Objects.requireNonNull(runnable, "run is null");
        try {
            boolean z10 = executor instanceof ExecutorService;
            boolean z11 = this.f21904c;
            if (z10) {
                k kVar = new k(runnable, z11);
                kVar.a(((ExecutorService) executor).submit(kVar));
                return kVar;
            }
            if (z11) {
                c.b bVar = new c.b(runnable, null);
                executor.execute(bVar);
                return bVar;
            }
            c.a aVar = new c.a(runnable);
            executor.execute(aVar);
            return aVar;
        } catch (RejectedExecutionException e10) {
            rr.a.a(e10);
            return zq.c.INSTANCE;
        }
    }

    @Override // wq.o
    public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        Objects.requireNonNull(runnable, "run is null");
        Executor executor = this.f21906e;
        if (executor instanceof ScheduledExecutorService) {
            try {
                k kVar = new k(runnable, this.f21904c);
                kVar.a(((ScheduledExecutorService) executor).schedule(kVar, j10, timeUnit));
                return kVar;
            } catch (RejectedExecutionException e10) {
                rr.a.a(e10);
                return zq.c.INSTANCE;
            }
        }
        b bVar = new b(runnable);
        xq.b c10 = f21903f.c(new a(bVar), j10, timeUnit);
        zq.e eVar = bVar.f21909a;
        eVar.getClass();
        zq.b.replace(eVar, c10);
        return bVar;
    }

    @Override // wq.o
    public final xq.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Executor executor = this.f21906e;
        if (executor instanceof ScheduledExecutorService) {
            Objects.requireNonNull(runnable, "run is null");
            try {
                j jVar = new j(runnable, this.f21904c);
                jVar.a(((ScheduledExecutorService) executor).scheduleAtFixedRate(jVar, j10, j11, timeUnit));
                return jVar;
            } catch (RejectedExecutionException e10) {
                rr.a.a(e10);
                return zq.c.INSTANCE;
            }
        }
        return super.d(runnable, j10, j11, timeUnit);
    }
}
