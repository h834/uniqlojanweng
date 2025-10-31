package dr;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CompletableDoFinally.java */
/* loaded from: classes2.dex */
public final class e extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12271a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.a f12272b;

    /* compiled from: CompletableDoFinally.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicInteger implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12273a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.a f12274b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f12275c;

        public a(wq.c cVar, yq.a aVar) {
            this.f12273a = cVar;
            this.f12274b = aVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            this.f12273a.a();
            c();
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f12275c, bVar)) {
                this.f12275c = bVar;
                this.f12273a.b(this);
            }
        }

        public final void c() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f12274b.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rr.a.a(th2);
                }
            }
        }

        @Override // xq.b
        public final void dispose() {
            this.f12275c.dispose();
            c();
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12273a.onError(th2);
            c();
        }
    }

    public e(wq.d dVar, yq.a aVar) {
        this.f12271a = dVar;
        this.f12272b = aVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12271a.b(new a(cVar, this.f12272b));
    }
}
