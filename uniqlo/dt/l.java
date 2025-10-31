package dt;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.d0;

/* compiled from: Dispatcher.kt */
/* loaded from: classes2.dex */
public final class l extends d0 {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final l f12378c = new l();

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        c cVar = c.f12363d;
        cVar.f12365c.h(runnable, k.h, false);
    }

    @Override // ws.d0
    public final void H0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        c cVar = c.f12363d;
        cVar.f12365c.h(runnable, k.h, true);
    }
}
