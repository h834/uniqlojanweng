package com.appsflyer.internal;

import com.google.android.gms.common.api.a;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AFj1jSDK extends FilterInputStream {
    private static final short AFInAppEventParameterName = (short) (Math.pow(2.0d, 15.0d) * (Math.sqrt(5.0d) - 1.0d));
    private byte[] AFInAppEventType;
    private byte[] AFKeystoreWrapper;
    private int AFLogger;

    /* renamed from: d, reason: collision with root package name */
    private int f7814d;

    /* renamed from: e, reason: collision with root package name */
    private int f7815e;
    private int force;

    /* renamed from: i, reason: collision with root package name */
    private int f7816i;
    private int registerClient;
    private int unregisterClient;
    private int valueOf;
    private byte[] values;

    /* renamed from: w, reason: collision with root package name */
    private int f7817w;

    public AFj1jSDK(InputStream inputStream, int[] iArr, int i10, byte[] bArr, int i11, int i12) {
        super(new BufferedInputStream(inputStream, 4096));
        this.f7814d = a.e.API_PRIORITY_OTHER;
        this.values = new byte[8];
        this.AFKeystoreWrapper = new byte[8];
        this.AFInAppEventType = new byte[8];
        this.valueOf = 8;
        this.unregisterClient = 8;
        this.f7815e = Math.min(Math.max(i11, 5), 16);
        this.registerClient = i12;
        if (i12 == 3) {
            System.arraycopy(bArr, 0, this.AFKeystoreWrapper, 0, 8);
        }
        long j10 = ((iArr[0] & 4294967295L) << 32) | (4294967295L & iArr[1]);
        if (i10 == 0) {
            this.AFLogger = (int) j10;
            long j11 = j10 >> 3;
            short s10 = AFInAppEventParameterName;
            this.f7817w = (int) ((s10 * j11) >> 32);
            this.f7816i = (int) (j10 >> 32);
            this.force = (int) (j11 + s10);
            return;
        }
        int i13 = (int) j10;
        this.AFLogger = i13;
        this.f7817w = i13 * i10;
        this.f7816i = i13 ^ i10;
        this.force = (int) (j10 >> 32);
    }

    private int AFInAppEventType() {
        if (this.f7814d == Integer.MAX_VALUE) {
            this.f7814d = ((FilterInputStream) this).in.read();
        }
        int i10 = 8;
        if (this.valueOf == 8) {
            byte[] bArr = this.values;
            int i11 = this.f7814d;
            bArr[0] = (byte) i11;
            if (i11 >= 0) {
                int i12 = 1;
                do {
                    int read = ((FilterInputStream) this).in.read(this.values, i12, 8 - i12);
                    if (read <= 0) {
                        break;
                    }
                    i12 += read;
                } while (i12 < 8);
                if (i12 >= 8) {
                    AFKeystoreWrapper();
                    int read2 = ((FilterInputStream) this).in.read();
                    this.f7814d = read2;
                    this.valueOf = 0;
                    if (read2 < 0) {
                        i10 = 8 - (this.values[7] & 255);
                    }
                    this.unregisterClient = i10;
                } else {
                    throw new IllegalStateException("unexpected block size");
                }
            } else {
                throw new IllegalStateException("unexpected block size");
            }
        }
        return this.unregisterClient;
    }

    private void AFKeystoreWrapper() {
        if (this.registerClient == 3) {
            byte[] bArr = this.values;
            System.arraycopy(bArr, 0, this.AFInAppEventType, 0, bArr.length);
        }
        byte[] bArr2 = this.values;
        int i10 = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i11 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i12 = 0;
        while (true) {
            int i13 = this.f7815e;
            if (i12 >= i13) {
                break;
            }
            short s10 = AFInAppEventParameterName;
            i11 -= ((((i13 - i12) * s10) + i10) ^ ((i10 << 4) + this.f7816i)) ^ ((i10 >>> 5) + this.force);
            i10 -= (((i11 << 4) + this.AFLogger) ^ (((i13 - i12) * s10) + i11)) ^ ((i11 >>> 5) + this.f7817w);
            i12++;
        }
        byte[] bArr3 = this.values;
        bArr3[0] = (byte) (i10 >> 24);
        bArr3[1] = (byte) (i10 >> 16);
        bArr3[2] = (byte) (i10 >> 8);
        bArr3[3] = (byte) i10;
        bArr3[4] = (byte) (i11 >> 24);
        bArr3[5] = (byte) (i11 >> 16);
        bArr3[6] = (byte) (i11 >> 8);
        bArr3[7] = (byte) i11;
        if (this.registerClient == 3) {
            for (int i14 = 0; i14 < 8; i14++) {
                byte[] bArr4 = this.values;
                bArr4[i14] = (byte) (bArr4[i14] ^ this.AFKeystoreWrapper[i14]);
            }
            byte[] bArr5 = this.AFInAppEventType;
            System.arraycopy(bArr5, 0, this.AFKeystoreWrapper, 0, bArr5.length);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        AFInAppEventType();
        return this.unregisterClient - this.valueOf;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        AFInAppEventType();
        int i10 = this.valueOf;
        if (i10 >= this.unregisterClient) {
            return -1;
        }
        byte[] bArr = this.values;
        this.valueOf = i10 + 1;
        return bArr[i10] & 255;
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
    public final int read(byte[] bArr, int i10, int i11) {
        int i12 = i10 + i11;
        for (int i13 = i10; i13 < i12; i13++) {
            AFInAppEventType();
            int i14 = this.valueOf;
            if (i14 >= this.unregisterClient) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.values;
            this.valueOf = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
