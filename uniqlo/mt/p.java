package mt;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GzipSource.kt */
/* loaded from: classes2.dex */
public final class p implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public byte f23752a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x f23753b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Inflater f23754c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final q f23755d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final CRC32 f23756e;

    public p(@NotNull d0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        x xVar = new x(source);
        this.f23753b = xVar;
        Inflater inflater = new Inflater(true);
        this.f23754c = inflater;
        this.f23755d = new q(xVar, inflater);
        this.f23756e = new CRC32();
    }

    public static void a(int i10, int i11, String str) {
        if (i11 == i10) {
        } else {
            throw new IOException(a0.f.n(new Object[]{str, Integer.valueOf(i11), Integer.valueOf(i10)}, 3, "%s: actual 0x%08x != expected 0x%08x", "format(this, *args)"));
        }
    }

    @Override // mt.d0
    public final long N(@NotNull g sink, long j10) {
        boolean z10;
        x xVar;
        boolean z11;
        boolean z12;
        boolean z13;
        g gVar;
        boolean z14;
        long j11;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (j10 == 0) {
                return 0L;
            }
            byte b9 = this.f23752a;
            CRC32 crc32 = this.f23756e;
            x xVar2 = this.f23753b;
            if (b9 == 0) {
                xVar2.x0(10L);
                g gVar2 = xVar2.f23773b;
                byte m02 = gVar2.m0(3L);
                if (((m02 >> 1) & 1) == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    h(0L, 10L, xVar2.f23773b);
                }
                a(8075, xVar2.readShort(), "ID1ID2");
                xVar2.skip(8L);
                if (((m02 >> 2) & 1) == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    xVar2.x0(2L);
                    if (z11) {
                        h(0L, 2L, xVar2.f23773b);
                    }
                    short readShort = gVar2.readShort();
                    int i10 = b.f23723a;
                    int i11 = readShort & 65535;
                    long j12 = ((short) (((i11 & 255) << 8) | ((i11 & 65280) >>> 8))) & 65535;
                    xVar2.x0(j12);
                    if (z11) {
                        h(0L, j12, xVar2.f23773b);
                        j11 = j12;
                    } else {
                        j11 = j12;
                    }
                    xVar2.skip(j11);
                }
                if (((m02 >> 3) & 1) == 1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    gVar = gVar2;
                    long a10 = xVar2.a((byte) 0, 0L, Long.MAX_VALUE);
                    if (a10 != -1) {
                        if (z11) {
                            xVar = xVar2;
                            h(0L, a10 + 1, xVar2.f23773b);
                        } else {
                            xVar = xVar2;
                        }
                        xVar.skip(a10 + 1);
                    } else {
                        throw new EOFException();
                    }
                } else {
                    gVar = gVar2;
                    xVar = xVar2;
                }
                if (((m02 >> 4) & 1) == 1) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    long a11 = xVar.a((byte) 0, 0L, Long.MAX_VALUE);
                    if (a11 != -1) {
                        if (z11) {
                            h(0L, a11 + 1, xVar.f23773b);
                        }
                        xVar.skip(a11 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z11) {
                    xVar.x0(2L);
                    short readShort2 = gVar.readShort();
                    int i12 = b.f23723a;
                    int i13 = readShort2 & 65535;
                    a((short) (((i13 & 255) << 8) | ((i13 & 65280) >>> 8)), (short) crc32.getValue(), "FHCRC");
                    crc32.reset();
                }
                this.f23752a = (byte) 1;
            } else {
                xVar = xVar2;
            }
            if (this.f23752a == 1) {
                long j13 = sink.f23741b;
                long N = this.f23755d.N(sink, j10);
                if (N != -1) {
                    h(j13, N, sink);
                    return N;
                }
                this.f23752a = (byte) 2;
            }
            if (this.f23752a == 2) {
                a(xVar.C(), (int) crc32.getValue(), "CRC");
                a(xVar.C(), (int) this.f23754c.getBytesWritten(), "ISIZE");
                this.f23752a = (byte) 3;
                if (!xVar.z()) {
                    throw new IOException("gzip finished without exhausting source");
                }
                return -1L;
            }
            return -1L;
        }
        throw new IllegalArgumentException(a0.f.g("byteCount < 0: ", j10).toString());
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f23755d.close();
    }

    @Override // mt.d0
    @NotNull
    public final e0 e() {
        return this.f23753b.e();
    }

    public final void h(long j10, long j11, g gVar) {
        y yVar = gVar.f23740a;
        Intrinsics.c(yVar);
        while (true) {
            int i10 = yVar.f23778c;
            int i11 = yVar.f23777b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= i10 - i11;
            yVar = yVar.f23781f;
            Intrinsics.c(yVar);
        }
        while (j11 > 0) {
            int min = (int) Math.min(yVar.f23778c - r5, j11);
            this.f23756e.update(yVar.f23776a, (int) (yVar.f23777b + j10), min);
            j11 -= min;
            yVar = yVar.f23781f;
            Intrinsics.c(yVar);
            j10 = 0;
        }
    }
}
