package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ObservableThrottleLatest.java */
/* loaded from: classes2.dex */
public final class x0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16551b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f16552c;

    /* renamed from: d, reason: collision with root package name */
    public final wq.o f16553d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16554e;

    /* compiled from: ObservableThrottleLatest.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicInteger implements wq.n<T>, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16555a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16556b;

        /* renamed from: c, reason: collision with root package name */
        public final TimeUnit f16557c;

        /* renamed from: d, reason: collision with root package name */
        public final o.c f16558d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f16559e;

        /* renamed from: f, reason: collision with root package name */
        public final AtomicReference<T> f16560f = new AtomicReference<>();

        /* renamed from: i, reason: collision with root package name */
        public xq.b f16561i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f16562p;

        /* renamed from: q, reason: collision with root package name */
        public Throwable f16563q;

        /* renamed from: r, reason: collision with root package name */
        public volatile boolean f16564r;

        /* renamed from: s, reason: collision with root package name */
        public volatile boolean f16565s;

        /* renamed from: t, reason: collision with root package name */
        public boolean f16566t;

        public a(wq.n<? super T> nVar, long j10, TimeUnit timeUnit, o.c cVar, boolean z10) {
            this.f16555a = nVar;
            this.f16556b = j10;
            this.f16557c = timeUnit;
            this.f16558d = cVar;
            this.f16559e = z10;
        }

        @Override // wq.n
        public final void a() {
            this.f16562p = true;
            d();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16561i, bVar)) {
                this.f16561i = bVar;
                this.f16555a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16560f.set(t7);
            d();
        }

        public final void d() {
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<T> atomicReference = this.f16560f;
            wq.n<? super T> nVar = this.f16555a;
            int i10 = 1;
            while (!this.f16564r) {
                boolean z11 = this.f16562p;
                if (z11 && this.f16563q != null) {
                    atomicReference.lazySet(null);
                    nVar.onError(this.f16563q);
                    this.f16558d.dispose();
                    return;
                }
                if (atomicReference.get() == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z11) {
                    T andSet = atomicReference.getAndSet(null);
                    if (!z10 && this.f16559e) {
                        nVar.c(andSet);
                    }
                    nVar.a();
                    this.f16558d.dispose();
                    return;
                }
                if (z10) {
                    if (this.f16565s) {
                        this.f16566t = false;
                        this.f16565s = false;
                    }
                } else if (!this.f16566t || this.f16565s) {
                    nVar.c(atomicReference.getAndSet(null));
                    this.f16565s = false;
                    this.f16566t = true;
                    this.f16558d.c(this, this.f16556b, this.f16557c);
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16564r = true;
            this.f16561i.dispose();
            this.f16558d.dispose();
            if (getAndIncrement() == 0) {
                this.f16560f.lazySet(null);
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16563q = th2;
            this.f16562p = true;
            d();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16565s = true;
            d();
        }
    }

    public x0(l lVar, TimeUnit timeUnit, kr.b bVar) {
        super(lVar);
        this.f16551b = 1000L;
        this.f16552c = timeUnit;
        this.f16553d = bVar;
        this.f16554e = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16551b, this.f16552c, this.f16553d.a(), this.f16554e));
    }
}
