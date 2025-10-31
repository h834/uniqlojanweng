package ir;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleCreate.java */
/* loaded from: classes2.dex */
public final class a<T> extends wq.p<T> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.s<T> f17452a;

    /* compiled from: SingleCreate.java */
    /* renamed from: ir.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0246a<T> extends AtomicReference<xq.b> implements wq.q<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super T> f17453a;

        public C0246a(wq.r<? super T> rVar) {
            this.f17453a = rVar;
        }

        public final boolean a() {
            return zq.b.isDisposed(get());
        }

        public final void b(Throwable th2) {
            boolean z10;
            xq.b andSet;
            xq.b bVar = get();
            zq.b bVar2 = zq.b.DISPOSED;
            if (bVar != bVar2 && (andSet = getAndSet(bVar2)) != bVar2) {
                try {
                    this.f17453a.onError(th2);
                    z10 = true;
                } finally {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                }
            } else {
                z10 = false;
            }
            if (!z10) {
                rr.a.a(th2);
            }
        }

        public final void c(T t7) {
            xq.b andSet;
            xq.b bVar = get();
            zq.b bVar2 = zq.b.DISPOSED;
            if (bVar != bVar2 && (andSet = getAndSet(bVar2)) != bVar2) {
                wq.r<? super T> rVar = this.f17453a;
                try {
                    if (t7 == null) {
                        rVar.onError(nr.e.a("onSuccess called with a null value."));
                    } else {
                        rVar.onSuccess(t7);
                    }
                    if (andSet != null) {
                        andSet.dispose();
                    }
                } catch (Throwable th2) {
                    if (andSet != null) {
                        andSet.dispose();
                    }
                    throw th2;
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return String.format("%s{%s}", C0246a.class.getSimpleName(), super.toString());
        }
    }

    public a(wq.s<T> sVar) {
        this.f17452a = sVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super T> rVar) {
        C0246a c0246a = new C0246a(rVar);
        rVar.b(c0246a);
        try {
            this.f17452a.h(c0246a);
        } catch (Throwable th2) {
            fe.b.o(th2);
            c0246a.b(th2);
        }
    }
}
