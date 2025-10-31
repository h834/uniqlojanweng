package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableSampleTimed.java */
/* loaded from: classes2.dex */
public final class n0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16388b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f16389c;

    /* renamed from: d, reason: collision with root package name */
    public final wq.o f16390d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16391e;

    /* compiled from: ObservableSampleTimed.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends c<T> {

        /* renamed from: i, reason: collision with root package name */
        public final AtomicInteger f16392i;

        public a(qr.a aVar, long j10, TimeUnit timeUnit, wq.o oVar) {
            super(aVar, j10, timeUnit, oVar);
            this.f16392i = new AtomicInteger(1);
        }

        @Override // hr.n0.c
        public final void d() {
            e();
            if (this.f16392i.decrementAndGet() == 0) {
                this.f16393a.a();
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            AtomicInteger atomicInteger = this.f16392i;
            if (atomicInteger.incrementAndGet() == 2) {
                e();
                if (atomicInteger.decrementAndGet() == 0) {
                    this.f16393a.a();
                }
            }
        }
    }

    /* compiled from: ObservableSampleTimed.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends c<T> {
        public b(qr.a aVar, long j10, TimeUnit timeUnit, wq.o oVar) {
            super(aVar, j10, timeUnit, oVar);
        }

        @Override // hr.n0.c
        public final void d() {
            this.f16393a.a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            e();
        }
    }

    /* compiled from: ObservableSampleTimed.java */
    /* loaded from: classes2.dex */
    public static abstract class c<T> extends AtomicReference<T> implements wq.n<T>, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16393a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16394b;

        /* renamed from: c, reason: collision with root package name */
        public final TimeUnit f16395c;

        /* renamed from: d, reason: collision with root package name */
        public final wq.o f16396d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicReference<xq.b> f16397e = new AtomicReference<>();

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16398f;

        public c(qr.a aVar, long j10, TimeUnit timeUnit, wq.o oVar) {
            this.f16393a = aVar;
            this.f16394b = j10;
            this.f16395c = timeUnit;
            this.f16396d = oVar;
        }

        @Override // wq.n
        public final void a() {
            zq.b.dispose(this.f16397e);
            d();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16398f, bVar)) {
                this.f16398f = bVar;
                this.f16393a.b(this);
                wq.o oVar = this.f16396d;
                long j10 = this.f16394b;
                zq.b.replace(this.f16397e, oVar.d(this, j10, j10, this.f16395c));
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            lazySet(t7);
        }

        public abstract void d();

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this.f16397e);
            this.f16398f.dispose();
        }

        public final void e() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f16393a.c(andSet);
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            zq.b.dispose(this.f16397e);
            this.f16393a.onError(th2);
        }
    }

    public n0(tr.a aVar, TimeUnit timeUnit, kr.b bVar) {
        super(aVar);
        this.f16388b = 400L;
        this.f16389c = timeUnit;
        this.f16390d = bVar;
        this.f16391e = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        qr.a aVar = new qr.a(nVar);
        boolean z10 = this.f16391e;
        wq.m<T> mVar = this.f16145a;
        if (z10) {
            mVar.d(new a(aVar, this.f16388b, this.f16389c, this.f16390d));
        } else {
            mVar.d(new b(aVar, this.f16388b, this.f16389c, this.f16390d));
        }
    }
}
