package hr;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: ObservableOnErrorNext.java */
/* loaded from: classes2.dex */
public final class j0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Throwable, ? extends wq.m<? extends T>> f16329b;

    /* compiled from: ObservableOnErrorNext.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16330a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Throwable, ? extends wq.m<? extends T>> f16331b;

        /* renamed from: c, reason: collision with root package name */
        public final zq.e f16332c = new zq.e();

        /* renamed from: d, reason: collision with root package name */
        public boolean f16333d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f16334e;

        public a(wq.n<? super T> nVar, yq.j<? super Throwable, ? extends wq.m<? extends T>> jVar) {
            this.f16330a = nVar;
            this.f16331b = jVar;
        }

        @Override // wq.n
        public final void a() {
            if (this.f16334e) {
                return;
            }
            this.f16334e = true;
            this.f16333d = true;
            this.f16330a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            zq.e eVar = this.f16332c;
            eVar.getClass();
            zq.b.replace(eVar, bVar);
        }

        @Override // wq.n
        public final void c(T t7) {
            if (this.f16334e) {
                return;
            }
            this.f16330a.c(t7);
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            boolean z10 = this.f16333d;
            wq.n<? super T> nVar = this.f16330a;
            if (z10) {
                if (this.f16334e) {
                    rr.a.a(th2);
                    return;
                } else {
                    nVar.onError(th2);
                    return;
                }
            }
            this.f16333d = true;
            try {
                wq.m<? extends T> apply = this.f16331b.apply(th2);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("Observable is null");
                    nullPointerException.initCause(th2);
                    nVar.onError(nullPointerException);
                    return;
                }
                apply.d(this);
            } catch (Throwable th3) {
                fe.b.o(th3);
                nVar.onError(new CompositeException(th2, th3));
            }
        }
    }

    public j0(wq.m<T> mVar, yq.j<? super Throwable, ? extends wq.m<? extends T>> jVar) {
        super(mVar);
        this.f16329b = jVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        a aVar = new a(nVar, this.f16329b);
        nVar.b(aVar.f16332c);
        this.f16145a.d(aVar);
    }
}
