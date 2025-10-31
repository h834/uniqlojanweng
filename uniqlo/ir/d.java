package ir;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: SingleDoOnError.java */
/* loaded from: classes2.dex */
public final class d<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17463a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super Throwable> f17464b;

    /* compiled from: SingleDoOnError.java */
    /* loaded from: classes2.dex */
    public final class a implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17465a;

        public a(wq.r<? super T> rVar) {
            this.f17465a = rVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            this.f17465a.b(bVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            try {
                d.this.f17464b.accept(th2);
            } catch (Throwable th3) {
                fe.b.o(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f17465a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17465a.onSuccess(t7);
        }
    }

    public d(wq.t<T> tVar, yq.e<? super Throwable> eVar) {
        this.f17463a = tVar;
        this.f17464b = eVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17463a.c(new a(rVar));
    }
}
