package kq;

/* compiled from: CompletableFromAction.java */
/* loaded from: classes2.dex */
public final class c extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final fq.a f21862a;

    public c(fq.a aVar) {
        this.f21862a = aVar;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        dq.c cVar2 = new dq.c(hq.a.f16136b);
        cVar.b(cVar2);
        try {
            this.f21862a.run();
            if (!cVar2.a()) {
                cVar.a();
            }
        } catch (Throwable th2) {
            a7.g.P(th2);
            if (!cVar2.a()) {
                cVar.onError(th2);
            }
        }
    }
}
