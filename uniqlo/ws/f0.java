package ws;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.e0;

/* compiled from: CoroutineExceptionHandler.kt */
/* loaded from: classes2.dex */
public final class f0 {
    public static final void a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
        try {
            e0 e0Var = (e0) coroutineContext.get(e0.a.f34929a);
            if (e0Var != null) {
                e0Var.y0(coroutineContext, th2);
            } else {
                bt.h.a(coroutineContext, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                yr.a.a(runtimeException, th2);
                th2 = runtimeException;
            }
            bt.h.a(coroutineContext, th2);
        }
    }
}
