package dr;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CompletableDelay.java */
/* loaded from: classes2.dex */
public final class d extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12260a;

    /* renamed from: c, reason: collision with root package name */
    public final TimeUnit f12262c;

    /* renamed from: d, reason: collision with root package name */
    public final wq.o f12263d;

    /* renamed from: b, reason: collision with root package name */
    public final long f12261b = 1000;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f12264e = false;

    /* compiled from: CompletableDelay.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements wq.c, Runnable, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12265a;

        /* renamed from: b, reason: collision with root package name */
        public final long f12266b;

        /* renamed from: c, reason: collision with root package name */
        public final TimeUnit f12267c;

        /* renamed from: d, reason: collision with root package name */
        public final wq.o f12268d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f12269e;

        /* renamed from: f, reason: collision with root package name */
        public Throwable f12270f;

        public a(wq.c cVar, long j10, TimeUnit timeUnit, wq.o oVar, boolean z10) {
            this.f12265a = cVar;
            this.f12266b = j10;
            this.f12267c = timeUnit;
            this.f12268d = oVar;
            this.f12269e = z10;
        }

        @Override // wq.c, wq.h
        public final void a() {
            zq.b.replace(this, this.f12268d.c(this, this.f12266b, this.f12267c));
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f12265a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            long j10;
            this.f12270f = th2;
            if (this.f12269e) {
                j10 = this.f12266b;
            } else {
                j10 = 0;
            }
            zq.b.replace(this, this.f12268d.c(this, j10, this.f12267c));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f12270f;
            this.f12270f = null;
            wq.c cVar = this.f12265a;
            if (th2 != null) {
                cVar.onError(th2);
            } else {
                cVar.a();
            }
        }
    }

    public d(wq.d dVar, TimeUnit timeUnit, kr.b bVar) {
        this.f12260a = dVar;
        this.f12262c = timeUnit;
        this.f12263d = bVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12260a.b(new a(cVar, this.f12261b, this.f12262c, this.f12263d, this.f12264e));
    }
}
