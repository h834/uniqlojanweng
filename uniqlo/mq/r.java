package mq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: MaybeSubscribeOn.java */
/* loaded from: classes2.dex */
public final class r<T> extends mq.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final bq.p f23671b;

    /* compiled from: MaybeSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<dq.b> implements bq.k<T>, dq.b {

        /* renamed from: a, reason: collision with root package name */
        public final gq.e f23672a = new gq.e();

        /* renamed from: b, reason: collision with root package name */
        public final bq.k<? super T> f23673b;

        public a(bq.k<? super T> kVar) {
            this.f23673b = kVar;
        }

        @Override // bq.k
        public final void a() {
            this.f23673b.a();
        }

        @Override // bq.k
        public final void b(dq.b bVar) {
            gq.b.setOnce(this, bVar);
        }

        @Override // dq.b
        public final void dispose() {
            gq.b.dispose(this);
            gq.e eVar = this.f23672a;
            eVar.getClass();
            gq.b.dispose(eVar);
        }

        @Override // bq.k
        public final void onError(Throwable th2) {
            this.f23673b.onError(th2);
        }

        @Override // bq.k
        public final void onSuccess(T t7) {
            this.f23673b.onSuccess(t7);
        }
    }

    /* compiled from: MaybeSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class b<T> implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final bq.k<? super T> f23674a;

        /* renamed from: b, reason: collision with root package name */
        public final bq.l<T> f23675b;

        public b(a aVar, bq.l lVar) {
            this.f23674a = aVar;
            this.f23675b = lVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f23675b.a(this.f23674a);
        }
    }

    public r(bq.i iVar, bq.p pVar) {
        super(iVar);
        this.f23671b = pVar;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        a aVar = new a(kVar);
        kVar.b(aVar);
        dq.b b9 = this.f23671b.b(new b(aVar, this.f23611a));
        gq.e eVar = aVar.f23672a;
        eVar.getClass();
        gq.b.replace(eVar, b9);
    }
}
