package com.appsflyer.internal;

import com.google.android.gms.common.api.a;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class AFj1kSDK extends FilterInputStream {
    private byte[] AFInAppEventParameterName;
    private final int AFInAppEventType;
    private AFj1pSDK AFKeystoreWrapper;
    private int[] AFLogger;

    /* renamed from: d, reason: collision with root package name */
    private int f7818d;

    /* renamed from: e, reason: collision with root package name */
    private int f7819e;
    private int registerClient;
    private int unregisterClient;
    private byte[] valueOf;
    private byte[] values;

    public AFj1kSDK(InputStream inputStream, int[] iArr, byte[] bArr, int i10, boolean z10, int i11) {
        super(new BufferedInputStream(inputStream, 4096));
        this.unregisterClient = a.e.API_PRIORITY_OTHER;
        int min = Math.min(Math.max(i10, 3), 16);
        this.AFInAppEventType = min;
        this.values = new byte[8];
        byte[] bArr2 = new byte[8];
        this.valueOf = bArr2;
        this.AFInAppEventParameterName = new byte[8];
        this.AFLogger = new int[2];
        this.f7818d = 8;
        this.registerClient = 8;
        this.f7819e = i11;
        if (i11 == 2) {
            System.arraycopy(bArr, 0, bArr2, 0, 8);
        }
        this.AFKeystoreWrapper = new AFj1pSDK(iArr, min, true, false);
    }

    private void valueOf() {
        if (this.f7819e == 2) {
            byte[] bArr = this.values;
            System.arraycopy(bArr, 0, this.AFInAppEventParameterName, 0, bArr.length);
        }
        byte[] bArr2 = this.values;
        int i10 = ((bArr2[0] << 24) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i11 = ((-16777216) & (bArr2[4] << 24)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i12 = this.AFInAppEventType;
        AFj1pSDK aFj1pSDK = this.AFKeystoreWrapper;
        AFj1lSDK.AFKeystoreWrapper(i10, i11, false, i12, aFj1pSDK.values, aFj1pSDK.valueOf, this.AFLogger);
        int[] iArr = this.AFLogger;
        int i13 = iArr[0];
        int i14 = iArr[1];
        byte[] bArr3 = this.values;
        bArr3[0] = (byte) (i13 >> 24);
        bArr3[1] = (byte) (i13 >> 16);
        bArr3[2] = (byte) (i13 >> 8);
        bArr3[3] = (byte) i13;
        bArr3[4] = (byte) (i14 >> 24);
        bArr3[5] = (byte) (i14 >> 16);
        bArr3[6] = (byte) (i14 >> 8);
        bArr3[7] = (byte) i14;
        if (this.f7819e == 2) {
            for (int i15 = 0; i15 < 8; i15++) {
                byte[] bArr4 = this.values;
                bArr4[i15] = (byte) (bArr4[i15] ^ this.valueOf[i15]);
            }
            byte[] bArr5 = this.AFInAppEventParameterName;
            System.arraycopy(bArr5, 0, this.valueOf, 0, bArr5.length);
        }
    }

    private int values() {
        if (this.unregisterClient == Integer.MAX_VALUE) {
            this.unregisterClient = ((FilterInputStream) this).in.read();
        }
        int i10 = 8;
        if (this.f7818d == 8) {
            byte[] bArr = this.values;
            int i11 = this.unregisterClient;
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
                    valueOf();
                    int read2 = ((FilterInputStream) this).in.read();
                    this.unregisterClient = read2;
                    this.f7818d = 0;
                    if (read2 < 0) {
                        i10 = 8 - (this.values[7] & 255);
                    }
                    this.registerClient = i10;
                } else {
                    throw new IllegalStateException("unexpected block size");
                }
            } else {
                throw new IllegalStateException("unexpected block size");
            }
        }
        return this.registerClient;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() {
        values();
        return this.registerClient - this.f7818d;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        values();
        int i10 = this.f7818d;
        if (i10 >= this.registerClient) {
            return -1;
        }
        byte[] bArr = this.values;
        this.f7818d = i10 + 1;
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
            values();
            int i14 = this.f7818d;
            if (i14 >= this.registerClient) {
                if (i13 == i10) {
                    return -1;
                }
                return i11 - (i12 - i13);
            }
            byte[] bArr2 = this.values;
            this.f7818d = i14 + 1;
            bArr[i13] = bArr2[i14];
        }
        return i11;
    }
}
