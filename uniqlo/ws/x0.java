package ws;

import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import org.jetbrains.annotations.NotNull;

/* compiled from: Executors.kt */
/* loaded from: classes2.dex */
public final class x0 implements y0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Future<?> f35017a;

    public x0(@NotNull ScheduledFuture scheduledFuture) {
        this.f35017a = scheduledFuture;
    }

    @Override // ws.y0
    public final void dispose() {
        this.f35017a.cancel(false);
    }

    @NotNull
    public final String toString() {
        return "DisposableFutureHandle[" + this.f35017a + ']';
    }
}
