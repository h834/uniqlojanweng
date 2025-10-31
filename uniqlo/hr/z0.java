package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableWithLatestFrom.java */
/* loaded from: classes2.dex */
public final class z0<T, U, R> extends hr.a<T, R> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.b<? super T, ? super U, ? extends R> f16578b;

    /* renamed from: c, reason: collision with root package name */
    public final wq.m<? extends U> f16579c;

    /* compiled from: ObservableWithLatestFrom.java */
    /* loaded from: classes2.dex */
    public static final class a<T, U, R> extends AtomicReference<U> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f16580a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.b<? super T, ? super U, ? extends R> f16581b;

        /* renamed from: c, reason: collision with root package name */
        public final AtomicReference<xq.b> f16582c = new AtomicReference<>();

        /* renamed from: d, reason: collision with root package name */
        public final AtomicReference<xq.b> f16583d = new AtomicReference<>();

        public a(qr.a aVar, yq.b bVar) {
            this.f16580a = aVar;
            this.f16581b = bVar;
        }

        @Override // wq.n
        public final void a() {
            zq.b.dispose(this.f16583d);
            this.f16580a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this.f16582c, bVar);
        }

        @Override // wq.n
        public final void c(T t7) {
            wq.n<? super R> nVar = this.f16580a;
            U u = get();
            if (u != null) {
                try {
                    R apply = this.f16581b.apply(t7, u);
                    Objects.requireNonNull(apply, "The combiner returned a null value");
                    nVar.c(apply);
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    dispose();
                    nVar.onError(th2);
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this.f16582c);
            zq.b.dispose(this.f16583d);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            zq.b.dispose(this.f16583d);
            this.f16580a.onError(th2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(wq.m mVar, wq.j jVar) {
        super(mVar);
        or.a aVar = or.a.f26906a;
        this.f16578b = aVar;
        this.f16579c = jVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        qr.a aVar = new qr.a(nVar);
        a aVar2 = new a(aVar, this.f16578b);
        aVar.b(aVar2);
        this.f16579c.d(new b(aVar2));
        this.f16145a.d(aVar2);
    }

    /* compiled from: ObservableWithLatestFrom.java */
    /* loaded from: classes2.dex */
    public final class b implements wq.n<U> {

        /* renamed from: a, reason: collision with root package name */
        public final a<T, U, R> f16584a;

        public b(a aVar) {
            this.f16584a = aVar;
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.b.setOnce(this.f16584a.f16583d, bVar);
        }

        @Override // wq.n
        public final void c(U u) {
            this.f16584a.lazySet(u);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            a<T, U, R> aVar = this.f16584a;
            zq.b.dispose(aVar.f16582c);
            aVar.f16580a.onError(th2);
        }

        @Override // wq.n
        public final void a() {
        }
    }
}
