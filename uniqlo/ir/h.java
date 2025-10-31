package ir;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleFlatMap.java */
/* loaded from: classes2.dex */
public final class h<T, R> extends wq.p<R> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17477a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.t<? extends R>> f17478b;

    /* compiled from: SingleFlatMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicReference<xq.b> implements wq.r<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super R> f17479a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.t<? extends R>> f17480b;

        /* compiled from: SingleFlatMap.java */
        /* renamed from: ir.h$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0247a<R> implements wq.r<R> {

            /* renamed from: a, reason: collision with root package name */
            public final AtomicReference<xq.b> f17481a;

            /* renamed from: b, reason: collision with root package name */
            public final wq.r<? super R> f17482b;

            public C0247a(AtomicReference<xq.b> atomicReference, wq.r<? super R> rVar) {
                this.f17481a = atomicReference;
                this.f17482b = rVar;
            }

            @Override // wq.r
            public final void b(xq.b bVar) {
                zq.b.replace(this.f17481a, bVar);
            }

            @Override // wq.r
            public final void onError(Throwable th2) {
                this.f17482b.onError(th2);
            }

            @Override // wq.r
            public final void onSuccess(R r10) {
                this.f17482b.onSuccess(r10);
            }
        }

        public a(wq.r<? super R> rVar, yq.j<? super T, ? extends wq.t<? extends R>> jVar) {
            this.f17479a = rVar;
            this.f17480b = jVar;
        }

        public final boolean a() {
            return zq.b.isDisposed(get());
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f17479a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17479a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            wq.r<? super R> rVar = this.f17479a;
            try {
                wq.t<? extends R> apply = this.f17480b.apply(t7);
                Objects.requireNonNull(apply, "The single returned by the mapper is null");
                wq.t<? extends R> tVar = apply;
                if (!a()) {
                    tVar.c(new C0247a(this, rVar));
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                rVar.onError(th2);
            }
        }
    }

    public h(wq.t<? extends T> tVar, yq.j<? super T, ? extends wq.t<? extends R>> jVar) {
        this.f17478b = jVar;
        this.f17477a = tVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super R> rVar) {
        this.f17477a.c(new a(rVar, this.f17478b));
    }
}
