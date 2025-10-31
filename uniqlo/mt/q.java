package mt;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InflaterSource.kt */
/* loaded from: classes2.dex */
public final class q implements d0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f23757a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Inflater f23758b;

    /* renamed from: c, reason: collision with root package name */
    public int f23759c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f23760d;

    public q(@NotNull x source, @NotNull Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f23757a = source;
        this.f23758b = inflater;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e A[SYNTHETIC] */
    @Override // mt.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long N(@NotNull g sink, long j10) {
        boolean z10;
        j jVar;
        long j11;
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if (!this.f23760d) {
                    jVar = this.f23757a;
                    Inflater inflater = this.f23758b;
                    if (j10 != 0) {
                        try {
                            y L0 = sink.L0(1);
                            int min = (int) Math.min(j10, 8192 - L0.f23778c);
                            if (inflater.needsInput() && !jVar.z()) {
                                y yVar = jVar.d().f23740a;
                                Intrinsics.c(yVar);
                                int i10 = yVar.f23778c;
                                int i11 = yVar.f23777b;
                                int i12 = i10 - i11;
                                this.f23759c = i12;
                                inflater.setInput(yVar.f23776a, i11, i12);
                            }
                            int inflate = inflater.inflate(L0.f23776a, L0.f23778c, min);
                            int i13 = this.f23759c;
                            if (i13 != 0) {
                                int remaining = i13 - inflater.getRemaining();
                                this.f23759c -= remaining;
                                jVar.skip(remaining);
                            }
                            if (inflate > 0) {
                                L0.f23778c += inflate;
                                j11 = inflate;
                                sink.f23741b += j11;
                                if (j11 <= 0) {
                                    return j11;
                                }
                                if (inflater.finished() || inflater.needsDictionary()) {
                                    return -1L;
                                }
                            } else if (L0.f23777b == L0.f23778c) {
                                sink.f23740a = L0.a();
                                z.a(L0);
                            }
                        } catch (DataFormatException e10) {
                            throw new IOException(e10);
                        }
                    }
                    j11 = 0;
                    if (j11 <= 0) {
                    }
                } else {
                    throw new IllegalStateException("closed".toString());
                }
            } else {
                throw new IllegalArgumentException(a0.f.g("byteCount < 0: ", j10).toString());
            }
        } while (!jVar.z());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f23760d) {
            return;
        }
        this.f23758b.end();
        this.f23760d = true;
        this.f23757a.close();
    }

    @Override // mt.d0
    @NotNull
    public final e0 e() {
        return this.f23757a.e();
    }
}
