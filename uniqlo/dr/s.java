package dr;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CompletableSubscribeOn.java */
/* loaded from: classes2.dex */
public final class s extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12320a;

    /* renamed from: b, reason: collision with root package name */
    public final wq.o f12321b;

    /* compiled from: CompletableSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements wq.c, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12322a;

        /* renamed from: b, reason: collision with root package name */
        public final zq.e f12323b = new zq.e();

        /* renamed from: c, reason: collision with root package name */
        public final wq.d f12324c;

        public a(wq.c cVar, wq.d dVar) {
            this.f12322a = cVar;
            this.f12324c = dVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12322a.a();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            zq.b.setOnce(this, bVar);
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
            zq.e eVar = this.f12323b;
            eVar.getClass();
            zq.b.dispose(eVar);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12322a.onError(th2);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f12324c.b(this);
        }
    }

    public s(wq.d dVar, wq.o oVar) {
        this.f12320a = dVar;
        this.f12321b = oVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        a aVar = new a(cVar, this.f12320a);
        cVar.b(aVar);
        xq.b b9 = this.f12321b.b(aVar);
        zq.e eVar = aVar.f12323b;
        eVar.getClass();
        zq.b.replace(eVar, b9);
    }
}
