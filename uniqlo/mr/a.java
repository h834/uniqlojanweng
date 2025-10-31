package mr;

import br.c;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: BasicIntQueueSubscription.java */
/* loaded from: classes2.dex */
public abstract class a<T> extends AtomicInteger implements c, qt.c {
    @Override // br.f
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
