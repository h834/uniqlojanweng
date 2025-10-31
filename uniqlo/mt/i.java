package mt;

import java.nio.channels.WritableByteChannel;
import org.jetbrains.annotations.NotNull;

/* compiled from: BufferedSink.kt */
/* loaded from: classes2.dex */
public interface i extends b0, WritableByteChannel {
    @NotNull
    i A0(long j10);

    @NotNull
    i F();

    @NotNull
    i Q(@NotNull String str);

    long T(@NotNull d0 d0Var);

    @NotNull
    i Y(long j10);

    @NotNull
    g d();

    @Override // mt.b0, java.io.Flushable
    void flush();

    @NotNull
    i p(@NotNull k kVar);

    @NotNull
    i write(@NotNull byte[] bArr);

    @NotNull
    i write(@NotNull byte[] bArr, int i10, int i11);

    @NotNull
    i writeByte(int i10);

    @NotNull
    i writeInt(int i10);

    @NotNull
    i writeShort(int i10);
}
