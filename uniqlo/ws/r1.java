package ws;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* loaded from: classes2.dex */
public final class r1 {
    public static u a() {
        return new u(null);
    }

    public static final void b(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        int i10 = o1.f34962n;
        o1 o1Var = (o1) coroutineContext.get(o1.b.f34963a);
        if (o1Var != null) {
            o1Var.cancel(cancellationException);
        }
    }

    public static final void c(@NotNull CoroutineContext coroutineContext) {
        o1 o1Var = (o1) coroutineContext.get(o1.b.f34963a);
        if (o1Var != null && !o1Var.isActive()) {
            throw o1Var.getCancellationException();
        }
    }
}
