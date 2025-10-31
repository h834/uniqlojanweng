package dr;

/* compiled from: CompletableFromAction.java */
/* loaded from: classes2.dex */
public final class h extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final yq.a f12278a;

    public h(yq.a aVar) {
        this.f12278a = aVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        xq.d empty = xq.b.empty();
        cVar.b(empty);
        if (!empty.a()) {
            try {
                this.f12278a.run();
                if (!empty.a()) {
                    cVar.a();
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                if (!empty.a()) {
                    cVar.onError(th2);
                } else {
                    rr.a.a(th2);
                }
            }
        }
    }
}
