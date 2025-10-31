package cr;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: EmptyCompletableObserver.java */
/* loaded from: classes2.dex */
public final class j extends AtomicReference<xq.b> implements wq.c, xq.b {
    @Override // wq.c, wq.h
    public final void a() {
        lazySet(zq.b.DISPOSED);
    }

    @Override // wq.c
    public final void b(xq.b bVar) {
        zq.b.setOnce(this, bVar);
    }

    @Override // xq.b
    public final void dispose() {
        zq.b.dispose(this);
    }

    @Override // wq.c
    public final void onError(Throwable th2) {
        lazySet(zq.b.DISPOSED);
        rr.a.a(new OnErrorNotImplementedException(th2));
    }
}
