package mq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeFlatMapCompletable.java */
/* loaded from: classes2.dex */
public final class g<T> extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final bq.l<T> f23627a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super T, ? extends bq.d> f23628b;

    /* compiled from: MaybeFlatMapCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements bq.k<T>, bq.c, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final bq.c f23629a;

        /* renamed from: b, reason: collision with root package name */
        public final fq.c<? super T, ? extends bq.d> f23630b;

        public a(bq.c cVar, fq.c<? super T, ? extends bq.d> cVar2) {
            this.f23629a = cVar;
            this.f23630b = cVar2;
        }

        @Override // bq.k
        public final void a() {
            this.f23629a.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            gq.b.replace(this, bVar);
        }

        public final boolean c() {
            return gq.b.isDisposed(get());
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23629a.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            try {
                bq.d apply = this.f23630b.apply(t7);
                aj.t.Z(apply, "The mapper returned a null CompletableSource");
                bq.d dVar = apply;
                if (!c()) {
                    dVar.b(this);
                }
            } catch (Throwable th2) {
                a7.g.P(th2);
                onError(th2);
            }
        }
    }

    public g(bq.l<T> lVar, fq.c<? super T, ? extends bq.d> cVar) {
        this.f23627a = lVar;
        this.f23628b = cVar;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        a aVar = new a(cVar, this.f23628b);
        cVar.b(aVar);
        this.f23627a.a(aVar);
    }
}
