package hr;

/* compiled from: ObservableTakeWhile.java */
/* loaded from: classes2.dex */
public final class v0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super T> f16513b;

    /* compiled from: ObservableTakeWhile.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16514a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.k<? super T> f16515b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16516c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16517d;

        public a(wq.n<? super T> nVar, yq.k<? super T> kVar) {
            this.f16514a = nVar;
            this.f16515b = kVar;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16517d) {
                return;
            }
            this.f16517d = true;
            this.f16514a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16516c, bVar)) {
                this.f16516c = bVar;
                this.f16514a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16517d) {
                return;
            }
            try {
                boolean test = this.f16515b.test(t7);
                wq.n<? super T> nVar = this.f16514a;
                if (!test) {
                    this.f16517d = true;
                    this.f16516c.dispose();
                    nVar.a();
                    return;
                }
                nVar.c(t7);
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16516c.dispose();
                onError(th2);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16516c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16517d) {
                rr.a.a(th2);
            } else {
                this.f16517d = true;
                this.f16514a.onError(th2);
            }
        }
    }

    public v0(wq.m<T> mVar, yq.k<? super T> kVar) {
        super(mVar);
        this.f16513b = kVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16513b));
    }
}
