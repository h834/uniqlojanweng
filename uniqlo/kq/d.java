package kq;

import java.util.concurrent.Callable;

/* compiled from: CompletableFromCallable.java */
/* loaded from: classes2.dex */
public final class d extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final Callable<?> f21863a;

    public d(g9.e eVar) {
        this.f21863a = eVar;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        dq.c cVar2 = new dq.c(hq.a.f16136b);
        cVar.b(cVar2);
        try {
            this.f21863a.call();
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
