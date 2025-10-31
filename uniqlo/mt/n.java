package mt;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForwardingSource.kt */
/* loaded from: classes2.dex */
public abstract class n implements d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d0 f23750a;

    public n(@NotNull d0 delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f23750a = delegate;
    }

    @Override // mt.d0
    public long N(@NotNull g sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.f23750a.N(sink, j10);
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f23750a.close();
    }

    @Override // mt.d0
    @NotNull
    public final e0 e() {
        return this.f23750a.e();
    }

    @NotNull
    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f23750a + ')';
    }
}
