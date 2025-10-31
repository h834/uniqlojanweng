package ce;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* compiled from: ListenableFuture.java */
/* loaded from: classes2.dex */
public interface e<V> extends Future<V> {
    void d(Runnable runnable, Executor executor);
}
