package ws;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* compiled from: Future.kt */
/* loaded from: classes2.dex */
public final class i extends j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Future<?> f34941a;

    public i(@NotNull ScheduledFuture scheduledFuture) {
        this.f34941a = scheduledFuture;
    }

    @Override // ws.k
    public final void g(Throwable th2) {
        if (th2 != null) {
            this.f34941a.cancel(false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        g(th2);
        return Unit.f21786a;
    }

    @NotNull
    public final String toString() {
        return "CancelFutureOnCancel[" + this.f34941a + ']';
    }
}
