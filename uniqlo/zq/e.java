package zq;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SequentialDisposable.java */
/* loaded from: classes2.dex */
public final class e extends AtomicReference<xq.b> implements xq.b {
    public e() {
    }

    public final boolean a() {
        return b.isDisposed(get());
    }

    @Override // xq.b
    public final void dispose() {
        b.dispose(this);
    }

    public e(e eVar) {
        lazySet(eVar);
    }
}
