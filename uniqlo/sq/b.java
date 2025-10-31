package sq;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: BasicQueueSubscription.java */
/* loaded from: classes2.dex */
public abstract class b<T> extends AtomicLong implements iq.g<T> {
    @Override // iq.j
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
