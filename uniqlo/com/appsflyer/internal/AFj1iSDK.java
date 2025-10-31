package com.appsflyer.internal;

import com.google.android.gms.common.api.a;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AFj1iSDK extends FilterInputStream {
    private final int AFLogger;
    private final byte[] afInfoLog;

    /* renamed from: d, reason: collision with root package name */
    private final int[] f7810d;

    /* renamed from: e, reason: collision with root package name */
    private final byte[][] f7811e;
    private int force;
    private final int[] registerClient;
    private final byte[] unregisterClient;

    /* renamed from: v, reason: collision with root package name */
    private int f7812v;

    /* renamed from: w, reason: collision with root package name */
    private int f7813w;
    private static final byte[] values = AFj1hSDK.AFInAppEventType;
    private static final int[] valueOf = AFj1hSDK.AFKeystoreWrapper;
    private static final int[] AFInAppEventParameterName = AFj1hSDK.values;
    private static final int[] AFInAppEventType = AFj1hSDK.AFInAppEventParameterName;
    private static final int[] AFKeystoreWrapper = AFj1hSDK.valueOf;

    public AFj1iSDK(InputStream inputStream, int i10, byte[] bArr, byte[][] bArr2) {
        super(new BufferedInputStream(inputStream, 4096));
        this.f7810d = new int[4];
        this.unregisterClient = new byte[16];
        this.afInfoLog = new byte[16];
        this.f7813w = a.e.API_PRIORITY_OTHER;
        this.f7812v = 16;
        this.force = 16;
        this.AFLogger = i10;
        this.registerClient = AFj1hSDK.AFInAppEventParameterName(bArr, i10);
        this.f7811e = values(bArr2);
    }

    private void AFKeystoreWrapper(byte[] bArr, byte[] bArr2) {
        int[] iArr = this.f7810d;
        char c10 = 1;
        int i10 = (bArr[0] << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        int[] iArr2 = this.registerClient;
        iArr[0] = i10 ^ iArr2[0];
        iArr[1] = ((((bArr[4] << 24) | ((bArr[5] & 255) << 16)) | ((bArr[6] & 255) << 8)) | (bArr[7] & 255)) ^ iArr2[1];
        iArr[2] = ((((bArr[8] << 24) | ((bArr[9] & 255) << 16)) | ((bArr[10] & 255) << 8)) | (bArr[11] & 255)) ^ iArr2[2];
        iArr[3] = iArr2[3] ^ (((((bArr[13] & 255) << 16) | (bArr[12] << 24)) | ((bArr[14] & 255) << 8)) | (bArr[15] & 255));
        int i11 = 4;
        int i12 = 1;
        while (i12 < this.AFLogger) {
            int[] iArr3 = valueOf;
            int[] iArr4 = this.f7810d;
            byte[][] bArr3 = this.f7811e;
            byte[] bArr4 = bArr3[0];
            int i13 = iArr3[iArr4[bArr4[0]] >>> 24];
            int[] iArr5 = AFInAppEventParameterName;
            byte[] bArr5 = bArr3[c10];
            int i14 = i13 ^ iArr5[(iArr4[bArr5[0]] >>> 16) & 255];
            int[] iArr6 = AFInAppEventType;
            byte[] bArr6 = bArr3[2];
            int i15 = iArr6[(iArr4[bArr6[0]] >>> 8) & 255] ^ i14;
            int[] iArr7 = AFKeystoreWrapper;
            byte[] bArr7 = bArr3[3];
            int i16 = iArr7[iArr4[bArr7[0]] & 255] ^ i15;
            int[] iArr8 = this.registerClient;
            int i17 = i16 ^ iArr8[i11];
            int i18 = ((iArr6[(iArr4[bArr6[c10]] >>> 8) & 255] ^ (iArr3[iArr4[bArr4[c10]] >>> 24] ^ iArr5[(iArr4[bArr5[c10]] >>> 16) & 255])) ^ iArr7[iArr4[bArr7[c10]] & 255]) ^ iArr8[i11 + 1];
            int i19 = (((iArr5[(iArr4[bArr5[2]] >>> 16) & 255] ^ iArr3[iArr4[bArr4[2]] >>> 24]) ^ iArr6[(iArr4[bArr6[2]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[2]] & 255]) ^ iArr8[i11 + 2];
            int i20 = (((iArr3[iArr4[bArr4[3]] >>> 24] ^ iArr5[(iArr4[bArr5[3]] >>> 16) & 255]) ^ iArr6[(iArr4[bArr6[3]] >>> 8) & 255]) ^ iArr7[iArr4[bArr7[3]] & 255]) ^ iArr8[i11 + 3];
            iArr4[0] = i17;
            iArr4[1] = i18;
            iArr4[2] = i19;
            iArr4[3] = i20;
            i12++;
            i11 += 4;
            c10 = 1;
        }
        int[] iArr9 = this.registerClient;
        int i21 = iArr9[i11];
        byte[] bArr8 = values;
        int[] iArr10 = this.f7810d;
        byte[][] bArr9 = this.f7811e;
        byte[] bArr10 = bArr9[0];
        bArr2[0] = (byte) (bArr8[iArr10[bArr10[0]] >>> 24] ^ (i21 >>> 24));
        byte[] bArr11 = bArr9[1];
        bArr2[1] = (byte) (bArr8[(iArr10[bArr11[0]] >>> 16) & 255] ^ (i21 >>> 16));
        byte[] bArr12 = bArr9[2];
        bArr2[2] = (byte) (bArr8[(iArr10[bArr12[0]] >>> 8) & 255] ^ (i21 >>> 8));
        byte[] bArr13 = bArr9[3];
        bArr2[3] = (byte) (bArr8[iArr10[bArr13[0]] & 255] ^ i21);
        int i22 = iArr9[i11 + 1];
        bArr2[4] = (byte) (bArr8[iArr10[bArr10[1]] >>> 24] ^ (i22 >>> 24));
        bArr2[5] = (byte) (bArr8[(iArr10[bArr11[1]] >>> 16) & 255] ^ (i22 >>> 16));
        bArr2[6] = (byte) (bArr8[(iArr10[bArr12[1]] >>> 8) & 255] ^ (i22 >>> 8));
        bArr2[7] = (byte) (i22 ^ bArr8[iArr10[bArr13[1]] & 255]);
        int i23 = iArr9[i11 + 2];
        bArr2[8] = (byte) (bArr8[iArr10[bArr10[2]] >>> 24] ^ (i23 >>> 24));
        bArr2[9] = (byte) (bArr8[(iArr10[bArr11[2]] >>> 16) & 255] ^ (i23 >>> 16));
        bArr2[10] = (byte) (bArr8[(iArr10[bArr12[2]] >>> 8) & 255] ^ (i23 >>> 8));
        bArr2[11] = (byte) (i23 ^ bArr8[iArr10[bArr13[2]] & 255]);
        int i24 = iArr9[i11 + 3];
        bArr2[12] = (byte) (bArr8[iArr10[bArr10[3]] >>> 24] ^ (i24 >>> 24));
        bArr2[13] = (byte) (bArr8[(iArr10[bArr11[3]] >>> 16) & 255] ^ (i24 >>> 16));
        bArr2[14] = (byte) (bArr8[(iArr10[bArr12[3]] >>> 8) & 255] ^ (i24 >>> 8));
        bArr2[15] = (byte) (i24 ^ bArr8[iArr10[bArr13[3]] & 255]);
    }

    private static byte[][] values(byte[][] bArr) {
        byte[][] bArr2 = new byte[bArr.length];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArr2[i10] = new byte[bArr[i10].length];
            int i11 = 0;
            while (true) {
                byte[] bArr3 = bArr[i10];
                if (i11 < bArr3.length) {
                    bArr2[i10][bArr3[i11]] = (byte) i11;
                    i11++;
                }
            }
        }
        return bArr2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        values();
        return this.force - this.f7812v;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        super.close();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i10) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        values();
        int i10 = this.f7812v;
        if (i10 >= this.force) {
            return -1;
        }
        byte[] bArr = this.afInfoLog;
        this.f7812v = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) {
        long j11 = 0;
        while (j11 < j10 && read() != -1) {
            j11++;
        }
        return j11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            values();
            int i14 = this.f7812v;
            if (i14 >= this.force) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.afInfoLog;
            this.f7812v = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }

    private int values() {
        if (this.f7813w == Integer.MAX_VALUE) {
            this.f7813w = ((FilterInputStream) this).in.read();
        }
        if (this.f7812v == 16) {
            byte[] bArr = this.unregisterClient;
            int i10 = this.f7813w;
            bArr[0] = (byte) i10;
            if (i10 < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i11 = 1;
            do {
                int read = ((FilterInputStream) this).in.read(this.unregisterClient, i11, 16 - i11);
                if (read <= 0) {
                    break;
                }
                i11 += read;
            } while (i11 < 16);
            if (i11 >= 16) {
                AFKeystoreWrapper(this.unregisterClient, this.afInfoLog);
                int read2 = ((FilterInputStream) this).in.read();
                this.f7813w = read2;
                this.f7812v = 0;
                this.force = read2 < 0 ? 16 - (this.afInfoLog[15] & 255) : 16;
            } else {
                throw new IllegalStateException("unexpected block size");
            }
        }
        return this.force;
    }
}
