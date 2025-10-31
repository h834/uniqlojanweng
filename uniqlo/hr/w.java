package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMapMaybe.java */
/* loaded from: classes2.dex */
public final class w<T, R> extends hr.a<T, R> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.i<? extends R>> f16518b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16519c;

    /* compiled from: ObservableFlatMapMaybe.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicInteger implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16520a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f16521b;

        /* renamed from: f, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.i<? extends R>> f16525f;

        /* renamed from: p, reason: collision with root package name */
        public xq.b f16527p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f16528q;

        /* renamed from: c, reason: collision with root package name */
        public final xq.a f16522c = new xq.a();

        /* renamed from: e, reason: collision with root package name */
        public final nr.c f16524e = new nr.c();

        /* renamed from: d, reason: collision with root package name */
        public final AtomicInteger f16523d = new AtomicInteger(1);

        /* renamed from: i, reason: collision with root package name */
        public final AtomicReference<jr.c<R>> f16526i = new AtomicReference<>();

        /* compiled from: ObservableFlatMapMaybe.java */
        /* renamed from: hr.w$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0226a extends AtomicReference<xq.b> implements wq.h<R>, xq.b {
            public C0226a() {
            }

            @Override // wq.h
            public final void a() {
                a aVar = a.this;
                aVar.f16522c.a(this);
                int i10 = aVar.get();
                AtomicInteger atomicInteger = aVar.f16523d;
                if (i10 == 0) {
                    boolean z10 = false;
                    if (aVar.compareAndSet(0, 1)) {
                        if (atomicInteger.decrementAndGet() == 0) {
                            z10 = true;
                        }
                        jr.c<R> cVar = aVar.f16526i.get();
                        if (z10 && (cVar == null || cVar.isEmpty())) {
                            aVar.f16524e.g(aVar.f16520a);
                            return;
                        } else {
                            if (aVar.decrementAndGet() != 0) {
                                aVar.d();
                                return;
                            }
                            return;
                        }
                    }
                }
                atomicInteger.decrementAndGet();
                if (aVar.getAndIncrement() == 0) {
                    aVar.d();
                }
            }

            @Override // wq.h
            public final void b(xq.b bVar) {
                zq.b.setOnce(this, bVar);
            }

            @Override // xq.b
            public final void dispose() {
                zq.b.dispose(this);
            }

            @Override // wq.h
            public final void onError(Throwable th2) {
                a aVar = a.this;
                xq.a aVar2 = aVar.f16522c;
                aVar2.a(this);
                if (aVar.f16524e.c(th2)) {
                    if (!aVar.f16521b) {
                        aVar.f16527p.dispose();
                        aVar2.dispose();
                    }
                    aVar.f16523d.decrementAndGet();
                    if (aVar.getAndIncrement() == 0) {
                        aVar.d();
                    }
                }
            }

            @Override // wq.h
            public final void onSuccess(R r10) {
                a aVar = a.this;
                aVar.f16522c.a(this);
                boolean z10 = false;
                if (aVar.get() == 0 && aVar.compareAndSet(0, 1)) {
                    aVar.f16520a.c(r10);
                    if (aVar.f16523d.decrementAndGet() == 0) {
                        z10 = true;
                    }
                    jr.c<R> cVar = aVar.f16526i.get();
                    if (z10 && (cVar == null || cVar.isEmpty())) {
                        aVar.f16524e.g(aVar.f16520a);
                        return;
                    } else if (aVar.decrementAndGet() == 0) {
                        return;
                    }
                } else {
                    AtomicReference<jr.c<R>> atomicReference = aVar.f16526i;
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
                    aVar.f16523d.decrementAndGet();
                    if (aVar.getAndIncrement() != 0) {
                        return;
                    }
                }
                aVar.d();
            }
        }

        public a(wq.n<? super R> nVar, yq.j<? super T, ? extends wq.i<? extends R>> jVar, boolean z10) {
            this.f16520a = nVar;
            this.f16525f = jVar;
            this.f16521b = z10;
        }

        @Override // wq.n
        public final void a() {
            this.f16523d.decrementAndGet();
            if (getAndIncrement() == 0) {
                d();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16527p, bVar)) {
                this.f16527p = bVar;
                this.f16520a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            try {
                wq.i<? extends R> apply = this.f16525f.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null MaybeSource");
                wq.i<? extends R> iVar = apply;
                this.f16523d.getAndIncrement();
                C0226a c0226a = new C0226a();
                if (!this.f16528q && this.f16522c.b(c0226a)) {
                    iVar.b(c0226a);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16527p.dispose();
                onError(th2);
            }
        }

        public final void d() {
            boolean z10;
            a0.g gVar;
            wq.n<? super R> nVar = this.f16520a;
            AtomicInteger atomicInteger = this.f16523d;
            AtomicReference<jr.c<R>> atomicReference = this.f16526i;
            int i10 = 1;
            while (!this.f16528q) {
                if (!this.f16521b && ((Throwable) this.f16524e.get()) != null) {
                    jr.c<R> cVar = this.f16526i.get();
                    if (cVar != null) {
                        cVar.clear();
                    }
                    this.f16524e.g(nVar);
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
                    this.f16524e.g(nVar);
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
            jr.c<R> cVar3 = this.f16526i.get();
            if (cVar3 != null) {
                cVar3.clear();
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16528q = true;
            this.f16527p.dispose();
            this.f16522c.dispose();
            this.f16524e.d();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16523d.decrementAndGet();
            if (this.f16524e.c(th2)) {
                if (!this.f16521b) {
                    this.f16522c.dispose();
                }
                if (getAndIncrement() == 0) {
                    d();
                }
            }
        }
    }

    public w(wq.j jVar, wj.k kVar) {
        super(jVar);
        this.f16518b = kVar;
        this.f16519c = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        this.f16145a.d(new a(nVar, this.f16518b, this.f16519c));
    }
}
