package dt;

import bt.z;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.d0;
import ws.g1;

/* compiled from: Dispatcher.kt */
/* loaded from: classes2.dex */
public final class b extends g1 implements Executor {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final b f12361c = new b();

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final d0 f12362d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [bt.k] */
    static {
        l lVar = l.f12378c;
        int i10 = z.f7011a;
        if (64 >= i10) {
            i10 = 64;
        }
        int c10 = bt.h.c("kotlinx.coroutines.io.parallelism", i10, 0, 0, 12);
        lVar.getClass();
        bt.d.a(c10);
        if (c10 < k.f12374d) {
            bt.d.a(c10);
            lVar = new bt.k(lVar, c10);
        }
        f12362d = lVar;
    }

    @Override // ws.d0
    public final void G0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        f12362d.G0(coroutineContext, runnable);
    }

    @Override // ws.d0
    public final void H0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        f12362d.H0(coroutineContext, runnable);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NotNull Runnable runnable) {
        G0(kotlin.coroutines.e.f21798a, runnable);
    }

    @Override // ws.d0
    @NotNull
    public final String toString() {
        return "Dispatchers.IO";
    }
}
