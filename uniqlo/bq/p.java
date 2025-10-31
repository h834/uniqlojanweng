package bq;

import java.util.concurrent.TimeUnit;

/* compiled from: Scheduler.java */
/* loaded from: classes2.dex */
public abstract class p {

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static final class a implements dq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final Runnable f6945a;

        /* renamed from: b, reason: collision with root package name */
        public final b f6946b;

        /* renamed from: c, reason: collision with root package name */
        public Thread f6947c;

        public a(Runnable runnable, b bVar) {
            this.f6945a = runnable;
            this.f6946b = bVar;
        }

        @Override // dq.b
        public final void dispose() {
            if (this.f6947c == Thread.currentThread()) {
                b bVar = this.f6946b;
                if (bVar instanceof qq.d) {
                    qq.d dVar = (qq.d) bVar;
                    if (!dVar.f28840b) {
                        dVar.f28840b = true;
                        dVar.f28839a.shutdown();
                        return;
                    }
                    return;
                }
            }
            this.f6946b.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f6947c = Thread.currentThread();
            try {
                this.f6945a.run();
            } finally {
                dispose();
                this.f6947c = null;
            }
        }
    }

    /* compiled from: Scheduler.java */
    /* loaded from: classes2.dex */
    public static abstract class b implements dq.b {
        public abstract dq.b a(Runnable runnable, TimeUnit timeUnit);

        public void b(Runnable runnable) {
            a(runnable, TimeUnit.NANOSECONDS);
        }
    }

    static {
        TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15L).longValue());
    }

    public abstract b a();

    public dq.b b(Runnable runnable) {
        return c(runnable, TimeUnit.NANOSECONDS);
    }

    public dq.b c(Runnable runnable, TimeUnit timeUnit) {
        b a10 = a();
        uq.a.c(runnable);
        a aVar = new a(runnable, a10);
        a10.a(aVar, timeUnit);
        return aVar;
    }
}
