package com.google.android.gms.internal.gtm;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* loaded from: classes.dex */
final class zzyb extends zzya {
    @Override // com.google.android.gms.internal.gtm.zzya
    public final int zza(int i10, byte[] bArr, int i11, int i12) {
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        while (i11 < i12) {
            int i13 = i11 + 1;
            byte b9 = bArr[i11];
            if (b9 < 0) {
                if (b9 < -32) {
                    if (i13 < i12) {
                        if (b9 >= -62) {
                            i11 = i13 + 1;
                            if (bArr[i13] > -65) {
                            }
                        }
                        return -1;
                    }
                    return b9;
                }
                if (b9 < -16) {
                    if (i13 >= i12 - 1) {
                        return zzyd.zza(bArr, i13, i12);
                    }
                    int i14 = i13 + 1;
                    byte b10 = bArr[i13];
                    if (b10 <= -65 && ((b9 != -32 || b10 >= -96) && (b9 != -19 || b10 < -96))) {
                        i11 = i14 + 1;
                        if (bArr[i14] > -65) {
                        }
                    }
                } else {
                    if (i13 >= i12 - 2) {
                        return zzyd.zza(bArr, i13, i12);
                    }
                    int i15 = i13 + 1;
                    byte b11 = bArr[i13];
                    if (b11 <= -65) {
                        if ((((b11 + 112) + (b9 << 28)) >> 30) == 0) {
                            int i16 = i15 + 1;
                            if (bArr[i15] <= -65) {
                                i13 = i16 + 1;
                                if (bArr[i16] > -65) {
                                }
                            }
                        }
                    }
                }
                return -1;
            }
            i11 = i13;
        }
        return 0;
    }
}
