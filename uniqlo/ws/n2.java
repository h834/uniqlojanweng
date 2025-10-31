package ws;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: Unconfined.kt */
/* loaded from: classes2.dex */
public final class n2 extends d0 {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f34960c = 0;

    static {
        new n2();
    }

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        r2 r2Var = (r2) coroutineContext.get(r2.f34969c);
        if (r2Var != null) {
            r2Var.f34970b = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    @Override // ws.d0
    @NotNull
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
