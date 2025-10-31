package ir;

/* compiled from: SingleHide.java */
/* loaded from: classes2.dex */
public final class l<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17496a;

    /* compiled from: SingleHide.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.r<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17497a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f17498b;

        public a(wq.r<? super T> rVar) {
            this.f17497a = rVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f17498b, bVar)) {
                this.f17498b = bVar;
                this.f17497a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f17498b.dispose();
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17497a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17497a.onSuccess(t7);
        }
    }

    public l(tr.c cVar) {
        this.f17496a = cVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17496a.c(new a(rVar));
    }
}
