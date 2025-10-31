package st;

import io.reactivex.rxjava3.exceptions.CompositeException;
import retrofit2.adapter.rxjava3.HttpException;
import rt.z;
import wq.j;
import wq.n;

/* compiled from: BodyObservable.java */
/* loaded from: classes2.dex */
public final class a<T> extends j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final j<z<T>> f31355a;

    /* compiled from: BodyObservable.java */
    /* renamed from: st.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0439a<R> implements n<z<R>> {

        /* renamed from: a, reason: collision with root package name */
        public final n<? super R> f31356a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f31357b;

        public C0439a(n<? super R> nVar) {
            this.f31356a = nVar;
        }

        @Override // wq.n
        public final void a() {
            if (!this.f31357b) {
                this.f31356a.a();
            }
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            this.f31356a.b(bVar);
        }

        @Override // wq.n
        public final void c(Object obj) {
            z zVar = (z) obj;
            boolean a10 = zVar.a();
            n<? super R> nVar = this.f31356a;
            if (a10) {
                nVar.c(zVar.f30224b);
                return;
            }
            this.f31357b = true;
            HttpException httpException = new HttpException(zVar);
            try {
                nVar.onError(httpException);
            } catch (Throwable th2) {
                fe.b.o(th2);
                rr.a.a(new CompositeException(httpException, th2));
            }
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            if (!this.f31357b) {
                this.f31356a.onError(th2);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th2);
            rr.a.a(assertionError);
        }
    }

    public a(j<z<T>> jVar) {
        this.f31355a = jVar;
    }

    @Override // wq.j
    public final void w(n<? super T> nVar) {
        this.f31355a.d(new C0439a(nVar));
    }
}
