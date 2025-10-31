package nq;

import aj.t;
import bq.o;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMapCompletableCompletable.java */
/* loaded from: classes2.dex */
public final class h<T> extends bq.b implements iq.d<T> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.n<T> f25479a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.d> f25480b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f25481c = false;

    /* compiled from: ObservableFlatMapCompletableCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicInteger implements dq.b, o<T> {

        /* renamed from: a, reason: collision with root package name */
        public final bq.c f25482a;

        /* renamed from: c, reason: collision with root package name */
        public final fq.c<? super T, ? extends bq.d> f25484c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f25485d;

        /* renamed from: f, reason: collision with root package name */
        public dq.b f25487f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f25488i;

        /* renamed from: b, reason: collision with root package name */
        public final nr.c f25483b = new nr.c();

        /* renamed from: e, reason: collision with root package name */
        public final dq.a f25486e = new dq.a();

        /* compiled from: ObservableFlatMapCompletableCompletable.java */
        /* renamed from: nq.h$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0339a extends AtomicReference<dq.b> implements bq.c, dq.b {
            public C0339a() {
            }

            @Override // bq.c
            public final void a() {
                a aVar = a.this;
                aVar.f25486e.c(this);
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
                aVar.f25486e.c(this);
                aVar.onError(th2);
            }
        }

        public a(bq.c cVar, fq.c<? super T, ? extends bq.d> cVar2, boolean z10) {
            this.f25482a = cVar;
            this.f25484c = cVar2;
            this.f25485d = z10;
            lazySet(1);
        }

        @Override // bq.o
        public final void a() {
            if (decrementAndGet() == 0) {
                nr.c cVar = this.f25483b;
                cVar.getClass();
                Throwable b9 = tq.e.b(cVar);
                bq.c cVar2 = this.f25482a;
                if (b9 != null) {
                    cVar2.onError(b9);
                } else {
                    cVar2.a();
                }
            }
        }

        @Override // bq.o
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f25487f, bVar)) {
                this.f25487f = bVar;
                this.f25482a.b(this);
            }
        }

        @Override // bq.o
        public final void c(T t7) {
            try {
                bq.d apply = this.f25484c.apply(t7);
                t.Z(apply, "The mapper returned a null CompletableSource");
                bq.d dVar = apply;
                getAndIncrement();
                C0339a c0339a = new C0339a();
                if (!this.f25488i && this.f25486e.a(c0339a)) {
                    dVar.b(c0339a);
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                this.f25487f.dispose();
                onError(th2);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f25488i = true;
            this.f25487f.dispose();
            this.f25486e.dispose();
        }

        @Override // bq.o
        public final void onError(Throwable th2) {
            nr.c cVar = this.f25483b;
            cVar.getClass();
            if (tq.e.a(cVar, th2)) {
                boolean z10 = this.f25485d;
                bq.c cVar2 = this.f25482a;
                if (z10) {
                    if (decrementAndGet() == 0) {
                        cVar.getClass();
                        cVar2.onError(tq.e.b(cVar));
                        return;
                    }
                    return;
                }
                dispose();
                if (getAndSet(0) > 0) {
                    cVar.getClass();
                    cVar2.onError(tq.e.b(cVar));
                    return;
                }
                return;
            }
            uq.a.b(th2);
        }
    }

    public h(k kVar, a1.g gVar) {
        this.f25479a = kVar;
        this.f25480b = gVar;
    }

    @Override // iq.d
    public final bq.m<T> a() {
        return new g(this.f25479a, this.f25480b, this.f25481c);
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        this.f25479a.d(new a(cVar, this.f25480b, this.f25481c));
    }
}
