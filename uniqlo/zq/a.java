package zq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: CancellableDisposable.java */
/* loaded from: classes2.dex */
public final class a extends AtomicReference<yq.d> implements xq.b {
    public a(yq.d dVar) {
        super(dVar);
    }

    @Override // xq.b
    public final void dispose() {
        yq.d andSet;
        if (get() != null && (andSet = getAndSet(null)) != null) {
            try {
                andSet.cancel();
            } catch (Throwable th2) {
                fe.b.o(th2);
                rr.a.a(th2);
            }
        }
    }
}
