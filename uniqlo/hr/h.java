package hr;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableCreate.java */
/* loaded from: classes2.dex */
public final class h<T> extends wq.j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.l<T> f16279a;

    /* compiled from: ObservableCreate.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.k<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16280a;

        public a(wq.n<? super T> nVar) {
            this.f16280a = nVar;
        }

        public final boolean a() {
            return zq.b.isDisposed(get());
        }

        public final void b(T t7) {
            if (t7 == null) {
                NullPointerException a10 = nr.e.a("onNext called with a null value.");
                if (!c(a10)) {
                    rr.a.a(a10);
                    return;
                }
                return;
            }
            if (!a()) {
                this.f16280a.c(t7);
            }
        }

        public final boolean c(Throwable th2) {
            if (th2 == null) {
                th2 = nr.e.a("onError called with a null Throwable.");
            }
            if (!a()) {
                try {
                    this.f16280a.onError(th2);
                    zq.b.dispose(this);
                    return true;
                } catch (Throwable th3) {
                    zq.b.dispose(this);
                    throw th3;
                }
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", a.class.getSimpleName(), super.toString());
        }
    }

    public h(wq.l<T> lVar) {
        this.f16279a = lVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        a aVar = new a(nVar);
        nVar.b(aVar);
        try {
            this.f16279a.a(aVar);
        } catch (Throwable th2) {
            fe.b.o(th2);
            if (!aVar.c(th2)) {
                rr.a.a(th2);
            }
        }
    }
}
