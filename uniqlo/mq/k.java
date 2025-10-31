package mq;

/* compiled from: MaybeIsEmpty.java */
/* loaded from: classes2.dex */
public final class k<T> extends mq.a<T, Boolean> {

    /* compiled from: MaybeIsEmpty.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super Boolean> f23640a;

        /* renamed from: b, reason: collision with root package name */
        public dq.b f23641b;

        public a(bq.k<? super Boolean> kVar) {
            this.f23640a = kVar;
        }

        @Override // bq.k
        public final void a() {
            this.f23640a.onSuccess(Boolean.TRUE);
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23641b, bVar)) {
                this.f23641b = bVar;
                this.f23640a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f23641b.dispose();
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23640a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            this.f23640a.onSuccess(Boolean.FALSE);
        }
    }

    public k(bq.l<T> lVar) {
        super(lVar);
    }

    @Override // bq.i
    public final void g(bq.k<? super Boolean> kVar) {
        this.f23611a.a(new a(kVar));
    }
}
