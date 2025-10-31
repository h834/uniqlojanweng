package mt;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Okio.kt */
/* loaded from: classes2.dex */
public final class f implements b0 {
    @Override // mt.b0
    public final void A(@NotNull g source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j10);
    }

    @Override // mt.b0
    @NotNull
    public final e0 e() {
        return e0.f23736d;
    }

    @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // mt.b0, java.io.Flushable
    public final void flush() {
    }
}
