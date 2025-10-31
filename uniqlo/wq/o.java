package wq;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* compiled from: Scheduler.java */
/* loaded from: classes2.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f34875a = Boolean.getBoolean("rx3.scheduler.use-nanotime");

    /* renamed from: b, reason: collision with root package name */
    public static final long f34876b;

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f34877a;

        /* renamed from: b, reason: collision with root package name */
        public final c f34878b;

        /* renamed from: c, reason: collision with root package name */
        public Thread f34879c;

        public a(Runnable runnable, c cVar) {
            this.f34877a = runnable;
            this.f34878b = cVar;
        }

        @Override // xq.b
        public final void dispose() {
            if (this.f34879c == Thread.currentThread()) {
                c cVar = this.f34878b;
                if (cVar instanceof kr.h) {
                    kr.h hVar = (kr.h) cVar;
                    if (!hVar.f21952b) {
                        hVar.f21952b = true;
                        hVar.f21951a.shutdown();
                        return;
                    }
                    return;
                }
            }
            this.f34878b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f34879c = Thread.currentThread();
            try {
                this.f34877a.run();
            } finally {
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f34880a;

        /* renamed from: b, reason: collision with root package name */
        public final c f34881b;

        /* renamed from: c, reason: collision with root package name */
        public volatile boolean f34882c;

        public b(Runnable runnable, c cVar) {
            this.f34880a = runnable;
            this.f34881b = cVar;
        }

        @Override // xq.b
        public final void dispose() {
            this.f34882c = true;
            this.f34881b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f34882c) {
                try {
                    this.f34880a.run();
                } catch (Throwable th2) {
                    dispose();
                    rr.a.a(th2);
                    throw th2;
                }
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static abstract class c implements xq.b {

        /* compiled from: Scheduler.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final Runnable f34883a;

            /* renamed from: b, reason: collision with root package name */
            public final zq.e f34884b;

            /* renamed from: c, reason: collision with root package name */
            public final long f34885c;

            /* renamed from: d, reason: collision with root package name */
            public long f34886d;

            /* renamed from: e, reason: collision with root package name */
            public long f34887e;

            /* renamed from: f, reason: collision with root package name */
            public long f34888f;

            public a(long j10, Runnable runnable, long j11, zq.e eVar, long j12) {
                this.f34883a = runnable;
                this.f34884b = eVar;
                this.f34885c = j12;
                this.f34887e = j11;
                this.f34888f = j10;
            }

            @Override // java.lang.Runnable
            public final void run() {
                long j10;
                this.f34883a.run();
                zq.e eVar = this.f34884b;
                if (!eVar.a()) {
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    c cVar = c.this;
                    long a10 = cVar.a(timeUnit);
                    long j11 = o.f34876b;
                    long j12 = a10 + j11;
                    long j13 = this.f34887e;
                    long j14 = this.f34885c;
                    if (j12 >= j13 && a10 < j13 + j14 + j11) {
                        long j15 = this.f34888f;
                        long j16 = this.f34886d + 1;
                        this.f34886d = j16;
                        j10 = (j16 * j14) + j15;
                    } else {
                        j10 = a10 + j14;
                        long j17 = this.f34886d + 1;
                        this.f34886d = j17;
                        this.f34888f = j10 - (j14 * j17);
                    }
                    this.f34887e = a10;
                    xq.b c10 = cVar.c(this, j10 - a10, timeUnit);
                    eVar.getClass();
                    zq.b.replace(eVar, c10);
                }
            }
        }

        public final long a(TimeUnit timeUnit) {
            if (!o.f34875a) {
                return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
            }
            return timeUnit.convert(System.nanoTime(), TimeUnit.NANOSECONDS);
        }

        public xq.b b(Runnable runnable) {
            return c(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public abstract xq.b c(Runnable runnable, long j10, TimeUnit timeUnit);

        public final xq.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            zq.e eVar = new zq.e();
            zq.e eVar2 = new zq.e(eVar);
            Objects.requireNonNull(runnable, "run is null");
            long nanos = timeUnit.toNanos(j11);
            long a10 = a(TimeUnit.NANOSECONDS);
            xq.b c10 = c(new a(timeUnit.toNanos(j10) + a10, runnable, a10, eVar2, nanos), j10, timeUnit);
            if (c10 == zq.c.INSTANCE) {
                return c10;
            }
            zq.b.replace(eVar, c10);
            return eVar2;
        }
    }

    static {
        long nanos;
        long longValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            nanos = TimeUnit.SECONDS.toNanos(longValue);
        } else if ("milliseconds".equalsIgnoreCase(property)) {
            nanos = TimeUnit.MILLISECONDS.toNanos(longValue);
        } else {
            nanos = TimeUnit.MINUTES.toNanos(longValue);
        }
        f34876b = nanos;
    }

    public abstract c a();

    public xq.b b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        c a10 = a();
        Objects.requireNonNull(runnable, "run is null");
        a aVar = new a(runnable, a10);
        a10.c(aVar, j10, timeUnit);
        return aVar;
    }

    public xq.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        c a10 = a();
        Objects.requireNonNull(runnable, "run is null");
        b bVar = new b(runnable, a10);
        xq.b d5 = a10.d(bVar, j10, j11, timeUnit);
        if (d5 == zq.c.INSTANCE) {
            return d5;
        }
        return bVar;
    }
}
