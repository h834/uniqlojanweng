package hr;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableSubscribeOn.java */
/* loaded from: classes2.dex */
public final class s0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final wq.o f16439b;

    /* compiled from: ObservableSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16440a;

        /* renamed from: b, reason: collision with root package name */
        public final AtomicReference<xq.b> f16441b = new AtomicReference<>();

        public a(wq.n<? super T> nVar) {
            this.f16440a = nVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16440a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this.f16441b, bVar);
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16440a.c(t7);
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this.f16441b);
            zq.b.dispose(this);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16440a.onError(th2);
        }
    }

    /* compiled from: ObservableSubscribeOn.java */
    /* loaded from: classes2.dex */
    public final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final a<T> f16442a;

        public b(a<T> aVar) {
            this.f16442a = aVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            s0.this.f16145a.d(this.f16442a);
        }
    }

    public s0(wq.m<T> mVar, wq.o oVar) {
        super(mVar);
        this.f16439b = oVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        a aVar = new a(nVar);
        nVar.b(aVar);
        zq.b.setOnce(aVar, this.f16439b.b(new b(aVar)));
    }
}
