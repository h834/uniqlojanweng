package ir;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleSubscribeOn.java */
/* loaded from: classes2.dex */
public final class t<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<? extends T> f17522a;

    /* renamed from: b, reason: collision with root package name */
    public final wq.o f17523b;

    /* compiled from: SingleSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.r<T>, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17524a;

        /* renamed from: b, reason: collision with root package name */
        public final zq.e f17525b = new zq.e();

        /* renamed from: c, reason: collision with root package name */
        public final wq.t<? extends T> f17526c;

        public a(wq.r<? super T> rVar, wq.t<? extends T> tVar) {
            this.f17524a = rVar;
            this.f17526c = tVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            zq.b.setOnce(this, bVar);
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
            zq.e eVar = this.f17525b;
            eVar.getClass();
            zq.b.dispose(eVar);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17524a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17524a.onSuccess(t7);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f17526c.c(this);
        }
    }

    public t(wq.t<? extends T> tVar, wq.o oVar) {
        this.f17522a = tVar;
        this.f17523b = oVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        a aVar = new a(rVar, this.f17522a);
        rVar.b(aVar);
        xq.b b9 = this.f17523b.b(aVar);
        zq.e eVar = aVar.f17525b;
        eVar.getClass();
        zq.b.replace(eVar, b9);
    }
}
