package cr;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BasicIntQueueDisposable.java */
/* loaded from: classes2.dex */
public abstract class b<T> extends AtomicInteger implements br.b<T> {
    @Override // br.f
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
