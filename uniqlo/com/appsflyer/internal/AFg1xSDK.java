package com.appsflyer.internal;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public final class AFg1xSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 0;
    private static byte[] AFInAppEventType = null;
    private static short[] AFKeystoreWrapper = null;

    /* renamed from: e, reason: collision with root package name */
    private static int f7796e = 1;
    private static int registerClient;
    private static int valueOf;
    private static int values;

    static {
        AFKeystoreWrapper();
        Color.rgb(0, 0, 0);
        SystemClock.elapsedRealtime();
        TextUtils.getOffsetBefore("", 0);
        SystemClock.elapsedRealtimeNanos();
        View.combineMeasuredStates(0, 0);
        int i10 = f7796e + 95;
        registerClient = i10 % 128;
        int i11 = i10 % 2;
    }

    @NonNull
    private static AFi1ySDK AFInAppEventParameterName(@NonNull AFh1aSDK aFh1aSDK, String str, @NonNull String str2, @NonNull String str3) {
        String str4;
        AFh1cSDK aFh1cSDK;
        boolean z10 = true;
        if (str == null) {
            if (aFh1aSDK.AFKeystoreWrapper != AFh1gSDK.DEFAULT) {
                z10 = false;
            }
            return new AFi1ySDK(z10, AFh1cSDK.NA);
        }
        Object[] objArr = new Object[1];
        a(Color.rgb(0, 0, 0) + 16777155, (short) (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) View.MeasureSpec.makeMeasureSpec(0, 0), (-1901123894) - ImageFormat.getBitsPerPixel(0), (-910605926) - View.MeasureSpec.getMode(0), objArr);
        String intern = ((String) objArr[0]).intern();
        if (aFh1aSDK.AFKeystoreWrapper == AFh1gSDK.CUSTOM) {
            str4 = new StringBuilder(str2).reverse().toString();
        } else {
            str4 = "";
            str3 = intern;
        }
        boolean equals = values(new StringBuilder(str3).reverse().toString(), aFh1aSDK.AFInAppEventType, "android", "v1", str4).equals(str);
        if (equals) {
            aFh1cSDK = AFh1cSDK.SUCCESS;
        } else {
            aFh1cSDK = AFh1cSDK.FAILURE;
        }
        return new AFi1ySDK(equals, aFh1cSDK);
    }

    public static void AFKeystoreWrapper() {
        AFInAppEventParameterName = 508919704;
        values = 672383426;
        valueOf = 1497569430;
        AFInAppEventType = new byte[]{-6, -15, 1, 1, 1, -3, 15, -12, -8, 1, 5, -2, -2, -6, 1, 3, -3, -1, -4, 4, 8, -14, 14, -15, 1, -4, 10, -11, -4, 1, 1, -2, -5, 2, -4, 3, 12, -18, -6, 2, 2, -6, 5, -7, 3, -1, 0, -6, -2, 0, -2, -4, 7, -4, 0, -8, 3, 1, -1, -3, -2, 2, -6, -2};
    }

    private static void a(int i10, short s10, byte b9, int i11, int i12, Object[] objArr) {
        char c10;
        boolean z10;
        char c11;
        boolean z11;
        int i13;
        boolean z12;
        boolean z13;
        int length;
        byte[] bArr;
        int i14;
        char c12;
        boolean z14;
        int length2;
        byte[] bArr2;
        boolean z15;
        AFj1bSDK aFj1bSDK = new AFj1bSDK();
        StringBuilder sb2 = new StringBuilder();
        int i15 = ((int) (values ^ (-1575393930485972482L))) + i10;
        if (i15 == -1) {
            c10 = '`';
        } else {
            c10 = 27;
        }
        if (c10 != 27) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            c11 = 3;
        } else {
            c11 = 30;
        }
        if (c11 == 3) {
            byte[] bArr3 = AFInAppEventType;
            if (bArr3 != null) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                int i16 = $10 + 25;
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    length2 = bArr3.length;
                    bArr2 = new byte[length2];
                } else {
                    length2 = bArr3.length;
                    bArr2 = new byte[length2];
                }
                int i17 = 0;
                while (true) {
                    if (i17 < length2) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    if (z15) {
                        break;
                    }
                    bArr2[i17] = (byte) (bArr3[i17] ^ (-1575393930485972482L));
                    i17++;
                }
                bArr3 = bArr2;
            }
            if (bArr3 != null) {
                i15 = (byte) (((byte) (AFInAppEventType[i12 + ((int) (AFInAppEventParameterName ^ (-1575393930485972482L)))] ^ (-1575393930485972482L))) + ((int) (values ^ (-1575393930485972482L))));
            } else {
                i15 = (short) (((short) (AFKeystoreWrapper[i12 + ((int) (AFInAppEventParameterName ^ (-1575393930485972482L)))] ^ (-1575393930485972482L))) + ((int) (values ^ (-1575393930485972482L))));
            }
        }
        if (i15 > 0) {
            int i18 = ((i12 + i15) - 2) + ((int) (AFInAppEventParameterName ^ (-1575393930485972482L)));
            if (z10) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (z11) {
                i13 = 0;
            } else {
                i13 = 1;
            }
            aFj1bSDK.AFInAppEventType = i18 + i13;
            char c13 = (char) (i11 + ((int) (valueOf ^ (-1575393930485972482L))));
            aFj1bSDK.valueOf = c13;
            sb2.append(c13);
            aFj1bSDK.AFKeystoreWrapper = aFj1bSDK.valueOf;
            byte[] bArr4 = AFInAppEventType;
            if (bArr4 != null) {
                int i19 = $10 + 43;
                $11 = i19 % 128;
                if (i19 % 2 == 0) {
                    length = bArr4.length;
                    bArr = new byte[length];
                    i14 = 1;
                } else {
                    length = bArr4.length;
                    bArr = new byte[length];
                    i14 = 0;
                }
                while (true) {
                    if (i14 < length) {
                        c12 = '\r';
                    } else {
                        c12 = 'B';
                    }
                    if (c12 == 'B') {
                        break;
                    }
                    bArr[i14] = (byte) (bArr4[i14] ^ (-1575393930485972482L));
                    i14++;
                }
                bArr4 = bArr;
            }
            if (bArr4 != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            aFj1bSDK.values = 1;
            while (true) {
                if (aFj1bSDK.values < i15) {
                    z13 = false;
                } else {
                    z13 = true;
                }
                if (z13) {
                    break;
                }
                int i20 = $11;
                int i21 = i20 + 97;
                $10 = i21 % 128;
                int i22 = i21 % 2;
                if (z12) {
                    byte[] bArr5 = AFInAppEventType;
                    aFj1bSDK.AFInAppEventType = aFj1bSDK.AFInAppEventType - 1;
                    aFj1bSDK.valueOf = (char) (aFj1bSDK.AFKeystoreWrapper + (((byte) (((byte) (bArr5[r9] ^ (-1575393930485972482L))) + s10)) ^ b9));
                } else {
                    short[] sArr = AFKeystoreWrapper;
                    aFj1bSDK.AFInAppEventType = aFj1bSDK.AFInAppEventType - 1;
                    aFj1bSDK.valueOf = (char) (aFj1bSDK.AFKeystoreWrapper + (((short) (((short) (sArr[r10] ^ (-1575393930485972482L))) + s10)) ^ b9));
                    int i23 = i20 + 37;
                    $10 = i23 % 128;
                    int i24 = i23 % 2;
                }
                sb2.append(aFj1bSDK.valueOf);
                aFj1bSDK.AFKeystoreWrapper = aFj1bSDK.valueOf;
                aFj1bSDK.values++;
            }
        }
        objArr[0] = sb2.toString();
    }

    private static String values(String str, String str2, String str3, String str4, String str5) {
        boolean z10;
        boolean z11;
        String AFInAppEventParameterName2 = AFb1mSDK.AFInAppEventParameterName(TextUtils.join("\u2063", new String[]{str2, str3, str4, str5, ""}), str);
        if (AFInAppEventParameterName2.length() < 12) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = f7796e + 123;
            registerClient = i10 % 128;
            int i11 = i10 % 2;
            return AFInAppEventParameterName2;
        }
        String substring = AFInAppEventParameterName2.substring(0, 12);
        int i12 = f7796e + 63;
        registerClient = i12 % 128;
        if (i12 % 2 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return substring;
        }
        int i13 = 42 / 0;
        return substring;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
    
        if (r2 != false) goto L20;
     */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AFi1ySDK valueOf(@NonNull AFh1aSDK aFh1aSDK, String str, @NonNull String str2, @NonNull String str3) {
        boolean z10;
        char c10;
        boolean z11;
        boolean z12 = true;
        if (aFh1aSDK != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i10 = f7796e + 79;
            int i11 = i10 % 128;
            registerClient = i11;
            int i12 = i10 % 2;
            if (str2 != null) {
                c10 = '_';
            } else {
                c10 = 'M';
            }
            if (c10 == '_') {
                int i13 = i11 + 9;
                f7796e = i13 % 128;
                int i14 = i13 % 2;
                if (str3 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
        }
        z12 = false;
        if (!z12) {
            return new AFi1ySDK(false, AFh1cSDK.INTERNAL_ERROR);
        }
        return AFInAppEventParameterName(aFh1aSDK, str, str2, str3);
    }
}
