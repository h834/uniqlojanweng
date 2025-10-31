package qq;

import bq.p;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: TrampolineScheduler.java */
/* loaded from: classes2.dex */
public final class j extends p {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f28862a = 0;

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f28863a;

        /* renamed from: b, reason: collision with root package name */
        public final c f28864b;

        /* renamed from: c, reason: collision with root package name */
        public final long f28865c;

        public a(Runnable runnable, c cVar, long j10) {
            this.f28863a = runnable;
            this.f28864b = cVar;
            this.f28865c = j10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.f28864b.f28873d) {
                c cVar = this.f28864b;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                cVar.getClass();
                long convert = timeUnit.convert(System.currentTimeMillis(), timeUnit);
                long j10 = this.f28865c;
                if (j10 > convert) {
                    try {
                        Thread.sleep(j10 - convert);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        uq.a.b(e10);
                        return;
                    }
                }
                if (!this.f28864b.f28873d) {
                    this.f28863a.run();
                }
            }
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b implements Comparable<b> {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f28866a;

        /* renamed from: b, reason: collision with root package name */
        public final long f28867b;

        /* renamed from: c, reason: collision with root package name */
        public final int f28868c;

        /* renamed from: d, reason: collision with root package name */
        public volatile boolean f28869d;

        public b(Runnable runnable, Long l10, int i10) {
            this.f28866a = runnable;
            this.f28867b = l10.longValue();
            this.f28868c = i10;
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            int i10;
            b bVar2 = bVar;
            long j10 = bVar2.f28867b;
            long j11 = this.f28867b;
            int i11 = 1;
            if (j11 < j10) {
                i10 = -1;
            } else if (j11 > j10) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            if (i10 == 0) {
                int i12 = this.f28868c;
                int i13 = bVar2.f28868c;
                if (i12 < i13) {
                    i11 = -1;
                } else if (i12 <= i13) {
                    i11 = 0;
                }
                return i11;
            }
            return i10;
        }
    }

    /* compiled from: TrampolineScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends p.b {

        /* renamed from: a, reason: collision with root package name */
        public final PriorityBlockingQueue<b> f28870a = new PriorityBlockingQueue<>();

        /* renamed from: b, reason: collision with root package name */
        public final AtomicInteger f28871b = new AtomicInteger();

        /* renamed from: c, reason: collision with root package name */
        public final AtomicInteger f28872c = new AtomicInteger();

        /* renamed from: d, reason: collision with root package name */
        public volatile boolean f28873d;

        /* compiled from: TrampolineScheduler.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final b f28874a;

            public a(b bVar) {
                this.f28874a = bVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f28874a.f28869d = true;
                c.this.f28870a.remove(this.f28874a);
            }
        }

        @Override // bq.p.b
        public final dq.b a(Runnable runnable, TimeUnit timeUnit) {
            TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
            long millis = timeUnit.toMillis(0L) + timeUnit2.convert(System.currentTimeMillis(), timeUnit2);
            return c(new a(runnable, this, millis), millis);
        }

        @Override // bq.p.b
        public final void b(Runnable runnable) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c(runnable, timeUnit.convert(System.currentTimeMillis(), timeUnit));
        }

        public final dq.b c(Runnable runnable, long j10) {
            if (this.f28873d) {
                return gq.c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f28872c.incrementAndGet());
            this.f28870a.add(bVar);
            if (this.f28871b.getAndIncrement() == 0) {
                int i10 = 1;
                while (!this.f28873d) {
                    b poll = this.f28870a.poll();
                    if (poll == null) {
                        i10 = this.f28871b.addAndGet(-i10);
                        if (i10 == 0) {
                            return gq.c.INSTANCE;
                        }
                    } else if (!poll.f28869d) {
                        poll.f28866a.run();
                    }
                }
                this.f28870a.clear();
                return gq.c.INSTANCE;
            }
            return new dq.c(new a(bVar));
        }

        @Override // dq.b
        public final void dispose() {
            this.f28873d = true;
        }
    }

    static {
        new j();
    }

    @Override // bq.p
    public final p.b a() {
        return new c();
    }

    @Override // bq.p
    public final dq.b b(Runnable runnable) {
        uq.a.c(runnable);
        runnable.run();
        return gq.c.INSTANCE;
    }

    @Override // bq.p
    public final dq.b c(Runnable runnable, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(0L);
            uq.a.c(runnable);
            runnable.run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            uq.a.b(e10);
        }
        return gq.c.INSTANCE;
    }
}
