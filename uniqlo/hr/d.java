package hr;

/* compiled from: ObservableAnySingle.java */
/* loaded from: classes2.dex */
public final class d<T> extends wq.p<Boolean> implements br.a<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.m<T> f16183a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super T> f16184b;

    /* compiled from: ObservableAnySingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super Boolean> f16185a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.k<? super T> f16186b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16187c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16188d;

        public a(wq.r<? super Boolean> rVar, yq.k<? super T> kVar) {
            this.f16185a = rVar;
            this.f16186b = kVar;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16188d) {
                this.f16188d = true;
                this.f16185a.onSuccess(Boolean.FALSE);
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16187c, bVar)) {
                this.f16187c = bVar;
                this.f16185a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16188d) {
                return;
            }
            try {
                if (this.f16186b.test(t7)) {
                    this.f16188d = true;
                    this.f16187c.dispose();
                    this.f16185a.onSuccess(Boolean.TRUE);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16187c.dispose();
                onError(th2);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16187c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16188d) {
                rr.a.a(th2);
            } else {
                this.f16188d = true;
                this.f16185a.onError(th2);
            }
        }
    }

    public d(tr.a aVar, c8.u uVar) {
        this.f16183a = aVar;
        this.f16184b = uVar;
    }

    @Override // br.a
    public final wq.j<Boolean> a() {
        return new c(this.f16183a, this.f16184b);
    }

    @Override // wq.p
    public final void j(wq.r<? super Boolean> rVar) {
        this.f16183a.d(new a(rVar, this.f16184b));
    }
}
