package cr;

import wq.n;

/* compiled from: DisposableLambdaObserver.java */
/* loaded from: classes2.dex */
public final class i<T> implements n<T>, xq.b {

    /* renamed from: a, reason: collision with root package name */
    public final n<? super T> f11264a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.e<? super xq.b> f11265b;

    /* renamed from: c, reason: collision with root package name */
    public final yq.a f11266c;

    /* renamed from: d, reason: collision with root package name */
    public xq.b f11267d;

    public i(n<? super T> nVar, yq.e<? super xq.b> eVar, yq.a aVar) {
        this.f11264a = nVar;
        this.f11265b = eVar;
        this.f11266c = aVar;
    }

    @Override // wq.n
    public final void a() {
        xq.b bVar = this.f11267d;
        zq.b bVar2 = zq.b.DISPOSED;
        if (bVar != bVar2) {
            this.f11267d = bVar2;
            this.f11264a.a();
        }
    }

    @Override // wq.n
    public final void b(xq.b bVar) {
        n<? super T> nVar = this.f11264a;
        try {
            this.f11265b.accept(bVar);
            if (zq.b.validate(this.f11267d, bVar)) {
                this.f11267d = bVar;
                nVar.b(this);
            }
        } catch (Throwable th2) {
            fe.b.o(th2);
            bVar.dispose();
            this.f11267d = zq.b.DISPOSED;
            zq.c.error(th2, nVar);
        }
    }

    @Override // wq.n
    public final void c(T t7) {
        this.f11264a.c(t7);
    }

    @Override // xq.b
    public final void dispose() {
        xq.b bVar = this.f11267d;
        zq.b bVar2 = zq.b.DISPOSED;
        if (bVar != bVar2) {
            this.f11267d = bVar2;
            try {
                this.f11266c.run();
            } catch (Throwable th2) {
                fe.b.o(th2);
                rr.a.a(th2);
            }
            bVar.dispose();
        }
    }

    @Override // wq.n
    public final void onError(Throwable th2) {
        xq.b bVar = this.f11267d;
        zq.b bVar2 = zq.b.DISPOSED;
        if (bVar != bVar2) {
            this.f11267d = bVar2;
            this.f11264a.onError(th2);
        } else {
            rr.a.a(th2);
        }
    }
}
