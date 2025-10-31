package qq;

import bq.p;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ComputationScheduler.java */
/* loaded from: classes2.dex */
public final class a extends p {

    /* renamed from: b, reason: collision with root package name */
    public static final b f28807b;

    /* renamed from: c, reason: collision with root package name */
    public static final e f28808c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f28809d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f28810e;

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<b> f28811a;

    /* compiled from: ComputationScheduler.java */
    /* renamed from: qq.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0393a extends p.b {

        /* renamed from: a, reason: collision with root package name */
        public final gq.d f28812a;

        /* renamed from: b, reason: collision with root package name */
        public final dq.a f28813b;

        /* renamed from: c, reason: collision with root package name */
        public final gq.d f28814c;

        /* renamed from: d, reason: collision with root package name */
        public final c f28815d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f28816e;

        public C0393a(c cVar) {
            this.f28815d = cVar;
            gq.d dVar = new gq.d();
            this.f28812a = dVar;
            dq.a aVar = new dq.a();
            this.f28813b = aVar;
            gq.d dVar2 = new gq.d();
            this.f28814c = dVar2;
            dVar2.a(dVar);
            dVar2.a(aVar);
        }

        @Override // bq.p.b
        public final dq.b a(Runnable runnable, TimeUnit timeUnit) {
            if (this.f28816e) {
                return gq.c.INSTANCE;
            }
            return this.f28815d.c(runnable, timeUnit, this.f28813b);
        }

        @Override // bq.p.b
        public final void b(Runnable runnable) {
            if (this.f28816e) {
                gq.c cVar = gq.c.INSTANCE;
            } else {
                this.f28815d.c(runnable, TimeUnit.MILLISECONDS, this.f28812a);
            }
        }

        @Override // dq.b
        public final void dispose() {
            if (!this.f28816e) {
                this.f28816e = true;
                this.f28814c.dispose();
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f28817a;

        /* renamed from: b, reason: collision with root package name */
        public final c[] f28818b;

        /* renamed from: c, reason: collision with root package name */
        public long f28819c;

        public b(ThreadFactory threadFactory, int i10) {
            this.f28817a = i10;
            this.f28818b = new c[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                this.f28818b[i11] = new c(threadFactory);
            }
        }
    }

    /* compiled from: ComputationScheduler.java */
    /* loaded from: classes2.dex */
    public static final class c extends d {
        public c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        int intValue = Integer.getInteger("rx2.computation-threads", 0).intValue();
        if (intValue > 0 && intValue <= availableProcessors) {
            availableProcessors = intValue;
        }
        f28809d = availableProcessors;
        c cVar = new c(new e("RxComputationShutdown"));
        f28810e = cVar;
        cVar.dispose();
        e eVar = new e("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f28808c = eVar;
        b bVar = new b(eVar, 0);
        f28807b = bVar;
        for (c cVar2 : bVar.f28818b) {
            cVar2.dispose();
        }
    }

    public a() {
        int i10;
        boolean z10;
        b bVar = f28807b;
        this.f28811a = new AtomicReference<>(bVar);
        b bVar2 = new b(f28808c, f28809d);
        while (true) {
            AtomicReference<b> atomicReference = this.f28811a;
            if (atomicReference.compareAndSet(bVar, bVar2)) {
                z10 = true;
                break;
            } else if (atomicReference.get() != bVar) {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            for (c cVar : bVar2.f28818b) {
                cVar.dispose();
            }
        }
    }

    @Override // bq.p
    public final p.b a() {
        c cVar;
        b bVar = this.f28811a.get();
        int i10 = bVar.f28817a;
        if (i10 == 0) {
            cVar = f28810e;
        } else {
            long j10 = bVar.f28819c;
            bVar.f28819c = 1 + j10;
            cVar = bVar.f28818b[(int) (j10 % i10)];
        }
        return new C0393a(cVar);
    }

    @Override // bq.p
    public final dq.b c(Runnable runnable, TimeUnit timeUnit) {
        c cVar;
        b bVar = this.f28811a.get();
        int i10 = bVar.f28817a;
        if (i10 == 0) {
            cVar = f28810e;
        } else {
            long j10 = bVar.f28819c;
            bVar.f28819c = 1 + j10;
            cVar = bVar.f28818b[(int) (j10 % i10)];
        }
        cVar.getClass();
        uq.a.c(runnable);
        f fVar = new f(runnable);
        try {
            fVar.a(cVar.f28839a.submit(fVar));
            return fVar;
        } catch (RejectedExecutionException e10) {
            uq.a.b(e10);
            return gq.c.INSTANCE;
        }
    }
}
