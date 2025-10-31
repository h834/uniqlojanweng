package at;

import bt.v;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlowCoroutine.kt */
/* loaded from: classes2.dex */
public final class h<T> extends v<T> {
    public h(@NotNull cs.a aVar, @NotNull CoroutineContext coroutineContext) {
        super(aVar, coroutineContext);
    }

    @Override // ws.t1
    public final boolean w(@NotNull Throwable th2) {
        if (th2 instanceof ChildCancelledException) {
            return true;
        }
        return s(th2);
    }
}
