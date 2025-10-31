package hr;

/* compiled from: ObservableIgnoreElements.java */
/* loaded from: classes2.dex */
public final class b0<T> extends hr.a<T, T> {
    public b0(wq.m<T> mVar) {
        super(mVar);
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar));
    }

    /* compiled from: ObservableIgnoreElements.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16173a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f16174b;

        public a(wq.n<? super T> nVar) {
            this.f16173a = nVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16173a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            this.f16174b = bVar;
            this.f16173a.b(this);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16174b.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16173a.onError(th2);
        }

        @Override // wq.n
        public final void c(T t7) {
        }
    }
}
