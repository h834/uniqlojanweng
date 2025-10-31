package mt;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmOkio.kt */
/* loaded from: classes2.dex */
public final class r implements d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final InputStream f23761a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0 f23762b;

    public r(@NotNull InputStream input, @NotNull e0 timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f23761a = input;
        this.f23762b = timeout;
    }

    @Override // mt.d0
    public final long N(@NotNull g sink, long j10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            try {
                this.f23762b.f();
                y L0 = sink.L0(1);
                int read = this.f23761a.read(L0.f23776a, L0.f23778c, (int) Math.min(j10, 8192 - L0.f23778c));
                if (read == -1) {
                    if (L0.f23777b == L0.f23778c) {
                        sink.f23740a = L0.a();
                        z.a(L0);
                        return -1L;
                    }
                    return -1L;
                }
                L0.f23778c += read;
                long j11 = read;
                sink.f23741b += j11;
                return j11;
            } catch (AssertionError e10) {
                if (s.c(e10)) {
                    throw new IOException(e10);
                }
                throw e10;
            }
        }
        throw new IllegalArgumentException(a0.f.g("byteCount < 0: ", j10).toString());
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23761a.close();
    }

    @Override // mt.d0
    @NotNull
    public final e0 e() {
        return this.f23762b;
    }

    @NotNull
    public final String toString() {
        return "source(" + this.f23761a + ')';
    }
}
