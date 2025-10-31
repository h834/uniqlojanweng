package ir;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleDelayWithCompletable.java */
/* loaded from: classes2.dex */
public final class b<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17454a;

    /* renamed from: b, reason: collision with root package name */
    public final wq.d f17455b;

    /* compiled from: SingleDelayWithCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17456a;

        /* renamed from: b, reason: collision with root package name */
        public final wq.t<T> f17457b;

        public a(wq.r<? super T> rVar, wq.t<T> tVar) {
            this.f17456a = rVar;
            this.f17457b = tVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f17457b.c(new cr.m(this, this.f17456a));
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f17456a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f17456a.onError(th2);
        }
    }

    public b(wq.p pVar, wq.d dVar) {
        this.f17454a = pVar;
        this.f17455b = dVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17455b.b(new a(rVar, this.f17454a));
    }
}
