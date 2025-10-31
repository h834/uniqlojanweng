package hr;

import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ObservableBufferTimed.java */
/* loaded from: classes2.dex */
public final class e<T, U extends Collection<? super T>> extends hr.a<T, U> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16195b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16196c;

    /* renamed from: d, reason: collision with root package name */
    public final TimeUnit f16197d;

    /* renamed from: e, reason: collision with root package name */
    public final wq.o f16198e;

    /* renamed from: f, reason: collision with root package name */
    public final yq.l<U> f16199f;

    /* renamed from: i, reason: collision with root package name */
    public final int f16200i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f16201p;

    /* compiled from: ObservableBufferTimed.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U extends Collection<? super T>> extends cr.l<T, U, U> implements Runnable, xq.b {

        /* renamed from: i, reason: collision with root package name */
        public final yq.l<U> f16202i;

        /* renamed from: p, reason: collision with root package name */
        public final long f16203p;

        /* renamed from: q, reason: collision with root package name */
        public final TimeUnit f16204q;

        /* renamed from: r, reason: collision with root package name */
        public final int f16205r;

        /* renamed from: s, reason: collision with root package name */
        public final boolean f16206s;

        /* renamed from: t, reason: collision with root package name */
        public final o.c f16207t;
        public U u;

        /* renamed from: v, reason: collision with root package name */
        public xq.b f16208v;

        /* renamed from: w, reason: collision with root package name */
        public xq.b f16209w;

        /* renamed from: x, reason: collision with root package name */
        public long f16210x;

        /* renamed from: y, reason: collision with root package name */
        public long f16211y;

        public a(qr.a aVar, yq.l lVar, long j10, TimeUnit timeUnit, int i10, boolean z10, o.c cVar) {
            super(aVar, new jr.a());
            this.f16202i = lVar;
            this.f16203p = j10;
            this.f16204q = timeUnit;
            this.f16205r = i10;
            this.f16206s = z10;
            this.f16207t = cVar;
        }

        @Override // wq.n
        public final void a() {
            U u;
            this.f16207t.dispose();
            synchronized (this) {
                u = this.u;
                this.u = null;
            }
            if (u != null) {
                this.f11273d.offer(u);
                this.f11275f = true;
                if (i()) {
                    a7.g.F(this.f11273d, this.f11272c, this, this);
                }
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            wq.n<? super V> nVar = this.f11272c;
            if (zq.b.validate(this.f16209w, bVar)) {
                this.f16209w = bVar;
                try {
                    U u = this.f16202i.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    this.u = u;
                    nVar.b(this);
                    o.c cVar = this.f16207t;
                    long j10 = this.f16203p;
                    this.f16208v = cVar.d(this, j10, j10, this.f16204q);
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    bVar.dispose();
                    zq.c.error(th2, nVar);
                    this.f16207t.dispose();
                }
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            synchronized (this) {
                U u = this.u;
                if (u == null) {
                    return;
                }
                u.add(t7);
                if (u.size() < this.f16205r) {
                    return;
                }
                this.u = null;
                this.f16210x++;
                if (this.f16206s) {
                    this.f16208v.dispose();
                }
                j(u, this);
                try {
                    U u10 = this.f16202i.get();
                    Objects.requireNonNull(u10, "The buffer supplied is null");
                    U u11 = u10;
                    synchronized (this) {
                        this.u = u11;
                        this.f16211y++;
                    }
                    if (this.f16206s) {
                        o.c cVar = this.f16207t;
                        long j10 = this.f16203p;
                        this.f16208v = cVar.d(this, j10, j10, this.f16204q);
                    }
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    this.f11272c.onError(th2);
                    dispose();
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f11274e) {
                this.f11274e = true;
                this.f16209w.dispose();
                this.f16207t.dispose();
                synchronized (this) {
                    this.u = null;
                }
            }
        }

        @Override // cr.l
        public final void h(Object obj, wq.n nVar) {
            nVar.c((Collection) obj);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            synchronized (this) {
                this.u = null;
            }
            this.f11272c.onError(th2);
            this.f16207t.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                U u = this.f16202i.get();
                Objects.requireNonNull(u, "The bufferSupplier returned a null buffer");
                U u10 = u;
                synchronized (this) {
                    U u11 = this.u;
                    if (u11 != null && this.f16210x == this.f16211y) {
                        this.u = u10;
                        j(u11, this);
                    }
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                dispose();
                this.f11272c.onError(th2);
            }
        }
    }

    /* compiled from: ObservableBufferTimed.java */
    /* loaded from: classes2.dex */
    public static final class b<T, U extends Collection<? super T>> extends cr.l<T, U, U> implements Runnable, xq.b {

        /* renamed from: i, reason: collision with root package name */
        public final yq.l<U> f16212i;

        /* renamed from: p, reason: collision with root package name */
        public final long f16213p;

        /* renamed from: q, reason: collision with root package name */
        public final TimeUnit f16214q;

        /* renamed from: r, reason: collision with root package name */
        public final wq.o f16215r;

        /* renamed from: s, reason: collision with root package name */
        public xq.b f16216s;

        /* renamed from: t, reason: collision with root package name */
        public U f16217t;
        public final AtomicReference<xq.b> u;

        public b(qr.a aVar, yq.l lVar, long j10, TimeUnit timeUnit, wq.o oVar) {
            super(aVar, new jr.a());
            this.u = new AtomicReference<>();
            this.f16212i = lVar;
            this.f16213p = j10;
            this.f16214q = timeUnit;
            this.f16215r = oVar;
        }

        @Override // wq.n
        public final void a() {
            U u;
            synchronized (this) {
                u = this.f16217t;
                this.f16217t = null;
            }
            if (u != null) {
                this.f11273d.offer(u);
                this.f11275f = true;
                if (i()) {
                    a7.g.F(this.f11273d, this.f11272c, null, this);
                }
            }
            zq.b.dispose(this.u);
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            wq.n<? super V> nVar = this.f11272c;
            if (zq.b.validate(this.f16216s, bVar)) {
                this.f16216s = bVar;
                try {
                    U u = this.f16212i.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    this.f16217t = u;
                    nVar.b(this);
                    AtomicReference<xq.b> atomicReference = this.u;
                    if (!zq.b.isDisposed(atomicReference.get())) {
                        wq.o oVar = this.f16215r;
                        long j10 = this.f16213p;
                        zq.b.set(atomicReference, oVar.d(this, j10, j10, this.f16214q));
                    }
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    dispose();
                    zq.c.error(th2, nVar);
                }
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            synchronized (this) {
                U u = this.f16217t;
                if (u == null) {
                    return;
                }
                u.add(t7);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this.u);
            this.f16216s.dispose();
        }

        @Override // cr.l
        public final void h(Object obj, wq.n nVar) {
            this.f11272c.c((Collection) obj);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            synchronized (this) {
                this.f16217t = null;
            }
            this.f11272c.onError(th2);
            zq.b.dispose(this.u);
        }

        @Override // java.lang.Runnable
        public final void run() {
            U u;
            try {
                U u10 = this.f16212i.get();
                Objects.requireNonNull(u10, "The bufferSupplier returned a null buffer");
                U u11 = u10;
                synchronized (this) {
                    u = this.f16217t;
                    if (u != null) {
                        this.f16217t = u11;
                    }
                }
                if (u == null) {
                    zq.b.dispose(this.u);
                    return;
                }
                AtomicInteger atomicInteger = (AtomicInteger) this.f37430b;
                int i10 = atomicInteger.get();
                wq.n<? super V> nVar = this.f11272c;
                br.e<U> eVar = this.f11273d;
                if (i10 == 0 && atomicInteger.compareAndSet(0, 1)) {
                    h(u, nVar);
                    if (((AtomicInteger) this.f37430b).addAndGet(-1) == 0) {
                        return;
                    }
                } else {
                    eVar.offer(u);
                    if (!i()) {
                        return;
                    }
                }
                a7.g.F(eVar, nVar, this, this);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f11272c.onError(th2);
                dispose();
            }
        }
    }

    /* compiled from: ObservableBufferTimed.java */
    /* loaded from: classes2.dex */
    public static final class c<T, U extends Collection<? super T>> extends cr.l<T, U, U> implements Runnable, xq.b {

        /* renamed from: i, reason: collision with root package name */
        public final yq.l<U> f16218i;

        /* renamed from: p, reason: collision with root package name */
        public final long f16219p;

        /* renamed from: q, reason: collision with root package name */
        public final long f16220q;

        /* renamed from: r, reason: collision with root package name */
        public final TimeUnit f16221r;

        /* renamed from: s, reason: collision with root package name */
        public final o.c f16222s;

        /* renamed from: t, reason: collision with root package name */
        public final LinkedList f16223t;
        public xq.b u;

        /* compiled from: ObservableBufferTimed.java */
        /* loaded from: classes2.dex */
        public final class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final U f16224a;

            public a(U u) {
                this.f16224a = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c.this) {
                    c.this.f16223t.remove(this.f16224a);
                }
                c cVar = c.this;
                cVar.j(this.f16224a, cVar.f16222s);
            }
        }

        /* compiled from: ObservableBufferTimed.java */
        /* loaded from: classes2.dex */
        public final class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final U f16226a;

            public b(U u) {
                this.f16226a = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c.this) {
                    c.this.f16223t.remove(this.f16226a);
                }
                c cVar = c.this;
                cVar.j(this.f16226a, cVar.f16222s);
            }
        }

        public c(qr.a aVar, yq.l lVar, long j10, long j11, TimeUnit timeUnit, o.c cVar) {
            super(aVar, new jr.a());
            this.f16218i = lVar;
            this.f16219p = j10;
            this.f16220q = j11;
            this.f16221r = timeUnit;
            this.f16222s = cVar;
            this.f16223t = new LinkedList();
        }

        @Override // wq.n
        public final void a() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f16223t);
                this.f16223t.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.f11273d.offer((Collection) it.next());
            }
            this.f11275f = true;
            if (i()) {
                a7.g.F(this.f11273d, this.f11272c, this.f16222s, this);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            o.c cVar = this.f16222s;
            wq.n<? super V> nVar = this.f11272c;
            if (zq.b.validate(this.u, bVar)) {
                this.u = bVar;
                try {
                    U u = this.f16218i.get();
                    Objects.requireNonNull(u, "The buffer supplied is null");
                    U u10 = u;
                    this.f16223t.add(u10);
                    nVar.b(this);
                    o.c cVar2 = this.f16222s;
                    long j10 = this.f16220q;
                    cVar2.d(this, j10, j10, this.f16221r);
                    cVar.c(new b(u10), this.f16219p, this.f16221r);
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    bVar.dispose();
                    zq.c.error(th2, nVar);
                    cVar.dispose();
                }
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            synchronized (this) {
                Iterator it = this.f16223t.iterator();
                while (it.hasNext()) {
                    ((Collection) it.next()).add(t7);
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            if (!this.f11274e) {
                this.f11274e = true;
                synchronized (this) {
                    this.f16223t.clear();
                }
                this.u.dispose();
                this.f16222s.dispose();
            }
        }

        @Override // cr.l
        public final void h(Object obj, wq.n nVar) {
            nVar.c((Collection) obj);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f11275f = true;
            synchronized (this) {
                this.f16223t.clear();
            }
            this.f11272c.onError(th2);
            this.f16222s.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f11274e) {
                return;
            }
            try {
                U u = this.f16218i.get();
                Objects.requireNonNull(u, "The bufferSupplier returned a null buffer");
                U u10 = u;
                synchronized (this) {
                    if (this.f11274e) {
                        return;
                    }
                    this.f16223t.add(u10);
                    this.f16222s.c(new a(u10), this.f16219p, this.f16221r);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f11272c.onError(th2);
                dispose();
            }
        }
    }

    public e(tr.b bVar, TimeUnit timeUnit, kr.b bVar2, yq.l lVar) {
        super(bVar);
        this.f16195b = 1L;
        this.f16196c = 1L;
        this.f16197d = timeUnit;
        this.f16198e = bVar2;
        this.f16199f = lVar;
        this.f16200i = a.e.API_PRIORITY_OTHER;
        this.f16201p = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super U> nVar) {
        long j10 = this.f16195b;
        long j11 = this.f16196c;
        wq.m<T> mVar = this.f16145a;
        if (j10 == j11 && this.f16200i == Integer.MAX_VALUE) {
            mVar.d(new b(new qr.a(nVar), this.f16199f, j10, this.f16197d, this.f16198e));
            return;
        }
        o.c a10 = this.f16198e.a();
        long j12 = this.f16195b;
        long j13 = this.f16196c;
        if (j12 == j13) {
            mVar.d(new a(new qr.a(nVar), this.f16199f, j12, this.f16197d, this.f16200i, this.f16201p, a10));
        } else {
            mVar.d(new c(new qr.a(nVar), this.f16199f, j12, j13, this.f16197d, a10));
        }
    }
}
