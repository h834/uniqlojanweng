package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import zl.m2;

/* compiled from: ObservableSwitchMap.java */
/* loaded from: classes2.dex */
public final class t0<T, R> extends hr.a<T, R> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.m<? extends R>> f16468b;

    /* renamed from: c, reason: collision with root package name */
    public final int f16469c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f16470d;

    /* compiled from: ObservableSwitchMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicReference<xq.b> implements wq.n<R> {

        /* renamed from: a, reason: collision with root package name */
        public final b<T, R> f16471a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16472b;

        /* renamed from: c, reason: collision with root package name */
        public final int f16473c;

        /* renamed from: d, reason: collision with root package name */
        public volatile br.f<R> f16474d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f16475e;

        public a(b<T, R> bVar, long j10, int i10) {
            this.f16471a = bVar;
            this.f16472b = j10;
            this.f16473c = i10;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16472b == this.f16471a.f16486r) {
                this.f16475e = true;
                this.f16471a.d();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                if (bVar instanceof br.b) {
                    br.b bVar2 = (br.b) bVar;
                    int requestFusion = bVar2.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f16474d = bVar2;
                        this.f16475e = true;
                        this.f16471a.d();
                        return;
                    } else if (requestFusion == 2) {
                        this.f16474d = bVar2;
                        return;
                    }
                }
                this.f16474d = new jr.c(this.f16473c);
            }
        }

        @Override // wq.n
        public final void c(R r10) {
            if (this.f16472b == this.f16471a.f16486r) {
                if (r10 != null) {
                    this.f16474d.offer(r10);
                }
                this.f16471a.d();
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            b<T, R> bVar = this.f16471a;
            bVar.getClass();
            if (this.f16472b == bVar.f16486r && bVar.f16481e.b(th2)) {
                if (!bVar.f16480d) {
                    bVar.f16484p.dispose();
                    bVar.f16482f = true;
                }
                this.f16475e = true;
                bVar.d();
                return;
            }
            rr.a.a(th2);
        }
    }

    /* compiled from: ObservableSwitchMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, R> extends AtomicInteger implements wq.n<T>, xq.b {

        /* renamed from: s, reason: collision with root package name */
        public static final a<Object, Object> f16476s;

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16477a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.m<? extends R>> f16478b;

        /* renamed from: c, reason: collision with root package name */
        public final int f16479c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f16480d;

        /* renamed from: f, reason: collision with root package name */
        public volatile boolean f16482f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f16483i;

        /* renamed from: p, reason: collision with root package name */
        public xq.b f16484p;

        /* renamed from: r, reason: collision with root package name */
        public volatile long f16486r;

        /* renamed from: q, reason: collision with root package name */
        public final AtomicReference<a<T, R>> f16485q = new AtomicReference<>();

        /* renamed from: e, reason: collision with root package name */
        public final nr.c f16481e = new nr.c();

        static {
            a<Object, Object> aVar = new a<>(null, -1L, 1);
            f16476s = aVar;
            zq.b.dispose(aVar);
        }

        public b(wq.n<? super R> nVar, yq.j<? super T, ? extends wq.m<? extends R>> jVar, int i10, boolean z10) {
            this.f16477a = nVar;
            this.f16478b = jVar;
            this.f16479c = i10;
            this.f16480d = z10;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16482f) {
                this.f16482f = true;
                d();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16484p, bVar)) {
                this.f16484p = bVar;
                this.f16477a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            boolean z10;
            long j10 = this.f16486r + 1;
            this.f16486r = j10;
            a<T, R> aVar = this.f16485q.get();
            if (aVar != null) {
                zq.b.dispose(aVar);
            }
            try {
                wq.m<? extends R> apply = this.f16478b.apply(t7);
                Objects.requireNonNull(apply, "The ObservableSource returned is null");
                wq.m<? extends R> mVar = apply;
                a<T, R> aVar2 = new a<>(this, j10, this.f16479c);
                do {
                    a<T, R> aVar3 = this.f16485q.get();
                    if (aVar3 != f16476s) {
                        AtomicReference<a<T, R>> atomicReference = this.f16485q;
                        while (true) {
                            if (atomicReference.compareAndSet(aVar3, aVar2)) {
                                z10 = true;
                                break;
                            } else if (atomicReference.get() != aVar3) {
                                z10 = false;
                                break;
                            }
                        }
                    } else {
                        return;
                    }
                } while (!z10);
                mVar.d(aVar2);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16484p.dispose();
                onError(th2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:62:0x00d8 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x000f A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d() {
            br.f<R> fVar;
            a0.g gVar;
            boolean z10;
            boolean z11;
            if (getAndIncrement() != 0) {
                return;
            }
            wq.n<? super R> nVar = this.f16477a;
            AtomicReference<a<T, R>> atomicReference = this.f16485q;
            boolean z12 = this.f16480d;
            int i10 = 1;
            while (!this.f16483i) {
                if (this.f16482f) {
                    if (atomicReference.get() == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z12) {
                        if (z11) {
                            Throwable th2 = (Throwable) this.f16481e.get();
                            if (th2 != null) {
                                nVar.onError(th2);
                                return;
                            } else {
                                nVar.a();
                                return;
                            }
                        }
                    } else if (((Throwable) this.f16481e.get()) != null) {
                        this.f16481e.g(nVar);
                        return;
                    } else if (z11) {
                        nVar.a();
                        return;
                    }
                }
                a<T, R> aVar = atomicReference.get();
                if (aVar != null && (fVar = aVar.f16474d) != null) {
                    boolean z13 = false;
                    while (!this.f16483i) {
                        if (aVar == atomicReference.get()) {
                            if (!z12 && ((Throwable) this.f16481e.get()) != null) {
                                this.f16481e.g(nVar);
                                return;
                            }
                            boolean z14 = aVar.f16475e;
                            try {
                                gVar = fVar.poll();
                            } catch (Throwable th3) {
                                fe.b.o(th3);
                                this.f16481e.c(th3);
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                                if (!z12) {
                                    a aVar2 = (a) this.f16485q.getAndSet(f16476s);
                                    if (aVar2 != null) {
                                        zq.b.dispose(aVar2);
                                    }
                                    this.f16484p.dispose();
                                    this.f16482f = true;
                                } else {
                                    zq.b.dispose(aVar);
                                }
                                z13 = true;
                                gVar = null;
                            }
                            if (gVar == null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z14 && z10) {
                                while (!atomicReference.compareAndSet(aVar, null) && atomicReference.get() == aVar) {
                                }
                            } else if (z10) {
                                if (!z13) {
                                    continue;
                                }
                            } else {
                                nVar.c(gVar);
                            }
                        }
                        z13 = true;
                        if (!z13) {
                        }
                    }
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f16483i) {
                this.f16483i = true;
                this.f16484p.dispose();
                a aVar = (a) this.f16485q.getAndSet(f16476s);
                if (aVar != null) {
                    zq.b.dispose(aVar);
                }
                this.f16481e.d();
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            a aVar;
            if (!this.f16482f && this.f16481e.b(th2)) {
                if (!this.f16480d && (aVar = (a) this.f16485q.getAndSet(f16476s)) != null) {
                    zq.b.dispose(aVar);
                }
                this.f16482f = true;
                d();
                return;
            }
            rr.a.a(th2);
        }
    }

    public t0(wq.j jVar, m2 m2Var, int i10) {
        super(jVar);
        this.f16468b = m2Var;
        this.f16469c = i10;
        this.f16470d = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        wq.m<T> mVar = this.f16145a;
        yq.j<? super T, ? extends wq.m<? extends R>> jVar = this.f16468b;
        if (o0.a(mVar, nVar, jVar)) {
            return;
        }
        mVar.d(new b(nVar, jVar, this.f16469c, this.f16470d));
    }
}
