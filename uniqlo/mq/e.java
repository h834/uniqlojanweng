package mq;

/* compiled from: MaybeFilter.java */
/* loaded from: classes2.dex */
public final class e<T> extends mq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.d<? super T> f23618b;

    /* compiled from: MaybeFilter.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23619a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.d<? super T> f23620b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23621c;

        public a(bq.k<? super T> kVar, fq.d<? super T> dVar) {
            this.f23619a = kVar;
            this.f23620b = dVar;
        }

        @Override // bq.k
        public final void a() {
            this.f23619a.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23621c, bVar)) {
                this.f23621c = bVar;
                this.f23619a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            dq.b bVar = this.f23621c;
            this.f23621c = gq.b.DISPOSED;
            bVar.dispose();
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23619a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            bq.k<? super T> kVar = this.f23619a;
            try {
                if (this.f23620b.test(t7)) {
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

    public e(bq.l<T> lVar, fq.d<? super T> dVar) {
        super(lVar);
        this.f23618b = dVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23611a.a(new a(kVar, this.f23618b));
    }
}
