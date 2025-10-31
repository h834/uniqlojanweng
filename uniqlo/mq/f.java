package mq;

/* compiled from: MaybeFilterSingle.java */
/* loaded from: classes2.dex */
public final class f<T> extends bq.i<T> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.s<T> f23622a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.d<? super T> f23623b;

    /* compiled from: MaybeFilterSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.r<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23624a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.d<? super T> f23625b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23626c;

        public a(bq.k<? super T> kVar, fq.d<? super T> dVar) {
            this.f23624a = kVar;
            this.f23625b = dVar;
        }

        @Override // bq.r
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23626c, bVar)) {
                this.f23626c = bVar;
                this.f23624a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            dq.b bVar = this.f23626c;
            this.f23626c = gq.b.DISPOSED;
            bVar.dispose();
        }

        @Override // bq.r
        public final void onError(Throwable th2) {
            this.f23624a.onError(th2);
        }

        @Override // bq.r
        public final void onSuccess(T t7) {
            bq.k<? super T> kVar = this.f23624a;
            try {
                if (this.f23625b.test(t7)) {
                    kVar.onSuccess(t7);
                } else {
                    kVar.a();
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                kVar.onError(th2);
            }
        }
    }

    public f(bq.s<T> sVar, fq.d<? super T> dVar) {
        this.f23622a = sVar;
        this.f23623b = dVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23622a.c(new a(kVar, this.f23623b));
    }
}
