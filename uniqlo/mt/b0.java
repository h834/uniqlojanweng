package mt;

import java.io.Closeable;
import java.io.Flushable;
import org.jetbrains.annotations.NotNull;

/* compiled from: Sink.kt */
/* loaded from: classes2.dex */
public interface b0 extends Closeable, Flushable {
    void A(@NotNull g gVar, long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @NotNull
    e0 e();

    @Override // java.io.Flushable
    void flush();
}
