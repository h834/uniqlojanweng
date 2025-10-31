package mt;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import org.jetbrains.annotations.NotNull;

/* compiled from: BufferedSource.kt */
/* loaded from: classes2.dex */
public interface j extends d0, ReadableByteChannel {
    long D0();

    @NotNull
    InputStream F0();

    @NotNull
    String H(long j10);

    long P(@NotNull k kVar);

    @NotNull
    String U(@NotNull Charset charset);

    @NotNull
    k a0();

    @NotNull
    g d();

    @NotNull
    String g0();

    int j0(@NotNull u uVar);

    long k(@NotNull g gVar);

    @NotNull
    k m(long j10);

    byte readByte();

    int readInt();

    short readShort();

    boolean request(long j10);

    void skip(long j10);

    void x0(long j10);

    @NotNull
    byte[] y();

    boolean z();
}
