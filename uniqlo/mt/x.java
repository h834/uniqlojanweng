package mt;

import com.google.android.gms.common.api.a;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RealBufferedSource.kt */
/* loaded from: classes2.dex */
public final class x implements j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d0 f23772a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f23773b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f23774c;

    public x(@NotNull d0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f23772a = source;
        this.f23773b = new g();
    }

    public final int C() {
        x0(4L);
        int readInt = this.f23773b.readInt();
        int i10 = b.f23723a;
        return ((readInt & 255) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        r1 = new java.lang.StringBuilder("Expected leading [0-9a-fA-F] character but was 0x");
        r2 = java.lang.Integer.toString(r2, kotlin.text.a.checkRadix(kotlin.text.a.checkRadix(16)));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "toString(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    @Override // mt.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long D0() {
        g gVar;
        x0(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            boolean request = request(i11);
            gVar = this.f23773b;
            if (!request) {
                break;
            }
            byte m02 = gVar.m0(i10);
            if ((m02 < 48 || m02 > 57) && ((m02 < 97 || m02 > 102) && (m02 < 65 || m02 > 70))) {
                break;
            }
            i10 = i11;
        }
        return gVar.D0();
    }

    @Override // mt.j
    @NotNull
    public final InputStream F0() {
        return new a();
    }

    @Override // mt.j
    @NotNull
    public final String H(long j10) {
        boolean z10;
        long j11;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (j10 == Long.MAX_VALUE) {
                j11 = Long.MAX_VALUE;
            } else {
                j11 = j10 + 1;
            }
            long a10 = a((byte) 10, 0L, j11);
            g gVar = this.f23773b;
            if (a10 != -1) {
                return nt.a.a(gVar, a10);
            }
            if (j11 < Long.MAX_VALUE && request(j11) && gVar.m0(j11 - 1) == 13 && request(1 + j11) && gVar.m0(j11) == 10) {
                return nt.a.a(gVar, j11);
            }
            g gVar2 = new g();
            gVar.i0(0L, Math.min(32, gVar.f23741b), gVar2);
            throw new EOFException("\\n not found: limit=" + Math.min(gVar.f23741b, j10) + " content=" + gVar2.a0().j() + (char) 8230);
        }
        throw new IllegalArgumentException(a0.f.g("limit < 0: ", j10).toString());
    }

    @Override // mt.d0
    public final long N(@NotNull g sink, long j10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!this.f23774c) {
                g gVar = this.f23773b;
                if (gVar.f23741b == 0 && this.f23772a.N(gVar, 8192L) == -1) {
                    return -1L;
                }
                return gVar.N(sink, Math.min(j10, gVar.f23741b));
            }
            throw new IllegalStateException("closed".toString());
        }
        throw new IllegalArgumentException(a0.f.g("byteCount < 0: ", j10).toString());
    }

    @Override // mt.j
    public final long P(@NotNull k targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (!this.f23774c) {
            long j10 = 0;
            while (true) {
                g gVar = this.f23773b;
                long s02 = gVar.s0(j10, targetBytes);
                if (s02 == -1) {
                    long j11 = gVar.f23741b;
                    if (this.f23772a.N(gVar, 8192L) == -1) {
                        return -1L;
                    }
                    j10 = Math.max(j10, j11);
                } else {
                    return s02;
                }
            }
        } else {
            throw new IllegalStateException("closed".toString());
        }
    }

    @Override // mt.j
    @NotNull
    public final String U(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        d0 d0Var = this.f23772a;
        g gVar = this.f23773b;
        gVar.T(d0Var);
        return gVar.U(charset);
    }

    public final long a(byte b9, long j10, long j11) {
        boolean z10 = true;
        if (!this.f23774c) {
            long j12 = 0;
            if (0 > j11) {
                z10 = false;
            }
            if (z10) {
                while (j12 < j11) {
                    long n02 = this.f23773b.n0(b9, j12, j11);
                    if (n02 != -1) {
                        return n02;
                    }
                    g gVar = this.f23773b;
                    long j13 = gVar.f23741b;
                    if (j13 >= j11 || this.f23772a.N(gVar, 8192L) == -1) {
                        return -1L;
                    }
                    j12 = Math.max(j12, j13);
                }
                return -1L;
            }
            throw new IllegalArgumentException(a0.f.g("fromIndex=0 toIndex=", j11).toString());
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // mt.j
    @NotNull
    public final k a0() {
        d0 d0Var = this.f23772a;
        g gVar = this.f23773b;
        gVar.T(d0Var);
        return gVar.a0();
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.f23774c) {
            this.f23774c = true;
            this.f23772a.close();
            this.f23773b.M();
        }
    }

    @Override // mt.j, mt.i
    @NotNull
    public final g d() {
        return this.f23773b;
    }

    @Override // mt.d0
    @NotNull
    public final e0 e() {
        return this.f23772a.e();
    }

    @Override // mt.j
    @NotNull
    public final String g0() {
        return H(Long.MAX_VALUE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r4 == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        r1 = new java.lang.StringBuilder("Expected a digit or '-' but was 0x");
        r2 = java.lang.Integer.toString(r8, kotlin.text.a.checkRadix(kotlin.text.a.checkRadix(16)));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, "toString(this, checkRadix(radix))");
        r1.append(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
    
        throw new java.lang.NumberFormatException(r1.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h() {
        g gVar;
        x0(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            boolean request = request(j11);
            gVar = this.f23773b;
            if (!request) {
                break;
            }
            byte m02 = gVar.m0(j10);
            if ((m02 < 48 || m02 > 57) && !(j10 == 0 && m02 == 45)) {
                break;
            }
            j10 = j11;
        }
        return gVar.u0();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f23774c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
    
        return -1;
     */
    @Override // mt.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j0(@NotNull u options) {
        Intrinsics.checkNotNullParameter(options, "options");
        if (!(!this.f23774c)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            g gVar = this.f23773b;
            int b9 = nt.a.b(gVar, options, true);
            if (b9 != -2) {
                if (b9 != -1) {
                    gVar.skip(options.f23765b[b9].i());
                    return b9;
                }
            } else if (this.f23772a.N(gVar, 8192L) == -1) {
                break;
            }
        }
    }

    @Override // mt.j
    public final long k(@NotNull g sink) {
        g gVar;
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (true) {
            d0 d0Var = this.f23772a;
            gVar = this.f23773b;
            if (d0Var.N(gVar, 8192L) == -1) {
                break;
            }
            long h02 = gVar.h0();
            if (h02 > 0) {
                j10 += h02;
                sink.A(gVar, h02);
            }
        }
        long j11 = gVar.f23741b;
        if (j11 > 0) {
            long j12 = j10 + j11;
            sink.A(gVar, j11);
            return j12;
        }
        return j10;
    }

    @Override // mt.j
    @NotNull
    public final k m(long j10) {
        x0(j10);
        return this.f23773b.m(j10);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        g gVar = this.f23773b;
        if (gVar.f23741b == 0 && this.f23772a.N(gVar, 8192L) == -1) {
            return -1;
        }
        return gVar.read(sink);
    }

    @Override // mt.j
    public final byte readByte() {
        x0(1L);
        return this.f23773b.readByte();
    }

    @Override // mt.j
    public final int readInt() {
        x0(4L);
        return this.f23773b.readInt();
    }

    @Override // mt.j
    public final short readShort() {
        x0(2L);
        return this.f23773b.readShort();
    }

    @Override // mt.j
    public final boolean request(long j10) {
        boolean z10;
        g gVar;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!(!this.f23774c)) {
                throw new IllegalStateException("closed".toString());
            }
            do {
                gVar = this.f23773b;
                if (gVar.f23741b >= j10) {
                    return true;
                }
            } while (this.f23772a.N(gVar, 8192L) != -1);
            return false;
        }
        throw new IllegalArgumentException(a0.f.g("byteCount < 0: ", j10).toString());
    }

    @Override // mt.j
    public final void skip(long j10) {
        if (!this.f23774c) {
            while (j10 > 0) {
                g gVar = this.f23773b;
                if (gVar.f23741b == 0 && this.f23772a.N(gVar, 8192L) == -1) {
                    throw new EOFException();
                }
                long min = Math.min(j10, gVar.f23741b);
                gVar.skip(min);
                j10 -= min;
            }
            return;
        }
        throw new IllegalStateException("closed".toString());
    }

    @NotNull
    public final String toString() {
        return "buffer(" + this.f23772a + ')';
    }

    @Override // mt.j
    public final void x0(long j10) {
        if (request(j10)) {
        } else {
            throw new EOFException();
        }
    }

    @Override // mt.j
    @NotNull
    public final byte[] y() {
        d0 d0Var = this.f23772a;
        g gVar = this.f23773b;
        gVar.T(d0Var);
        return gVar.y();
    }

    @Override // mt.j
    public final boolean z() {
        if (!this.f23774c) {
            g gVar = this.f23773b;
            if (gVar.z() && this.f23772a.N(gVar, 8192L) == -1) {
                return true;
            }
            return false;
        }
        throw new IllegalStateException("closed".toString());
    }

    /* compiled from: RealBufferedSource.kt */
    /* loaded from: classes2.dex */
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public final int available() {
            x xVar = x.this;
            if (!xVar.f23774c) {
                return (int) Math.min(xVar.f23773b.f23741b, a.e.API_PRIORITY_OTHER);
            }
            throw new IOException("closed");
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            x.this.close();
        }

        @Override // java.io.InputStream
        public final int read() {
            x xVar = x.this;
            if (!xVar.f23774c) {
                g gVar = xVar.f23773b;
                if (gVar.f23741b == 0 && xVar.f23772a.N(gVar, 8192L) == -1) {
                    return -1;
                }
                return xVar.f23773b.readByte() & 255;
            }
            throw new IOException("closed");
        }

        @NotNull
        public final String toString() {
            return x.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] data, int i10, int i11) {
            Intrinsics.checkNotNullParameter(data, "data");
            x xVar = x.this;
            if (!xVar.f23774c) {
                b.b(data.length, i10, i11);
                g gVar = xVar.f23773b;
                if (gVar.f23741b == 0 && xVar.f23772a.N(gVar, 8192L) == -1) {
                    return -1;
                }
                return xVar.f23773b.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }
}
