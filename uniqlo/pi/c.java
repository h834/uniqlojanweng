package pi;

import com.facebook.stetho.dumpapp.Framer;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: PDF417HighLevelEncoder.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f27521c;

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f27519a = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, Framer.STDIN_FRAME_PREFIX, 46, 36, 47, 43, 37, 42, 61, 94, 0, 32, 0, 0, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f27520b = {59, 60, 62, 64, 91, 92, 93, Framer.STDIN_REQUEST_FRAME_PREFIX, 96, 126, Framer.ENTER_FRAME_PREFIX, 13, 9, 44, 58, 10, Framer.STDIN_FRAME_PREFIX, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f27522d = new byte[128];

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f27523e = StandardCharsets.ISO_8859_1;

    /* compiled from: PDF417HighLevelEncoder.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27524a;

        static {
            int[] iArr = new int[pi.a.values().length];
            f27524a = iArr;
            try {
                iArr[pi.a.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27524a[pi.a.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27524a[pi.a.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        byte[] bArr = new byte[128];
        f27521c = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr2 = f27519a;
            if (i11 >= bArr2.length) {
                break;
            }
            byte b9 = bArr2[i11];
            if (b9 > 0) {
                f27521c[b9] = (byte) i11;
            }
            i11++;
        }
        Arrays.fill(f27522d, (byte) -1);
        while (true) {
            byte[] bArr3 = f27520b;
            if (i10 < bArr3.length) {
                byte b10 = bArr3[i10];
                if (b10 > 0) {
                    f27522d[b10] = (byte) i10;
                }
                i10++;
            } else {
                return;
            }
        }
    }

    public static void a(byte[] bArr, int i10, int i11, StringBuilder sb2) {
        int i12;
        if (i10 == 1 && i11 == 0) {
            sb2.append((char) 913);
        } else if (i10 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i10 >= 6) {
            char[] cArr = new char[5];
            i12 = 0;
            while ((0 + i10) - i12 >= 6) {
                long j10 = 0;
                for (int i13 = 0; i13 < 6; i13++) {
                    j10 = (j10 << 8) + (bArr[i12 + i13] & 255);
                }
                for (int i14 = 0; i14 < 5; i14++) {
                    cArr[i14] = (char) (j10 % 900);
                    j10 /= 900;
                }
                for (int i15 = 4; i15 >= 0; i15--) {
                    sb2.append(cArr[i15]);
                }
                i12 += 6;
            }
        } else {
            i12 = 0;
        }
        while (i12 < 0 + i10) {
            sb2.append((char) (bArr[i12] & 255));
            i12++;
        }
    }

    public static void b(int i10, int i11, String str, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i11 / 3) + 1);
        BigInteger valueOf = BigInteger.valueOf(900L);
        BigInteger valueOf2 = BigInteger.valueOf(0L);
        int i12 = 0;
        while (i12 < i11) {
            sb3.setLength(0);
            int min = Math.min(44, i11 - i12);
            StringBuilder sb4 = new StringBuilder("1");
            int i13 = i10 + i12;
            sb4.append(str.substring(i13, i13 + min));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(valueOf).intValue());
                bigInteger = bigInteger.divide(valueOf);
            } while (!bigInteger.equals(valueOf2));
            int length = sb3.length();
            while (true) {
                length--;
                if (length >= 0) {
                    sb2.append(sb3.charAt(length));
                }
            }
            i12 += min;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0103 A[EDGE_INSN: B:23:0x0103->B:24:0x0103 BREAK  A[LOOP:0: B:2:0x000e->B:18:0x000e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x000e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int c(CharSequence charSequence, int i10, int i11, StringBuilder sb2, int i12) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        StringBuilder sb3 = new StringBuilder(i11);
        int i13 = i12;
        int i14 = 0;
        while (true) {
            int i15 = i10 + i14;
            char charAt = charSequence.charAt(i15);
            byte[] bArr = f27522d;
            byte[] bArr2 = f27521c;
            if (i13 != 0) {
                if (i13 != 1) {
                    if (i13 != 2) {
                        byte b9 = bArr[charAt];
                        if (b9 != -1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            sb3.append((char) b9);
                        } else {
                            sb3.append((char) 29);
                            i13 = 0;
                        }
                    } else {
                        byte b10 = bArr2[charAt];
                        if (b10 != -1) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            sb3.append((char) b10);
                        } else if (e(charAt)) {
                            sb3.append((char) 28);
                            i13 = 0;
                        } else if (d(charAt)) {
                            sb3.append((char) 27);
                            i13 = 1;
                        } else {
                            int i16 = i15 + 1;
                            if (i16 < i11) {
                                if (bArr[charSequence.charAt(i16)] != -1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    sb3.append((char) 25);
                                    i13 = 3;
                                }
                            }
                            sb3.append((char) 29);
                            sb3.append((char) bArr[charAt]);
                        }
                    }
                } else if (d(charAt)) {
                    if (charAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (charAt - 'a'));
                    }
                } else if (e(charAt)) {
                    sb3.append((char) 27);
                    sb3.append((char) (charAt - 'A'));
                } else {
                    if (bArr2[charAt] != -1) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        sb3.append((char) 28);
                        i13 = 2;
                    } else {
                        sb3.append((char) 29);
                        sb3.append((char) bArr[charAt]);
                    }
                }
                i14++;
                if (i14 < i11) {
                    break;
                }
            } else {
                if (e(charAt)) {
                    if (charAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (charAt - 'A'));
                    }
                } else if (d(charAt)) {
                    sb3.append((char) 27);
                    i13 = 1;
                } else {
                    if (bArr2[charAt] != -1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        sb3.append((char) 28);
                        i13 = 2;
                    } else {
                        sb3.append((char) 29);
                        sb3.append((char) bArr[charAt]);
                    }
                }
                i14++;
                if (i14 < i11) {
                }
            }
        }
        int length = sb3.length();
        char c10 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            if (i17 % 2 != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                c10 = (char) (sb3.charAt(i17) + (c10 * 30));
                sb2.append(c10);
            } else {
                c10 = sb3.charAt(i17);
            }
        }
        if (length % 2 != 0) {
            sb2.append((char) ((c10 * 30) + 29));
        }
        return i13;
    }

    public static boolean d(char c10) {
        if (c10 != ' ') {
            if (c10 < 'a' || c10 > 'z') {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean e(char c10) {
        if (c10 != ' ') {
            if (c10 < 'A' || c10 > 'Z') {
                return false;
            }
            return true;
        }
        return true;
    }
}
