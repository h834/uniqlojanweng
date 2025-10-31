package hr;

/* compiled from: ObservableSkip.java */
/* loaded from: classes2.dex */
public final class r0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16433b;

    /* compiled from: ObservableSkip.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16434a;

        /* renamed from: b, reason: collision with root package name */
        public long f16435b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16436c;

        public a(wq.n<? super T> nVar, long j10) {
            this.f16434a = nVar;
            this.f16435b = j10;
        }

        @Override // wq.n
        public final void a() {
            this.f16434a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16436c, bVar)) {
                this.f16436c = bVar;
                this.f16434a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            long j10 = this.f16435b;
            if (j10 != 0) {
                this.f16435b = j10 - 1;
            } else {
                this.f16434a.c(t7);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16436c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16434a.onError(th2);
        }
    }

    public r0(h0 h0Var) {
        super(h0Var);
        this.f16433b = 1L;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16433b));
    }
}
