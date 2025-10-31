package mq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeFlatten.java */
/* loaded from: classes2.dex */
public final class h<T, R> extends mq.a<T, R> {

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.l<? extends R>> f23631b;

    /* compiled from: MaybeFlatten.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends AtomicReference<dq.b> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super R> f23632a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends bq.l<? extends R>> f23633b;

        /* renamed from: c, reason: collision with root package name */
        public dq.b f23634c;

        /* compiled from: MaybeFlatten.java */
        /* renamed from: mq.h$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0314a implements bq.k<R> {
            public C0314a() {
            }

            @Override // bq.k
            public final void a() {
                a.this.f23632a.a();
            }

            @Override // bq.k
            public final void b(dq.b bVar) {
                gq.b.setOnce(a.this, bVar);
            }

            @Override // bq.k
            public final void onError(Throwable th2) {
                a.this.f23632a.onError(th2);
            }

            @Override // bq.k
            public final void onSuccess(R r10) {
                a.this.f23632a.onSuccess(r10);
            }
        }

        public a(bq.k<? super R> kVar, fq.c<? super T, ? extends bq.l<? extends R>> cVar) {
            this.f23632a = kVar;
            this.f23633b = cVar;
        }

        @Override // bq.k
        public final void a() {
            this.f23632a.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            if (gq.b.validate(this.f23634c, bVar)) {
                this.f23634c = bVar;
                this.f23632a.b(this);
            }
        }

        public final boolean c() {
            return gq.b.isDisposed(get());
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
            this.f23634c.dispose();
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23632a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            try {
                bq.l<? extends R> apply = this.f23633b.apply(t7);
                aj.t.Z(apply, "The mapper returned a null MaybeSource");
                bq.l<? extends R> lVar = apply;
                if (!c()) {
                    lVar.a(new C0314a());
                }
            } catch (Exception e10) {
                a7.g.P(e10);
                this.f23632a.onError(e10);
            }
        }
    }

    public h(bq.l<T> lVar, fq.c<? super T, ? extends bq.l<? extends R>> cVar) {
        super(lVar);
        this.f23631b = cVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super R> kVar) {
        this.f23611a.a(new a(kVar, this.f23631b));
    }
}
