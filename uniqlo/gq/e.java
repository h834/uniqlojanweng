package gq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SequentialDisposable.java */
/* loaded from: classes2.dex */
public final class e extends AtomicReference<dq.b> implements dq.b {
    public final boolean a() {
        return b.isDisposed(get());
    }

    @Override // dq.b
    public final void dispose() {
        b.dispose(this);
    }
}
