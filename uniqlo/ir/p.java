package ir;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleObserveOn.java */
/* loaded from: classes2.dex */
public final class p<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17505a;

    /* renamed from: b, reason: collision with root package name */
    public final wq.o f17506b;

    /* compiled from: SingleObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.r<T>, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17507a;

        /* renamed from: b, reason: collision with root package name */
        public final wq.o f17508b;

        /* renamed from: c, reason: collision with root package name */
        public T f17509c;

        /* renamed from: d, reason: collision with root package name */
        public Throwable f17510d;

        public a(wq.r<? super T> rVar, wq.o oVar) {
            this.f17507a = rVar;
            this.f17508b = oVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f17507a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17510d = th2;
            zq.b.replace(this, this.f17508b.b(this));
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17509c = t7;
            zq.b.replace(this, this.f17508b.b(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f17510d;
            wq.r<? super T> rVar = this.f17507a;
            if (th2 != null) {
                rVar.onError(th2);
            } else {
                rVar.onSuccess(this.f17509c);
            }
        }
    }

    public p(wq.t<T> tVar, wq.o oVar) {
        this.f17505a = tVar;
        this.f17506b = oVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17505a.c(new a(rVar, this.f17506b));
    }
}
