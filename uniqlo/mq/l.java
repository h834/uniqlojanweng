package mq;

/* compiled from: MaybeIsEmptySingle.java */
/* loaded from: classes2.dex */
public final class l<T> extends bq.q<Boolean> implements iq.c<Boolean> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.l<T> f23642a;

    /* compiled from: MaybeIsEmptySingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.r<? super Boolean> f23643a;

        /* renamed from: b, reason: collision with root package name */
        public dq.b f23644b;

        public a(bq.r<? super Boolean> rVar) {
            this.f23643a = rVar;
        }

        @Override // bq.k
        public final void a() {
            this.f23644b = gq.b.DISPOSED;
            this.f23643a.onSuccess(Boolean.TRUE);
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23644b, bVar)) {
                this.f23644b = bVar;
                this.f23643a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f23644b.dispose();
            this.f23644b = gq.b.DISPOSED;
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23644b = gq.b.DISPOSED;
            this.f23643a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            this.f23644b = gq.b.DISPOSED;
            this.f23643a.onSuccess(Boolean.FALSE);
        }
    }

    public l(bq.i iVar) {
        this.f23642a = iVar;
    }

    @Override // iq.c
    public final k b() {
        return new k(this.f23642a);
    }

    @Override // bq.q
    public final void e(bq.r<? super Boolean> rVar) {
        this.f23642a.a(new a(rVar));
    }
}
