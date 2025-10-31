package mq;

/* compiled from: MaybeMap.java */
/* loaded from: classes2.dex */
public final class n<T, R> extends mq.a<T, R> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends R> f23646b;

    /* compiled from: MaybeMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super R> f23647a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends R> f23648b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23649c;

        public a(bq.k<? super R> kVar, fq.c<? super T, ? extends R> cVar) {
            this.f23647a = kVar;
            this.f23648b = cVar;
        }

        @Override // bq.k
        public final void a() {
            this.f23647a.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23649c, bVar)) {
                this.f23649c = bVar;
                this.f23647a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            dq.b bVar = this.f23649c;
            this.f23649c = gq.b.DISPOSED;
            bVar.dispose();
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23647a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            bq.k<? super R> kVar = this.f23647a;
            try {
                R apply = this.f23648b.apply(t7);
                aj.t.Z(apply, "The mapper returned a null item");
                kVar.onSuccess(apply);
            } catch (Throwable th2) {
                a7.g.P(th2);
                kVar.onError(th2);
            }
        }
    }

    public n(bq.l<T> lVar, fq.c<? super T, ? extends R> cVar) {
        super(lVar);
        this.f23646b = cVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super R> kVar) {
        this.f23611a.a(new a(kVar, this.f23646b));
    }
}
