package dr;

import ar.a;
import io.reactivex.rxjava3.exceptions.CompositeException;

/* compiled from: CompletablePeek.java */
/* loaded from: classes2.dex */
public final class q extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.d f12305a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super xq.b> f12306b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.e<? super Throwable> f12307c;

    /* renamed from: d, reason: collision with root package name */
    public final yq.a f12308d;

    /* renamed from: e, reason: collision with root package name */
    public final yq.a f12309e;

    /* renamed from: f, reason: collision with root package name */
    public final yq.a f12310f;

    /* renamed from: i, reason: collision with root package name */
    public final yq.a f12311i;

    /* compiled from: CompletablePeek.java */
    /* loaded from: classes2.dex */
    public final class a implements wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f12312a;

        /* renamed from: b, reason: collision with root package name */
        public xq.b f12313b;

        public a(wq.c cVar) {
            this.f12312a = cVar;
        }

        @Override // wq.c, wq.h
        public final void a() {
            wq.c cVar = this.f12312a;
            q qVar = q.this;
            if (this.f12313b == zq.b.DISPOSED) {
                return;
            }
            try {
                qVar.f12308d.run();
                qVar.f12309e.run();
                cVar.a();
                try {
                    qVar.f12310f.run();
                } catch (Throwable th2) {
                    fe.b.o(th2);
                    rr.a.a(th2);
                }
            } catch (Throwable th3) {
                fe.b.o(th3);
                cVar.onError(th3);
            }
        }

        @Override // wq.c
        public final void b(xq.b bVar) {
            wq.c cVar = this.f12312a;
            try {
                q.this.f12306b.accept(bVar);
                if (zq.b.validate(this.f12313b, bVar)) {
                    this.f12313b = bVar;
                    cVar.b(this);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                bVar.dispose();
                this.f12313b = zq.b.DISPOSED;
                zq.c.error(th2, cVar);
            }
        }

        @Override // xq.b
        public final void dispose() {
            try {
                q.this.f12311i.run();
            } catch (Throwable th2) {
                fe.b.o(th2);
                rr.a.a(th2);
            }
            this.f12313b.dispose();
        }

        @Override // wq.c
        public final void onError(Throwable th2) {
            q qVar = q.this;
            if (this.f12313b == zq.b.DISPOSED) {
                rr.a.a(th2);
                return;
            }
            try {
                qVar.f12307c.accept(th2);
                qVar.f12309e.run();
            } catch (Throwable th3) {
                fe.b.o(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f12312a.onError(th2);
            try {
                qVar.f12310f.run();
            } catch (Throwable th4) {
                fe.b.o(th4);
                rr.a.a(th4);
            }
        }
    }

    public q(wq.d dVar, yq.e eVar, yq.e eVar2, yq.a aVar, yq.a aVar2) {
        a.h hVar = ar.a.f6228c;
        this.f12305a = dVar;
        this.f12306b = eVar;
        this.f12307c = eVar2;
        this.f12308d = aVar;
        this.f12309e = aVar2;
        this.f12310f = hVar;
        this.f12311i = hVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        this.f12305a.b(new a(cVar));
    }
}
