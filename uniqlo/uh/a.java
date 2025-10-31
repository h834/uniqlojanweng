package uh;

import com.google.zxing.FormatException;
import com.google.zxing.ReaderException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import java.util.Arrays;
import l2.m;
import zh.e;

/* compiled from: Decoder.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f32592b = {"CTRL_PS", " ", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "CTRL_LL", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f32593c = {"CTRL_PS", " ", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "CTRL_US", "CTRL_ML", "CTRL_DL", "CTRL_BS"};

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f32594d = {"CTRL_PS", " ", "\u0001", "\u0002", "\u0003", "\u0004", "\u0005", "\u0006", "\u0007", "\b", "\t", "\n", "\u000b", "\f", "\r", "\u001b", "\u001c", "\u001d", "\u001e", "\u001f", "@", "\\", "^", "_", "`", "|", "~", "\u007f", "CTRL_LL", "CTRL_UL", "CTRL_PL", "CTRL_BS"};

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f32595e = {"", "\r", "\r\n", ". ", ", ", ": ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-", ".", "/", ":", ";", "<", "=", ">", "?", "[", "]", "{", "}", "CTRL_UL"};

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f32596f = {"CTRL_PS", " ", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ",", ".", "CTRL_UL", "CTRL_US"};

    /* renamed from: a, reason: collision with root package name */
    public th.a f32597a;

    /* compiled from: Decoder.java */
    /* renamed from: uh.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C0457a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32598a;

        static {
            int[] iArr = new int[b.values().length];
            f32598a = iArr;
            try {
                iArr[b.UPPER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f32598a[b.LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f32598a[b.MIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f32598a[b.PUNCT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f32598a[b.DIGIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: Decoder.java */
    /* loaded from: classes2.dex */
    public enum b {
        UPPER,
        LOWER,
        MIXED,
        DIGIT,
        PUNCT,
        BINARY
    }

    public static int b(boolean[] zArr, int i10, int i11) {
        int i12 = 0;
        for (int i13 = i10; i13 < i10 + i11; i13++) {
            i12 <<= 1;
            if (zArr[i13]) {
                i12 |= 1;
            }
        }
        return i12;
    }

    public final e a(th.a aVar) {
        int i10;
        int i11;
        int i12;
        bi.a aVar2;
        int i13;
        String str;
        int b9;
        boolean z10;
        boolean z11;
        this.f32597a = aVar;
        zh.b bVar = (zh.b) aVar.f37225b;
        boolean z12 = aVar.f31699d;
        if (z12) {
            i10 = 11;
        } else {
            i10 = 14;
        }
        int i14 = aVar.f31701f;
        int i15 = i10 + (i14 << 2);
        int[] iArr = new int[i15];
        if (z12) {
            i11 = 88;
        } else {
            i11 = 112;
        }
        int i16 = (i11 + (i14 << 4)) * i14;
        boolean[] zArr = new boolean[i16];
        int i17 = 2;
        if (z12) {
            for (int i18 = 0; i18 < i15; i18++) {
                iArr[i18] = i18;
            }
        } else {
            int i19 = i15 / 2;
            int i20 = ((((i19 - 1) / 15) * 2) + (i15 + 1)) / 2;
            for (int i21 = 0; i21 < i19; i21++) {
                iArr[(i19 - i21) - 1] = (i20 - r12) - 1;
                iArr[i19 + i21] = (i21 / 15) + i21 + i20 + 1;
            }
        }
        int i22 = 0;
        int i23 = 0;
        while (true) {
            i12 = 12;
            if (i22 >= i14) {
                break;
            }
            int i24 = (i14 - i22) << i17;
            if (z12) {
                i12 = 9;
            }
            int i25 = i24 + i12;
            int i26 = i22 << 1;
            int i27 = (i15 - 1) - i26;
            int i28 = 0;
            while (i28 < i25) {
                int i29 = i28 << 1;
                int i30 = i14;
                int i31 = 0;
                while (i31 < i17) {
                    int i32 = i26 + i31;
                    int i33 = i26 + i28;
                    int i34 = i15;
                    zArr[i23 + i29 + i31] = bVar.c(iArr[i32], iArr[i33]);
                    int i35 = i27 - i31;
                    zArr[(i25 * 2) + i23 + i29 + i31] = bVar.c(iArr[i33], iArr[i35]);
                    int i36 = iArr[i35];
                    int i37 = i27 - i28;
                    zArr[(i25 * 4) + i23 + i29 + i31] = bVar.c(i36, iArr[i37]);
                    zArr[(i25 * 6) + i23 + i29 + i31] = bVar.c(iArr[i37], iArr[i32]);
                    i31++;
                    i17 = 2;
                    i15 = i34;
                    z12 = z12;
                    i26 = i26;
                }
                i28++;
                i17 = 2;
                i14 = i30;
            }
            i23 += i25 << 3;
            i22++;
            i17 = 2;
            i14 = i14;
        }
        th.a aVar3 = this.f32597a;
        int i38 = aVar3.f31701f;
        if (i38 <= 2) {
            aVar2 = bi.a.f6813j;
            i12 = 6;
        } else if (i38 <= 8) {
            aVar2 = bi.a.f6817n;
            i12 = 8;
        } else if (i38 <= 22) {
            aVar2 = bi.a.f6812i;
            i12 = 10;
        } else {
            aVar2 = bi.a.h;
        }
        int i39 = i16 / i12;
        int i40 = aVar3.f31700e;
        if (i39 >= i40) {
            int i41 = i16 % i12;
            int[] iArr2 = new int[i39];
            int i42 = 0;
            while (i42 < i39) {
                iArr2[i42] = b(zArr, i41, i12);
                i42++;
                i41 += i12;
            }
            try {
                new m(aVar2).a(iArr2, i39 - i40);
                int i43 = 1;
                int i44 = (1 << i12) - 1;
                int i45 = 0;
                int i46 = 0;
                while (i45 < i40) {
                    int i47 = iArr2[i45];
                    if (i47 != 0 && i47 != i44) {
                        if (i47 == i43 || i47 == i44 - 1) {
                            i46++;
                        }
                        i45++;
                        i43 = 1;
                    } else {
                        throw FormatException.a();
                    }
                }
                int i48 = (i40 * i12) - i46;
                boolean[] zArr2 = new boolean[i48];
                int i49 = 0;
                for (int i50 = 0; i50 < i40; i50++) {
                    int i51 = iArr2[i50];
                    int i52 = 1;
                    if (i51 != 1 && i51 != i44 - 1) {
                        int i53 = i12 - 1;
                        while (i53 >= 0) {
                            int i54 = i49 + 1;
                            if (((i52 << i53) & i51) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            zArr2[i49] = z11;
                            i53--;
                            i52 = 1;
                            i49 = i54;
                        }
                    } else {
                        int i55 = (i49 + i12) - 1;
                        if (i51 > 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        Arrays.fill(zArr2, i49, i55, z10);
                        i49 = (i12 - 1) + i49;
                    }
                }
                int i56 = (i48 + 7) / 8;
                byte[] bArr = new byte[i56];
                for (int i57 = 0; i57 < i56; i57++) {
                    int i58 = i57 << 3;
                    int i59 = i48 - i58;
                    if (i59 >= 8) {
                        b9 = b(zArr2, i58, 8);
                    } else {
                        b9 = b(zArr2, i58, i59) << (8 - i59);
                    }
                    bArr[i57] = (byte) b9;
                }
                b bVar2 = b.UPPER;
                StringBuilder sb2 = new StringBuilder(20);
                int i60 = 0;
                int i61 = 8;
                b bVar3 = bVar2;
                while (i60 < i48) {
                    b bVar4 = b.BINARY;
                    if (bVar2 == bVar4) {
                        if (i48 - i60 < 5) {
                            break;
                        }
                        int b10 = b(zArr2, i60, 5);
                        i60 += 5;
                        if (b10 == 0) {
                            if (i48 - i60 < 11) {
                                break;
                            }
                            b10 = b(zArr2, i60, 11) + 31;
                            i60 += 11;
                        }
                        int i62 = 0;
                        while (true) {
                            if (i62 >= b10) {
                                break;
                            }
                            if (i48 - i60 < i61) {
                                i60 = i48;
                                break;
                            }
                            sb2.append((char) b(zArr2, i60, i61));
                            i60 += 8;
                            i62++;
                        }
                        bVar2 = bVar3;
                    } else {
                        b bVar5 = b.DIGIT;
                        if (bVar2 == bVar5) {
                            i13 = 4;
                        } else {
                            i13 = 5;
                        }
                        if (i48 - i60 < i13) {
                            break;
                        }
                        int b11 = b(zArr2, i60, i13);
                        i60 += i13;
                        int i63 = C0457a.f32598a[bVar2.ordinal()];
                        if (i63 != 1) {
                            if (i63 != 2) {
                                if (i63 != 3) {
                                    if (i63 != 4) {
                                        if (i63 == 5) {
                                            str = f32596f[b11];
                                        } else {
                                            throw new IllegalStateException("Bad table");
                                        }
                                    } else {
                                        str = f32595e[b11];
                                    }
                                } else {
                                    str = f32594d[b11];
                                }
                            } else {
                                str = f32593c[b11];
                            }
                        } else {
                            str = f32592b[b11];
                        }
                        if (str.startsWith("CTRL_")) {
                            char charAt = str.charAt(5);
                            if (charAt != 'B') {
                                if (charAt != 'D') {
                                    if (charAt != 'P') {
                                        if (charAt != 'L') {
                                            if (charAt != 'M') {
                                                bVar3 = b.UPPER;
                                            } else {
                                                bVar3 = b.MIXED;
                                            }
                                        } else {
                                            bVar3 = b.LOWER;
                                        }
                                    } else {
                                        bVar3 = b.PUNCT;
                                    }
                                } else {
                                    bVar3 = bVar5;
                                }
                            } else {
                                bVar3 = bVar4;
                            }
                            if (str.charAt(6) != 'L') {
                                i61 = 8;
                                b bVar6 = bVar3;
                                bVar3 = bVar2;
                                bVar2 = bVar6;
                            }
                        } else {
                            sb2.append(str);
                        }
                        i61 = 8;
                        bVar2 = bVar3;
                    }
                }
                return new e(bArr, sb2.toString(), null, null);
            } catch (ReedSolomonException e10) {
                FormatException formatException = FormatException.f10501c;
                if (ReaderException.f10503a) {
                    throw new FormatException(e10);
                }
                throw FormatException.f10501c;
            }
        }
        throw FormatException.a();
    }
}
