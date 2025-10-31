package nq;

import aj.t;
import bq.o;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMapCompletable.java */
/* loaded from: classes2.dex */
public final class g<T> extends nq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.d> f25469b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25470c;

    public g(bq.n<T> nVar, fq.c<? super T, ? extends bq.d> cVar, boolean z10) {
        super(nVar);
        this.f25469b = cVar;
        this.f25470c = z10;
    }

    @Override // bq.m
    public final void e(o<? super T> oVar) {
        this.f25428a.d(new a(oVar, this.f25469b, this.f25470c));
    }

    /* compiled from: ObservableFlatMapCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends jq.b<T> implements o<T> {

        /* renamed from: a, reason: collision with root package name */
        public final o<? super T> f25471a;

        /* renamed from: c, reason: collision with root package name */
        public final fq.c<? super T, ? extends bq.d> f25473c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f25474d;

        /* renamed from: f, reason: collision with root package name */
        public dq.b f25476f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f25477i;

        /* renamed from: b, reason: collision with root package name */
        public final nr.c f25472b = new nr.c();

        /* renamed from: e, reason: collision with root package name */
        public final dq.a f25475e = new dq.a();

        /* compiled from: ObservableFlatMapCompletable.java */
        /* renamed from: nq.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0338a extends AtomicReference<dq.b> implements bq.c, dq.b {
            public C0338a() {
            }

            @Override // bq.c
            public final void a() {
                a aVar = a.this;
                aVar.f25475e.c(this);
                aVar.a();
            }

            @Override // bq.c
            public final void b(dq.b bVar) {
                gq.b.setOnce(this, bVar);
            }

            @Override // dq.b
            public final void dispose() {
                gq.b.dispose(this);
            }

            @Override // bq.c
            public final void onError(Throwable th2) {
                a aVar = a.this;
                aVar.f25475e.c(this);
                aVar.onError(th2);
            }
        }

        public a(o<? super T> oVar, fq.c<? super T, ? extends bq.d> cVar, boolean z10) {
            this.f25471a = oVar;
            this.f25473c = cVar;
            this.f25474d = z10;
            lazySet(1);
        }

        @Override // bq.o
        public final void a() {
            if (decrementAndGet() == 0) {
                nr.c cVar = this.f25472b;
                cVar.getClass();
                Throwable b9 = tq.e.b(cVar);
                o<? super T> oVar = this.f25471a;
                if (b9 != null) {
                    oVar.onError(b9);
                } else {
                    oVar.a();
                }
            }
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f25476f, bVar)) {
                this.f25476f = bVar;
                this.f25471a.b(this);
            }
        }

        @Override // bq.o
        public final void c(T t7) {
            try {
                bq.d apply = this.f25473c.apply(t7);
                t.Z(apply, "The mapper returned a null CompletableSource");
                bq.d dVar = apply;
                getAndIncrement();
                C0338a c0338a = new C0338a();
                if (!this.f25477i && this.f25475e.a(c0338a)) {
                    dVar.b(c0338a);
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f25476f.dispose();
                onError(th2);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f25477i = true;
            this.f25476f.dispose();
            this.f25475e.dispose();
        }

        @Override // iq.j
        public final boolean isEmpty() {
            return true;
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            nr.c cVar = this.f25472b;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                boolean z10 = this.f25474d;
                o<? super T> oVar = this.f25471a;
                if (z10) {
                    if (decrementAndGet() == 0) {
                        cVar.getClass();
                        oVar.onError(tq.e.b(cVar));
                        return;
                    }
                    return;
                }
                dispose();
                if (getAndSet(0) > 0) {
                    cVar.getClass();
                    oVar.onError(tq.e.b(cVar));
                    return;
                }
                return;
            }
            uq.a.b(th2);
        }

        @Override // iq.j
        public final T poll() {
            return null;
        }

        @Override // iq.f
        public final int requestFusion(int i10) {
            return i10 & 2;
        }

        @Override // iq.j
        public final void clear() {
        }
    }
}
