package lq;

import com.google.android.gms.common.api.a;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowableFlatMapMaybe.java */
/* loaded from: classes2.dex */
public final class j<T, R> extends lq.a<T, R> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.l<? extends R>> f22821c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22822d;

    /* renamed from: e, reason: collision with root package name */
    public final int f22823e;

    /* compiled from: FlowableFlatMapMaybe.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicInteger implements bq.h<T>, qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super R> f22824a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f22825b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22826c;

        /* renamed from: p, reason: collision with root package name */
        public final fq.c<? super T, ? extends bq.l<? extends R>> f22831p;

        /* renamed from: r, reason: collision with root package name */
        public qt.c f22833r;

        /* renamed from: s, reason: collision with root package name */
        public volatile boolean f22834s;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicLong f22827d = new AtomicLong();

        /* renamed from: e, reason: collision with root package name */
        public final dq.a f22828e = new dq.a();

        /* renamed from: i, reason: collision with root package name */
        public final nr.c f22830i = new nr.c();

        /* renamed from: f, reason: collision with root package name */
        public final AtomicInteger f22829f = new AtomicInteger(1);

        /* renamed from: q, reason: collision with root package name */
        public final AtomicReference<pq.b<R>> f22832q = new AtomicReference<>();

        /* compiled from: FlowableFlatMapMaybe.java */
        /* renamed from: lq.j$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0304a extends AtomicReference<dq.b> implements bq.k<R>, dq.b {
            public C0304a() {
            }

            @Override // bq.k
            public final void a() {
                a aVar = a.this;
                aVar.f22828e.c(this);
                int i10 = aVar.get();
                AtomicInteger atomicInteger = aVar.f22829f;
                int i11 = aVar.f22826c;
                if (i10 == 0) {
                    boolean z10 = false;
                    if (aVar.compareAndSet(0, 1)) {
                        if (atomicInteger.decrementAndGet() == 0) {
                            z10 = true;
                        }
                        pq.b<R> bVar = aVar.f22832q.get();
                        if (z10 && (bVar == null || bVar.isEmpty())) {
                            nr.c cVar = aVar.f22830i;
                            cVar.getClass();
                            Throwable b9 = tq.e.b(cVar);
                            qt.b<? super R> bVar2 = aVar.f22824a;
                            if (b9 != null) {
                                bVar2.onError(b9);
                                return;
                            } else {
                                bVar2.a();
                                return;
                            }
                        }
                        if (i11 != Integer.MAX_VALUE) {
                            aVar.f22833r.request(1L);
                        }
                        if (aVar.decrementAndGet() != 0) {
                            aVar.g();
                            return;
                        }
                        return;
                    }
                }
                atomicInteger.decrementAndGet();
                if (i11 != Integer.MAX_VALUE) {
                    aVar.f22833r.request(1L);
                }
                aVar.f();
            }

            @Override // bq.k
            public final void b(dq.b bVar) {
                gq.b.setOnce(this, bVar);
            }

            @Override // dq.b
            public final void dispose() {
                gq.b.dispose(this);
            }

            @Override // bq.k
            public final void onError(Throwable th2) {
                a aVar = a.this;
                dq.a aVar2 = aVar.f22828e;
                aVar2.c(this);
                nr.c cVar = aVar.f22830i;
                cVar.getClass();
                if (tq.e.a(cVar, th2)) {
                    if (!aVar.f22825b) {
                        aVar.f22833r.cancel();
                        aVar2.dispose();
                    } else if (aVar.f22826c != Integer.MAX_VALUE) {
                        aVar.f22833r.request(1L);
                    }
                    aVar.f22829f.decrementAndGet();
                    aVar.f();
                    return;
                }
                uq.a.b(th2);
            }

            @Override // bq.k
            public final void onSuccess(R r10) {
                a aVar = a.this;
                aVar.f22828e.c(this);
                if (aVar.get() == 0) {
                    boolean z10 = false;
                    if (aVar.compareAndSet(0, 1)) {
                        if (aVar.f22829f.decrementAndGet() == 0) {
                            z10 = true;
                        }
                        if (aVar.f22827d.get() != 0) {
                            aVar.f22824a.c(r10);
                            pq.b<R> bVar = aVar.f22832q.get();
                            if (z10 && (bVar == null || bVar.isEmpty())) {
                                nr.c cVar = aVar.f22830i;
                                cVar.getClass();
                                Throwable b9 = tq.e.b(cVar);
                                if (b9 != null) {
                                    aVar.f22824a.onError(b9);
                                    return;
                                } else {
                                    aVar.f22824a.a();
                                    return;
                                }
                            }
                            fe.b.n(aVar.f22827d, 1L);
                            if (aVar.f22826c != Integer.MAX_VALUE) {
                                aVar.f22833r.request(1L);
                            }
                        } else {
                            pq.b<R> h = aVar.h();
                            synchronized (h) {
                                h.offer(r10);
                            }
                        }
                        if (aVar.decrementAndGet() == 0) {
                            return;
                        }
                        aVar.g();
                    }
                }
                pq.b<R> h10 = aVar.h();
                synchronized (h10) {
                    h10.offer(r10);
                }
                aVar.f22829f.decrementAndGet();
                if (aVar.getAndIncrement() != 0) {
                    return;
                }
                aVar.g();
            }
        }

        public a(int i10, fq.c cVar, qt.b bVar, boolean z10) {
            this.f22824a = bVar;
            this.f22831p = cVar;
            this.f22825b = z10;
            this.f22826c = i10;
        }

        @Override // qt.b
        public final void a() {
            this.f22829f.decrementAndGet();
            f();
        }

        public final void b() {
            pq.b<R> bVar = this.f22832q.get();
            if (bVar != null) {
                bVar.clear();
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            try {
                bq.l<? extends R> apply = this.f22831p.apply(t7);
                aj.t.Z(apply, "The mapper returned a null MaybeSource");
                bq.l<? extends R> lVar = apply;
                this.f22829f.getAndIncrement();
                C0304a c0304a = new C0304a();
                if (!this.f22834s && this.f22828e.a(c0304a)) {
                    lVar.a(c0304a);
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f22833r.cancel();
                onError(th2);
            }
        }

        @Override // qt.c
        public final void cancel() {
            this.f22834s = true;
            this.f22833r.cancel();
            this.f22828e.dispose();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22833r, cVar)) {
                this.f22833r = cVar;
                this.f22824a.d(this);
                int i10 = this.f22826c;
                if (i10 == Integer.MAX_VALUE) {
                    cVar.request(Long.MAX_VALUE);
                } else {
                    cVar.request(i10);
                }
            }
        }

        public final void f() {
            if (getAndIncrement() == 0) {
                g();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
        
            if (r10 != r6) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0081, code lost:
        
            if (r17.f22834s == false) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
        
            if (r17.f22825b != false) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
        
            if (((java.lang.Throwable) r17.f22830i.get()) == null) goto L48;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
        
            r2 = r17.f22830i;
            r2.getClass();
            r2 = tq.e.b(r2);
            b();
            r1.onError(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00a4, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00a9, code lost:
        
            if (r2.get() != 0) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x00ab, code lost:
        
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00ae, code lost:
        
            r7 = r3.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x00b4, code lost:
        
            if (r7 == null) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00ba, code lost:
        
            if (r7.isEmpty() == false) goto L57;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00bd, code lost:
        
            if (r6 == false) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00bf, code lost:
        
            if (r13 == false) goto L64;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00c1, code lost:
        
            r2 = r17.f22830i;
            r2.getClass();
            r2 = tq.e.b(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00ca, code lost:
        
            if (r2 == null) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00cc, code lost:
        
            r1.onError(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00d0, code lost:
        
            r1.a();
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00d3, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00bc, code lost:
        
            r13 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00ad, code lost:
        
            r6 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0083, code lost:
        
            b();
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x0086, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00d6, code lost:
        
            if (r10 == 0) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00d8, code lost:
        
            fe.b.n(r17.f22827d, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00e2, code lost:
        
            if (r17.f22826c == Integer.MAX_VALUE) goto L69;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00e4, code lost:
        
            r17.f22833r.request(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x00e9, code lost:
        
            r5 = addAndGet(-r5);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g() {
            boolean z10;
            a0.g gVar;
            boolean z11;
            qt.b<? super R> bVar = this.f22824a;
            AtomicInteger atomicInteger = this.f22829f;
            AtomicReference<pq.b<R>> atomicReference = this.f22832q;
            int i10 = 1;
            do {
                long j10 = this.f22827d.get();
                long j11 = 0;
                while (true) {
                    boolean z12 = false;
                    if (j11 == j10) {
                        break;
                    }
                    if (this.f22834s) {
                        b();
                        return;
                    }
                    if (!this.f22825b && ((Throwable) this.f22830i.get()) != null) {
                        nr.c cVar = this.f22830i;
                        cVar.getClass();
                        Throwable b9 = tq.e.b(cVar);
                        b();
                        bVar.onError(b9);
                        return;
                    }
                    if (atomicInteger.get() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    pq.b<R> bVar2 = atomicReference.get();
                    if (bVar2 != null) {
                        gVar = bVar2.poll();
                    } else {
                        gVar = null;
                    }
                    if (gVar == null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z10 && z11) {
                        nr.c cVar2 = this.f22830i;
                        cVar2.getClass();
                        Throwable b10 = tq.e.b(cVar2);
                        if (b10 != null) {
                            bVar.onError(b10);
                            return;
                        } else {
                            bVar.a();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    bVar.c(gVar);
                    j11++;
                }
            } while (i10 != 0);
        }

        public final pq.b<R> h() {
            pq.b<R> bVar;
            boolean z10;
            do {
                AtomicReference<pq.b<R>> atomicReference = this.f22832q;
                pq.b<R> bVar2 = atomicReference.get();
                if (bVar2 != null) {
                    return bVar2;
                }
                bVar = new pq.b<>(bq.e.f6943a);
                while (true) {
                    if (atomicReference.compareAndSet(null, bVar)) {
                        z10 = true;
                        break;
                    }
                    if (atomicReference.get() != null) {
                        z10 = false;
                        break;
                    }
                }
            } while (!z10);
            return bVar;
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            this.f22829f.decrementAndGet();
            nr.c cVar = this.f22830i;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                if (!this.f22825b) {
                    this.f22828e.dispose();
                }
                f();
                return;
            }
            uq.a.b(th2);
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this.f22827d, j10);
                f();
            }
        }
    }

    public j(bq.e eVar, fq.c cVar) {
        super(eVar);
        this.f22821c = cVar;
        this.f22822d = false;
        this.f22823e = a.e.API_PRIORITY_OTHER;
    }

    @Override // bq.e
    public final void e(qt.b<? super R> bVar) {
        this.f22723b.d(new a(this.f22823e, this.f22821c, bVar, this.f22822d));
    }
}
