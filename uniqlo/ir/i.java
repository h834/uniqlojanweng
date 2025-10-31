package ir;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleFlatMapCompletable.java */
/* loaded from: classes2.dex */
public final class i<T> extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17483a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends wq.d> f17484b;

    /* compiled from: SingleFlatMapCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.r<T>, wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f17485a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.d> f17486b;

        public a(wq.c cVar, yq.j<? super T, ? extends wq.d> jVar) {
            this.f17485a = cVar;
            this.f17486b = jVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f17485a.a();
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            zq.b.replace(this, bVar);
        }

        public final boolean c() {
            return zq.b.isDisposed(get());
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17485a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            try {
                wq.d apply = this.f17486b.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null CompletableSource");
                wq.d dVar = apply;
                if (!c()) {
                    dVar.b(this);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                onError(th2);
            }
        }
    }

    public i(wq.t<T> tVar, yq.j<? super T, ? extends wq.d> jVar) {
        this.f17483a = tVar;
        this.f17484b = jVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        a aVar = new a(cVar, this.f17484b);
        cVar.b(aVar);
        this.f17483a.c(aVar);
    }
}
