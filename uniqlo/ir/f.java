package ir;

/* compiled from: SingleDoOnSuccess.java */
/* loaded from: classes2.dex */
public final class f<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17472a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super T> f17473b;

    /* compiled from: SingleDoOnSuccess.java */
    /* loaded from: classes2.dex */
    public final class a implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17474a;

        public a(wq.r<? super T> rVar) {
            this.f17474a = rVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            this.f17474a.b(bVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17474a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            wq.r<? super T> rVar = this.f17474a;
            try {
                f.this.f17473b.accept(t7);
                rVar.onSuccess(t7);
            } catch (Throwable th2) {
                fe.b.o(th2);
                rVar.onError(th2);
            }
        }
    }

    public f(wq.t<T> tVar, yq.e<? super T> eVar) {
        this.f17472a = tVar;
        this.f17473b = eVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17472a.c(new a(rVar));
    }
}
