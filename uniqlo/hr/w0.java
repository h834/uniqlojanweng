package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ObservableThrottleFirstTimed.java */
/* loaded from: classes2.dex */
public final class w0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16530b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f16531c;

    /* renamed from: d, reason: collision with root package name */
    public final wq.o f16532d;

    /* compiled from: ObservableThrottleFirstTimed.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.n<T>, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16533a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16534b;

        /* renamed from: c, reason: collision with root package name */
        public final TimeUnit f16535c;

        /* renamed from: d, reason: collision with root package name */
        public final o.c f16536d;

        /* renamed from: e, reason: collision with root package name */
        public xq.b f16537e;

        /* renamed from: f, reason: collision with root package name */
        public volatile boolean f16538f;

        public a(qr.a aVar, long j10, TimeUnit timeUnit, o.c cVar) {
            this.f16533a = aVar;
            this.f16534b = j10;
            this.f16535c = timeUnit;
            this.f16536d = cVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16533a.a();
            this.f16536d.dispose();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16537e, bVar)) {
                this.f16537e = bVar;
                this.f16533a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (!this.f16538f) {
                this.f16538f = true;
                this.f16533a.c(t7);
                xq.b bVar = get();
                if (bVar != null) {
                    bVar.dispose();
                }
                zq.b.replace(this, this.f16536d.c(this, this.f16534b, this.f16535c));
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f16537e.dispose();
            this.f16536d.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            this.f16533a.onError(th2);
            this.f16536d.dispose();
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16538f = false;
        }
    }

    public w0(wq.m mVar, long j10, TimeUnit timeUnit, kr.b bVar) {
        super(mVar);
        this.f16530b = j10;
        this.f16531c = timeUnit;
        this.f16532d = bVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(new qr.a(nVar), this.f16530b, this.f16531c, this.f16532d.a()));
    }
}
