package mt;

import com.facebook.stetho.dumpapp.Framer;
import com.google.android.gms.common.api.a;
import java.io.Closeable;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

/* compiled from: Buffer.kt */
/* loaded from: classes2.dex */
public final class g implements j, i, Cloneable, ByteChannel {

    /* renamed from: a, reason: collision with root package name */
    public y f23740a;

    /* renamed from: b, reason: collision with root package name */
    public long f23741b;

    /* compiled from: Buffer.kt */
    /* loaded from: classes2.dex */
    public static final class a implements Closeable {

        /* renamed from: a, reason: collision with root package name */
        public g f23742a;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean z10;
            if (this.f23742a != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f23742a = null;
                return;
            }
            throw new IllegalStateException("not attached to a buffer".toString());
        }
    }

    @Override // mt.b0
    public final void A(@NotNull g source, long j10) {
        boolean z10;
        boolean z11;
        int i10;
        y yVar;
        boolean z12;
        y b9;
        int i11;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            mt.b.b(source.f23741b, 0L, j10);
            while (j10 > 0) {
                y yVar2 = source.f23740a;
                Intrinsics.c(yVar2);
                int i12 = yVar2.f23778c;
                Intrinsics.c(source.f23740a);
                if (j10 < i12 - r3.f23777b) {
                    y yVar3 = this.f23740a;
                    if (yVar3 != null) {
                        yVar = yVar3.f23782g;
                    } else {
                        yVar = null;
                    }
                    if (yVar != null && yVar.f23780e) {
                        long j11 = yVar.f23778c + j10;
                        if (yVar.f23779d) {
                            i11 = 0;
                        } else {
                            i11 = yVar.f23777b;
                        }
                        if (j11 - i11 <= 8192) {
                            y yVar4 = source.f23740a;
                            Intrinsics.c(yVar4);
                            yVar4.d(yVar, (int) j10);
                            source.f23741b -= j10;
                            this.f23741b += j10;
                            return;
                        }
                    }
                    y yVar5 = source.f23740a;
                    Intrinsics.c(yVar5);
                    int i13 = (int) j10;
                    if (i13 > 0 && i13 <= yVar5.f23778c - yVar5.f23777b) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        if (i13 >= 1024) {
                            b9 = yVar5.c();
                        } else {
                            b9 = z.b();
                            int i14 = yVar5.f23777b;
                            zr.k.c(yVar5.f23776a, 0, b9.f23776a, i14, i14 + i13);
                        }
                        b9.f23778c = b9.f23777b + i13;
                        yVar5.f23777b += i13;
                        y yVar6 = yVar5.f23782g;
                        Intrinsics.c(yVar6);
                        yVar6.b(b9);
                        source.f23740a = b9;
                    } else {
                        throw new IllegalArgumentException("byteCount out of range".toString());
                    }
                }
                y yVar7 = source.f23740a;
                Intrinsics.c(yVar7);
                long j12 = yVar7.f23778c - yVar7.f23777b;
                source.f23740a = yVar7.a();
                y yVar8 = this.f23740a;
                if (yVar8 == null) {
                    this.f23740a = yVar7;
                    yVar7.f23782g = yVar7;
                    yVar7.f23781f = yVar7;
                } else {
                    y yVar9 = yVar8.f23782g;
                    Intrinsics.c(yVar9);
                    yVar9.b(yVar7);
                    y yVar10 = yVar7.f23782g;
                    if (yVar10 != yVar7) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        Intrinsics.c(yVar10);
                        if (yVar10.f23780e) {
                            int i15 = yVar7.f23778c - yVar7.f23777b;
                            y yVar11 = yVar7.f23782g;
                            Intrinsics.c(yVar11);
                            int i16 = 8192 - yVar11.f23778c;
                            y yVar12 = yVar7.f23782g;
                            Intrinsics.c(yVar12);
                            if (yVar12.f23779d) {
                                i10 = 0;
                            } else {
                                y yVar13 = yVar7.f23782g;
                                Intrinsics.c(yVar13);
                                i10 = yVar13.f23777b;
                            }
                            if (i15 <= i16 + i10) {
                                y yVar14 = yVar7.f23782g;
                                Intrinsics.c(yVar14);
                                yVar7.d(yVar14, i15);
                                yVar7.a();
                                z.a(yVar7);
                            }
                        }
                    } else {
                        throw new IllegalStateException("cannot compact".toString());
                    }
                }
                source.f23741b -= j12;
                this.f23741b += j12;
                j10 -= j12;
            }
            return;
        }
        throw new IllegalArgumentException("source == this".toString());
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i A0(long j10) {
        O0(j10);
        return this;
    }

    @NotNull
    public final String B0(long j10, @NotNull Charset charset) {
        boolean z10;
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j10 >= 0 && j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f23741b >= j10) {
                if (j10 == 0) {
                    return "";
                }
                y yVar = this.f23740a;
                Intrinsics.c(yVar);
                int i10 = yVar.f23777b;
                if (i10 + j10 > yVar.f23778c) {
                    return new String(t0(j10), charset);
                }
                int i11 = (int) j10;
                String str = new String(yVar.f23776a, i10, i11, charset);
                int i12 = yVar.f23777b + i11;
                yVar.f23777b = i12;
                this.f23741b -= j10;
                if (i12 == yVar.f23778c) {
                    this.f23740a = yVar.a();
                    z.a(yVar);
                }
                return str;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(a0.f.g("byteCount: ", j10).toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008f A[EDGE_INSN: B:41:0x008f->B:38:0x008f BREAK  A[LOOP:0: B:4:0x000b->B:40:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0087  */
    @Override // mt.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long D0() {
        int i10;
        int i11;
        if (this.f23741b != 0) {
            int i12 = 0;
            boolean z10 = false;
            long j10 = 0;
            do {
                y yVar = this.f23740a;
                Intrinsics.c(yVar);
                int i13 = yVar.f23777b;
                int i14 = yVar.f23778c;
                while (i13 < i14) {
                    byte b9 = yVar.f23776a[i13];
                    if (b9 >= 48 && b9 <= 57) {
                        i11 = b9 - 48;
                    } else {
                        if (b9 >= 97 && b9 <= 102) {
                            i10 = b9 - 97;
                        } else if (b9 >= 65 && b9 <= 70) {
                            i10 = b9 - 65;
                        } else if (i12 != 0) {
                            z10 = true;
                            if (i13 != i14) {
                                this.f23740a = yVar.a();
                                z.a(yVar);
                            } else {
                                yVar.f23777b = i13;
                            }
                            if (!z10) {
                                break;
                            }
                        } else {
                            throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(mt.b.c(b9)));
                        }
                        i11 = i10 + 10;
                    }
                    if (((-1152921504606846976L) & j10) == 0) {
                        j10 = (j10 << 4) | i11;
                        i13++;
                        i12++;
                    } else {
                        g gVar = new g();
                        gVar.P0(j10);
                        gVar.N0(b9);
                        throw new NumberFormatException("Number too large: ".concat(gVar.G0()));
                    }
                }
                if (i13 != i14) {
                }
                if (!z10) {
                }
            } while (this.f23740a != null);
            this.f23741b -= i12;
            return j10;
        }
        throw new EOFException();
    }

    @Override // mt.j
    @NotNull
    public final InputStream F0() {
        return new b();
    }

    @NotNull
    public final String G0() {
        return B0(this.f23741b, Charsets.UTF_8);
    }

    @Override // mt.j
    @NotNull
    public final String H(long j10) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long j11 = Long.MAX_VALUE;
            if (j10 != Long.MAX_VALUE) {
                j11 = j10 + 1;
            }
            long n02 = n0((byte) 10, 0L, j11);
            if (n02 != -1) {
                return nt.a.a(this, n02);
            }
            if (j11 < this.f23741b && m0(j11 - 1) == 13 && m0(j11) == 10) {
                return nt.a.a(this, j11);
            }
            g gVar = new g();
            i0(0L, Math.min(32, this.f23741b), gVar);
            throw new EOFException("\\n not found: limit=" + Math.min(this.f23741b, j10) + " content=" + gVar.a0().j() + (char) 8230);
        }
        throw new IllegalArgumentException(a0.f.g("limit < 0: ", j10).toString());
    }

    @NotNull
    public final String H0(long j10) {
        return B0(j10, Charsets.UTF_8);
    }

    public final int I0() {
        int i10;
        int i11;
        int i12;
        if (this.f23741b != 0) {
            byte m02 = m0(0L);
            boolean z10 = false;
            if ((m02 & 128) == 0) {
                i10 = m02 & Byte.MAX_VALUE;
                i12 = 0;
                i11 = 1;
            } else if ((m02 & 224) == 192) {
                i10 = m02 & 31;
                i11 = 2;
                i12 = 128;
            } else if ((m02 & 240) == 224) {
                i10 = m02 & 15;
                i11 = 3;
                i12 = 2048;
            } else if ((m02 & 248) == 240) {
                i10 = m02 & 7;
                i11 = 4;
                i12 = 65536;
            } else {
                skip(1L);
                return 65533;
            }
            long j10 = i11;
            if (this.f23741b >= j10) {
                for (int i13 = 1; i13 < i11; i13++) {
                    long j11 = i13;
                    byte m03 = m0(j11);
                    if ((m03 & 192) == 128) {
                        i10 = (i10 << 6) | (m03 & 63);
                    } else {
                        skip(j11);
                        return 65533;
                    }
                }
                skip(j10);
                if (i10 > 1114111) {
                    return 65533;
                }
                if (55296 <= i10 && i10 < 57344) {
                    z10 = true;
                }
                if (z10 || i10 < i12) {
                    return 65533;
                }
                return i10;
            }
            StringBuilder l10 = a2.p.l("size < ", i11, ": ");
            l10.append(this.f23741b);
            l10.append(" (to read code point prefixed 0x");
            l10.append(mt.b.c(m02));
            l10.append(')');
            throw new EOFException(l10.toString());
        }
        throw new EOFException();
    }

    @NotNull
    public final k J0() {
        boolean z10;
        long j10 = this.f23741b;
        if (j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return K0((int) j10);
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.f23741b).toString());
    }

    @NotNull
    public final k K0(int i10) {
        if (i10 == 0) {
            return k.f23745d;
        }
        mt.b.b(this.f23741b, 0L, i10);
        y yVar = this.f23740a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.c(yVar);
            int i14 = yVar.f23778c;
            int i15 = yVar.f23777b;
            if (i14 != i15) {
                i12 += i14 - i15;
                i13++;
                yVar = yVar.f23781f;
            } else {
                throw new AssertionError("s.limit == s.pos");
            }
        }
        byte[][] bArr = new byte[i13];
        int[] iArr = new int[i13 * 2];
        y yVar2 = this.f23740a;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.c(yVar2);
            bArr[i16] = yVar2.f23776a;
            i11 += yVar2.f23778c - yVar2.f23777b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = yVar2.f23777b;
            yVar2.f23779d = true;
            i16++;
            yVar2 = yVar2.f23781f;
        }
        return new a0(bArr, iArr);
    }

    @NotNull
    public final y L0(int i10) {
        boolean z10 = true;
        if (i10 < 1 || i10 > 8192) {
            z10 = false;
        }
        if (z10) {
            y yVar = this.f23740a;
            if (yVar == null) {
                y b9 = z.b();
                this.f23740a = b9;
                b9.f23782g = b9;
                b9.f23781f = b9;
                return b9;
            }
            y yVar2 = yVar.f23782g;
            Intrinsics.c(yVar2);
            if (yVar2.f23778c + i10 <= 8192 && yVar2.f23780e) {
                return yVar2;
            }
            y b10 = z.b();
            yVar2.b(b10);
            return b10;
        }
        throw new IllegalArgumentException("unexpected capacity".toString());
    }

    public final void M() {
        skip(this.f23741b);
    }

    @NotNull
    public final void M0(@NotNull k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.t(this, byteString.i());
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
            long j11 = this.f23741b;
            if (j11 == 0) {
                return -1L;
            }
            if (j10 > j11) {
                j10 = j11;
            }
            sink.A(this, j10);
            return j10;
        }
        throw new IllegalArgumentException(a0.f.g("byteCount < 0: ", j10).toString());
    }

    @NotNull
    public final void N0(int i10) {
        y L0 = L0(1);
        int i11 = L0.f23778c;
        L0.f23778c = i11 + 1;
        L0.f23776a[i11] = (byte) i10;
        this.f23741b++;
    }

    @NotNull
    public final g O0(long j10) {
        boolean z10;
        byte[] bArr;
        if (j10 == 0) {
            N0(48);
        } else {
            int i10 = 1;
            if (j10 < 0) {
                j10 = -j10;
                if (j10 < 0) {
                    U0("-9223372036854775808");
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            if (j10 < 100000000) {
                if (j10 < 10000) {
                    if (j10 < 100) {
                        if (j10 >= 10) {
                            i10 = 2;
                        }
                    } else if (j10 < 1000) {
                        i10 = 3;
                    } else {
                        i10 = 4;
                    }
                } else if (j10 < 1000000) {
                    if (j10 < 100000) {
                        i10 = 5;
                    } else {
                        i10 = 6;
                    }
                } else if (j10 < 10000000) {
                    i10 = 7;
                } else {
                    i10 = 8;
                }
            } else if (j10 < 1000000000000L) {
                if (j10 < 10000000000L) {
                    if (j10 < 1000000000) {
                        i10 = 9;
                    } else {
                        i10 = 10;
                    }
                } else if (j10 < 100000000000L) {
                    i10 = 11;
                } else {
                    i10 = 12;
                }
            } else if (j10 < 1000000000000000L) {
                if (j10 < 10000000000000L) {
                    i10 = 13;
                } else if (j10 < 100000000000000L) {
                    i10 = 14;
                } else {
                    i10 = 15;
                }
            } else if (j10 < 100000000000000000L) {
                if (j10 < 10000000000000000L) {
                    i10 = 16;
                } else {
                    i10 = 17;
                }
            } else if (j10 < 1000000000000000000L) {
                i10 = 18;
            } else {
                i10 = 19;
            }
            if (z10) {
                i10++;
            }
            y L0 = L0(i10);
            int i11 = L0.f23778c + i10;
            while (true) {
                bArr = L0.f23776a;
                if (j10 == 0) {
                    break;
                }
                long j11 = 10;
                i11--;
                bArr[i11] = nt.a.f25520a[(int) (j10 % j11)];
                j10 /= j11;
            }
            if (z10) {
                bArr[i11 - 1] = Framer.STDIN_FRAME_PREFIX;
            }
            L0.f23778c += i10;
            this.f23741b += i10;
        }
        return this;
    }

    @Override // mt.j
    public final long P(@NotNull k targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return s0(0L, targetBytes);
    }

    @NotNull
    public final g P0(long j10) {
        if (j10 == 0) {
            N0(48);
        } else {
            long j11 = (j10 >>> 1) | j10;
            long j12 = j11 | (j11 >>> 2);
            long j13 = j12 | (j12 >>> 4);
            long j14 = j13 | (j13 >>> 8);
            long j15 = j14 | (j14 >>> 16);
            long j16 = j15 | (j15 >>> 32);
            long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
            long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
            long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
            long j20 = j19 + (j19 >>> 8);
            long j21 = j20 + (j20 >>> 16);
            int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + 3) / 4);
            y L0 = L0(i10);
            int i11 = L0.f23778c;
            for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
                L0.f23776a[i12] = nt.a.f25520a[(int) (15 & j10)];
                j10 >>>= 4;
            }
            L0.f23778c += i10;
            this.f23741b += i10;
        }
        return this;
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i Q(String str) {
        U0(str);
        return this;
    }

    @NotNull
    public final void Q0(int i10) {
        y L0 = L0(4);
        int i11 = L0.f23778c;
        int i12 = i11 + 1;
        byte[] bArr = L0.f23776a;
        bArr[i11] = (byte) ((i10 >>> 24) & 255);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i10 >>> 16) & 255);
        int i14 = i13 + 1;
        bArr[i13] = (byte) ((i10 >>> 8) & 255);
        bArr[i14] = (byte) (i10 & 255);
        L0.f23778c = i14 + 1;
        this.f23741b += 4;
    }

    @NotNull
    public final void R0(int i10) {
        y L0 = L0(2);
        int i11 = L0.f23778c;
        int i12 = i11 + 1;
        byte[] bArr = L0.f23776a;
        bArr[i11] = (byte) ((i10 >>> 8) & 255);
        bArr[i12] = (byte) (i10 & 255);
        L0.f23778c = i12 + 1;
        this.f23741b += 2;
    }

    @NotNull
    public final g S0(@NotNull String string, int i10, int i11, @NotNull Charset charset) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        boolean z12 = true;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 > string.length()) {
                    z12 = false;
                }
                if (z12) {
                    if (Intrinsics.a(charset, Charsets.UTF_8)) {
                        T0(i10, i11, string);
                        return this;
                    }
                    String substring = string.substring(i10, i11);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    byte[] bytes = substring.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                    m5write(bytes, 0, bytes.length);
                    return this;
                }
                StringBuilder l10 = a2.p.l("endIndex > string.length: ", i11, " > ");
                l10.append(string.length());
                throw new IllegalArgumentException(l10.toString().toString());
            }
            throw new IllegalArgumentException(a0.a.j("endIndex < beginIndex: ", i11, " < ", i10).toString());
        }
        throw new IllegalArgumentException(ag.x.f("beginIndex < 0: ", i10).toString());
    }

    @Override // mt.i
    public final long T(@NotNull d0 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long N = source.N(this, 8192L);
            if (N != -1) {
                j10 += N;
            } else {
                return j10;
            }
        }
    }

    @NotNull
    public final void T0(int i10, int i11, @NotNull String string) {
        boolean z10;
        boolean z11;
        boolean z12;
        char charAt;
        char c10;
        boolean z13;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (i11 >= i10) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (i11 <= string.length()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    while (i10 < i11) {
                        char charAt2 = string.charAt(i10);
                        if (charAt2 < 128) {
                            y L0 = L0(1);
                            int i12 = L0.f23778c - i10;
                            int min = Math.min(i11, 8192 - i12);
                            int i13 = i10 + 1;
                            byte[] bArr = L0.f23776a;
                            bArr[i10 + i12] = (byte) charAt2;
                            while (true) {
                                i10 = i13;
                                if (i10 >= min || (charAt = string.charAt(i10)) >= 128) {
                                    break;
                                }
                                i13 = i10 + 1;
                                bArr[i10 + i12] = (byte) charAt;
                            }
                            int i14 = L0.f23778c;
                            int i15 = (i12 + i10) - i14;
                            L0.f23778c = i14 + i15;
                            this.f23741b += i15;
                        } else {
                            if (charAt2 < 2048) {
                                y L02 = L0(2);
                                int i16 = L02.f23778c;
                                byte[] bArr2 = L02.f23776a;
                                bArr2[i16] = (byte) ((charAt2 >> 6) | 192);
                                bArr2[i16 + 1] = (byte) ((charAt2 & '?') | 128);
                                L02.f23778c = i16 + 2;
                                this.f23741b += 2;
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i17 = i10 + 1;
                                if (i17 < i11) {
                                    c10 = string.charAt(i17);
                                } else {
                                    c10 = 0;
                                }
                                if (charAt2 <= 56319) {
                                    if (56320 <= c10 && c10 < 57344) {
                                        z13 = true;
                                    } else {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        int i18 = (((charAt2 & 1023) << 10) | (c10 & 1023)) + 65536;
                                        y L03 = L0(4);
                                        int i19 = L03.f23778c;
                                        byte[] bArr3 = L03.f23776a;
                                        bArr3[i19] = (byte) ((i18 >> 18) | 240);
                                        bArr3[i19 + 1] = (byte) (((i18 >> 12) & 63) | 128);
                                        bArr3[i19 + 2] = (byte) (((i18 >> 6) & 63) | 128);
                                        bArr3[i19 + 3] = (byte) ((i18 & 63) | 128);
                                        L03.f23778c = i19 + 4;
                                        this.f23741b += 4;
                                        i10 += 2;
                                    }
                                }
                                N0(63);
                                i10 = i17;
                            } else {
                                y L04 = L0(3);
                                int i20 = L04.f23778c;
                                byte[] bArr4 = L04.f23776a;
                                bArr4[i20] = (byte) ((charAt2 >> '\f') | 224);
                                bArr4[i20 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                                bArr4[i20 + 2] = (byte) ((charAt2 & '?') | 128);
                                L04.f23778c = i20 + 3;
                                this.f23741b += 3;
                            }
                            i10++;
                        }
                    }
                    return;
                }
                StringBuilder l10 = a2.p.l("endIndex > string.length: ", i11, " > ");
                l10.append(string.length());
                throw new IllegalArgumentException(l10.toString().toString());
            }
            throw new IllegalArgumentException(a0.a.j("endIndex < beginIndex: ", i11, " < ", i10).toString());
        }
        throw new IllegalArgumentException(ag.x.f("beginIndex < 0: ", i10).toString());
    }

    @Override // mt.j
    @NotNull
    public final String U(@NotNull Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return B0(this.f23741b, charset);
    }

    @NotNull
    public final void U0(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        T0(0, string.length(), string);
    }

    @NotNull
    public final void V0(int i10) {
        boolean z10;
        String str;
        if (i10 < 128) {
            N0(i10);
            return;
        }
        if (i10 < 2048) {
            y L0 = L0(2);
            int i11 = L0.f23778c;
            byte[] bArr = L0.f23776a;
            bArr[i11] = (byte) ((i10 >> 6) | 192);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            L0.f23778c = i11 + 2;
            this.f23741b += 2;
            return;
        }
        int i12 = 0;
        if (55296 <= i10 && i10 < 57344) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            N0(63);
            return;
        }
        if (i10 < 65536) {
            y L02 = L0(3);
            int i13 = L02.f23778c;
            byte[] bArr2 = L02.f23776a;
            bArr2[i13] = (byte) ((i10 >> 12) | 224);
            bArr2[i13 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i13 + 2] = (byte) ((i10 & 63) | 128);
            L02.f23778c = i13 + 3;
            this.f23741b += 3;
            return;
        }
        if (i10 <= 1114111) {
            y L03 = L0(4);
            int i14 = L03.f23778c;
            byte[] bArr3 = L03.f23776a;
            bArr3[i14] = (byte) ((i10 >> 18) | 240);
            bArr3[i14 + 1] = (byte) (((i10 >> 12) & 63) | 128);
            bArr3[i14 + 2] = (byte) (((i10 >> 6) & 63) | 128);
            bArr3[i14 + 3] = (byte) ((i10 & 63) | 128);
            L03.f23778c = i14 + 4;
            this.f23741b += 4;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unexpected code point: 0x");
        int i15 = mt.b.f23723a;
        if (i10 != 0) {
            char[] cArr = nt.b.f25521a;
            char[] cArr2 = {cArr[(i10 >> 28) & 15], cArr[(i10 >> 24) & 15], cArr[(i10 >> 20) & 15], cArr[(i10 >> 16) & 15], cArr[(i10 >> 12) & 15], cArr[(i10 >> 8) & 15], cArr[(i10 >> 4) & 15], cArr[i10 & 15]};
            while (i12 < 8 && cArr2[i12] == '0') {
                i12++;
            }
            Intrinsics.checkNotNullParameter(cArr2, "<this>");
            zr.c.f39230a.getClass();
            if (i12 >= 0) {
                if (i12 <= 8) {
                    str = new String(cArr2, i12, 8 - i12);
                } else {
                    throw new IllegalArgumentException(androidx.activity.b.c("startIndex: ", i12, " > endIndex: 8"));
                }
            } else {
                throw new IndexOutOfBoundsException(androidx.activity.b.c("startIndex: ", i12, ", endIndex: 8, size: 8"));
            }
        } else {
            str = "0";
        }
        sb2.append(str);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i Y(long j10) {
        P0(j10);
        return this;
    }

    @Override // mt.j
    @NotNull
    public final k a0() {
        return m(this.f23741b);
    }

    @Override // mt.d0
    @NotNull
    public final e0 e() {
        return e0.f23736d;
    }

    @NotNull
    /* renamed from: e0, reason: merged with bridge method [inline-methods] */
    public final g clone() {
        g gVar = new g();
        if (this.f23741b != 0) {
            y yVar = this.f23740a;
            Intrinsics.c(yVar);
            y c10 = yVar.c();
            gVar.f23740a = c10;
            c10.f23782g = c10;
            c10.f23781f = c10;
            for (y yVar2 = yVar.f23781f; yVar2 != yVar; yVar2 = yVar2.f23781f) {
                y yVar3 = c10.f23782g;
                Intrinsics.c(yVar3);
                Intrinsics.c(yVar2);
                yVar3.b(yVar2.c());
            }
            gVar.f23741b = this.f23741b;
        }
        return gVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g) {
                long j10 = this.f23741b;
                g gVar = (g) obj;
                if (j10 == gVar.f23741b) {
                    if (j10 != 0) {
                        y yVar = this.f23740a;
                        Intrinsics.c(yVar);
                        y yVar2 = gVar.f23740a;
                        Intrinsics.c(yVar2);
                        int i10 = yVar.f23777b;
                        int i11 = yVar2.f23777b;
                        long j11 = 0;
                        while (j11 < this.f23741b) {
                            long min = Math.min(yVar.f23778c - i10, yVar2.f23778c - i11);
                            long j12 = 0;
                            while (j12 < min) {
                                int i12 = i10 + 1;
                                byte b9 = yVar.f23776a[i10];
                                int i13 = i11 + 1;
                                if (b9 == yVar2.f23776a[i11]) {
                                    j12++;
                                    i11 = i13;
                                    i10 = i12;
                                }
                            }
                            if (i10 == yVar.f23778c) {
                                y yVar3 = yVar.f23781f;
                                Intrinsics.c(yVar3);
                                i10 = yVar3.f23777b;
                                yVar = yVar3;
                            }
                            if (i11 == yVar2.f23778c) {
                                yVar2 = yVar2.f23781f;
                                Intrinsics.c(yVar2);
                                i11 = yVar2.f23777b;
                            }
                            j11 += min;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // mt.j
    @NotNull
    public final String g0() {
        return H(Long.MAX_VALUE);
    }

    public final long h0() {
        long j10 = this.f23741b;
        if (j10 == 0) {
            return 0L;
        }
        y yVar = this.f23740a;
        Intrinsics.c(yVar);
        y yVar2 = yVar.f23782g;
        Intrinsics.c(yVar2);
        if (yVar2.f23778c < 8192 && yVar2.f23780e) {
            j10 -= r3 - yVar2.f23777b;
        }
        return j10;
    }

    public final int hashCode() {
        y yVar = this.f23740a;
        if (yVar == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = yVar.f23778c;
            for (int i12 = yVar.f23777b; i12 < i11; i12++) {
                i10 = (i10 * 31) + yVar.f23776a[i12];
            }
            yVar = yVar.f23781f;
            Intrinsics.c(yVar);
        } while (yVar != this.f23740a);
        return i10;
    }

    @NotNull
    public final void i0(long j10, long j11, @NotNull g out) {
        Intrinsics.checkNotNullParameter(out, "out");
        mt.b.b(this.f23741b, j10, j11);
        if (j11 != 0) {
            out.f23741b += j11;
            y yVar = this.f23740a;
            while (true) {
                Intrinsics.c(yVar);
                long j12 = yVar.f23778c - yVar.f23777b;
                if (j10 < j12) {
                    break;
                }
                j10 -= j12;
                yVar = yVar.f23781f;
            }
            while (j11 > 0) {
                Intrinsics.c(yVar);
                y c10 = yVar.c();
                int i10 = c10.f23777b + ((int) j10);
                c10.f23777b = i10;
                c10.f23778c = Math.min(i10 + ((int) j11), c10.f23778c);
                y yVar2 = out.f23740a;
                if (yVar2 == null) {
                    c10.f23782g = c10;
                    c10.f23781f = c10;
                    out.f23740a = c10;
                } else {
                    y yVar3 = yVar2.f23782g;
                    Intrinsics.c(yVar3);
                    yVar3.b(c10);
                }
                j11 -= c10.f23778c - c10.f23777b;
                yVar = yVar.f23781f;
                j10 = 0;
            }
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // mt.j
    public final int j0(@NotNull u options) {
        Intrinsics.checkNotNullParameter(options, "options");
        int b9 = nt.a.b(this, options, false);
        if (b9 == -1) {
            return -1;
        }
        skip(options.f23765b[b9].i());
        return b9;
    }

    @Override // mt.j
    public final long k(@NotNull g sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = this.f23741b;
        if (j10 > 0) {
            sink.A(this, j10);
        }
        return j10;
    }

    @Override // mt.j
    @NotNull
    public final k m(long j10) {
        boolean z10;
        if (j10 >= 0 && j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f23741b >= j10) {
                if (j10 >= 4096) {
                    k K0 = K0((int) j10);
                    skip(j10);
                    return K0;
                }
                return new k(t0(j10));
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(a0.f.g("byteCount: ", j10).toString());
    }

    public final byte m0(long j10) {
        mt.b.b(this.f23741b, j10, 1L);
        y yVar = this.f23740a;
        if (yVar != null) {
            long j11 = this.f23741b;
            if (j11 - j10 < j10) {
                while (j11 > j10) {
                    yVar = yVar.f23782g;
                    Intrinsics.c(yVar);
                    j11 -= yVar.f23778c - yVar.f23777b;
                }
                return yVar.f23776a[(int) ((yVar.f23777b + j10) - j11)];
            }
            long j12 = 0;
            while (true) {
                int i10 = yVar.f23778c;
                int i11 = yVar.f23777b;
                long j13 = (i10 - i11) + j12;
                if (j13 <= j10) {
                    yVar = yVar.f23781f;
                    Intrinsics.c(yVar);
                    j12 = j13;
                } else {
                    return yVar.f23776a[(int) ((i11 + j10) - j12)];
                }
            }
        } else {
            Intrinsics.c(null);
            throw null;
        }
    }

    public final long n0(byte b9, long j10, long j11) {
        y yVar;
        long j12 = 0;
        boolean z10 = false;
        if (0 <= j10 && j10 <= j11) {
            z10 = true;
        }
        if (z10) {
            long j13 = this.f23741b;
            if (j11 > j13) {
                j11 = j13;
            }
            if (j10 == j11 || (yVar = this.f23740a) == null) {
                return -1L;
            }
            if (j13 - j10 < j10) {
                while (j13 > j10) {
                    yVar = yVar.f23782g;
                    Intrinsics.c(yVar);
                    j13 -= yVar.f23778c - yVar.f23777b;
                }
                while (j13 < j11) {
                    int min = (int) Math.min(yVar.f23778c, (yVar.f23777b + j11) - j13);
                    for (int i10 = (int) ((yVar.f23777b + j10) - j13); i10 < min; i10++) {
                        if (yVar.f23776a[i10] == b9) {
                            return (i10 - yVar.f23777b) + j13;
                        }
                    }
                    j13 += yVar.f23778c - yVar.f23777b;
                    yVar = yVar.f23781f;
                    Intrinsics.c(yVar);
                    j10 = j13;
                }
                return -1L;
            }
            while (true) {
                long j14 = (yVar.f23778c - yVar.f23777b) + j12;
                if (j14 > j10) {
                    break;
                }
                yVar = yVar.f23781f;
                Intrinsics.c(yVar);
                j12 = j14;
            }
            while (j12 < j11) {
                int min2 = (int) Math.min(yVar.f23778c, (yVar.f23777b + j11) - j12);
                for (int i11 = (int) ((yVar.f23777b + j10) - j12); i11 < min2; i11++) {
                    if (yVar.f23776a[i11] == b9) {
                        return (i11 - yVar.f23777b) + j12;
                    }
                }
                j12 += yVar.f23778c - yVar.f23777b;
                yVar = yVar.f23781f;
                Intrinsics.c(yVar);
                j10 = j12;
            }
            return -1L;
        }
        throw new IllegalArgumentException(("size=" + this.f23741b + " fromIndex=" + j10 + " toIndex=" + j11).toString());
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i p(k kVar) {
        M0(kVar);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(@NotNull ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        y yVar = this.f23740a;
        if (yVar == null) {
            return -1;
        }
        int min = Math.min(sink.remaining(), yVar.f23778c - yVar.f23777b);
        sink.put(yVar.f23776a, yVar.f23777b, min);
        int i10 = yVar.f23777b + min;
        yVar.f23777b = i10;
        this.f23741b -= min;
        if (i10 == yVar.f23778c) {
            this.f23740a = yVar.a();
            z.a(yVar);
        }
        return min;
    }

    @Override // mt.j
    public final byte readByte() {
        if (this.f23741b != 0) {
            y yVar = this.f23740a;
            Intrinsics.c(yVar);
            int i10 = yVar.f23777b;
            int i11 = yVar.f23778c;
            int i12 = i10 + 1;
            byte b9 = yVar.f23776a[i10];
            this.f23741b--;
            if (i12 == i11) {
                this.f23740a = yVar.a();
                z.a(yVar);
            } else {
                yVar.f23777b = i12;
            }
            return b9;
        }
        throw new EOFException();
    }

    @Override // mt.j
    public final int readInt() {
        if (this.f23741b >= 4) {
            y yVar = this.f23740a;
            Intrinsics.c(yVar);
            int i10 = yVar.f23777b;
            int i11 = yVar.f23778c;
            if (i11 - i10 < 4) {
                return ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8) | (readByte() & 255);
            }
            int i12 = i10 + 1;
            byte[] bArr = yVar.f23776a;
            int i13 = i12 + 1;
            int i14 = ((bArr[i10] & 255) << 24) | ((bArr[i12] & 255) << 16);
            int i15 = i13 + 1;
            int i16 = i14 | ((bArr[i13] & 255) << 8);
            int i17 = i15 + 1;
            int i18 = i16 | (bArr[i15] & 255);
            this.f23741b -= 4;
            if (i17 == i11) {
                this.f23740a = yVar.a();
                z.a(yVar);
            } else {
                yVar.f23777b = i17;
            }
            return i18;
        }
        throw new EOFException();
    }

    @Override // mt.j
    public final short readShort() {
        if (this.f23741b >= 2) {
            y yVar = this.f23740a;
            Intrinsics.c(yVar);
            int i10 = yVar.f23777b;
            int i11 = yVar.f23778c;
            if (i11 - i10 < 2) {
                return (short) (((readByte() & 255) << 8) | (readByte() & 255));
            }
            int i12 = i10 + 1;
            byte[] bArr = yVar.f23776a;
            int i13 = i12 + 1;
            int i14 = ((bArr[i10] & 255) << 8) | (bArr[i12] & 255);
            this.f23741b -= 2;
            if (i13 == i11) {
                this.f23740a = yVar.a();
                z.a(yVar);
            } else {
                yVar.f23777b = i13;
            }
            return (short) i14;
        }
        throw new EOFException();
    }

    @Override // mt.j
    public final boolean request(long j10) {
        if (this.f23741b >= j10) {
            return true;
        }
        return false;
    }

    public final long s0(long j10, @NotNull k targetBytes) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long j11 = 0;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            y yVar = this.f23740a;
            if (yVar != null) {
                long j12 = this.f23741b;
                if (j12 - j10 < j10) {
                    while (j12 > j10) {
                        yVar = yVar.f23782g;
                        Intrinsics.c(yVar);
                        j12 -= yVar.f23778c - yVar.f23777b;
                    }
                    byte[] bArr = targetBytes.f23746a;
                    if (bArr.length == 2) {
                        byte b9 = bArr[0];
                        byte b10 = bArr[1];
                        while (j12 < this.f23741b) {
                            i12 = (int) ((yVar.f23777b + j10) - j12);
                            int i14 = yVar.f23778c;
                            while (i12 < i14) {
                                byte b11 = yVar.f23776a[i12];
                                if (b11 != b9 && b11 != b10) {
                                    i12++;
                                } else {
                                    i13 = yVar.f23777b;
                                    return (i12 - i13) + j12;
                                }
                            }
                            j12 += yVar.f23778c - yVar.f23777b;
                            yVar = yVar.f23781f;
                            Intrinsics.c(yVar);
                            j10 = j12;
                        }
                    } else {
                        while (j12 < this.f23741b) {
                            i12 = (int) ((yVar.f23777b + j10) - j12);
                            int i15 = yVar.f23778c;
                            while (i12 < i15) {
                                byte b12 = yVar.f23776a[i12];
                                for (byte b13 : bArr) {
                                    if (b12 == b13) {
                                        i13 = yVar.f23777b;
                                        return (i12 - i13) + j12;
                                    }
                                }
                                i12++;
                            }
                            j12 += yVar.f23778c - yVar.f23777b;
                            yVar = yVar.f23781f;
                            Intrinsics.c(yVar);
                            j10 = j12;
                        }
                    }
                } else {
                    while (true) {
                        long j13 = (yVar.f23778c - yVar.f23777b) + j11;
                        if (j13 > j10) {
                            break;
                        }
                        yVar = yVar.f23781f;
                        Intrinsics.c(yVar);
                        j11 = j13;
                    }
                    byte[] bArr2 = targetBytes.f23746a;
                    if (bArr2.length == 2) {
                        byte b14 = bArr2[0];
                        byte b15 = bArr2[1];
                        while (j11 < this.f23741b) {
                            i10 = (int) ((yVar.f23777b + j10) - j11);
                            int i16 = yVar.f23778c;
                            while (i10 < i16) {
                                byte b16 = yVar.f23776a[i10];
                                if (b16 != b14 && b16 != b15) {
                                    i10++;
                                } else {
                                    i11 = yVar.f23777b;
                                    return (i10 - i11) + j11;
                                }
                            }
                            j11 += yVar.f23778c - yVar.f23777b;
                            yVar = yVar.f23781f;
                            Intrinsics.c(yVar);
                            j10 = j11;
                        }
                    } else {
                        while (j11 < this.f23741b) {
                            i10 = (int) ((yVar.f23777b + j10) - j11);
                            int i17 = yVar.f23778c;
                            while (i10 < i17) {
                                byte b17 = yVar.f23776a[i10];
                                for (byte b18 : bArr2) {
                                    if (b17 == b18) {
                                        i11 = yVar.f23777b;
                                        return (i10 - i11) + j11;
                                    }
                                }
                                i10++;
                            }
                            j11 += yVar.f23778c - yVar.f23777b;
                            yVar = yVar.f23781f;
                            Intrinsics.c(yVar);
                            j10 = j11;
                        }
                    }
                }
            }
            return -1L;
        }
        throw new IllegalArgumentException(a0.f.g("fromIndex < 0: ", j10).toString());
    }

    @Override // mt.j
    public final void skip(long j10) {
        while (j10 > 0) {
            y yVar = this.f23740a;
            if (yVar != null) {
                int min = (int) Math.min(j10, yVar.f23778c - yVar.f23777b);
                long j11 = min;
                this.f23741b -= j11;
                j10 -= j11;
                int i10 = yVar.f23777b + min;
                yVar.f23777b = i10;
                if (i10 == yVar.f23778c) {
                    this.f23740a = yVar.a();
                    z.a(yVar);
                }
            } else {
                throw new EOFException();
            }
        }
    }

    @NotNull
    public final byte[] t0(long j10) {
        boolean z10;
        if (j10 >= 0 && j10 <= 2147483647L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (this.f23741b >= j10) {
                byte[] bArr = new byte[(int) j10];
                y0(bArr);
                return bArr;
            }
            throw new EOFException();
        }
        throw new IllegalArgumentException(a0.f.g("byteCount: ", j10).toString());
    }

    @NotNull
    public final String toString() {
        return J0().toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        r0 = new mt.g();
        r0.O0(r3);
        r0.N0(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r1 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
        r0.readByte();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005f, code lost:
    
        throw new java.lang.NumberFormatException("Number too large: ".concat(r0.G0()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006f, code lost:
    
        r2 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long u0() {
        int i10;
        String str;
        if (this.f23741b != 0) {
            int i11 = 0;
            boolean z10 = false;
            long j10 = -7;
            long j11 = 0;
            boolean z11 = false;
            loop0: do {
                y yVar = this.f23740a;
                Intrinsics.c(yVar);
                int i12 = yVar.f23777b;
                int i13 = yVar.f23778c;
                while (true) {
                    i10 = 1;
                    if (i12 >= i13) {
                        break;
                    }
                    byte b9 = yVar.f23776a[i12];
                    if (b9 >= 48 && b9 <= 57) {
                        int i14 = 48 - b9;
                        if (j11 < -922337203685477580L || (j11 == -922337203685477580L && i14 < j10)) {
                            break loop0;
                        }
                        j11 = (j11 * 10) + i14;
                    } else {
                        if (b9 != 45 || i11 != 0) {
                            break;
                        }
                        j10--;
                        z10 = true;
                    }
                    i12++;
                    i11++;
                }
                if (i12 == i13) {
                    this.f23740a = yVar.a();
                    z.a(yVar);
                } else {
                    yVar.f23777b = i12;
                }
                if (z11) {
                    break;
                }
            } while (this.f23740a != null);
            long j12 = this.f23741b - i11;
            this.f23741b = j12;
            if (z10) {
                i10 = 2;
            }
            if (i11 < i10) {
                if (j12 != 0) {
                    if (z10) {
                        str = "Expected a digit";
                    } else {
                        str = "Expected a digit or '-'";
                    }
                    StringBuilder m4 = a2.p.m(str, " but was 0x");
                    m4.append(mt.b.c(m0(0L)));
                    throw new NumberFormatException(m4.toString());
                }
                throw new EOFException();
            }
            if (!z10) {
                return -j11;
            }
            return j11;
        }
        throw new EOFException();
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i write(byte[] bArr) {
        m4write(bArr);
        return this;
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i writeByte(int i10) {
        N0(i10);
        return this;
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i writeInt(int i10) {
        Q0(i10);
        return this;
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i writeShort(int i10) {
        R0(i10);
        return this;
    }

    @Override // mt.j
    public final void x0(long j10) {
        if (this.f23741b >= j10) {
        } else {
            throw new EOFException();
        }
    }

    @Override // mt.j
    @NotNull
    public final byte[] y() {
        return t0(this.f23741b);
    }

    public final void y0(@NotNull byte[] sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int read = read(sink, i10, sink.length - i10);
            if (read != -1) {
                i10 += read;
            } else {
                throw new EOFException();
            }
        }
    }

    @Override // mt.j
    public final boolean z() {
        if (this.f23741b == 0) {
            return true;
        }
        return false;
    }

    /* compiled from: Buffer.kt */
    /* loaded from: classes2.dex */
    public static final class b extends InputStream {
        public b() {
        }

        @Override // java.io.InputStream
        public final int available() {
            return (int) Math.min(g.this.f23741b, a.e.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream
        public final int read() {
            g gVar = g.this;
            if (gVar.f23741b > 0) {
                return gVar.readByte() & 255;
            }
            return -1;
        }

        @NotNull
        public final String toString() {
            return g.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public final int read(@NotNull byte[] sink, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return g.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }

    @Override // mt.i
    public final /* bridge */ /* synthetic */ i write(byte[] bArr, int i10, int i11) {
        m5write(bArr, i10, i11);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(@NotNull ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int remaining = source.remaining();
        int i10 = remaining;
        while (i10 > 0) {
            y L0 = L0(1);
            int min = Math.min(i10, 8192 - L0.f23778c);
            source.get(L0.f23776a, L0.f23778c, min);
            i10 -= min;
            L0.f23778c += min;
        }
        this.f23741b += remaining;
        return remaining;
    }

    public final int read(@NotNull byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        mt.b.b(sink.length, i10, i11);
        y yVar = this.f23740a;
        if (yVar == null) {
            return -1;
        }
        int min = Math.min(i11, yVar.f23778c - yVar.f23777b);
        int i12 = yVar.f23777b;
        zr.k.c(yVar.f23776a, i10, sink, i12, i12 + min);
        int i13 = yVar.f23777b + min;
        yVar.f23777b = i13;
        this.f23741b -= min;
        if (i13 == yVar.f23778c) {
            this.f23740a = yVar.a();
            z.a(yVar);
        }
        return min;
    }

    @NotNull
    /* renamed from: write, reason: collision with other method in class */
    public final void m4write(@NotNull byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        m5write(source, 0, source.length);
    }

    @NotNull
    /* renamed from: write, reason: collision with other method in class */
    public final void m5write(@NotNull byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = i11;
        mt.b.b(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            y L0 = L0(1);
            int min = Math.min(i12 - i10, 8192 - L0.f23778c);
            int i13 = i10 + min;
            zr.k.c(source, L0.f23778c, L0.f23776a, i10, i13);
            L0.f23778c += min;
            i10 = i13;
        }
        this.f23741b += j10;
    }

    @Override // mt.i
    public final i F() {
        return this;
    }

    @Override // mt.d0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // mt.j, mt.i
    @NotNull
    public final g d() {
        return this;
    }

    @Override // mt.i, mt.b0, java.io.Flushable
    public final void flush() {
    }
}
