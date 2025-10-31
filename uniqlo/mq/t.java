package mq;

/* compiled from: MaybeToFlowable.java */
/* loaded from: classes2.dex */
public final class t<T> extends bq.e<T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.l<T> f23681b;

    /* compiled from: MaybeToFlowable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends sq.c<T> implements bq.k<T> {

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23682c;

        public a(qt.b<? super T> bVar) {
            super(bVar);
        }

        @Override // bq.k
        public final void a() {
            this.f31324a.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23682c, bVar)) {
                this.f23682c = bVar;
                this.f31324a.d(this);
            }
        }

        @Override // qt.c
        public final void cancel() {
            set(4);
            this.f31325b = null;
            this.f23682c.dispose();
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f31324a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            f(t7);
        }
    }

    public t(bq.i iVar) {
        this.f23681b = iVar;
    }

    @Override // bq.e
    public final void e(qt.b<? super T> bVar) {
        this.f23681b.a(new a(bVar));
    }
}
