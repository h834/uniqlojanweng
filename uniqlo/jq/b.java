package jq;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BasicIntQueueDisposable.java */
/* loaded from: classes2.dex */
public abstract class b<T> extends AtomicInteger implements iq.e<T> {
    @Override // iq.j
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
