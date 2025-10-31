package hr;

import ar.a;
import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: ObservableOnErrorComplete.java */
/* loaded from: classes2.dex */
public final class i0<T> extends hr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final yq.k<? super Throwable> f16310b;

    /* compiled from: ObservableOnErrorComplete.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements wq.n<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16311a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.k<? super Throwable> f16312b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f16313c;

        public a(wq.n<? super T> nVar, yq.k<? super Throwable> kVar) {
            this.f16311a = nVar;
            this.f16312b = kVar;
        }

        @Override // wq.n
        public final void a() {
            this.f16311a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f16313c, bVar)) {
                this.f16313c = bVar;
                this.f16311a.b(this);
            }
        }

        @Override // wq.n
        public final void c(T t7) {
            this.f16311a.c(t7);
        }

        @Override // xq.b
        public final void dispose() {
            this.f16313c.dispose();
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            wq.n<? super T> nVar = this.f16311a;
            try {
                if (this.f16312b.test(th2)) {
                    nVar.a();
                } else {
                    nVar.onError(th2);
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                nVar.onError(new CompositeException(th2, th3));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(wq.m mVar) {
        super(mVar);
        a.n nVar = ar.a.f6231f;
        this.f16310b = nVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        this.f16145a.d(new a(nVar, this.f16310b));
    }
}
