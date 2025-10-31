package hr;

/* compiled from: ObservableTake.java */
/* loaded from: classes2.dex */
public final class u0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16497b;

    /* compiled from: ObservableTake.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16498a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f16499b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16500c;

        /* renamed from: d, reason: collision with root package name */
        public long f16501d;

        public a(wq.n<? super T> nVar, long j10) {
            this.f16498a = nVar;
            this.f16501d = j10;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16499b) {
                this.f16499b = true;
                this.f16500c.dispose();
                this.f16498a.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16500c, bVar)) {
                this.f16500c = bVar;
                long j10 = this.f16501d;
                wq.n<? super T> nVar = this.f16498a;
                if (j10 == 0) {
                    this.f16499b = true;
                    bVar.dispose();
                    zq.c.complete(nVar);
                    return;
                }
                nVar.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            boolean z10;
            if (!this.f16499b) {
                long j10 = this.f16501d;
                long j11 = j10 - 1;
                this.f16501d = j11;
                if (j10 > 0) {
                    if (j11 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.f16498a.c(t7);
                    if (z10) {
                        a();
                    }
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16500c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16499b) {
                rr.a.a(th2);
                return;
            }
            this.f16499b = true;
            this.f16500c.dispose();
            this.f16498a.onError(th2);
        }
    }

    public u0(tr.b bVar) {
        super(bVar);
        this.f16497b = 1L;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16497b));
    }
}
