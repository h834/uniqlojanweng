package hr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import wq.o;

/* compiled from: ObservableInterval.java */
/* loaded from: classes2.dex */
public final class d0 extends wq.j<Long> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.o f16189a;

    /* renamed from: b, reason: collision with root package name */
    public final long f16190b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16191c;

    /* renamed from: d, reason: collision with root package name */
    public final TimeUnit f16192d;

    /* compiled from: ObservableInterval.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super Long> f16193a;

        /* renamed from: b, reason: collision with root package name */
        public long f16194b;

        public a(wq.n<? super Long> nVar) {
            this.f16193a = nVar;
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() != zq.b.DISPOSED) {
                long j10 = this.f16194b;
                this.f16194b = 1 + j10;
                this.f16193a.c(Long.valueOf(j10));
            }
        }
    }

    public d0(long j10, long j11, TimeUnit timeUnit, kr.b bVar) {
        this.f16190b = j10;
        this.f16191c = j11;
        this.f16192d = timeUnit;
        this.f16189a = bVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super Long> nVar) {
        a aVar = new a(nVar);
        nVar.b(aVar);
        wq.o oVar = this.f16189a;
        if (oVar instanceof kr.o) {
            o.c a10 = oVar.a();
            zq.b.setOnce(aVar, a10);
            a10.d(aVar, this.f16190b, this.f16191c, this.f16192d);
            return;
        }
        zq.b.setOnce(aVar, oVar.d(aVar, this.f16190b, this.f16191c, this.f16192d));
    }
}
