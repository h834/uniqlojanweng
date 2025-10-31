package hr;

/* compiled from: ObservableAny.java */
/* loaded from: classes2.dex */
public final class c<T> extends hr.a<T, Boolean> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super T> f16175b;

    /* compiled from: ObservableAny.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super Boolean> f16176a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.k<? super T> f16177b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16178c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f16179d;

        public a(wq.n<? super Boolean> nVar, yq.k<? super T> kVar) {
            this.f16176a = nVar;
            this.f16177b = kVar;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f16179d) {
                this.f16179d = true;
                Boolean bool = Boolean.FALSE;
                wq.n<? super Boolean> nVar = this.f16176a;
                nVar.c(bool);
                nVar.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16178c, bVar)) {
                this.f16178c = bVar;
                this.f16176a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16179d) {
                return;
            }
            try {
                if (this.f16177b.test(t7)) {
                    this.f16179d = true;
                    this.f16178c.dispose();
                    Boolean bool = Boolean.TRUE;
                    wq.n<? super Boolean> nVar = this.f16176a;
                    nVar.c(bool);
                    nVar.a();
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                this.f16178c.dispose();
                onError(th2);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16178c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16179d) {
                rr.a.a(th2);
            } else {
                this.f16179d = true;
                this.f16176a.onError(th2);
            }
        }
    }

    public c(wq.m<T> mVar, yq.k<? super T> kVar) {
        super(mVar);
        this.f16175b = kVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super Boolean> nVar) {
        this.f16145a.d(new a(nVar, this.f16175b));
    }
}
