package com.appsflyer.internal;

/* loaded from: classes.dex */
public final class AFj1hSDK {

    /* renamed from: e, reason: collision with root package name */
    private static byte[] f7809e = new byte[256];
    static final byte[] AFInAppEventType = new byte[256];
    static final int[] AFKeystoreWrapper = new int[256];
    static final int[] values = new int[256];
    static final int[] AFInAppEventParameterName = new int[256];
    static final int[] valueOf = new int[256];
    private static int[] AFLogger = new int[10];

    static {
        int i10;
        byte b9;
        byte[] bArr;
        int i11;
        byte b10 = 1;
        byte b11 = 1;
        do {
            int i12 = (b10 << 1) ^ b10;
            if ((b10 & 128) != 0) {
                i10 = 27;
            } else {
                i10 = 0;
            }
            b10 = (byte) (i10 ^ i12);
            byte b12 = (byte) (b11 ^ (b11 << 1));
            byte b13 = (byte) (b12 ^ (b12 << 2));
            byte b14 = (byte) (b13 ^ (b13 << 4));
            if ((b14 & 128) != 0) {
                b9 = 9;
            } else {
                b9 = 0;
            }
            b11 = (byte) (b14 ^ b9);
            bArr = f7809e;
            i11 = b10 & 255;
            int i13 = b11 & 255;
            bArr[i11] = (byte) (((((b11 ^ 99) ^ ((i13 << 1) | (i13 >> 7))) ^ ((i13 << 2) | (i13 >> 6))) ^ ((i13 << 3) | (i13 >> 5))) ^ ((i13 >> 4) | (i13 << 4)));
        } while (i11 != 1);
        bArr[0] = 99;
        for (int i14 = 0; i14 < 256; i14++) {
            int i15 = f7809e[i14] & 255;
            AFInAppEventType[i15] = (byte) i14;
            int i16 = i14 << 1;
            if (i16 >= 256) {
                i16 ^= 283;
            }
            int i17 = i16 << 1;
            if (i17 >= 256) {
                i17 ^= 283;
            }
            int i18 = i17 << 1;
            if (i18 >= 256) {
                i18 ^= 283;
            }
            int i19 = i18 ^ i14;
            int i20 = ((i16 ^ (i17 ^ i18)) << 24) | (i19 << 16) | ((i19 ^ i17) << 8) | (i19 ^ i16);
            AFKeystoreWrapper[i15] = i20;
            values[i15] = (i20 >>> 8) | (i20 << 24);
            AFInAppEventParameterName[i15] = (i20 >>> 16) | (i20 << 16);
            valueOf[i15] = (i20 << 8) | (i20 >>> 24);
        }
        AFLogger[0] = 16777216;
        int i21 = 1;
        for (int i22 = 1; i22 < 10; i22++) {
            i21 <<= 1;
            if (i21 >= 256) {
                i21 ^= 283;
            }
            AFLogger[i22] = i21 << 24;
        }
    }

    public static byte[][] AFInAppEventParameterName(int i10) {
        byte[][] bArr = new byte[4];
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = i10 >>> (i11 << 3);
            byte[] bArr2 = new byte[4];
            bArr2[0] = (byte) (i12 & 3);
            bArr2[1] = (byte) ((i12 >> 2) & 3);
            bArr2[2] = (byte) ((i12 >> 4) & 3);
            bArr2[3] = (byte) ((i12 >> 6) & 3);
            bArr[i11] = bArr2;
        }
        return bArr;
    }

    public static int[] AFInAppEventParameterName(byte[] bArr, int i10) {
        if (bArr.length == 16) {
            int i11 = 4;
            int i12 = (i10 + 1) * 4;
            int[] iArr = new int[i12];
            int i13 = 0;
            int i14 = 0;
            while (i13 < 4) {
                int i15 = i14 + 1;
                int i16 = i15 + 1;
                int i17 = (bArr[i14] << 24) | ((bArr[i15] & 255) << 16);
                int i18 = i16 + 1;
                iArr[i13] = i17 | ((bArr[i16] & 255) << 8) | (bArr[i18] & 255);
                i13++;
                i14 = i18 + 1;
            }
            int i19 = 4;
            int i20 = 0;
            int i21 = 0;
            while (i19 < i12) {
                int i22 = iArr[i19 - 1];
                if (i20 == 0) {
                    byte[] bArr2 = f7809e;
                    i22 = ((bArr2[i22 >>> 24] & 255) | (((bArr2[(i22 >>> 16) & 255] << 24) | ((bArr2[(i22 >>> 8) & 255] & 255) << 16)) | ((bArr2[i22 & 255] & 255) << 8))) ^ AFLogger[i21];
                    i20 = 4;
                    i21++;
                }
                iArr[i19] = i22 ^ iArr[i19 - 4];
                i19++;
                i20--;
            }
            if (bArr.length == 16) {
                int[] iArr2 = new int[i12];
                int i23 = i10 * 4;
                int i24 = i23 + 1;
                iArr2[0] = iArr[i23];
                int i25 = i24 + 1;
                iArr2[1] = iArr[i24];
                int i26 = i25 + 1;
                iArr2[2] = iArr[i25];
                iArr2[3] = iArr[i26];
                int i27 = i26 - 7;
                for (int i28 = 1; i28 < i10; i28++) {
                    int i29 = i27 + 1;
                    int i30 = iArr[i27];
                    int i31 = i11 + 1;
                    int[] iArr3 = AFKeystoreWrapper;
                    byte[] bArr3 = f7809e;
                    int i32 = iArr3[bArr3[i30 >>> 24] & 255];
                    int[] iArr4 = values;
                    int i33 = i32 ^ iArr4[bArr3[(i30 >>> 16) & 255] & 255];
                    int[] iArr5 = AFInAppEventParameterName;
                    int i34 = i33 ^ iArr5[bArr3[(i30 >>> 8) & 255] & 255];
                    int[] iArr6 = valueOf;
                    iArr2[i11] = iArr6[bArr3[i30 & 255] & 255] ^ i34;
                    int i35 = i29 + 1;
                    int i36 = iArr[i29];
                    int i37 = i31 + 1;
                    iArr2[i31] = iArr6[bArr3[i36 & 255] & 255] ^ ((iArr3[bArr3[i36 >>> 24] & 255] ^ iArr4[bArr3[(i36 >>> 16) & 255] & 255]) ^ iArr5[bArr3[(i36 >>> 8) & 255] & 255]);
                    int i38 = i35 + 1;
                    int i39 = iArr[i35];
                    int i40 = i37 + 1;
                    iArr2[i37] = iArr6[bArr3[i39 & 255] & 255] ^ ((iArr3[bArr3[i39 >>> 24] & 255] ^ iArr4[bArr3[(i39 >>> 16) & 255] & 255]) ^ iArr5[bArr3[(i39 >>> 8) & 255] & 255]);
                    int i41 = iArr[i38];
                    i11 = i40 + 1;
                    iArr2[i40] = iArr6[bArr3[i41 & 255] & 255] ^ ((iArr3[bArr3[i41 >>> 24] & 255] ^ iArr4[bArr3[(i41 >>> 16) & 255] & 255]) ^ iArr5[bArr3[(i41 >>> 8) & 255] & 255]);
                    i27 = i38 - 7;
                }
                int i42 = i11 + 1;
                int i43 = i27 + 1;
                iArr2[i11] = iArr[i27];
                int i44 = i42 + 1;
                int i45 = i43 + 1;
                iArr2[i42] = iArr[i43];
                iArr2[i44] = iArr[i45];
                iArr2[i44 + 1] = iArr[i45 + 1];
                return iArr2;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }
}
