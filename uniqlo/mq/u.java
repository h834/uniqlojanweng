package mq;

/* compiled from: MaybeToObservable.java */
/* loaded from: classes2.dex */
public final class u<T> extends bq.m<T> {

    /* renamed from: a, reason: collision with root package name */
    public final bq.l<T> f23683a;

    /* compiled from: MaybeToObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends jq.d<T> implements bq.k<T> {

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23684c;

        public a(bq.o<? super T> oVar) {
            super(oVar);
        }

        @Override // bq.k
        public final void a() {
            if ((get() & 54) == 0) {
                lazySet(2);
                this.f20511a.a();
            }
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23684c, bVar)) {
                this.f23684c = bVar;
                this.f20511a.b(this);
            }
        }

        @Override // dq.b
        public final void dispose() {
            set(4);
            this.f20512b = null;
            this.f23684c.dispose();
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            if ((get() & 54) != 0) {
                uq.a.b(th2);
            } else {
                lazySet(2);
                this.f20511a.onError(th2);
            }
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            int i10 = get();
            if ((i10 & 54) == 0) {
                bq.o<? super T> oVar = this.f20511a;
                if (i10 == 8) {
                    this.f20512b = t7;
                    lazySet(16);
                    oVar.c(null);
                } else {
                    lazySet(2);
                    oVar.c(t7);
                }
                if (get() != 4) {
                    oVar.a();
                }
            }
        }
    }

    public u(bq.i iVar) {
        this.f23683a = iVar;
    }

    @Override // bq.m
    public final void e(bq.o<? super T> oVar) {
        this.f23683a.a(new a(oVar));
    }
}
