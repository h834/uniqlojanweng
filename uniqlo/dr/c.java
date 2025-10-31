package dr;

import java.util.Objects;

/* compiled from: CompletableDefer.java */
/* loaded from: classes2.dex */
public final class c extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final yq.l<? extends wq.d> f12259a;

    public c(yq.l<? extends wq.d> lVar) {
        this.f12259a = lVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        try {
            wq.d dVar = this.f12259a.get();
            Objects.requireNonNull(dVar, "The completableSupplier returned a null CompletableSource");
            dVar.b(cVar);
        } catch (Throwable th2) {
            fe.b.o(th2);
            zq.c.error(th2, cVar);
        }
    }
}
