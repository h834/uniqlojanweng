package g5;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r5.a;
import ws.o1;
import ws.q1;

/* compiled from: ListenableFuture.kt */
/* loaded from: classes.dex */
public final class k<R> implements ce.e<R> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final o1 f14611a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final r5.c<R> f14612b;

    public k(q1 job) {
        r5.c<R> underlying = new r5.c<>();
        Intrinsics.checkNotNullExpressionValue(underlying, "create()");
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(underlying, "underlying");
        this.f14611a = job;
        this.f14612b = underlying;
        job.invokeOnCompletion(new j(this));
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return this.f14612b.cancel(z10);
    }

    @Override // ce.e
    public final void d(Runnable runnable, Executor executor) {
        this.f14612b.d(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final R get() {
        return this.f14612b.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f14612b.f29015a instanceof a.b;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f14612b.isDone();
    }

    @Override // java.util.concurrent.Future
    public final R get(long j10, TimeUnit timeUnit) {
        return this.f14612b.get(j10, timeUnit);
    }
}
