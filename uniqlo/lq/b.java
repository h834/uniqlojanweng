package lq;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: FlowableConcatMap.java */
/* loaded from: classes2.dex */
public final class b<T, R> extends lq.a<T, R> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.c<? super T, ? extends qt.a<? extends R>> f22724c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22725d;

    /* renamed from: e, reason: collision with root package name */
    public final tq.d f22726e;

    /* compiled from: FlowableConcatMap.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22727a;

        static {
            int[] iArr = new int[tq.d.values().length];
            f22727a = iArr;
            try {
                iArr[tq.d.BOUNDARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22727a[tq.d.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: FlowableConcatMap.java */
    /* renamed from: lq.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC0302b<T, R> extends AtomicInteger implements bq.h<T>, f<R>, qt.c {

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends qt.a<? extends R>> f22729b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22730c;

        /* renamed from: d, reason: collision with root package name */
        public final int f22731d;

        /* renamed from: e, reason: collision with root package name */
        public qt.c f22732e;

        /* renamed from: f, reason: collision with root package name */
        public int f22733f;

        /* renamed from: i, reason: collision with root package name */
        public iq.j<T> f22734i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f22735p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f22736q;

        /* renamed from: s, reason: collision with root package name */
        public volatile boolean f22738s;

        /* renamed from: t, reason: collision with root package name */
        public int f22739t;

        /* renamed from: a, reason: collision with root package name */
        public final e<R> f22728a = new e<>(this);

        /* renamed from: r, reason: collision with root package name */
        public final nr.c f22737r = new nr.c();

        public AbstractC0302b(fq.c<? super T, ? extends qt.a<? extends R>> cVar, int i10) {
            this.f22729b = cVar;
            this.f22730c = i10;
            this.f22731d = i10 - (i10 >> 2);
        }

        @Override // qt.b
        public final void a() {
            this.f22735p = true;
            g();
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22739t != 2 && !this.f22734i.offer(t7)) {
                this.f22732e.cancel();
                onError(new IllegalStateException("Queue full?!"));
            } else {
                g();
            }
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22732e, cVar)) {
                this.f22732e = cVar;
                if (cVar instanceof iq.g) {
                    iq.g gVar = (iq.g) cVar;
                    int requestFusion = gVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f22739t = requestFusion;
                        this.f22734i = gVar;
                        this.f22735p = true;
                        h();
                        g();
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f22739t = requestFusion;
                        this.f22734i = gVar;
                        h();
                        cVar.request(this.f22730c);
                        return;
                    }
                }
                this.f22734i = new pq.a(this.f22730c);
                h();
                cVar.request(this.f22730c);
            }
        }

        public abstract void g();

        public abstract void h();
    }

    /* compiled from: FlowableConcatMap.java */
    /* loaded from: classes2.dex */
    public static final class c<T, R> extends AbstractC0302b<T, R> {
        public final qt.b<? super R> u;

        /* renamed from: v, reason: collision with root package name */
        public final boolean f22740v;

        public c(int i10, fq.c cVar, qt.b bVar, boolean z10) {
            super(cVar, i10);
            this.u = bVar;
            this.f22740v = z10;
        }

        @Override // lq.b.f
        public final void b(R r10) {
            this.u.c(r10);
        }

        @Override // qt.c
        public final void cancel() {
            if (!this.f22736q) {
                this.f22736q = true;
                this.f22728a.cancel();
                this.f22732e.cancel();
            }
        }

        @Override // lq.b.f
        public final void f(Throwable th2) {
            nr.c cVar = this.f22737r;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                if (!this.f22740v) {
                    this.f22732e.cancel();
                    this.f22735p = true;
                }
                this.f22738s = false;
                g();
                return;
            }
            uq.a.b(th2);
        }

        @Override // lq.b.AbstractC0302b
        public final void g() {
            boolean z10;
            if (getAndIncrement() == 0) {
                while (!this.f22736q) {
                    if (!this.f22738s) {
                        boolean z11 = this.f22735p;
                        if (z11 && !this.f22740v && ((Throwable) this.f22737r.get()) != null) {
                            qt.b<? super R> bVar = this.u;
                            nr.c cVar = this.f22737r;
                            cVar.getClass();
                            bVar.onError(tq.e.b(cVar));
                            return;
                        }
                        try {
                            T poll = this.f22734i.poll();
                            if (poll == null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z11 && z10) {
                                nr.c cVar2 = this.f22737r;
                                cVar2.getClass();
                                Throwable b9 = tq.e.b(cVar2);
                                if (b9 != null) {
                                    this.u.onError(b9);
                                    return;
                                } else {
                                    this.u.a();
                                    return;
                                }
                            }
                            if (!z10) {
                                try {
                                    qt.a<? extends R> apply = this.f22729b.apply(poll);
                                    aj.t.Z(apply, "The mapper returned a null Publisher");
                                    qt.a<? extends R> aVar = apply;
                                    if (this.f22739t != 1) {
                                        int i10 = this.f22733f + 1;
                                        if (i10 == this.f22731d) {
                                            this.f22733f = 0;
                                            this.f22732e.request(i10);
                                        } else {
                                            this.f22733f = i10;
                                        }
                                    }
                                    if (aVar instanceof Callable) {
                                        try {
                                            Object call = ((Callable) aVar).call();
                                            if (call == null) {
                                                continue;
                                            } else if (this.f22728a.f31334i) {
                                                this.u.c(call);
                                            } else {
                                                this.f22738s = true;
                                                e<R> eVar = this.f22728a;
                                                eVar.h(new g(call, eVar));
                                            }
                                        } catch (Throwable th2) {
                                            a7.g.P(th2);
                                            this.f22732e.cancel();
                                            nr.c cVar3 = this.f22737r;
                                            cVar3.getClass();
                                            tq.e.a(cVar3, th2);
                                            qt.b<? super R> bVar2 = this.u;
                                            nr.c cVar4 = this.f22737r;
                                            cVar4.getClass();
                                            bVar2.onError(tq.e.b(cVar4));
                                            return;
                                        }
                                    } else {
                                        this.f22738s = true;
                                        aVar.a(this.f22728a);
                                    }
                                } catch (Throwable th3) {
                                    a7.g.P(th3);
                                    this.f22732e.cancel();
                                    nr.c cVar5 = this.f22737r;
                                    cVar5.getClass();
                                    tq.e.a(cVar5, th3);
                                    qt.b<? super R> bVar3 = this.u;
                                    nr.c cVar6 = this.f22737r;
                                    cVar6.getClass();
                                    bVar3.onError(tq.e.b(cVar6));
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            a7.g.P(th4);
                            this.f22732e.cancel();
                            nr.c cVar7 = this.f22737r;
                            cVar7.getClass();
                            tq.e.a(cVar7, th4);
                            qt.b<? super R> bVar4 = this.u;
                            nr.c cVar8 = this.f22737r;
                            cVar8.getClass();
                            bVar4.onError(tq.e.b(cVar8));
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // lq.b.AbstractC0302b
        public final void h() {
            this.u.d(this);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            nr.c cVar = this.f22737r;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                this.f22735p = true;
                g();
            } else {
                uq.a.b(th2);
            }
        }

        @Override // qt.c
        public final void request(long j10) {
            this.f22728a.request(j10);
        }
    }

    /* compiled from: FlowableConcatMap.java */
    /* loaded from: classes2.dex */
    public static final class d<T, R> extends AbstractC0302b<T, R> {
        public final qt.b<? super R> u;

        /* renamed from: v, reason: collision with root package name */
        public final AtomicInteger f22741v;

        public d(qt.b<? super R> bVar, fq.c<? super T, ? extends qt.a<? extends R>> cVar, int i10) {
            super(cVar, i10);
            this.u = bVar;
            this.f22741v = new AtomicInteger();
        }

        @Override // lq.b.f
        public final void b(R r10) {
            if (get() == 0 && compareAndSet(0, 1)) {
                qt.b<? super R> bVar = this.u;
                bVar.c(r10);
                if (compareAndSet(1, 0)) {
                    return;
                }
                nr.c cVar = this.f22737r;
                cVar.getClass();
                bVar.onError(tq.e.b(cVar));
            }
        }

        @Override // qt.c
        public final void cancel() {
            if (!this.f22736q) {
                this.f22736q = true;
                this.f22728a.cancel();
                this.f22732e.cancel();
            }
        }

        @Override // lq.b.f
        public final void f(Throwable th2) {
            nr.c cVar = this.f22737r;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                this.f22732e.cancel();
                if (getAndIncrement() == 0) {
                    cVar.getClass();
                    this.u.onError(tq.e.b(cVar));
                    return;
                }
                return;
            }
            uq.a.b(th2);
        }

        @Override // lq.b.AbstractC0302b
        public final void g() {
            boolean z10;
            if (this.f22741v.getAndIncrement() == 0) {
                while (!this.f22736q) {
                    if (!this.f22738s) {
                        boolean z11 = this.f22735p;
                        try {
                            T poll = this.f22734i.poll();
                            if (poll == null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z11 && z10) {
                                this.u.a();
                                return;
                            }
                            if (!z10) {
                                try {
                                    qt.a<? extends R> apply = this.f22729b.apply(poll);
                                    aj.t.Z(apply, "The mapper returned a null Publisher");
                                    qt.a<? extends R> aVar = apply;
                                    if (this.f22739t != 1) {
                                        int i10 = this.f22733f + 1;
                                        if (i10 == this.f22731d) {
                                            this.f22733f = 0;
                                            this.f22732e.request(i10);
                                        } else {
                                            this.f22733f = i10;
                                        }
                                    }
                                    if (aVar instanceof Callable) {
                                        try {
                                            Object call = ((Callable) aVar).call();
                                            if (call == null) {
                                                continue;
                                            } else if (this.f22728a.f31334i) {
                                                if (get() == 0 && compareAndSet(0, 1)) {
                                                    this.u.c(call);
                                                    if (!compareAndSet(1, 0)) {
                                                        qt.b<? super R> bVar = this.u;
                                                        nr.c cVar = this.f22737r;
                                                        cVar.getClass();
                                                        bVar.onError(tq.e.b(cVar));
                                                        return;
                                                    }
                                                }
                                            } else {
                                                this.f22738s = true;
                                                e<R> eVar = this.f22728a;
                                                eVar.h(new g(call, eVar));
                                            }
                                        } catch (Throwable th2) {
                                            a7.g.P(th2);
                                            this.f22732e.cancel();
                                            nr.c cVar2 = this.f22737r;
                                            cVar2.getClass();
                                            tq.e.a(cVar2, th2);
                                            qt.b<? super R> bVar2 = this.u;
                                            nr.c cVar3 = this.f22737r;
                                            cVar3.getClass();
                                            bVar2.onError(tq.e.b(cVar3));
                                            return;
                                        }
                                    } else {
                                        this.f22738s = true;
                                        aVar.a(this.f22728a);
                                    }
                                } catch (Throwable th3) {
                                    a7.g.P(th3);
                                    this.f22732e.cancel();
                                    nr.c cVar4 = this.f22737r;
                                    cVar4.getClass();
                                    tq.e.a(cVar4, th3);
                                    qt.b<? super R> bVar3 = this.u;
                                    nr.c cVar5 = this.f22737r;
                                    cVar5.getClass();
                                    bVar3.onError(tq.e.b(cVar5));
                                    return;
                                }
                            }
                        } catch (Throwable th4) {
                            a7.g.P(th4);
                            this.f22732e.cancel();
                            nr.c cVar6 = this.f22737r;
                            cVar6.getClass();
                            tq.e.a(cVar6, th4);
                            qt.b<? super R> bVar4 = this.u;
                            nr.c cVar7 = this.f22737r;
                            cVar7.getClass();
                            bVar4.onError(tq.e.b(cVar7));
                            return;
                        }
                    }
                    if (this.f22741v.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // lq.b.AbstractC0302b
        public final void h() {
            this.u.d(this);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            nr.c cVar = this.f22737r;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                this.f22728a.cancel();
                if (getAndIncrement() == 0) {
                    cVar.getClass();
                    this.u.onError(tq.e.b(cVar));
                    return;
                }
                return;
            }
            uq.a.b(th2);
        }

        @Override // qt.c
        public final void request(long j10) {
            this.f22728a.request(j10);
        }
    }

    /* compiled from: FlowableConcatMap.java */
    /* loaded from: classes2.dex */
    public static final class e<R> extends sq.f implements bq.h<R> {

        /* renamed from: p, reason: collision with root package name */
        public final f<R> f22742p;

        /* renamed from: q, reason: collision with root package name */
        public long f22743q;

        public e(f<R> fVar) {
            this.f22742p = fVar;
        }

        @Override // qt.b
        public final void a() {
            long j10 = this.f22743q;
            if (j10 != 0) {
                this.f22743q = 0L;
                g(j10);
            }
            AbstractC0302b abstractC0302b = (AbstractC0302b) this.f22742p;
            abstractC0302b.f22738s = false;
            abstractC0302b.g();
        }

        @Override // qt.b
        public final void c(R r10) {
            this.f22743q++;
            this.f22742p.b(r10);
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            h(cVar);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            long j10 = this.f22743q;
            if (j10 != 0) {
                this.f22743q = 0L;
                g(j10);
            }
            this.f22742p.f(th2);
        }
    }

    /* compiled from: FlowableConcatMap.java */
    /* loaded from: classes2.dex */
    public interface f<T> {
        void b(T t7);

        void f(Throwable th2);
    }

    public b(q qVar, gl.i iVar, tq.d dVar) {
        super(qVar);
        this.f22724c = iVar;
        this.f22725d = 2;
        this.f22726e = dVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super R> bVar) {
        qt.b<? super T> cVar;
        bq.e<T> eVar = this.f22723b;
        fq.c<? super T, ? extends qt.a<? extends R>> cVar2 = this.f22724c;
        if (w.a(eVar, bVar, cVar2)) {
            return;
        }
        int i10 = a.f22727a[this.f22726e.ordinal()];
        int i11 = this.f22725d;
        if (i10 != 1) {
            if (i10 != 2) {
                cVar = new d<>(bVar, cVar2, i11);
            } else {
                cVar = new c<>(i11, cVar2, bVar, true);
            }
        } else {
            cVar = new c<>(i11, cVar2, bVar, false);
        }
        eVar.a(cVar);
    }

    /* compiled from: FlowableConcatMap.java */
    /* loaded from: classes2.dex */
    public static final class g<T> implements qt.c {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super T> f22744a;

        /* renamed from: b, reason: collision with root package name */
        public final T f22745b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f22746c;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Object obj, e eVar) {
            this.f22745b = obj;
            this.f22744a = eVar;
        }

        @Override // qt.c
        public final void request(long j10) {
            if (j10 > 0 && !this.f22746c) {
                this.f22746c = true;
                T t7 = this.f22745b;
                qt.b<? super T> bVar = this.f22744a;
                bVar.c(t7);
                bVar.a();
            }
        }

        @Override // qt.c
        public final void cancel() {
        }
    }
}
