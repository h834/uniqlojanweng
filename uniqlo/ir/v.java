package ir;

/* compiled from: SingleToObservable.java */
/* loaded from: classes2.dex */
public final class v<T> extends wq.j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17531a;

    /* compiled from: SingleToObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends cr.h<T> implements wq.r<T> {

        /* renamed from: c, reason: collision with root package name */
        public xq.b f17532c;

        public a(wq.n<? super T> nVar) {
            super(nVar);
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f17532c, bVar)) {
                this.f17532c = bVar;
                this.f11262a.b(this);
            }
        }

        @Override // cr.h, xq.b
        public final void dispose() {
            super.dispose();
            this.f17532c.dispose();
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            if ((get() & 54) != 0) {
                rr.a.a(th2);
            } else {
                lazySet(2);
                this.f11262a.onError(th2);
            }
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            d(t7);
        }
    }

    public v(wq.p pVar) {
        this.f17531a = pVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f17531a.c(new a(nVar));
    }
}
