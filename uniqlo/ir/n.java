package ir;

import java.util.Objects;

/* compiled from: SingleMap.java */
/* loaded from: classes2.dex */
public final class n<T, R> extends wq.p<R> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17500a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends R> f17501b;

    /* compiled from: SingleMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super R> f17502a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends R> f17503b;

        public a(wq.r<? super R> rVar, yq.j<? super T, ? extends R> jVar) {
            this.f17502a = rVar;
            this.f17503b = jVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            this.f17502a.b(bVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17502a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            try {
                R apply = this.f17503b.apply(t7);
                Objects.requireNonNull(apply, "The mapper function returned a null value.");
                this.f17502a.onSuccess(apply);
            } catch (Throwable th2) {
                fe.b.o(th2);
                onError(th2);
            }
        }
    }

    public n(wq.t<? extends T> tVar, yq.j<? super T, ? extends R> jVar) {
        this.f17500a = tVar;
        this.f17501b = jVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super R> rVar) {
        this.f17500a.c(new a(rVar, this.f17501b));
    }
}
