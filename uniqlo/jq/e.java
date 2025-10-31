package jq;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: EmptyCompletableObserver.java */
/* loaded from: classes2.dex */
public final class e extends AtomicReference<dq.b> implements bq.c, dq.b {
    @Override // bq.c
    public final void a() {
        lazySet(gq.b.DISPOSED);
    }

    @Override // bq.c
    public final void b(dq.b bVar) {
        gq.b.setOnce(this, bVar);
    }

    @Override // dq.b
    public final void dispose() {
        gq.b.dispose(this);
    }

    @Override // bq.c
    public final void onError(Throwable th2) {
        lazySet(gq.b.DISPOSED);
        uq.a.b(new OnErrorNotImplementedException(th2));
    }
}
