package hr;

import ar.a;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableConcatMap.java */
/* loaded from: classes2.dex */
public final class g<T, U> extends hr.a<T, U> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.m<? extends U>> f16249b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16250c;

    /* renamed from: d, reason: collision with root package name */
    public final nr.d f16251d;

    /* compiled from: ObservableConcatMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicInteger implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16252a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.m<? extends R>> f16253b;

        /* renamed from: c, reason: collision with root package name */
        public final int f16254c;

        /* renamed from: d, reason: collision with root package name */
        public final nr.c f16255d = new nr.c();

        /* renamed from: e, reason: collision with root package name */
        public final C0222a<R> f16256e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f16257f;

        /* renamed from: i, reason: collision with root package name */
        public br.f<T> f16258i;

        /* renamed from: p, reason: collision with root package name */
        public xq.b f16259p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f16260q;

        /* renamed from: r, reason: collision with root package name */
        public volatile boolean f16261r;

        /* renamed from: s, reason: collision with root package name */
        public volatile boolean f16262s;

        /* renamed from: t, reason: collision with root package name */
        public int f16263t;

        /* compiled from: ObservableConcatMap.java */
        /* renamed from: hr.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0222a<R> extends AtomicReference<xq.b> implements wq.n<R> {

            /* renamed from: a, reason: collision with root package name */
            public final wq.n<? super R> f16264a;

            /* renamed from: b, reason: collision with root package name */
            public final a<?, R> f16265b;

            public C0222a(wq.n<? super R> nVar, a<?, R> aVar) {
                this.f16264a = nVar;
                this.f16265b = aVar;
            }

            @Override // wq.n
            public final void a() {
                a<?, R> aVar = this.f16265b;
                aVar.f16260q = false;
                aVar.d();
            }

            @Override // wq.n
            public final void b(xq.b bVar) {
                zq.b.replace(this, bVar);
            }

            @Override // wq.n
            public final void c(R r10) {
                this.f16264a.c(r10);
            }

            @Override // wq.n
            public final void onError(Throwable th2) {
                a<?, R> aVar = this.f16265b;
                if (aVar.f16255d.c(th2)) {
                    if (!aVar.f16257f) {
                        aVar.f16259p.dispose();
                    }
                    aVar.f16260q = false;
                    aVar.d();
                }
            }
        }

        public a(wq.n<? super R> nVar, yq.j<? super T, ? extends wq.m<? extends R>> jVar, int i10, boolean z10) {
            this.f16252a = nVar;
            this.f16253b = jVar;
            this.f16254c = i10;
            this.f16257f = z10;
            this.f16256e = new C0222a<>(nVar, this);
        }

        @Override // wq.n
        public final void a() {
            this.f16261r = true;
            d();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16259p, bVar)) {
                this.f16259p = bVar;
                if (bVar instanceof br.b) {
                    br.b bVar2 = (br.b) bVar;
                    int requestFusion = bVar2.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f16263t = requestFusion;
                        this.f16258i = bVar2;
                        this.f16261r = true;
                        this.f16252a.b(this);
                        d();
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f16263t = requestFusion;
                        this.f16258i = bVar2;
                        this.f16252a.b(this);
                        return;
                    }
                }
                this.f16258i = new jr.c(this.f16254c);
                this.f16252a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16263t == 0) {
                this.f16258i.offer(t7);
            }
            d();
        }

        public final void d() {
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            wq.n<? super R> nVar = this.f16252a;
            br.f<T> fVar = this.f16258i;
            nr.c cVar = this.f16255d;
            while (true) {
                if (!this.f16260q) {
                    if (this.f16262s) {
                        fVar.clear();
                        return;
                    }
                    if (!this.f16257f && ((Throwable) cVar.get()) != null) {
                        fVar.clear();
                        this.f16262s = true;
                        cVar.g(nVar);
                        return;
                    }
                    boolean z11 = this.f16261r;
                    try {
                        T poll = fVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z11 && z10) {
                            this.f16262s = true;
                            cVar.g(nVar);
                            return;
                        }
                        if (!z10) {
                            try {
                                wq.m<? extends R> apply = this.f16253b.apply(poll);
                                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                                wq.m<? extends R> mVar = apply;
                                if (mVar instanceof yq.l) {
                                    try {
                                        a0.f fVar2 = (Object) ((yq.l) mVar).get();
                                        if (fVar2 != null && !this.f16262s) {
                                            nVar.c(fVar2);
                                        }
                                    } catch (Throwable th2) {
                                        fe.b.o(th2);
                                        cVar.c(th2);
                                    }
                                } else {
                                    this.f16260q = true;
                                    mVar.d(this.f16256e);
                                }
                            } catch (Throwable th3) {
                                fe.b.o(th3);
                                this.f16262s = true;
                                this.f16259p.dispose();
                                fVar.clear();
                                cVar.c(th3);
                                cVar.g(nVar);
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        fe.b.o(th4);
                        this.f16262s = true;
                        this.f16259p.dispose();
                        cVar.c(th4);
                        cVar.g(nVar);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16262s = true;
            this.f16259p.dispose();
            C0222a<R> c0222a = this.f16256e;
            c0222a.getClass();
            zq.b.dispose(c0222a);
            this.f16255d.d();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16255d.c(th2)) {
                this.f16261r = true;
                d();
            }
        }
    }

    /* compiled from: ObservableConcatMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U> extends AtomicInteger implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super U> f16266a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.m<? extends U>> f16267b;

        /* renamed from: c, reason: collision with root package name */
        public final a<U> f16268c;

        /* renamed from: d, reason: collision with root package name */
        public final int f16269d;

        /* renamed from: e, reason: collision with root package name */
        public br.f<T> f16270e;

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16271f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f16272i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f16273p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f16274q;

        /* renamed from: r, reason: collision with root package name */
        public int f16275r;

        /* compiled from: ObservableConcatMap.java */
        /* loaded from: classes2.dex */
        public static final class a<U> extends AtomicReference<xq.b> implements wq.n<U> {

            /* renamed from: a, reason: collision with root package name */
            public final wq.n<? super U> f16276a;

            /* renamed from: b, reason: collision with root package name */
            public final b<?, ?> f16277b;

            public a(qr.a aVar, b bVar) {
                this.f16276a = aVar;
                this.f16277b = bVar;
            }

            @Override // wq.n
            public final void a() {
                b<?, ?> bVar = this.f16277b;
                bVar.f16272i = false;
                bVar.d();
            }

            @Override // wq.n
            public final void b(xq.b bVar) {
                zq.b.replace(this, bVar);
            }

            @Override // wq.n
            public final void c(U u) {
                this.f16276a.c(u);
            }

            @Override // wq.n
            public final void onError(Throwable th2) {
                this.f16277b.dispose();
                this.f16276a.onError(th2);
            }
        }

        public b(qr.a aVar, yq.j jVar, int i10) {
            this.f16266a = aVar;
            this.f16267b = jVar;
            this.f16269d = i10;
            this.f16268c = new a<>(aVar, this);
        }

        @Override // wq.n
        public final void a() {
            if (this.f16274q) {
                return;
            }
            this.f16274q = true;
            d();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16271f, bVar)) {
                this.f16271f = bVar;
                if (bVar instanceof br.b) {
                    br.b bVar2 = (br.b) bVar;
                    int requestFusion = bVar2.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f16275r = requestFusion;
                        this.f16270e = bVar2;
                        this.f16274q = true;
                        this.f16266a.b(this);
                        d();
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f16275r = requestFusion;
                        this.f16270e = bVar2;
                        this.f16266a.b(this);
                        return;
                    }
                }
                this.f16270e = new jr.c(this.f16269d);
                this.f16266a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16274q) {
                return;
            }
            if (this.f16275r == 0) {
                this.f16270e.offer(t7);
            }
            d();
        }

        public final void d() {
            boolean z10;
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f16273p) {
                if (!this.f16272i) {
                    boolean z11 = this.f16274q;
                    try {
                        T poll = this.f16270e.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z11 && z10) {
                            this.f16273p = true;
                            this.f16266a.a();
                            return;
                        }
                        if (!z10) {
                            try {
                                wq.m<? extends U> apply = this.f16267b.apply(poll);
                                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                                wq.m<? extends U> mVar = apply;
                                this.f16272i = true;
                                mVar.d(this.f16268c);
                            } catch (Throwable th2) {
                                fe.b.o(th2);
                                dispose();
                                this.f16270e.clear();
                                this.f16266a.onError(th2);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        fe.b.o(th3);
                        dispose();
                        this.f16270e.clear();
                        this.f16266a.onError(th3);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f16270e.clear();
        }

        @Override // xq.b
        public final void dispose() {
            this.f16273p = true;
            a<U> aVar = this.f16268c;
            aVar.getClass();
            zq.b.dispose(aVar);
            this.f16271f.dispose();
            if (getAndIncrement() == 0) {
                this.f16270e.clear();
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16274q) {
                rr.a.a(th2);
                return;
            }
            this.f16274q = true;
            dispose();
            this.f16266a.onError(th2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(wq.j jVar, int i10, nr.d dVar) {
        super(jVar);
        a.k kVar = ar.a.f6226a;
        this.f16249b = kVar;
        this.f16251d = dVar;
        this.f16250c = Math.max(8, i10);
    }

    @Override // wq.j
    public final void w(wq.n<? super U> nVar) {
        boolean z10;
        wq.m<T> mVar = this.f16145a;
        yq.j<? super T, ? extends wq.m<? extends U>> jVar = this.f16249b;
        if (o0.a(mVar, nVar, jVar)) {
            return;
        }
        nr.d dVar = nr.d.IMMEDIATE;
        int i10 = this.f16250c;
        nr.d dVar2 = this.f16251d;
        if (dVar2 == dVar) {
            mVar.d(new b(new qr.a(nVar), jVar, i10));
            return;
        }
        if (dVar2 == nr.d.END) {
            z10 = true;
        } else {
            z10 = false;
        }
        mVar.d(new a(nVar, jVar, i10, z10));
    }
}
