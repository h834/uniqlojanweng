package dt;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.g1;

/* compiled from: Dispatcher.kt */
/* loaded from: classes2.dex */
public class f extends g1 {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f12365c;

    public f(@NotNull String str, int i10, int i11, long j10) {
        this.f12365c = new a(str, i10, i11, j10);
    }

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = a.f12340p;
        this.f12365c.h(runnable, k.f12377g, false);
    }

    @Override // ws.d0
    public final void H0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = a.f12340p;
        this.f12365c.h(runnable, k.f12377g, true);
    }
}
