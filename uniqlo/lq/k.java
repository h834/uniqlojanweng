package lq;

import hq.a;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: FlowableFlattenIterable.java */
/* loaded from: classes2.dex */
public final class k<T, R> extends lq.a<T, R> {

    /* renamed from: c, reason: collision with root package name */
    public final fq.c<? super T, ? extends Iterable<? extends R>> f22836c;

    /* renamed from: d, reason: collision with root package name */
    public final int f22837d;

    /* compiled from: FlowableFlattenIterable.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends sq.a<R> implements bq.h<T> {

        /* renamed from: a, reason: collision with root package name */
        public final qt.b<? super R> f22838a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends Iterable<? extends R>> f22839b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22840c;

        /* renamed from: d, reason: collision with root package name */
        public final int f22841d;

        /* renamed from: f, reason: collision with root package name */
        public qt.c f22843f;

        /* renamed from: i, reason: collision with root package name */
        public iq.j<T> f22844i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f22845p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f22846q;

        /* renamed from: s, reason: collision with root package name */
        public Iterator<? extends R> f22848s;

        /* renamed from: t, reason: collision with root package name */
        public int f22849t;
        public int u;

        /* renamed from: r, reason: collision with root package name */
        public final AtomicReference<Throwable> f22847r = new AtomicReference<>();

        /* renamed from: e, reason: collision with root package name */
        public final AtomicLong f22842e = new AtomicLong();

        public a(qt.b<? super R> bVar, fq.c<? super T, ? extends Iterable<? extends R>> cVar, int i10) {
            this.f22838a = bVar;
            this.f22839b = cVar;
            this.f22840c = i10;
            this.f22841d = i10 - (i10 >> 2);
        }

        @Override // qt.b
        public final void a() {
            if (this.f22845p) {
                return;
            }
            this.f22845p = true;
            g();
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22845p) {
                return;
            }
            if (this.u == 0 && !this.f22844i.offer(t7)) {
                onError(new MissingBackpressureException("Queue is full?!"));
            } else {
                g();
            }
        }

        @Override // qt.c
        public final void cancel() {
            if (!this.f22846q) {
                this.f22846q = true;
                this.f22843f.cancel();
                if (getAndIncrement() == 0) {
                    this.f22844i.clear();
                }
            }
        }

        @Override // iq.j
        public final void clear() {
            this.f22848s = null;
            this.f22844i.clear();
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22843f, cVar)) {
                this.f22843f = cVar;
                if (cVar instanceof iq.g) {
                    iq.g gVar = (iq.g) cVar;
                    int requestFusion = gVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.u = requestFusion;
                        this.f22844i = gVar;
                        this.f22845p = true;
                        this.f22838a.d(this);
                        return;
                    }
                    if (requestFusion == 2) {
                        this.u = requestFusion;
                        this.f22844i = gVar;
                        this.f22838a.d(this);
                        cVar.request(this.f22840c);
                        return;
                    }
                }
                this.f22844i = new pq.a(this.f22840c);
                this.f22838a.d(this);
                cVar.request(this.f22840c);
            }
        }

        public final boolean f(boolean z10, boolean z11, qt.b<?> bVar, iq.j<?> jVar) {
            if (this.f22846q) {
                this.f22848s = null;
                jVar.clear();
                return true;
            }
            if (z10) {
                if (this.f22847r.get() != null) {
                    Throwable b9 = tq.e.b(this.f22847r);
                    this.f22848s = null;
                    jVar.clear();
                    bVar.onError(b9);
                    return true;
                }
                if (z11) {
                    bVar.a();
                    return true;
                }
                return false;
            }
            return false;
        }

        /* JADX WARN: Code restructure failed: missing block: B:62:0x0141, code lost:
        
            if (r8 == null) goto L84;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g() {
            Object[] objArr;
            boolean z10;
            boolean z11;
            if (getAndIncrement() != 0) {
                return;
            }
            qt.b<?> bVar = this.f22838a;
            iq.j<T> jVar = this.f22844i;
            boolean z12 = false;
            int i10 = 1;
            if (this.u != 1) {
                objArr = true;
            } else {
                objArr = false;
            }
            Iterator<? extends R> it = this.f22848s;
            int i11 = 1;
            while (true) {
                Iterator<? extends R> it2 = null;
                if (it == null) {
                    boolean z13 = this.f22845p;
                    try {
                        T poll = jVar.poll();
                        if (poll == null) {
                            z11 = i10;
                        } else {
                            z11 = z12 ? 1 : 0;
                        }
                        if (f(z13, z11, bVar, jVar)) {
                            return;
                        }
                        if (poll != null) {
                            try {
                                it = this.f22839b.apply(poll).iterator();
                                if (!it.hasNext()) {
                                    if (objArr != false) {
                                        int i12 = this.f22849t + i10;
                                        if (i12 == this.f22841d) {
                                            this.f22849t = z12 ? 1 : 0;
                                            this.f22843f.request(i12);
                                        } else {
                                            this.f22849t = i12;
                                        }
                                    }
                                    it = null;
                                } else {
                                    this.f22848s = it;
                                }
                            } catch (Throwable th2) {
                                a7.g.P(th2);
                                this.f22843f.cancel();
                                tq.e.a(this.f22847r, th2);
                                bVar.onError(tq.e.b(this.f22847r));
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        a7.g.P(th3);
                        this.f22843f.cancel();
                        tq.e.a(this.f22847r, th3);
                        Throwable b9 = tq.e.b(this.f22847r);
                        this.f22848s = null;
                        jVar.clear();
                        bVar.onError(b9);
                        return;
                    }
                }
                if (it != null) {
                    long j10 = this.f22842e.get();
                    long j11 = 0;
                    while (true) {
                        if (j11 != j10) {
                            if (f(this.f22845p, z12, bVar, jVar)) {
                                return;
                            }
                            try {
                                R next = it.next();
                                aj.t.Z(next, "The iterator returned a null value");
                                bVar.c(next);
                                if (f(this.f22845p, z12, bVar, jVar)) {
                                    return;
                                }
                                j11++;
                                try {
                                    if (!it.hasNext()) {
                                        if (objArr != false) {
                                            int i13 = this.f22849t + i10;
                                            if (i13 == this.f22841d) {
                                                this.f22849t = z12 ? 1 : 0;
                                                this.f22843f.request(i13);
                                            } else {
                                                this.f22849t = i13;
                                            }
                                        }
                                        this.f22848s = null;
                                    }
                                } catch (Throwable th4) {
                                    a7.g.P(th4);
                                    this.f22848s = null;
                                    this.f22843f.cancel();
                                    tq.e.a(this.f22847r, th4);
                                    bVar.onError(tq.e.b(this.f22847r));
                                    return;
                                }
                            } catch (Throwable th5) {
                                a7.g.P(th5);
                                this.f22848s = null;
                                this.f22843f.cancel();
                                tq.e.a(this.f22847r, th5);
                                bVar.onError(tq.e.b(this.f22847r));
                                return;
                            }
                        } else {
                            it2 = it;
                            break;
                        }
                    }
                    if (j11 == j10) {
                        boolean z14 = this.f22845p;
                        if (jVar.isEmpty() && it2 == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (f(z14, z10, bVar, jVar)) {
                            return;
                        }
                    }
                    if (j11 != 0 && j10 != Long.MAX_VALUE) {
                        this.f22842e.addAndGet(-j11);
                    }
                    it = it2;
                }
                i11 = addAndGet(-i11);
                if (i11 == 0) {
                    return;
                }
                z12 = false;
                i10 = 1;
            }
        }

        @Override // iq.j
        public final boolean isEmpty() {
            if (this.f22848s == null && this.f22844i.isEmpty()) {
                return true;
            }
            return false;
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (!this.f22845p && tq.e.a(this.f22847r, th2)) {
                this.f22845p = true;
                g();
            } else {
                uq.a.b(th2);
            }
        }

        @Override // iq.j
        public final R poll() {
            Iterator<? extends R> it = this.f22848s;
            while (true) {
                if (it == null) {
                    T poll = this.f22844i.poll();
                    if (poll == null) {
                        return null;
                    }
                    it = this.f22839b.apply(poll).iterator();
                    if (!it.hasNext()) {
                        it = null;
                    } else {
                        this.f22848s = it;
                        break;
                    }
                } else {
                    break;
                }
            }
            R next = it.next();
            aj.t.Z(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f22848s = null;
            }
            return next;
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this.f22842e, j10);
                g();
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            if ((i10 & 1) != 0 && this.u == 1) {
                return 1;
            }
            return 0;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar, int i10) {
        super(pVar);
        a.f fVar = hq.a.f16135a;
        this.f22836c = fVar;
        this.f22837d = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bq.e
    public final void e(qt.b<? super R> bVar) {
        bq.e<T> eVar = this.f22723b;
        boolean z10 = eVar instanceof Callable;
        fq.c<? super T, ? extends Iterable<? extends R>> cVar = this.f22836c;
        if (z10) {
            try {
                a0.f fVar = (Object) ((Callable) eVar).call();
                if (fVar == null) {
                    sq.d.complete(bVar);
                    return;
                }
                try {
                    m.f(bVar, cVar.apply(fVar).iterator());
                    return;
                } catch (Throwable th2) {
                    a7.g.P(th2);
                    sq.d.error(th2, bVar);
                    return;
                }
            } catch (Throwable th3) {
                a7.g.P(th3);
                sq.d.error(th3, bVar);
                return;
            }
        }
        eVar.d(new a(bVar, cVar, this.f22837d));
    }
}
