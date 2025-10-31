package dr;

import java.util.concurrent.Callable;

/* compiled from: CompletableFromCallable.java */
/* loaded from: classes2.dex */
public final class i extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final Callable<?> f12279a;

    public i(Callable<?> callable) {
        this.f12279a = callable;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        xq.d empty = xq.b.empty();
        cVar.b(empty);
        try {
            this.f12279a.call();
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
