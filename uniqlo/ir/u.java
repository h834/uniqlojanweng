package ir;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SingleTimer.java */
/* loaded from: classes2.dex */
public final class u extends wq.p<Long> {

    /* renamed from: a, reason: collision with root package name */
    public final long f17527a = 10;

    /* renamed from: b, reason: collision with root package name */
    public final TimeUnit f17528b;

    /* renamed from: c, reason: collision with root package name */
    public final wq.o f17529c;

    /* compiled from: SingleTimer.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.r<? super Long> f17530a;

        public a(wq.r<? super Long> rVar) {
            this.f17530a = rVar;
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f17530a.onSuccess(0L);
        }
    }

    public u(TimeUnit timeUnit, wq.o oVar) {
        this.f17528b = timeUnit;
        this.f17529c = oVar;
    }

    @Override // wq.p
    public final void j(wq.r<? super Long> rVar) {
        a aVar = new a(rVar);
        rVar.b(aVar);
        zq.b.replace(aVar, this.f17529c.c(aVar, this.f17527a, this.f17528b));
    }
}
