package kr;

import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import wq.o;

/* compiled from: TrampolineScheduler.java */
/* loaded from: classes2.dex */
public final class o extends wq.o {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f21970c = 0;

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f21971a;

        /* renamed from: b, reason: collision with root package name */
        public final c f21972b;

        /* renamed from: c, reason: collision with root package name */
        public final long f21973c;

        public a(Runnable runnable, c cVar, long j10) {
            this.f21971a = runnable;
            this.f21972b = cVar;
            this.f21973c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f21972b.f21981d) {
                long a10 = this.f21972b.a(TimeUnit.MILLISECONDS);
                long j10 = this.f21973c;
                if (j10 > a10) {
                    try {
                        Thread.sleep(j10 - a10);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        rr.a.a(e10);
                        return;
                    }
                }
                if (!this.f21972b.f21981d) {
                    this.f21971a.run();
                }
            }
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f21974a;

        /* renamed from: b, reason: collision with root package name */
        public final long f21975b;

        /* renamed from: c, reason: collision with root package name */
        public final int f21976c;

        /* renamed from: d, reason: collision with root package name */
        public volatile boolean f21977d;

        public b(Runnable runnable, Long l10, int i10) {
            this.f21974a = runnable;
            this.f21975b = l10.longValue();
            this.f21976c = i10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            int compare = Long.compare(this.f21975b, bVar2.f21975b);
            if (compare == 0) {
                return Integer.compare(this.f21976c, bVar2.f21976c);
            }
            return compare;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends o.c {

        /* renamed from: a, reason: collision with root package name */
        public final PriorityBlockingQueue<b> f21978a = new PriorityBlockingQueue<>();

        /* renamed from: b, reason: collision with root package name */
        public final AtomicInteger f21979b = new AtomicInteger();

        /* renamed from: c, reason: collision with root package name */
        public final AtomicInteger f21980c = new AtomicInteger();

        /* renamed from: d, reason: collision with root package name */
        public volatile boolean f21981d;

        /* compiled from: TrampolineScheduler.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final b f21982a;

            public a(b bVar) {
                this.f21982a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f21982a.f21977d = true;
                c.this.f21978a.remove(this.f21982a);
            }
        }

        @Override // wq.o.c
        public final xq.b b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // wq.o.c
        public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            long millis = timeUnit.toMillis(j10) + a(TimeUnit.MILLISECONDS);
            return e(new a(runnable, this, millis), millis);
        }

        @Override // xq.b
        public final void dispose() {
            this.f21981d = true;
        }

        public final xq.b e(Runnable runnable, long j10) {
            if (this.f21981d) {
                return zq.c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f21980c.incrementAndGet());
            this.f21978a.add(bVar);
            if (this.f21979b.getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f21981d) {
                    b poll = this.f21978a.poll();
                    if (poll == null) {
                        i10 = this.f21979b.addAndGet(-i10);
                        if (i10 == 0) {
                            return zq.c.INSTANCE;
                        }
                    } else if (!poll.f21977d) {
                        poll.f21974a.run();
                    }
                }
                this.f21978a.clear();
                return zq.c.INSTANCE;
            }
            return new xq.d(new a(bVar));
        }
    }

    static {
        new o();
    }

    @Override // wq.o
    public final o.c a() {
        return new c();
    }

    @Override // wq.o
    public final xq.b b(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        runnable.run();
        return zq.c.INSTANCE;
    }

    @Override // wq.o
    public final xq.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            Objects.requireNonNull(runnable, "run is null");
            runnable.run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            rr.a.a(e10);
        }
        return zq.c.INSTANCE;
    }
}
