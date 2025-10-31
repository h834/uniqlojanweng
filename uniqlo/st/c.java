package st;

import io.reactivex.rxjava3.exceptions.CompositeException;
import rt.r;
import rt.z;
import wq.j;
import wq.n;

/* compiled from: CallExecuteObservable.java */
/* loaded from: classes2.dex */
public final class c<T> extends j<z<T>> {

    /* renamed from: a, reason: collision with root package name */
    public final rt.b<T> f31363a;

    /* compiled from: CallExecuteObservable.java */
    /* loaded from: classes2.dex */
    public static final class a implements xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final rt.b<?> f31364a;

        /* renamed from: b, reason: collision with root package name */
        public volatile boolean f31365b;

        public a(rt.b<?> bVar) {
            this.f31364a = bVar;
        }

        @Override // xq.b
        public final void dispose() {
            this.f31365b = true;
            this.f31364a.cancel();
        }
    }

    public c(r rVar) {
        this.f31363a = rVar;
    }

    @Override // wq.j
    public final void w(n<? super z<T>> nVar) {
        boolean z10;
        rt.b<T> clone = this.f31363a.clone();
        a aVar = new a(clone);
        nVar.b(aVar);
        if (aVar.f31365b) {
            return;
        }
        try {
            z<T> execute = clone.execute();
            if (!aVar.f31365b) {
                nVar.c(execute);
            }
            if (!aVar.f31365b) {
                try {
                    nVar.a();
                } catch (Throwable th2) {
                    th = th2;
                    z10 = true;
                    fe.b.o(th);
                    if (z10) {
                        rr.a.a(th);
                        return;
                    }
                    if (!aVar.f31365b) {
                        try {
                            nVar.onError(th);
                        } catch (Throwable th3) {
                            fe.b.o(th3);
                            rr.a.a(new CompositeException(th, th3));
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            z10 = false;
        }
    }
}
