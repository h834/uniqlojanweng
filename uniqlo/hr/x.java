package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMapSingle.java */
/* loaded from: classes2.dex */
public final class x<T, R> extends hr.a<T, R> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.t<? extends R>> f16539b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16540c;

    /* compiled from: ObservableFlatMapSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicInteger implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16541a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f16542b;

        /* renamed from: f, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.t<? extends R>> f16546f;

        /* renamed from: p, reason: collision with root package name */
        public xq.b f16548p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f16549q;

        /* renamed from: c, reason: collision with root package name */
        public final xq.a f16543c = new xq.a();

        /* renamed from: e, reason: collision with root package name */
        public final nr.c f16545e = new nr.c();

        /* renamed from: d, reason: collision with root package name */
        public final AtomicInteger f16544d = new AtomicInteger(1);

        /* renamed from: i, reason: collision with root package name */
        public final AtomicReference<jr.c<R>> f16547i = new AtomicReference<>();

        /* compiled from: ObservableFlatMapSingle.java */
        /* renamed from: hr.x$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0227a extends AtomicReference<xq.b> implements wq.r<R>, xq.b {
            public C0227a() {
            }

            @Override // wq.r
            public final void b(xq.b bVar) {
                zq.b.setOnce(this, bVar);
            }

            @Override // xq.b
            public final void dispose() {
                zq.b.dispose(this);
            }

            @Override // wq.r
            public final void onError(Throwable th2) {
                a aVar = a.this;
                xq.a aVar2 = aVar.f16543c;
                aVar2.a(this);
                if (aVar.f16545e.c(th2)) {
                    if (!aVar.f16542b) {
                        aVar.f16548p.dispose();
                        aVar2.dispose();
                    }
                    aVar.f16544d.decrementAndGet();
                    if (aVar.getAndIncrement() == 0) {
                        aVar.d();
                    }
                }
            }

            @Override // wq.r
            public final void onSuccess(R r10) {
                a aVar = a.this;
                aVar.f16543c.a(this);
                boolean z10 = false;
                if (aVar.get() == 0 && aVar.compareAndSet(0, 1)) {
                    aVar.f16541a.c(r10);
                    if (aVar.f16544d.decrementAndGet() == 0) {
                        z10 = true;
                    }
                    jr.c<R> cVar = aVar.f16547i.get();
                    if (z10 && (cVar == null || cVar.isEmpty())) {
                        aVar.f16545e.g(aVar.f16541a);
                        return;
                    } else if (aVar.decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    AtomicReference<jr.c<R>> atomicReference = aVar.f16547i;
                    jr.c<R> cVar2 = atomicReference.get();
                    if (cVar2 == null) {
                        cVar2 = new jr.c<>(wq.e.f34873a);
                        while (true) {
                            if (atomicReference.compareAndSet(null, cVar2)) {
                                z10 = true;
                                break;
                            } else if (atomicReference.get() != null) {
                                break;
                            }
                        }
                        if (!z10) {
                            cVar2 = atomicReference.get();
                        }
                    }
                    jr.c<R> cVar3 = cVar2;
                    synchronized (cVar3) {
                        cVar3.offer(r10);
                    }
                    aVar.f16544d.decrementAndGet();
                    if (aVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                aVar.d();
            }
        }

        public a(wq.n<? super R> nVar, yq.j<? super T, ? extends wq.t<? extends R>> jVar, boolean z10) {
            this.f16541a = nVar;
            this.f16546f = jVar;
            this.f16542b = z10;
        }

        @Override // wq.n
        public final void a() {
            this.f16544d.decrementAndGet();
            if (getAndIncrement() == 0) {
                d();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16548p, bVar)) {
                this.f16548p = bVar;
                this.f16541a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            try {
                wq.t<? extends R> apply = this.f16546f.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null SingleSource");
                wq.t<? extends R> tVar = apply;
                this.f16544d.getAndIncrement();
                C0227a c0227a = new C0227a();
                if (!this.f16549q && this.f16543c.b(c0227a)) {
                    tVar.c(c0227a);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16548p.dispose();
                onError(th2);
            }
        }

        public final void d() {
            boolean z10;
            a0.g gVar;
            wq.n<? super R> nVar = this.f16541a;
            AtomicInteger atomicInteger = this.f16544d;
            AtomicReference<jr.c<R>> atomicReference = this.f16547i;
            int i10 = 1;
            while (!this.f16549q) {
                if (!this.f16542b && ((Throwable) this.f16545e.get()) != null) {
                    jr.c<R> cVar = this.f16547i.get();
                    if (cVar != null) {
                        cVar.clear();
                    }
                    this.f16545e.g(nVar);
                    return;
                }
                boolean z11 = false;
                if (atomicInteger.get() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                jr.c<R> cVar2 = atomicReference.get();
                if (cVar2 != null) {
                    gVar = cVar2.poll();
                } else {
                    gVar = null;
                }
                if (gVar == null) {
                    z11 = true;
                }
                if (z10 && z11) {
                    this.f16545e.g(this.f16541a);
                    return;
                } else if (z11) {
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    nVar.c(gVar);
                }
            }
            jr.c<R> cVar3 = this.f16547i.get();
            if (cVar3 != null) {
                cVar3.clear();
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16549q = true;
            this.f16548p.dispose();
            this.f16543c.dispose();
            this.f16545e.d();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16544d.decrementAndGet();
            if (this.f16545e.c(th2)) {
                if (!this.f16542b) {
                    this.f16543c.dispose();
                }
                if (getAndIncrement() == 0) {
                    d();
                }
            }
        }
    }

    public x(wq.m mVar, yq.j jVar) {
        super(mVar);
        this.f16539b = jVar;
        this.f16540c = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        this.f16145a.d(new a(nVar, this.f16539b, this.f16540c));
    }
}
