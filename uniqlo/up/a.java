package up;

import java.util.Arrays;
import up.d;

/* compiled from: ArrayReadWriteBuf.java */
/* loaded from: classes2.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f32768a;

    /* renamed from: b, reason: collision with root package name */
    public int f32769b;

    public a(int i10) {
        this.f32768a = new byte[i10];
        this.f32769b = 0;
    }

    public final int a(int i10) {
        byte[] bArr = this.f32768a;
        return (bArr[i10] & 255) | (bArr[i10 + 3] << 24) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 1] & 255) << 8);
    }

    public final long b(int i10) {
        byte[] bArr = this.f32768a;
        long j10 = bArr[i10] & 255;
        int i11 = i10 + 1 + 1 + 1;
        long j11 = j10 | ((bArr[r1] & 255) << 8) | ((bArr[r9] & 255) << 16);
        long j12 = j11 | ((bArr[i11] & 255) << 24);
        long j13 = j12 | ((bArr[r9] & 255) << 32);
        int i12 = i11 + 1 + 1 + 1;
        return j13 | ((bArr[r3] & 255) << 40) | ((255 & bArr[i12]) << 48) | (bArr[i12 + 1] << 56);
    }

    public final String c(int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int i13;
        boolean z14;
        byte[] bArr = this.f32768a;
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
                            if (b10 >= -62) {
                                if (!d.a.a(b12)) {
                                    cArr[i15] = (char) (((b10 & 31) << 6) | (b12 & 63));
                                    i10 = i18;
                                    i15 = i19;
                                } else {
                                    throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
                                }
                            } else {
                                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
                            }
                        } else {
                            throw new IllegalArgumentException("Invalid UTF-8");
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
                                if (!d.a.a(b13) && ((b10 != -32 || b13 >= -96) && ((b10 != -19 || b13 < -96) && !d.a.a(b14)))) {
                                    cArr[i15] = (char) (((b10 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                                } else {
                                    throw new IllegalArgumentException("Invalid UTF-8");
                                }
                            } else {
                                throw new IllegalArgumentException("Invalid UTF-8");
                            }
                        } else if (i16 < i14 - 2) {
                            int i21 = i16 + 1;
                            byte b15 = bArr[i16];
                            int i22 = i21 + 1;
                            byte b16 = bArr[i21];
                            i12 = i22 + 1;
                            byte b17 = bArr[i22];
                            int i23 = i15 + 1;
                            if (!d.a.a(b15) && (((b15 + 112) + (b10 << 28)) >> 30) == 0 && !d.a.a(b16) && !d.a.a(b17)) {
                                int i24 = ((b10 & 7) << 18) | ((b15 & 63) << 12) | ((b16 & 63) << 6) | (b17 & 63);
                                cArr[i15] = (char) ((i24 >>> 10) + 55232);
                                cArr[i23] = (char) ((i24 & 1023) + 56320);
                                i13 = i23 + 1;
                            } else {
                                throw new IllegalArgumentException("Invalid UTF-8");
                            }
                        } else {
                            throw new IllegalArgumentException("Invalid UTF-8");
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

    public final void d(byte b9) {
        int i10 = this.f32769b;
        f(i10 + 1);
        this.f32768a[i10] = b9;
        this.f32769b++;
    }

    public final void e(byte[] bArr, int i10) {
        int i11 = this.f32769b;
        f(i10 + 0 + i11);
        System.arraycopy(bArr, 0, this.f32768a, i11, i10);
        this.f32769b += i10;
    }

    public final void f(int i10) {
        if (i10 >= 0) {
            byte[] bArr = this.f32768a;
            if (bArr.length >= i10) {
                return;
            }
            int length = bArr.length;
            int i11 = length + (length >> 1);
            if (i11 >= i10) {
                i10 = i11;
            }
            this.f32768a = Arrays.copyOf(bArr, i10);
            return;
        }
        throw new IllegalArgumentException("Capacity may not be negative (likely a previous int overflow)");
    }

    public a(byte[] bArr, int i10) {
        this.f32768a = bArr;
        this.f32769b = i10;
    }
}
