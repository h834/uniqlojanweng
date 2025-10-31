package mt;

import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmOkio.kt */
/* loaded from: classes2.dex */
public final class v implements b0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final OutputStream f23767a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final e0 f23768b;

    public v(@NotNull OutputStream out, @NotNull e0 timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f23767a = out;
        this.f23768b = timeout;
    }

    @Override // mt.b0
    public final void A(@NotNull g source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        b.b(source.f23741b, 0L, j10);
        while (j10 > 0) {
            this.f23768b.f();
            y yVar = source.f23740a;
            Intrinsics.c(yVar);
            int min = (int) Math.min(j10, yVar.f23778c - yVar.f23777b);
            this.f23767a.write(yVar.f23776a, yVar.f23777b, min);
            int i10 = yVar.f23777b + min;
            yVar.f23777b = i10;
            long j11 = min;
            j10 -= j11;
            source.f23741b -= j11;
            if (i10 == yVar.f23778c) {
                source.f23740a = yVar.a();
                z.a(yVar);
            }
        }
    }

    @Override // mt.b0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23767a.close();
    }

    @Override // mt.b0
    @NotNull
    public final e0 e() {
        return this.f23768b;
    }

    @Override // mt.b0, java.io.Flushable
    public final void flush() {
        this.f23767a.flush();
    }

    @NotNull
    public final String toString() {
        return "sink(" + this.f23767a + ')';
    }
}
