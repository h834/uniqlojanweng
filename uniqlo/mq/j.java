package mq;

/* compiled from: MaybeFromCompletable.java */
/* loaded from: classes2.dex */
public final class j<T> extends bq.i<T> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.d f23637a;

    /* compiled from: MaybeFromCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements bq.c, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23638a;

        /* renamed from: b, reason: collision with root package name */
        public dq.b f23639b;

        public a(bq.k<? super T> kVar) {
            this.f23638a = kVar;
        }

        @Override // bq.c
        public final void a() {
            this.f23639b = gq.b.DISPOSED;
            this.f23638a.a();
        }

        @Override // bq.c
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23639b, bVar)) {
                this.f23639b = bVar;
                this.f23638a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            this.f23639b.dispose();
            this.f23639b = gq.b.DISPOSED;
        }

        @Override // bq.c
        public final void onError(Throwable th2) {
            this.f23639b = gq.b.DISPOSED;
            this.f23638a.onError(th2);
        }
    }

    public j(bq.b bVar) {
        this.f23637a = bVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        this.f23637a.b(new a(kVar));
    }
}
