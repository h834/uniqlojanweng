package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableFlatMapCompletable.java */
/* loaded from: classes2.dex */
public final class u<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.d> f16487b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f16488c;

    public u(wq.m<T> mVar, yq.j<? super T, ? extends wq.d> jVar, boolean z10) {
        super(mVar);
        this.f16487b = jVar;
        this.f16488c = z10;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16487b, this.f16488c));
    }

    /* compiled from: ObservableFlatMapCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends cr.b<T> implements wq.n<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16489a;

        /* renamed from: c, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.d> f16491c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f16492d;

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16494f;

        /* renamed from: i, reason: collision with root package name */
        public volatile boolean f16495i;

        /* renamed from: b, reason: collision with root package name */
        public final nr.c f16490b = new nr.c();

        /* renamed from: e, reason: collision with root package name */
        public final xq.a f16493e = new xq.a();

        /* compiled from: ObservableFlatMapCompletable.java */
        /* renamed from: hr.u$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0224a extends AtomicReference<xq.b> implements wq.c, xq.b {
            public C0224a() {
            }

            @Override // wq.c, wq.h
            public final void a() {
                a aVar = a.this;
                aVar.f16493e.a(this);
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
                aVar.f16493e.a(this);
                aVar.onError(th2);
            }
        }

        public a(wq.n<? super T> nVar, yq.j<? super T, ? extends wq.d> jVar, boolean z10) {
            this.f16489a = nVar;
            this.f16491c = jVar;
            this.f16492d = z10;
            lazySet(1);
        }

        @Override // wq.n
        public final void a() {
            if (decrementAndGet() == 0) {
                this.f16490b.g(this.f16489a);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16494f, bVar)) {
                this.f16494f = bVar;
                this.f16489a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            try {
                wq.d apply = this.f16491c.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null CompletableSource");
                wq.d dVar = apply;
                getAndIncrement();
                C0224a c0224a = new C0224a();
                if (!this.f16495i && this.f16493e.b(c0224a)) {
                    dVar.b(c0224a);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16494f.dispose();
                onError(th2);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16495i = true;
            this.f16494f.dispose();
            this.f16493e.dispose();
            this.f16490b.d();
        }

        @Override // br.f
        public final boolean isEmpty() {
            return true;
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16490b.c(th2)) {
                if (this.f16492d) {
                    if (decrementAndGet() == 0) {
                        this.f16490b.g(this.f16489a);
                    }
                } else {
                    this.f16495i = true;
                    this.f16494f.dispose();
                    this.f16493e.dispose();
                    this.f16490b.g(this.f16489a);
                }
            }
        }

        @Override // br.f
        public final T poll() {
            return null;
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            return i10 & 2;
        }

        @Override // br.f
        public final void clear() {
        }
    }
}
