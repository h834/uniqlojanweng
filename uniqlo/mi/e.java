package mi;

import com.google.zxing.FormatException;
import java.math.BigInteger;

/* compiled from: DecodedBitStreamParser.java */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f23217a = ";<>@[\\]_`~!\r\t,:\n-.$/\"|*()?{}'".toCharArray();

    /* renamed from: b, reason: collision with root package name */
    public static final char[] f23218b = "0123456789&\r\t,:#-.$/+%*=^".toCharArray();

    /* renamed from: c, reason: collision with root package name */
    public static final BigInteger[] f23219c;

    /* compiled from: DecodedBitStreamParser.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23220a;

        static {
            int[] iArr = new int[b.values().length];
            f23220a = iArr;
            try {
                iArr[b.ALPHA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23220a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23220a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f23220a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f23220a[b.ALPHA_SHIFT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f23220a[b.PUNCT_SHIFT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: DecodedBitStreamParser.java */
    /* loaded from: classes2.dex */
    public enum b {
        ALPHA,
        LOWER,
        MIXED,
        PUNCT,
        ALPHA_SHIFT,
        PUNCT_SHIFT
    }

    static {
        BigInteger[] bigIntegerArr = new BigInteger[16];
        f23219c = bigIntegerArr;
        bigIntegerArr[0] = BigInteger.ONE;
        BigInteger valueOf = BigInteger.valueOf(900L);
        bigIntegerArr[1] = valueOf;
        int i10 = 2;
        while (true) {
            BigInteger[] bigIntegerArr2 = f23219c;
            if (i10 < bigIntegerArr2.length) {
                bigIntegerArr2[i10] = bigIntegerArr2[i10 - 1].multiply(valueOf);
                i10++;
            } else {
                return;
            }
        }
    }

    public static String a(int[] iArr, int i10) {
        BigInteger bigInteger = BigInteger.ZERO;
        for (int i11 = 0; i11 < i10; i11++) {
            bigInteger = bigInteger.add(f23219c[(i10 - i11) - 1].multiply(BigInteger.valueOf(iArr[i11])));
        }
        String bigInteger2 = bigInteger.toString();
        if (bigInteger2.charAt(0) == '1') {
            return bigInteger2.substring(1);
        }
        throw FormatException.a();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x0028. Please report as an issue. */
    public static int b(int[] iArr, int i10, StringBuilder sb2) {
        int[] iArr2 = new int[15];
        boolean z10 = false;
        int i11 = 0;
        while (true) {
            int i12 = iArr[0];
            if (i10 < i12 && !z10) {
                int i13 = i10 + 1;
                int i14 = iArr[i10];
                if (i13 == i12) {
                    z10 = true;
                }
                if (i14 < 900) {
                    iArr2[i11] = i14;
                    i11++;
                } else {
                    if (i14 != 900 && i14 != 901 && i14 != 928) {
                        switch (i14) {
                        }
                    }
                    i13--;
                    z10 = true;
                }
                if ((i11 % 15 == 0 || i14 == 902 || z10) && i11 > 0) {
                    sb2.append(a(iArr2, i11));
                    i11 = 0;
                }
                i10 = i13;
            }
        }
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x0035. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0038. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x0069. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:67:0x00be. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:79:0x00e0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:89:0x0101. Please report as an issue. */
    public static int c(int[] iArr, int i10, StringBuilder sb2) {
        b bVar;
        b bVar2;
        int i11;
        int i12 = (iArr[0] - i10) << 1;
        int[] iArr2 = new int[i12];
        int[] iArr3 = new int[i12];
        int i13 = i10;
        boolean z10 = false;
        int i14 = 0;
        while (i13 < iArr[0] && !z10) {
            int i15 = i13 + 1;
            int i16 = iArr[i13];
            if (i16 < 900) {
                iArr2[i14] = i16 / 30;
                iArr2[i14 + 1] = i16 % 30;
                i14 += 2;
            } else if (i16 != 913) {
                if (i16 != 928) {
                    switch (i16) {
                        case 900:
                            iArr2[i14] = 900;
                            i14++;
                            break;
                        case 901:
                        case 902:
                            break;
                        default:
                            switch (i16) {
                            }
                    }
                }
                i13 = i15 - 1;
                z10 = true;
            } else {
                iArr2[i14] = 913;
                i13 = i15 + 1;
                iArr3[i14] = iArr[i15];
                i14++;
            }
            i13 = i15;
        }
        b bVar3 = b.ALPHA;
        b bVar4 = bVar3;
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = iArr2[i17];
            int i19 = a.f23220a[bVar3.ordinal()];
            char[] cArr = f23217a;
            char c10 = ' ';
            switch (i19) {
                case 1:
                    if (i18 < 26) {
                        i11 = i18 + 65;
                        c10 = (char) i11;
                        break;
                    } else {
                        if (i18 != 900) {
                            if (i18 != 913) {
                                switch (i18) {
                                    case 27:
                                        bVar = b.LOWER;
                                        bVar3 = bVar;
                                        break;
                                    case 28:
                                        bVar = b.MIXED;
                                        bVar3 = bVar;
                                        break;
                                    case 29:
                                        bVar2 = b.PUNCT_SHIFT;
                                        bVar4 = bVar3;
                                        c10 = 0;
                                        bVar3 = bVar2;
                                        break;
                                }
                            } else {
                                sb2.append((char) iArr3[i17]);
                            }
                        } else {
                            bVar3 = b.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                    break;
                case 2:
                    if (i18 < 26) {
                        i11 = i18 + 97;
                        c10 = (char) i11;
                        break;
                    } else {
                        if (i18 != 900) {
                            if (i18 != 913) {
                                switch (i18) {
                                    case 27:
                                        bVar2 = b.ALPHA_SHIFT;
                                        bVar4 = bVar3;
                                        c10 = 0;
                                        bVar3 = bVar2;
                                        break;
                                    case 28:
                                        bVar = b.MIXED;
                                        bVar3 = bVar;
                                        break;
                                    case 29:
                                        bVar2 = b.PUNCT_SHIFT;
                                        bVar4 = bVar3;
                                        c10 = 0;
                                        bVar3 = bVar2;
                                        break;
                                }
                            } else {
                                sb2.append((char) iArr3[i17]);
                            }
                        } else {
                            bVar3 = b.ALPHA;
                        }
                        c10 = 0;
                        break;
                    }
                    break;
                case 3:
                    if (i18 < 25) {
                        c10 = f23218b[i18];
                        break;
                    } else {
                        if (i18 != 900) {
                            if (i18 != 913) {
                                switch (i18) {
                                    case 25:
                                        bVar = b.PUNCT;
                                        bVar3 = bVar;
                                        break;
                                    case 27:
                                        bVar = b.LOWER;
                                        bVar3 = bVar;
                                        break;
                                    case 29:
                                        bVar2 = b.PUNCT_SHIFT;
                                        bVar4 = bVar3;
                                        c10 = 0;
                                        bVar3 = bVar2;
                                        break;
                                }
                            } else {
                                sb2.append((char) iArr3[i17]);
                            }
                            c10 = 0;
                            break;
                        }
                        bVar = b.ALPHA;
                        bVar3 = bVar;
                        c10 = 0;
                    }
                    break;
                case 4:
                    if (i18 < 29) {
                        c10 = cArr[i18];
                        break;
                    } else if (i18 != 29 && i18 != 900) {
                        if (i18 == 913) {
                            sb2.append((char) iArr3[i17]);
                        }
                        c10 = 0;
                    } else {
                        bVar = b.ALPHA;
                        bVar3 = bVar;
                        c10 = 0;
                        break;
                    }
                case 5:
                    if (i18 < 26) {
                        c10 = (char) (i18 + 65);
                    } else if (i18 != 26) {
                        if (i18 != 900) {
                            bVar = bVar4;
                        } else {
                            bVar = b.ALPHA;
                        }
                        bVar3 = bVar;
                        c10 = 0;
                        break;
                    }
                    bVar3 = bVar4;
                    break;
                case 6:
                    if (i18 < 29) {
                        c10 = cArr[i18];
                        bVar3 = bVar4;
                        break;
                    } else if (i18 != 29 && i18 != 900) {
                        if (i18 == 913) {
                            sb2.append((char) iArr3[i17]);
                        }
                        bVar3 = bVar4;
                        c10 = 0;
                    } else {
                        bVar = b.ALPHA;
                        bVar3 = bVar;
                        c10 = 0;
                        break;
                    }
                default:
                    c10 = 0;
                    break;
            }
            if (c10 != 0) {
                sb2.append(c10);
            }
        }
        return i13;
    }
}
