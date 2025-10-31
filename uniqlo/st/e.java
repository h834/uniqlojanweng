package st;

import io.reactivex.rxjava3.exceptions.CompositeException;
import rt.z;
import wq.j;
import wq.n;

/* compiled from: ResultObservable.java */
/* loaded from: classes2.dex */
public final class e<T> extends j<d<T>> {

    /* renamed from: a, reason: collision with root package name */
    public final j<z<T>> f31368a;

    /* compiled from: ResultObservable.java */
    /* loaded from: classes2.dex */
    public static class a<R> implements n<z<R>> {

        /* renamed from: a, reason: collision with root package name */
        public final n<? super d<R>> f31369a;

        public a(n<? super d<R>> nVar) {
            this.f31369a = nVar;
        }

        @Override // wq.n
        public final void a() {
            this.f31369a.a();
        }

        @Override // wq.n
        public final void b(xq.b bVar) {
            this.f31369a.b(bVar);
        }

        @Override // wq.n
        public final void c(Object obj) {
            z zVar = (z) obj;
            if (zVar != null) {
                this.f31369a.c(new d(zVar, null));
                return;
            }
            throw new NullPointerException("response == null");
        }

        @Override // wq.n
        public final void onError(Throwable th2) {
            n<? super d<R>> nVar = this.f31369a;
            try {
                if (th2 != null) {
                    nVar.c(new d(null, th2));
                    nVar.a();
                    return;
                }
                throw new NullPointerException("error == null");
            } catch (Throwable th3) {
                try {
                    nVar.onError(th3);
                } catch (Throwable th4) {
                    fe.b.o(th4);
                    rr.a.a(new CompositeException(th3, th4));
                }
            }
        }
    }

    public e(j<z<T>> jVar) {
        this.f31368a = jVar;
    }

    @Override // wq.j
    public final void w(n<? super d<T>> nVar) {
        this.f31368a.d(new a(nVar));
    }
}
