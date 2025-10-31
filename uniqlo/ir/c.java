package ir;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SingleDoFinally.java */
/* loaded from: classes2.dex */
public final class c<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17458a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.a f17459b;

    /* compiled from: SingleDoFinally.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicInteger implements wq.r<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17460a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.a f17461b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f17462c;

        public a(wq.r<? super T> rVar, yq.a aVar) {
            this.f17460a = rVar;
            this.f17461b = aVar;
        }

        public final void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f17461b.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rr.a.a(th2);
                }
            }
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f17462c, bVar)) {
                this.f17462c = bVar;
                this.f17460a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f17462c.dispose();
            a();
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17460a.onError(th2);
            a();
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            this.f17460a.onSuccess(t7);
            a();
        }
    }

    public c(wq.t<T> tVar, yq.a aVar) {
        this.f17458a = tVar;
        this.f17459b = aVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        this.f17458a.c(new a(rVar, this.f17459b));
    }
}
