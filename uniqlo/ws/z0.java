package ws;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuation.kt */
/* loaded from: classes2.dex */
public final class z0 extends j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final y0 f35020a;

    public z0(@NotNull y0 y0Var) {
        this.f35020a = y0Var;
    }

    @Override // ws.k
    public final void g(Throwable th2) {
        this.f35020a.dispose();
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        g(th2);
        return Unit.f21786a;
    }

    @NotNull
    public final String toString() {
        return "DisposeOnCancel[" + this.f35020a + ']';
    }
}
