package com.google.android.recaptcha.internal;

import java.math.RoundingMode;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzib {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        if ((r6 & (r0 & 1)) != 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        if (r3 != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        if (r1 > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r5 > 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0048, code lost:
    
        if (r5 < 0) goto L29;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x001c. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int zza(int i10, int i11, RoundingMode roundingMode) {
        int i12;
        roundingMode.getClass();
        if (i11 != 0) {
            int i13 = i10 / i11;
            int i14 = i10 - (i11 * i13);
            if (i14 != 0) {
                boolean z10 = true;
                int i15 = ((i10 ^ i11) >> 31) | 1;
                switch (zzia.zza[roundingMode.ordinal()]) {
                    case 1:
                        zzid.zzb(false);
                    case 2:
                        return i13;
                    case 3:
                        break;
                    case 4:
                        return i13 + i15;
                    case 5:
                        break;
                    case 6:
                    case 7:
                    case 8:
                        int abs = Math.abs(i14);
                        int abs2 = abs - (Math.abs(i11) - abs);
                        if (abs2 == 0) {
                            if (roundingMode != RoundingMode.HALF_UP) {
                                if (roundingMode == RoundingMode.HALF_EVEN) {
                                    i12 = 1;
                                } else {
                                    i12 = 0;
                                }
                                break;
                            }
                        }
                        break;
                    default:
                        throw new AssertionError();
                }
            }
            return i13;
        }
        throw new ArithmeticException("/ by zero");
    }

    public static int zzb(int i10, RoundingMode roundingMode) {
        boolean z10;
        if (i10 > 0) {
            switch (zzia.zza[roundingMode.ordinal()]) {
                case 1:
                    if (((i10 - 1) & i10) == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zzid.zzb(z10);
                    break;
                case 2:
                case 3:
                    break;
                case 4:
                case 5:
                    return 32 - Integer.numberOfLeadingZeros(i10 - 1);
                case 6:
                case 7:
                case 8:
                    int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i10);
                    return (31 - numberOfLeadingZeros) + ((((-1257966797) >>> numberOfLeadingZeros) - i10) >>> 31);
                default:
                    throw new AssertionError();
            }
            return 31 - Integer.numberOfLeadingZeros(i10);
        }
        throw new IllegalArgumentException("x (0) must be > 0");
    }
}
