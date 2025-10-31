package ir;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: SingleOnErrorReturn.java */
/* loaded from: classes2.dex */
public final class r<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17513a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Throwable, ? extends T> f17514b;

    /* renamed from: c, reason: collision with root package name */
    public final T f17515c;

    /* compiled from: SingleOnErrorReturn.java */
    /* loaded from: classes2.dex */
    public final class a implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17516a;

        public a(wq.r<? super T> rVar) {
            this.f17516a = rVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            this.f17516a.b(bVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            T apply;
            r rVar = r.this;
            yq.j<? super Throwable, ? extends T> jVar = rVar.f17514b;
            wq.r<? super T> rVar2 = this.f17516a;
            if (jVar != null) {
                try {
                    apply = jVar.apply(th2);
                } catch (Throwable th3) {
                    fe.b.o(th3);
                    rVar2.onError(new CompositeException(th2, th3));
                    return;
                }
            } else {
                apply = rVar.f17515c;
            }
            if (apply == null) {
                NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                nullPointerException.initCause(th2);
                rVar2.onError(nullPointerException);
                return;
            }
            rVar2.onSuccess(apply);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17516a.onSuccess(t7);
        }
    }

    public r(wq.t<? extends T> tVar, yq.j<? super Throwable, ? extends T> jVar, T t7) {
        this.f17513a = tVar;
        this.f17514b = jVar;
        this.f17515c = t7;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17513a.c(new a(rVar));
    }
}
