package lq;

import bq.p;
import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: FlowableObserveOn.java */
/* loaded from: classes2.dex */
public final class q<T> extends lq.a<T, T> {

    /* renamed from: c, reason: collision with root package name */
    public final bq.p f22868c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22869d;

    /* renamed from: e, reason: collision with root package name */
    public final int f22870e;

    /* compiled from: FlowableObserveOn.java */
    /* loaded from: classes2.dex */
    public static abstract class a<T> extends sq.a<T> implements bq.h<T>, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final p.b f22871a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f22872b;

        /* renamed from: c, reason: collision with root package name */
        public final int f22873c;

        /* renamed from: d, reason: collision with root package name */
        public final int f22874d;

        /* renamed from: e, reason: collision with root package name */
        public final AtomicLong f22875e = new AtomicLong();

        /* renamed from: f, reason: collision with root package name */
        public qt.c f22876f;

        /* renamed from: i, reason: collision with root package name */
        public iq.j<T> f22877i;

        /* renamed from: p, reason: collision with root package name */
        public volatile boolean f22878p;

        /* renamed from: q, reason: collision with root package name */
        public volatile boolean f22879q;

        /* renamed from: r, reason: collision with root package name */
        public Throwable f22880r;

        /* renamed from: s, reason: collision with root package name */
        public int f22881s;

        /* renamed from: t, reason: collision with root package name */
        public long f22882t;
        public boolean u;

        public a(p.b bVar, boolean z10, int i10) {
            this.f22871a = bVar;
            this.f22872b = z10;
            this.f22873c = i10;
            this.f22874d = i10 - (i10 >> 2);
        }

        @Override // qt.b
        public final void a() {
            if (!this.f22879q) {
                this.f22879q = true;
                j();
            }
        }

        @Override // qt.b
        public final void c(T t7) {
            if (this.f22879q) {
                return;
            }
            if (this.f22881s == 2) {
                j();
                return;
            }
            if (!this.f22877i.offer(t7)) {
                this.f22876f.cancel();
                this.f22880r = new MissingBackpressureException("Queue is full?!");
                this.f22879q = true;
            }
            j();
        }

        @Override // qt.c
        public final void cancel() {
            if (this.f22878p) {
                return;
            }
            this.f22878p = true;
            this.f22876f.cancel();
            this.f22871a.dispose();
            if (getAndIncrement() == 0) {
                this.f22877i.clear();
            }
        }

        @Override // iq.j
        public final void clear() {
            this.f22877i.clear();
        }

        public final boolean f(boolean z10, boolean z11, qt.b<?> bVar) {
            if (this.f22878p) {
                clear();
                return true;
            }
            if (z10) {
                if (this.f22872b) {
                    if (z11) {
                        Throwable th2 = this.f22880r;
                        if (th2 != null) {
                            bVar.onError(th2);
                        } else {
                            bVar.a();
                        }
                        this.f22871a.dispose();
                        return true;
                    }
                    return false;
                }
                Throwable th3 = this.f22880r;
                if (th3 != null) {
                    clear();
                    bVar.onError(th3);
                    this.f22871a.dispose();
                    return true;
                }
                if (z11) {
                    bVar.a();
                    this.f22871a.dispose();
                    return true;
                }
                return false;
            }
            return false;
        }

        public abstract void g();

        public abstract void h();

        public abstract void i();

        @Override // iq.j
        public final boolean isEmpty() {
            return this.f22877i.isEmpty();
        }

        public final void j() {
            if (getAndIncrement() != 0) {
                return;
            }
            this.f22871a.b(this);
        }

        @Override // qt.b
        public final void onError(Throwable th2) {
            if (this.f22879q) {
                uq.a.b(th2);
                return;
            }
            this.f22880r = th2;
            this.f22879q = true;
            j();
        }

        @Override // qt.c
        public final void request(long j10) {
            if (sq.g.validate(j10)) {
                fe.b.d(this.f22875e, j10);
                j();
            }
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            if ((i10 & 2) != 0) {
                this.u = true;
                return 2;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.u) {
                h();
            } else if (this.f22881s == 1) {
                i();
            } else {
                g();
            }
        }
    }

    /* compiled from: FlowableObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class b<T> extends a<T> {

        /* renamed from: v, reason: collision with root package name */
        public final iq.a<? super T> f22883v;

        /* renamed from: w, reason: collision with root package name */
        public long f22884w;

        public b(iq.a<? super T> aVar, p.b bVar, boolean z10, int i10) {
            super(bVar, z10, i10);
            this.f22883v = aVar;
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22876f, cVar)) {
                this.f22876f = cVar;
                if (cVar instanceof iq.g) {
                    iq.g gVar = (iq.g) cVar;
                    int requestFusion = gVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f22881s = 1;
                        this.f22877i = gVar;
                        this.f22879q = true;
                        this.f22883v.d(this);
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f22881s = 2;
                        this.f22877i = gVar;
                        this.f22883v.d(this);
                        cVar.request(this.f22873c);
                        return;
                    }
                }
                this.f22877i = new pq.a(this.f22873c);
                this.f22883v.d(this);
                cVar.request(this.f22873c);
            }
        }

        @Override // lq.q.a
        public final void g() {
            boolean z10;
            iq.a<? super T> aVar = this.f22883v;
            iq.j<T> jVar = this.f22877i;
            long j10 = this.f22882t;
            long j11 = this.f22884w;
            int i10 = 1;
            while (true) {
                long j12 = this.f22875e.get();
                while (j10 != j12) {
                    boolean z11 = this.f22879q;
                    try {
                        T poll = jVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (f(z11, z10, aVar)) {
                            return;
                        }
                        if (z10) {
                            break;
                        }
                        if (aVar.e(poll)) {
                            j10++;
                        }
                        j11++;
                        if (j11 == this.f22874d) {
                            this.f22876f.request(j11);
                            j11 = 0;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        this.f22876f.cancel();
                        jVar.clear();
                        aVar.onError(th2);
                        this.f22871a.dispose();
                        return;
                    }
                }
                if (j10 == j12 && f(this.f22879q, jVar.isEmpty(), aVar)) {
                    return;
                }
                int i11 = get();
                if (i10 == i11) {
                    this.f22882t = j10;
                    this.f22884w = j11;
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    i10 = i11;
                }
            }
        }

        @Override // lq.q.a
        public final void h() {
            int i10 = 1;
            while (!this.f22878p) {
                boolean z10 = this.f22879q;
                this.f22883v.c(null);
                if (z10) {
                    Throwable th2 = this.f22880r;
                    if (th2 != null) {
                        this.f22883v.onError(th2);
                    } else {
                        this.f22883v.a();
                    }
                    this.f22871a.dispose();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        @Override // lq.q.a
        public final void i() {
            iq.a<? super T> aVar = this.f22883v;
            iq.j<T> jVar = this.f22877i;
            long j10 = this.f22882t;
            int i10 = 1;
            while (true) {
                long j11 = this.f22875e.get();
                while (j10 != j11) {
                    try {
                        T poll = jVar.poll();
                        if (this.f22878p) {
                            return;
                        }
                        if (poll == null) {
                            aVar.a();
                            this.f22871a.dispose();
                            return;
                        } else if (aVar.e(poll)) {
                            j10++;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        this.f22876f.cancel();
                        aVar.onError(th2);
                        this.f22871a.dispose();
                        return;
                    }
                }
                if (this.f22878p) {
                    return;
                }
                if (jVar.isEmpty()) {
                    aVar.a();
                    this.f22871a.dispose();
                    return;
                }
                int i11 = get();
                if (i10 == i11) {
                    this.f22882t = j10;
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    i10 = i11;
                }
            }
        }

        @Override // iq.j
        public final T poll() {
            T poll = this.f22877i.poll();
            if (poll != null && this.f22881s != 1) {
                long j10 = this.f22884w + 1;
                if (j10 == this.f22874d) {
                    this.f22884w = 0L;
                    this.f22876f.request(j10);
                } else {
                    this.f22884w = j10;
                }
            }
            return poll;
        }
    }

    /* compiled from: FlowableObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class c<T> extends a<T> {

        /* renamed from: v, reason: collision with root package name */
        public final qt.b<? super T> f22885v;

        public c(qt.b<? super T> bVar, p.b bVar2, boolean z10, int i10) {
            super(bVar2, z10, i10);
            this.f22885v = bVar;
        }

        @Override // bq.h, qt.b
        public final void d(qt.c cVar) {
            if (sq.g.validate(this.f22876f, cVar)) {
                this.f22876f = cVar;
                if (cVar instanceof iq.g) {
                    iq.g gVar = (iq.g) cVar;
                    int requestFusion = gVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f22881s = 1;
                        this.f22877i = gVar;
                        this.f22879q = true;
                        this.f22885v.d(this);
                        return;
                    }
                    if (requestFusion == 2) {
                        this.f22881s = 2;
                        this.f22877i = gVar;
                        this.f22885v.d(this);
                        cVar.request(this.f22873c);
                        return;
                    }
                }
                this.f22877i = new pq.a(this.f22873c);
                this.f22885v.d(this);
                cVar.request(this.f22873c);
            }
        }

        @Override // lq.q.a
        public final void g() {
            boolean z10;
            qt.b<? super T> bVar = this.f22885v;
            iq.j<T> jVar = this.f22877i;
            long j10 = this.f22882t;
            int i10 = 1;
            while (true) {
                long j11 = this.f22875e.get();
                while (j10 != j11) {
                    boolean z11 = this.f22879q;
                    try {
                        T poll = jVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (f(z11, z10, bVar)) {
                            return;
                        }
                        if (z10) {
                            break;
                        }
                        bVar.c(poll);
                        j10++;
                        if (j10 == this.f22874d) {
                            if (j11 != Long.MAX_VALUE) {
                                j11 = this.f22875e.addAndGet(-j10);
                            }
                            this.f22876f.request(j10);
                            j10 = 0;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        this.f22876f.cancel();
                        jVar.clear();
                        bVar.onError(th2);
                        this.f22871a.dispose();
                        return;
                    }
                }
                if (j10 == j11 && f(this.f22879q, jVar.isEmpty(), bVar)) {
                    return;
                }
                int i11 = get();
                if (i10 == i11) {
                    this.f22882t = j10;
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    i10 = i11;
                }
            }
        }

        @Override // lq.q.a
        public final void h() {
            int i10 = 1;
            while (!this.f22878p) {
                boolean z10 = this.f22879q;
                this.f22885v.c(null);
                if (z10) {
                    Throwable th2 = this.f22880r;
                    if (th2 != null) {
                        this.f22885v.onError(th2);
                    } else {
                        this.f22885v.a();
                    }
                    this.f22871a.dispose();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        @Override // lq.q.a
        public final void i() {
            qt.b<? super T> bVar = this.f22885v;
            iq.j<T> jVar = this.f22877i;
            long j10 = this.f22882t;
            int i10 = 1;
            while (true) {
                long j11 = this.f22875e.get();
                while (j10 != j11) {
                    try {
                        T poll = jVar.poll();
                        if (this.f22878p) {
                            return;
                        }
                        if (poll == null) {
                            bVar.a();
                            this.f22871a.dispose();
                            return;
                        } else {
                            bVar.c(poll);
                            j10++;
                        }
                    } catch (Throwable th2) {
                        a7.g.P(th2);
                        this.f22876f.cancel();
                        bVar.onError(th2);
                        this.f22871a.dispose();
                        return;
                    }
                }
                if (this.f22878p) {
                    return;
                }
                if (jVar.isEmpty()) {
                    bVar.a();
                    this.f22871a.dispose();
                    return;
                }
                int i11 = get();
                if (i10 == i11) {
                    this.f22882t = j10;
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    i10 = i11;
                }
            }
        }

        @Override // iq.j
        public final T poll() {
            T poll = this.f22877i.poll();
            if (poll != null && this.f22881s != 1) {
                long j10 = this.f22882t + 1;
                if (j10 == this.f22874d) {
                    this.f22882t = 0L;
                    this.f22876f.request(j10);
                } else {
                    this.f22882t = j10;
                }
            }
            return poll;
        }
    }

    public q(bq.e eVar, bq.p pVar, int i10) {
        super(eVar);
        this.f22868c = pVar;
        this.f22869d = false;
        this.f22870e = i10;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        p.b a10 = this.f22868c.a();
        boolean z10 = bVar instanceof iq.a;
        int i10 = this.f22870e;
        boolean z11 = this.f22869d;
        bq.e<T> eVar = this.f22723b;
        if (z10) {
            eVar.d(new b((iq.a) bVar, a10, z11, i10));
        } else {
            eVar.d(new c(bVar, a10, z11, i10));
        }
    }
}
