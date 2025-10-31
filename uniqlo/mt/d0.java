package mt;

import java.io.Closeable;
import org.jetbrains.annotations.NotNull;

/* compiled from: Source.kt */
/* loaded from: classes2.dex */
public interface d0 extends Closeable {
    long N(@NotNull g gVar, long j10);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @NotNull
    e0 e();
}
