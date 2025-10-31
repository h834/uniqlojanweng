package com.appsflyer.internal;

import java.util.Map;

/* loaded from: classes.dex */
public class AFa1tSDK {
    public static final byte[] $$a = null;
    public static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;
    private static Object AFLogger$LogLevel;
    private static Object AFPurchaseDetails;
    private static final Map<String, Object> afErrorLogForExcManagerOnly;
    private static byte[] afLogForce;
    public static final Map<Integer, Object> afVerboseLog;
    private static long getCurrency;
    private static byte[] getLevel;
    private static int getPurchaseToken;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0061 -> B:17:0x006e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String $$c(int i10, byte b9, short s10) {
        boolean z10;
        int i11;
        byte b10;
        char c10;
        int i12 = $10;
        int i13 = (i12 ^ 73) + ((i12 & 73) << 1);
        $11 = i13 % 128;
        int i14 = i13 % 2;
        int i15 = -b9;
        ?? r1 = ((i15 | 119) << 1) - (i15 ^ 119);
        int i16 = -s10;
        ?? r10 = (i16 & 983) + (i16 | 983);
        byte[] bArr = $$a;
        int i17 = (36 - (~(-i10))) - 1;
        byte[] bArr2 = new byte[i17];
        if (bArr == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            int i18 = ((i12 | 1) << 1) - (i12 ^ 1);
            int i19 = i18 % 128;
            $11 = i19;
            if (i18 % 2 == 0) {
                c10 = 29;
            } else {
                c10 = 'Z';
            }
            if (c10 != 'Z') {
                int i20 = 81 / 0;
            }
            int i21 = i19 + 77;
            $10 = i21 % 128;
            int i22 = i21 % 2;
            byte b11 = r1;
            i11 = 0;
            byte b12 = r10;
            int i23 = (r10 ^ 27) + ((r10 & 27) << 1);
            r10 = (i23 & (-26)) + (i23 | (-26));
            b10 = (b12 | b11) + (b12 & b11);
            bArr2[i11] = b10 == true ? (byte) 1 : (byte) 0;
            i11++;
            if (i11 == i17) {
                return new String(bArr2, 0);
            }
            b11 = bArr[r10];
            int i24 = ($11 + 46) - 1;
            $10 = i24 % 128;
            int i25 = i24 % 2;
            b12 = b10;
            int i232 = (r10 ^ 27) + ((r10 & 27) << 1);
            r10 = (i232 & (-26)) + (i232 | (-26));
            b10 = (b12 | b11) + (b12 & b11);
            bArr2[i11] = b10 == true ? (byte) 1 : (byte) 0;
            i11++;
            if (i11 == i17) {
            }
        } else {
            i11 = 0;
            b10 = r1;
            bArr2[i11] = b10 == true ? (byte) 1 : (byte) 0;
            i11++;
            if (i11 == i17) {
            }
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:96)
        */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    static {
        /*
            Method dump skipped, instructions count: 6410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFa1tSDK.<clinit>():void");
    }

    private AFa1tSDK() {
    }

    public static int AFInAppEventParameterName(int i10) {
        char c10;
        int i11 = $11;
        int i12 = ((i11 | 123) << 1) - (i11 ^ 123);
        int i13 = i12 % 128;
        $10 = i13;
        if (i12 % 2 != 0) {
            c10 = 22;
        } else {
            c10 = '$';
        }
        if (c10 == '$') {
            Object obj = AFPurchaseDetails;
            int i14 = (i13 + 110) - 1;
            $11 = i14 % 128;
            int i15 = i14 % 2;
            try {
                Object[] objArr = {Integer.valueOf(i10)};
                byte[] bArr = $$a;
                byte b9 = bArr[69];
                byte b10 = bArr[11];
                int intValue = ((Integer) Class.forName($$c(b9, b10, (short) ((b10 ^ 137) | (b10 & 137))), true, (ClassLoader) AFLogger$LogLevel).getMethod($$c(bArr[154], (byte) (-bArr[109]), (short) 632), Integer.TYPE).invoke(obj, objArr)).intValue();
                int i16 = $10;
                int i17 = (i16 & 115) + (i16 | 115);
                $11 = i17 % 128;
                int i18 = i17 % 2;
                return intValue;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        throw null;
    }

    public static int AFInAppEventType(Object obj) {
        boolean z10;
        char c10;
        int i10 = $11;
        int i11 = (i10 & 85) + (i10 | 85);
        int i12 = i11 % 128;
        $10 = i12;
        if (i11 % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            Object obj2 = AFPurchaseDetails;
            int i13 = i12 + 77;
            $11 = i13 % 128;
            int i14 = i13 % 2;
            try {
                Object[] objArr = {obj};
                byte[] bArr = $$a;
                byte b9 = bArr[69];
                byte b10 = bArr[11];
                int intValue = ((Integer) Class.forName($$c(b9, b10, (short) (b10 | 137)), true, (ClassLoader) AFLogger$LogLevel).getMethod($$c(bArr[154], (byte) (-bArr[109]), (short) 632), Object.class).invoke(obj2, objArr)).intValue();
                int i15 = $10;
                int i16 = ((i15 | 85) << 1) - (i15 ^ 85);
                $11 = i16 % 128;
                if (i16 % 2 == 0) {
                    c10 = 19;
                } else {
                    c10 = '`';
                }
                if (c10 != '`') {
                    int i17 = 4 / 0;
                    return intValue;
                }
                return intValue;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        throw null;
    }

    public static void init$0() {
        int i10 = $10;
        int i11 = (i10 & 77) + (i10 | 77);
        $11 = i11 % 128;
        int i12 = i11 % 2;
        byte[] bArr = new byte[1001];
        System.arraycopy("WÕj#÷\u0015ëÍ;\u0006¿\u00143ñ\u0000ÿ\róÿå%\u0002\u0005ÿß!þóü\f÷\u0015ëÍ>õ\rùÇ%&ú\u0001ñ\b\u0012ý\u0000ó\t\u0006Í/\u0000üýúþ\u0013õ\u0006ÿþ\u000fÙ\"õ\u0005ý\u0003ü\rÛ\u0018\u000fíò!í\u0013ñè\u0014\u0012ø÷\u0015ëÍ@û\u0006¿\u00147ûñÝ3ñ\u0000ÿ\r\rö\u000eýúûÊA\u0004»\u00143ô\u0003øÀ2ï\r\u0001ö\u0006ÿ÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ð%\u0002\u0005ÿß!þóü\fý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u001b%ß\u0018\b\u0002\u0003\u0007Ë!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\róü\u0003â/÷\u0000\r\u0001\u0003ûô\u000bý\u0011ëè\u0018\u000fíò!í\u0013ñþ\u000fÒ#\u0003ù\u000eÑ%\tû÷\u000bñþ\u000fÏ\u001e\u0002\u0005ýß%\tóü\u0003ý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0016!\u0013Î#\u0003ù\fõ\u0001ú\u0004þ\u0002\u0005ýý\u000b\nó\u0002ÃE\u0006ú\u0001ñ\bÁ\u0014\u001f\u0012òß!\u0013Ë)õ\u0012\u0000Ù#ò\u0003\u0001\rþ\u000fÏ,õ\u0001Þ\u001e\u0002\u0005ýß%\t\u0006õõë\u0007é\bF\u0001±Fû\u000b\u0000öÿ\u0002\b\b\u00adLù\u0001\u000eµë\u0006ê\bë\u0004ì\bë\bè\b\u0005\u0003%Ó/\u0000Õ1ï\t\u0006Ü\u0011\u0011ï\fø\u000fñ\rÜ\u0013\fø÷\u0015ëÍ>õ\rùÇ\u0015)õ\u0012\u0000Ù#ò\u0003\u0001\r\rö\u000eýúûÊ3\u000f\u0000¾\u0013/\u0000×%\u0003óÿ\u000b\u0007ò\u000fÞ\u0013ü\u0003ë\u001fþ\r4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ3Ë÷\u0015ëÍ;\u0006¿\u0016\u001d\u0013íè%\u0002\u0005ÿß!þóü\f\u0003ò\u0003à!\u0013\rö\u000eýúûÊHóü\u0012·\u001d\u001a\u0014Ì1ï\t\u0006÷\u0015ëÍ;\u0006¿\u00147ûñÜ1\u0000ï\u0018Ö&ÿü\u0005ÿß!þóü\fë\u000b\tð\u000e\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐCßñ\u0007ÙSøþ\u0007þ\u000fÏ)õ\u0012\u0000Ù#ò\u0003\u0001\r5ý\u0013íÎ5ý\u0013íÎ\u0001\u0007ù\u000fñ\u0005\u0005\u001a\u0014ú\u0001û\u0003óò\u001bï\u000f\u0000õ\rþ\u000fÒþñ\u0007\u0014ê\u0005\u0006ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007×\u0011\u0013ôÝ'ù\bø\t\u0006ÿ\t\u0003\u0004ò4\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ2Ì÷\u0015ëÍ;\u0006¿Fù\u0003ô\u0005\tþ\u000fÜ\"ý\u0001õ\r\u0002\u0005þ\u000fÍ!\u0011üý\tÿñë\u0011\u0013ô\rö\u000eýúûÊ3\u000f\u0000¾\u0013\"\u0011õ\ró\u000b\u0005Û\u0014\nóü\u0003÷\u0015ëÍ;\u0006¿\u0018#\u0003ùê&ÿü\u0005ÿß!þóü\fþ\ré\u001b÷\u000bñ÷\u0015ëÍ;\u0006¿\u001b\u0006ö3ë\u0002\u000b\u0004õ\u0006ÿñ\u0013ôä\u001d\n\u0001þ\u000fÕ%û\u000bõø\u000bÕ/\u0000üýúþ\u0013õ\u0006ÿ÷\u0015ëÍ;\u0006¿\u0018#\u0003ùë\u0003í\b\fþÁ3\u000f\u0000\u0003ó\u0006\rì\r¼;\u0005\u0006ñ\rüó\u000bÂ\u0013\u0005\u001bÐEÝñ\u0007Ù\u0000\u0012ý\u0000ó\t\u0006à\u0015\u0004øè\u001c\u0003\u0000ý\n÷\u0015ëÍ;\u0006¿\u0018#\u0003ùß!\u000eð\u000f÷\u0007\u0004û\u0003ûÓ7ûñÜ1\u0000ï\u0018\u0003ò\u0003ß)õ\u0012\u0000\fþÁ3\u000f\u0000\u0003ó\u0006\rì\rûï\u000f\fþÂ2\u000f\u0000\u0003ó\u0006\rì\r½:\u0005\u0006ñ\rüó\u000bÃ\u0012\u0005\u001bÐEÝñ\u0007Ù\u0000ó\u0013õ\rïç\u001dù\u0010ï\u0011\u0007Ë%\tóþ\u0011û\u0003÷ü\u000e÷\u0015ëÍ;\u0006¿\u001b%\u0002\u0005ÿß!þóü\f".getBytes("ISO-8859-1"), 0, bArr, 0, 1001);
        $$a = bArr;
        $$b = 142;
        int i13 = $10;
        int i14 = ((i13 | 99) << 1) - (i13 ^ 99);
        $11 = i14 % 128;
        int i15 = i14 % 2;
    }

    public static Object valueOf(int i10, int i11, char c10) {
        int i12 = $11;
        char c11 = 1;
        int i13 = (i12 ^ 61) + ((i12 & 61) << 1);
        int i14 = i13 % 128;
        $10 = i14;
        int i15 = i13 % 2;
        Object obj = AFPurchaseDetails;
        int i16 = i14 + 33;
        $11 = i16 % 128;
        int i17 = i16 % 2;
        int i18 = (i14 + 120) - 1;
        $11 = i18 % 128;
        int i19 = i18 % 2;
        try {
            Object[] objArr = {Integer.valueOf(i10), Integer.valueOf(i11), Character.valueOf(c10)};
            byte[] bArr = $$a;
            byte b9 = bArr[69];
            byte b10 = bArr[11];
            Class<?> cls = Class.forName($$c(b9, b10, (short) ((b10 ^ 137) | (b10 & 137))), true, (ClassLoader) AFLogger$LogLevel);
            String $$c = $$c(bArr[230], bArr[42], (short) 456);
            Class<?> cls2 = Integer.TYPE;
            Object invoke = cls.getMethod($$c, cls2, cls2, Character.TYPE).invoke(obj, objArr);
            int i20 = $11 + 119;
            $10 = i20 % 128;
            if (i20 % 2 == 0) {
                c11 = 17;
            }
            if (c11 == 17) {
                return invoke;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
