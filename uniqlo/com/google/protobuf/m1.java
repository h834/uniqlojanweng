package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.Arrays;

/* compiled from: Utf8.java */
/* loaded from: classes2.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public static final b f10444a;

    /* compiled from: Utf8.java */
    /* loaded from: classes2.dex */
    public static class a {
        public static boolean a(byte b9) {
            if (b9 > -65) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: Utf8.java */
    /* loaded from: classes2.dex */
    public static abstract class b {
        public abstract String a(byte[] bArr, int i10, int i11);

        public abstract int b(CharSequence charSequence, byte[] bArr, int i10, int i11);

        public abstract int c(byte[] bArr, int i10, int i11);
    }

    /* compiled from: Utf8.java */
    /* loaded from: classes2.dex */
    public static final class c extends b {
        @Override // com.google.protobuf.m1.b
        public final String a(byte[] bArr, int i10, int i11) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            int i12;
            int i13;
            boolean z14;
            if ((i10 | i11 | ((bArr.length - i10) - i11)) >= 0) {
                int i14 = i10 + i11;
                char[] cArr = new char[i11];
                int i15 = 0;
                while (i10 < i14) {
                    byte b9 = bArr[i10];
                    if (b9 >= 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (!z14) {
                        break;
                    }
                    i10++;
                    cArr[i15] = (char) b9;
                    i15++;
                }
                while (i10 < i14) {
                    int i16 = i10 + 1;
                    byte b10 = bArr[i10];
                    if (b10 >= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        int i17 = i15 + 1;
                        cArr[i15] = (char) b10;
                        i10 = i16;
                        while (true) {
                            i15 = i17;
                            if (i10 >= i14) {
                                break;
                            }
                            byte b11 = bArr[i10];
                            if (b11 >= 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                break;
                            }
                            i10++;
                            i17 = i15 + 1;
                            cArr[i15] = (char) b11;
                        }
                    } else {
                        if (b10 < -32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            if (i16 < i14) {
                                int i18 = i16 + 1;
                                byte b12 = bArr[i16];
                                int i19 = i15 + 1;
                                if (b10 >= -62 && !a.a(b12)) {
                                    cArr[i15] = (char) (((b10 & 31) << 6) | (b12 & 63));
                                    i10 = i18;
                                    i15 = i19;
                                } else {
                                    throw InvalidProtocolBufferException.a();
                                }
                            } else {
                                throw InvalidProtocolBufferException.a();
                            }
                        } else {
                            if (b10 < -16) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                if (i16 < i14 - 1) {
                                    int i20 = i16 + 1;
                                    byte b13 = bArr[i16];
                                    i12 = i20 + 1;
                                    byte b14 = bArr[i20];
                                    i13 = i15 + 1;
                                    if (!a.a(b13) && ((b10 != -32 || b13 >= -96) && ((b10 != -19 || b13 < -96) && !a.a(b14)))) {
                                        cArr[i15] = (char) (((b10 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                                    } else {
                                        throw InvalidProtocolBufferException.a();
                                    }
                                } else {
                                    throw InvalidProtocolBufferException.a();
                                }
                            } else if (i16 < i14 - 2) {
                                int i21 = i16 + 1;
                                byte b15 = bArr[i16];
                                int i22 = i21 + 1;
                                byte b16 = bArr[i21];
                                i12 = i22 + 1;
                                byte b17 = bArr[i22];
                                int i23 = i15 + 1;
                                if (!a.a(b15) && (((b15 + 112) + (b10 << 28)) >> 30) == 0 && !a.a(b16) && !a.a(b17)) {
                                    int i24 = ((b10 & 7) << 18) | ((b15 & 63) << 12) | ((b16 & 63) << 6) | (b17 & 63);
                                    cArr[i15] = (char) ((i24 >>> 10) + 55232);
                                    cArr[i23] = (char) ((i24 & 1023) + 56320);
                                    i13 = i23 + 1;
                                } else {
                                    throw InvalidProtocolBufferException.a();
                                }
                            } else {
                                throw InvalidProtocolBufferException.a();
                            }
                            i10 = i12;
                            i15 = i13;
                        }
                    }
                }
                return new String(cArr, 0, i15);
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
        
            return r10 + r0;
         */
        @Override // com.google.protobuf.m1.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int b(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            int i12;
            int i13;
            int i14;
            char charAt;
            int length = charSequence.length();
            int i15 = i11 + i10;
            int i16 = 0;
            while (i16 < length && (i14 = i16 + i10) < i15 && (charAt = charSequence.charAt(i16)) < 128) {
                bArr[i14] = (byte) charAt;
                i16++;
            }
            int i17 = i10 + i16;
            while (i16 < length) {
                char charAt2 = charSequence.charAt(i16);
                if (charAt2 < 128 && i17 < i15) {
                    i12 = i17 + 1;
                    bArr[i17] = (byte) charAt2;
                } else {
                    if (charAt2 < 2048 && i17 <= i15 - 2) {
                        int i18 = i17 + 1;
                        bArr[i17] = (byte) ((charAt2 >>> 6) | 960);
                        i17 = i18 + 1;
                        bArr[i18] = (byte) ((charAt2 & '?') | 128);
                    } else if ((charAt2 < 55296 || 57343 < charAt2) && i17 <= i15 - 3) {
                        int i19 = i17 + 1;
                        bArr[i17] = (byte) ((charAt2 >>> '\f') | 480);
                        int i20 = i19 + 1;
                        bArr[i19] = (byte) (((charAt2 >>> 6) & 63) | 128);
                        i12 = i20 + 1;
                        bArr[i20] = (byte) ((charAt2 & '?') | 128);
                    } else {
                        if (i17 <= i15 - 4) {
                            int i21 = i16 + 1;
                            if (i21 != charSequence.length()) {
                                char charAt3 = charSequence.charAt(i21);
                                if (Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = Character.toCodePoint(charAt2, charAt3);
                                    int i22 = i17 + 1;
                                    bArr[i17] = (byte) ((codePoint >>> 18) | 240);
                                    int i23 = i22 + 1;
                                    bArr[i22] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i24 = i23 + 1;
                                    bArr[i23] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i17 = i24 + 1;
                                    bArr[i24] = (byte) ((codePoint & 63) | 128);
                                    i16 = i21;
                                } else {
                                    i16 = i21;
                                }
                            }
                            throw new d(i16 - 1, length);
                        }
                        if (55296 <= charAt2 && charAt2 <= 57343 && ((i13 = i16 + 1) == charSequence.length() || !Character.isSurrogatePair(charAt2, charSequence.charAt(i13)))) {
                            throw new d(i16, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + i17);
                    }
                    i16++;
                }
                i17 = i12;
                i16++;
            }
            return i17;
        }

        @Override // com.google.protobuf.m1.b
        public final int c(byte[] bArr, int i10, int i11) {
            while (i10 < i11 && bArr[i10] >= 0) {
                i10++;
            }
            if (i10 < i11) {
                while (i10 < i11) {
                    int i12 = i10 + 1;
                    byte b9 = bArr[i10];
                    if (b9 < 0) {
                        if (b9 < -32) {
                            if (i12 >= i11) {
                                return b9;
                            }
                            if (b9 >= -62) {
                                i10 = i12 + 1;
                                if (bArr[i12] > -65) {
                                }
                            }
                            return -1;
                        }
                        if (b9 < -16) {
                            if (i12 >= i11 - 1) {
                                return m1.a(bArr, i12, i11);
                            }
                            int i13 = i12 + 1;
                            byte b10 = bArr[i12];
                            if (b10 <= -65 && ((b9 != -32 || b10 >= -96) && (b9 != -19 || b10 < -96))) {
                                i10 = i13 + 1;
                                if (bArr[i13] > -65) {
                                }
                            }
                        } else {
                            if (i12 >= i11 - 2) {
                                return m1.a(bArr, i12, i11);
                            }
                            int i14 = i12 + 1;
                            byte b11 = bArr[i12];
                            if (b11 <= -65) {
                                if ((((b11 + 112) + (b9 << 28)) >> 30) == 0) {
                                    int i15 = i14 + 1;
                                    if (bArr[i14] <= -65) {
                                        i12 = i15 + 1;
                                        if (bArr[i15] > -65) {
                                        }
                                    }
                                }
                            }
                        }
                        return -1;
                    }
                    i10 = i12;
                }
            }
            return 0;
        }
    }

    /* compiled from: Utf8.java */
    /* loaded from: classes2.dex */
    public static class d extends IllegalArgumentException {
        public d(int i10, int i11) {
            super(a0.a.j("Unpaired surrogate at index ", i10, " of ", i11));
        }
    }

    /* compiled from: Utf8.java */
    /* loaded from: classes2.dex */
    public static final class e extends b {
        public static int d(long j10, byte[] bArr, int i10, int i11) {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return m1.d(i10, l1.h(bArr, j10), l1.h(bArr, j10 + 1));
                    }
                    throw new AssertionError();
                }
                return m1.c(i10, l1.h(bArr, j10));
            }
            b bVar = m1.f10444a;
            if (i10 > -12) {
                return -1;
            }
            return i10;
        }

        @Override // com.google.protobuf.m1.b
        public final String a(byte[] bArr, int i10, int i11) {
            Charset charset = w.f10490a;
            String str = new String(bArr, i10, i11, charset);
            if (!str.contains("�")) {
                return str;
            }
            if (Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i10, i11 + i10))) {
                return str;
            }
            throw InvalidProtocolBufferException.a();
        }

        @Override // com.google.protobuf.m1.b
        public final int b(CharSequence charSequence, byte[] bArr, int i10, int i11) {
            long j10;
            char c10;
            long j11;
            long j12;
            char c11;
            int i12;
            char charAt;
            long j13 = i10;
            long j14 = i11 + j13;
            int length = charSequence.length();
            if (length <= i11 && bArr.length - i11 >= i10) {
                int i13 = 0;
                while (true) {
                    j10 = 1;
                    c10 = 128;
                    if (i13 >= length || (charAt = charSequence.charAt(i13)) >= 128) {
                        break;
                    }
                    l1.q(bArr, j13, (byte) charAt);
                    i13++;
                    j13 = 1 + j13;
                }
                if (i13 == length) {
                    return (int) j13;
                }
                while (i13 < length) {
                    char charAt2 = charSequence.charAt(i13);
                    if (charAt2 < c10 && j13 < j14) {
                        long j15 = j13 + j10;
                        l1.q(bArr, j13, (byte) charAt2);
                        j12 = j10;
                        j11 = j15;
                        c11 = c10;
                    } else if (charAt2 < 2048 && j13 <= j14 - 2) {
                        long j16 = j13 + j10;
                        l1.q(bArr, j13, (byte) ((charAt2 >>> 6) | 960));
                        long j17 = j16 + j10;
                        l1.q(bArr, j16, (byte) ((charAt2 & '?') | 128));
                        long j18 = j10;
                        c11 = 128;
                        j11 = j17;
                        j12 = j18;
                    } else if ((charAt2 < 55296 || 57343 < charAt2) && j13 <= j14 - 3) {
                        long j19 = j13 + j10;
                        l1.q(bArr, j13, (byte) ((charAt2 >>> '\f') | 480));
                        long j20 = j19 + j10;
                        l1.q(bArr, j19, (byte) (((charAt2 >>> 6) & 63) | 128));
                        l1.q(bArr, j20, (byte) ((charAt2 & '?') | 128));
                        j11 = j20 + 1;
                        j12 = 1;
                        c11 = 128;
                    } else {
                        if (j13 <= j14 - 4) {
                            int i14 = i13 + 1;
                            if (i14 != length) {
                                char charAt3 = charSequence.charAt(i14);
                                if (Character.isSurrogatePair(charAt2, charAt3)) {
                                    int codePoint = Character.toCodePoint(charAt2, charAt3);
                                    long j21 = j13 + 1;
                                    l1.q(bArr, j13, (byte) ((codePoint >>> 18) | 240));
                                    long j22 = j21 + 1;
                                    c11 = 128;
                                    l1.q(bArr, j21, (byte) (((codePoint >>> 12) & 63) | 128));
                                    long j23 = j22 + 1;
                                    l1.q(bArr, j22, (byte) (((codePoint >>> 6) & 63) | 128));
                                    j12 = 1;
                                    j11 = j23 + 1;
                                    l1.q(bArr, j23, (byte) ((codePoint & 63) | 128));
                                    i13 = i14;
                                } else {
                                    i13 = i14;
                                }
                            }
                            throw new d(i13 - 1, length);
                        }
                        if (55296 <= charAt2 && charAt2 <= 57343 && ((i12 = i13 + 1) == length || !Character.isSurrogatePair(charAt2, charSequence.charAt(i12)))) {
                            throw new d(i13, length);
                        }
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + charAt2 + " at index " + j13);
                    }
                    i13++;
                    c10 = c11;
                    long j24 = j12;
                    j13 = j11;
                    j10 = j24;
                }
                return (int) j13;
            }
            throw new ArrayIndexOutOfBoundsException("Failed writing " + charSequence.charAt(length - 1) + " at index " + (i10 + i11));
        }

        @Override // com.google.protobuf.m1.b
        public final int c(byte[] bArr, int i10, int i11) {
            int i12;
            if ((i10 | i11 | (bArr.length - i11)) >= 0) {
                long j10 = i10;
                int i13 = (int) (i11 - j10);
                if (i13 < 16) {
                    i12 = 0;
                } else {
                    int i14 = 8 - (((int) j10) & 7);
                    i12 = 0;
                    long j11 = j10;
                    while (true) {
                        if (i12 >= i14) {
                            while (true) {
                                int i15 = i12 + 8;
                                if (i15 > i13 || (l1.n(l1.f10436f + j11, bArr) & (-9187201950435737472L)) != 0) {
                                    break;
                                }
                                j11 += 8;
                                i12 = i15;
                            }
                            while (true) {
                                if (i12 < i13) {
                                    long j12 = j11 + 1;
                                    if (l1.h(bArr, j11) < 0) {
                                        break;
                                    }
                                    i12++;
                                    j11 = j12;
                                } else {
                                    i12 = i13;
                                    break;
                                }
                            }
                        } else {
                            long j13 = j11 + 1;
                            if (l1.h(bArr, j11) < 0) {
                                break;
                            }
                            i12++;
                            j11 = j13;
                        }
                    }
                }
                int i16 = i13 - i12;
                long j14 = j10 + i12;
                while (true) {
                    byte b9 = 0;
                    while (true) {
                        if (i16 <= 0) {
                            break;
                        }
                        long j15 = j14 + 1;
                        byte h = l1.h(bArr, j14);
                        if (h >= 0) {
                            i16--;
                            b9 = h;
                            j14 = j15;
                        } else {
                            b9 = h;
                            j14 = j15;
                            break;
                        }
                    }
                    if (i16 == 0) {
                        return 0;
                    }
                    int i17 = i16 - 1;
                    if (b9 < -32) {
                        if (i17 == 0) {
                            return b9;
                        }
                        i16 = i17 - 1;
                        if (b9 < -62) {
                            break;
                        }
                        long j16 = j14 + 1;
                        if (l1.h(bArr, j14) > -65) {
                            break;
                        }
                        j14 = j16;
                    } else if (b9 < -16) {
                        if (i17 < 2) {
                            return d(j14, bArr, b9, i17);
                        }
                        i16 = i17 - 2;
                        long j17 = j14 + 1;
                        byte h10 = l1.h(bArr, j14);
                        if (h10 > -65 || ((b9 == -32 && h10 < -96) || (b9 == -19 && h10 >= -96))) {
                            break;
                        }
                        j14 = j17 + 1;
                        if (l1.h(bArr, j17) > -65) {
                            break;
                        }
                    } else {
                        if (i17 < 3) {
                            return d(j14, bArr, b9, i17);
                        }
                        i16 = i17 - 3;
                        long j18 = j14 + 1;
                        byte h11 = l1.h(bArr, j14);
                        if (h11 > -65 || (((h11 + 112) + (b9 << 28)) >> 30) != 0) {
                            break;
                        }
                        long j19 = j18 + 1;
                        if (l1.h(bArr, j18) > -65) {
                            break;
                        }
                        j14 = j19 + 1;
                        if (l1.h(bArr, j19) > -65) {
                            break;
                        }
                    }
                }
                return -1;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("Array length=%d, index=%d, limit=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    static {
        boolean z10;
        b cVar;
        if (l1.f10435e && l1.f10434d) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !com.google.protobuf.d.a()) {
            cVar = new e();
        } else {
            cVar = new c();
        }
        f10444a = cVar;
    }

    public static int a(byte[] bArr, int i10, int i11) {
        byte b9 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 == 2) {
                    return d(b9, bArr[i10], bArr[i10 + 1]);
                }
                throw new AssertionError();
            }
            return c(b9, bArr[i10]);
        }
        if (b9 > -12) {
            b9 = -1;
        }
        return b9;
    }

    public static int b(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        int i11 = 0;
        while (i11 < length && charSequence.charAt(i11) < 128) {
            i11++;
        }
        int i12 = length;
        while (true) {
            if (i11 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i11);
            if (charAt < 2048) {
                i12 += (127 - charAt) >>> 31;
                i11++;
            } else {
                int length2 = charSequence.length();
                while (i11 < length2) {
                    char charAt2 = charSequence.charAt(i11);
                    if (charAt2 < 2048) {
                        i10 += (127 - charAt2) >>> 31;
                    } else {
                        i10 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i11) >= 65536) {
                                i11++;
                            } else {
                                throw new d(i11, length2);
                            }
                        }
                    }
                    i11++;
                }
                i12 += i10;
            }
        }
        if (i12 >= length) {
            return i12;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i12 + 4294967296L));
    }

    public static int c(int i10, int i11) {
        if (i10 <= -12 && i11 <= -65) {
            return i10 ^ (i11 << 8);
        }
        return -1;
    }

    public static int d(int i10, int i11, int i12) {
        if (i10 <= -12 && i11 <= -65 && i12 <= -65) {
            return (i10 ^ (i11 << 8)) ^ (i12 << 16);
        }
        return -1;
    }
}
