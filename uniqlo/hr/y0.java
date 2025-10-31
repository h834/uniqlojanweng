package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ObservableTimer.java */
/* loaded from: classes2.dex */
public final class y0 extends wq.j<Long> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.o f16573a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16574b;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f16575c;

    /* compiled from: ObservableTimer.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super Long> f16576a;

        public a(wq.n<? super Long> nVar) {
            this.f16576a = nVar;
        }

        public final boolean a() {
            if (get() == zq.b.DISPOSED) {
                return true;
            }
            return false;
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (!a()) {
                wq.n<? super Long> nVar = this.f16576a;
                nVar.c(0L);
                lazySet(zq.c.INSTANCE);
                nVar.a();
            }
        }
    }

    public y0(long j10, TimeUnit timeUnit, wq.o oVar) {
        this.f16574b = j10;
        this.f16575c = timeUnit;
        this.f16573a = oVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super Long> nVar) {
        a aVar = new a(nVar);
        nVar.b(aVar);
        zq.b.trySet(aVar, this.f16573a.c(aVar, this.f16574b, this.f16575c));
    }
}
