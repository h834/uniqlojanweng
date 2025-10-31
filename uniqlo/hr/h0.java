package hr;

import wq.o;

/* compiled from: ObservableObserveOn.java */
/* loaded from: classes2.dex */
public final class h0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final wq.o f16281b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16282c;

    /* renamed from: d, reason: collision with root package name */
    public final int f16283d;

    /* compiled from: ObservableObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends cr.b<T> implements wq.n<T>, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16284a;

        /* renamed from: b, reason: collision with root package name */
        public final o.c f16285b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f16286c;

        /* renamed from: d, reason: collision with root package name */
        public final int f16287d;

        /* renamed from: e, reason: collision with root package name */
        public br.f<T> f16288e;

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16289f;

        /* renamed from: i, reason: collision with root package name */
        public Throwable f16290i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f16291p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f16292q;

        /* renamed from: r, reason: collision with root package name */
        public int f16293r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f16294s;

        public a(wq.n<? super T> nVar, o.c cVar, boolean z10, int i10) {
            this.f16284a = nVar;
            this.f16285b = cVar;
            this.f16286c = z10;
            this.f16287d = i10;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16291p) {
                return;
            }
            this.f16291p = true;
            if (getAndIncrement() == 0) {
                this.f16285b.b(this);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16289f, bVar)) {
                this.f16289f = bVar;
                if (bVar instanceof br.b) {
                    br.b bVar2 = (br.b) bVar;
                    int requestFusion = bVar2.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f16293r = requestFusion;
                        this.f16288e = bVar2;
                        this.f16291p = true;
                        this.f16284a.b(this);
                        if (getAndIncrement() == 0) {
                            this.f16285b.b(this);
                            return;
                        }
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f16293r = requestFusion;
                        this.f16288e = bVar2;
                        this.f16284a.b(this);
                        return;
                    }
                }
                this.f16288e = new jr.c(this.f16287d);
                this.f16284a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16291p) {
                return;
            }
            if (this.f16293r != 2) {
                this.f16288e.offer(t7);
            }
            if (getAndIncrement() == 0) {
                this.f16285b.b(this);
            }
        }

        @Override // br.f
        public final void clear() {
            this.f16288e.clear();
        }

        public final boolean d(boolean z10, boolean z11, wq.n<? super T> nVar) {
            if (this.f16292q) {
                this.f16288e.clear();
                return true;
            }
            if (z10) {
                Throwable th2 = this.f16290i;
                if (this.f16286c) {
                    if (z11) {
                        this.f16292q = true;
                        if (th2 != null) {
                            nVar.onError(th2);
                        } else {
                            nVar.a();
                        }
                        this.f16285b.dispose();
                        return true;
                    }
                    return false;
                }
                if (th2 != null) {
                    this.f16292q = true;
                    this.f16288e.clear();
                    nVar.onError(th2);
                    this.f16285b.dispose();
                    return true;
                }
                if (z11) {
                    this.f16292q = true;
                    nVar.a();
                    this.f16285b.dispose();
                    return true;
                }
                return false;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f16292q) {
                this.f16292q = true;
                this.f16289f.dispose();
                this.f16285b.dispose();
                if (!this.f16294s && getAndIncrement() == 0) {
                    this.f16288e.clear();
                }
            }
        }

        @Override // br.f
        public final boolean isEmpty() {
            return this.f16288e.isEmpty();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16291p) {
                rr.a.a(th2);
                return;
            }
            this.f16290i = th2;
            this.f16291p = true;
            if (getAndIncrement() == 0) {
                this.f16285b.b(this);
            }
        }

        @Override // br.f
        public final T poll() {
            return this.f16288e.poll();
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            if ((i10 & 2) != 0) {
                this.f16294s = true;
                return 2;
            }
            return 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:43:0x0075, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x007a, code lost:
        
            if (r3 != 0) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
        
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            boolean z10;
            if (this.f16294s) {
                int i10 = 1;
                while (!this.f16292q) {
                    boolean z11 = this.f16291p;
                    Throwable th2 = this.f16290i;
                    if (!this.f16286c && z11 && th2 != null) {
                        this.f16292q = true;
                        this.f16284a.onError(this.f16290i);
                        this.f16285b.dispose();
                        return;
                    }
                    this.f16284a.c(null);
                    if (z11) {
                        this.f16292q = true;
                        Throwable th3 = this.f16290i;
                        if (th3 != null) {
                            this.f16284a.onError(th3);
                        } else {
                            this.f16284a.a();
                        }
                        this.f16285b.dispose();
                        return;
                    }
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                }
                return;
            }
            br.f<T> fVar = this.f16288e;
            wq.n<? super T> nVar = this.f16284a;
            int i11 = 1;
            while (!d(this.f16291p, fVar.isEmpty(), nVar)) {
                while (true) {
                    boolean z12 = this.f16291p;
                    try {
                        T poll = fVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!d(z12, z10, nVar)) {
                            if (z10) {
                                break;
                            } else {
                                nVar.c(poll);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th4) {
                        fe.b.o(th4);
                        this.f16292q = true;
                        this.f16289f.dispose();
                        fVar.clear();
                        nVar.onError(th4);
                        this.f16285b.dispose();
                        return;
                    }
                }
            }
        }
    }

    public h0(wq.m mVar, wq.o oVar, int i10) {
        super(mVar);
        this.f16281b = oVar;
        this.f16282c = false;
        this.f16283d = i10;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        wq.o oVar = this.f16281b;
        boolean z10 = oVar instanceof kr.o;
        wq.m<T> mVar = this.f16145a;
        if (z10) {
            mVar.d(nVar);
        } else {
            mVar.d(new a(nVar, oVar.a(), this.f16282c, this.f16283d));
        }
    }
}
