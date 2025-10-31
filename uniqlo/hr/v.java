package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMapCompletableCompletable.java */
/* loaded from: classes2.dex */
public final class v<T> extends wq.b implements br.a<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16502a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.d> f16503b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16504c = false;

    /* compiled from: ObservableFlatMapCompletableCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicInteger implements xq.b, wq.n<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f16505a;

        /* renamed from: c, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.d> f16507c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f16508d;

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16510f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f16511i;

        /* renamed from: b, reason: collision with root package name */
        public final nr.c f16506b = new nr.c();

        /* renamed from: e, reason: collision with root package name */
        public final xq.a f16509e = new xq.a();

        /* compiled from: ObservableFlatMapCompletableCompletable.java */
        /* renamed from: hr.v$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0225a extends AtomicReference<xq.b> implements wq.c, xq.b {
            public C0225a() {
            }

            @Override // wq.c, wq.h
            public final void a() {
                a aVar = a.this;
                aVar.f16509e.a(this);
                aVar.a();
            }

            @Override // wq.c
            public final void b(xq.b bVar) {
                zq.b.setOnce(this, bVar);
            }

            @Override // xq.b
            public final void dispose() {
                zq.b.dispose(this);
            }

            @Override // wq.c
            public final void onError(Throwable th2) {
                a aVar = a.this;
                aVar.f16509e.a(this);
                aVar.onError(th2);
            }
        }

        public a(wq.c cVar, yq.j<? super T, ? extends wq.d> jVar, boolean z10) {
            this.f16505a = cVar;
            this.f16507c = jVar;
            this.f16508d = z10;
            lazySet(1);
        }

        @Override // wq.n
        public final void a() {
            if (decrementAndGet() == 0) {
                this.f16506b.f(this.f16505a);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16510f, bVar)) {
                this.f16510f = bVar;
                this.f16505a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            try {
                wq.d apply = this.f16507c.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null CompletableSource");
                wq.d dVar = apply;
                getAndIncrement();
                C0225a c0225a = new C0225a();
                if (!this.f16511i && this.f16509e.b(c0225a)) {
                    dVar.b(c0225a);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16510f.dispose();
                onError(th2);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16511i = true;
            this.f16510f.dispose();
            this.f16509e.dispose();
            this.f16506b.d();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16506b.c(th2)) {
                if (this.f16508d) {
                    if (decrementAndGet() == 0) {
                        this.f16506b.f(this.f16505a);
                    }
                } else {
                    this.f16511i = true;
                    this.f16510f.dispose();
                    this.f16509e.dispose();
                    this.f16506b.f(this.f16505a);
                }
            }
        }
    }

    public v(wq.m mVar, yq.j jVar) {
        this.f16502a = mVar;
        this.f16503b = jVar;
    }

    @Override // br.a
    public final wq.j<T> a() {
        return new u(this.f16502a, this.f16503b, this.f16504c);
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f16502a.d(new a(cVar, this.f16503b, this.f16504c));
    }
}
