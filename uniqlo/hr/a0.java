package hr;

/* compiled from: ObservableHide.java */
/* loaded from: classes2.dex */
public final class a0<T> extends hr.a<T, T> {

    /* compiled from: ObservableHide.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16146a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f16147b;

        public a(wq.n<? super T> nVar) {
            this.f16146a = nVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16146a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16147b, bVar)) {
                this.f16147b = bVar;
                this.f16146a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16146a.c(t7);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16147b.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16146a.onError(th2);
        }
    }

    public a0(wq.j jVar) {
        super(jVar);
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar));
    }
}
