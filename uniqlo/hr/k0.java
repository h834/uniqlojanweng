package hr;

import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: ObservableOnErrorReturn.java */
/* loaded from: classes2.dex */
public final class k0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super Throwable, ? extends T> f16341b;

    /* compiled from: ObservableOnErrorReturn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16342a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super Throwable, ? extends T> f16343b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16344c;

        public a(wq.n<? super T> nVar, yq.j<? super Throwable, ? extends T> jVar) {
            this.f16342a = nVar;
            this.f16343b = jVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16342a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16344c, bVar)) {
                this.f16344c = bVar;
                this.f16342a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16342a.c(t7);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16344c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            wq.n<? super T> nVar = this.f16342a;
            try {
                T apply = this.f16343b.apply(th2);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The supplied value is null");
                    nullPointerException.initCause(th2);
                    nVar.onError(nullPointerException);
                } else {
                    nVar.c(apply);
                    nVar.a();
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                nVar.onError(new CompositeException(th2, th3));
            }
        }
    }

    public k0(wq.m<T> mVar, yq.j<? super Throwable, ? extends T> jVar) {
        super(mVar);
        this.f16341b = jVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16341b));
    }
}
