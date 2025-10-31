package hr;

import java.util.concurrent.TimeUnit;
import wq.o;

/* compiled from: ObservableDelay.java */
/* loaded from: classes2.dex */
public final class j<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final long f16314b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f16315c;

    /* renamed from: d, reason: collision with root package name */
    public final wq.o f16316d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f16317e;

    /* compiled from: ObservableDelay.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16318a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16319b;

        /* renamed from: c, reason: collision with root package name */
        public final TimeUnit f16320c;

        /* renamed from: d, reason: collision with root package name */
        public final o.c f16321d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f16322e;

        /* renamed from: f, reason: collision with root package name */
        public xq.b f16323f;

        /* compiled from: ObservableDelay.java */
        /* renamed from: hr.j$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class RunnableC0223a implements Runnable {
            public RunnableC0223a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f16318a.a();
                } finally {
                    aVar.f16321d.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* loaded from: classes2.dex */
        public final class b implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final Throwable f16325a;

            public b(Throwable th2) {
                this.f16325a = th2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a aVar = a.this;
                try {
                    aVar.f16318a.onError(this.f16325a);
                } finally {
                    aVar.f16321d.dispose();
                }
            }
        }

        /* compiled from: ObservableDelay.java */
        /* loaded from: classes2.dex */
        public final class c implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            public final T f16327a;

            public c(T t7) {
                this.f16327a = t7;
            }

            @Override // java.lang.Runnable
            public final void run() {
                a.this.f16318a.c(this.f16327a);
            }
        }

        public a(wq.n<? super T> nVar, long j10, TimeUnit timeUnit, o.c cVar, boolean z10) {
            this.f16318a = nVar;
            this.f16319b = j10;
            this.f16320c = timeUnit;
            this.f16321d = cVar;
            this.f16322e = z10;
        }

        @Override // wq.n
        public final void a() {
            this.f16321d.c(new RunnableC0223a(), this.f16319b, this.f16320c);
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16323f, bVar)) {
                this.f16323f = bVar;
                this.f16318a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16321d.c(new c(t7), this.f16319b, this.f16320c);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16323f.dispose();
            this.f16321d.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            long j10;
            b bVar = new b(th2);
            if (this.f16322e) {
                j10 = this.f16319b;
            } else {
                j10 = 0;
            }
            this.f16321d.c(bVar, j10, this.f16320c);
        }
    }

    public j(wq.m mVar, long j10, TimeUnit timeUnit, kr.b bVar) {
        super(mVar);
        this.f16314b = j10;
        this.f16315c = timeUnit;
        this.f16316d = bVar;
        this.f16317e = false;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        wq.n<? super T> aVar;
        if (this.f16317e) {
            aVar = nVar;
        } else {
            aVar = new qr.a(nVar);
        }
        this.f16145a.d(new a(aVar, this.f16314b, this.f16315c, this.f16316d.a(), this.f16317e));
    }
}
