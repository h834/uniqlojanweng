package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ObservableDebounceTimed.java */
/* loaded from: classes2.dex */
public final class i<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16295b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f16296c;

    /* renamed from: d, reason: collision with root package name */
    public final wq.o f16297d;

    /* compiled from: ObservableDebounceTimed.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements Runnable, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final T f16298a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16299b;

        /* renamed from: c, reason: collision with root package name */
        public final b<T> f16300c;

        /* renamed from: d, reason: collision with root package name */
        public final AtomicBoolean f16301d = new AtomicBoolean();

        public a(T t7, long j10, b<T> bVar) {
            this.f16298a = t7;
            this.f16299b = j10;
            this.f16300c = bVar;
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f16301d.compareAndSet(false, true)) {
                b<T> bVar = this.f16300c;
                long j10 = this.f16299b;
                T t7 = this.f16298a;
                if (j10 == bVar.f16308i) {
                    bVar.f16302a.c(t7);
                    zq.b.dispose(this);
                }
            }
        }
    }

    /* compiled from: ObservableDebounceTimed.java */
    /* loaded from: classes2.dex */
    public static final class b<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16302a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16303b;

        /* renamed from: c, reason: collision with root package name */
        public final TimeUnit f16304c;

        /* renamed from: d, reason: collision with root package name */
        public final o.c f16305d;

        /* renamed from: e, reason: collision with root package name */
        public xq.b f16306e;

        /* renamed from: f, reason: collision with root package name */
        public a f16307f;

        /* renamed from: i, reason: collision with root package name */
        public volatile long f16308i;

        /* renamed from: p, reason: collision with root package name */
        public boolean f16309p;

        public b(qr.a aVar, long j10, TimeUnit timeUnit, o.c cVar) {
            this.f16302a = aVar;
            this.f16303b = j10;
            this.f16304c = timeUnit;
            this.f16305d = cVar;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16309p) {
                return;
            }
            this.f16309p = true;
            a aVar = this.f16307f;
            if (aVar != null) {
                zq.b.dispose(aVar);
            }
            if (aVar != null) {
                aVar.run();
            }
            this.f16302a.a();
            this.f16305d.dispose();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16306e, bVar)) {
                this.f16306e = bVar;
                this.f16302a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16309p) {
                return;
            }
            long j10 = this.f16308i + 1;
            this.f16308i = j10;
            a aVar = this.f16307f;
            if (aVar != null) {
                zq.b.dispose(aVar);
            }
            a aVar2 = new a(t7, j10, this);
            this.f16307f = aVar2;
            zq.b.replace(aVar2, this.f16305d.c(aVar2, this.f16303b, this.f16304c));
        }

        @Override // xq.b
        public final void dispose() {
            this.f16306e.dispose();
            this.f16305d.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (this.f16309p) {
                rr.a.a(th2);
                return;
            }
            a aVar = this.f16307f;
            if (aVar != null) {
                zq.b.dispose(aVar);
            }
            this.f16309p = true;
            this.f16302a.onError(th2);
            this.f16305d.dispose();
        }
    }

    public i(wq.m mVar, long j10, TimeUnit timeUnit, kr.b bVar) {
        super(mVar);
        this.f16295b = j10;
        this.f16296c = timeUnit;
        this.f16297d = bVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new b(new qr.a(nVar), this.f16295b, this.f16296c, this.f16297d.a()));
    }
}
