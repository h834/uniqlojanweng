package dr;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CompletableObserveOn.java */
/* loaded from: classes2.dex */
public final class o extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12296a;

    /* renamed from: b, reason: collision with root package name */
    public final wq.o f12297b;

    /* compiled from: CompletableObserveOn.java */
    /* loaded from: classes2.dex */
    public static final class a extends AtomicReference<xq.b> implements wq.c, xq.b, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12298a;

        /* renamed from: b, reason: collision with root package name */
        public final wq.o f12299b;

        /* renamed from: c, reason: collision with root package name */
        public Throwable f12300c;

        public a(wq.c cVar, wq.o oVar) {
            this.f12298a = cVar;
            this.f12299b = oVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            zq.b.replace(this, this.f12299b.b(this));
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            if (zq.b.setOnce(this, bVar)) {
                this.f12298a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            this.f12300c = th2;
            zq.b.replace(this, this.f12299b.b(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th2 = this.f12300c;
            wq.c cVar = this.f12298a;
            if (th2 != null) {
                this.f12300c = null;
                cVar.onError(th2);
            } else {
                cVar.a();
            }
        }
    }

    public o(wq.d dVar, wq.o oVar) {
        this.f12296a = dVar;
        this.f12297b = oVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12296a.b(new a(cVar, this.f12297b));
    }
}
