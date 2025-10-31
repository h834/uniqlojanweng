package ws;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Builders.common.kt */
/* loaded from: classes2.dex */
public class o0<T> extends a<T> implements n0<T> {
    public o0(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, z10);
    }

    @Override // ws.n0
    public final Object await(@NotNull cs.a<? super T> aVar) {
        Object r10 = r(aVar);
        ds.a aVar2 = ds.a.COROUTINE_SUSPENDED;
        return r10;
    }

    @Override // ws.n0
    public final T getCompleted() {
        return (T) A();
    }
}
