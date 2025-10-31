package ri;

import com.google.zxing.FormatException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: DecodedBitStreamParser.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f29696a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    /* compiled from: DecodedBitStreamParser.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29697a;

        static {
            int[] iArr = new int[g.values().length];
            f29697a = iArr;
            try {
                iArr[g.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29697a[g.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29697a[g.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29697a[g.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29697a[g.TERMINATOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29697a[g.FNC1_FIRST_POSITION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29697a[g.FNC1_SECOND_POSITION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29697a[g.STRUCTURED_APPEND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29697a[g.ECI.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29697a[g.HANZI.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static void a(zh.c cVar, StringBuilder sb2, int i10, boolean z10) {
        while (i10 > 1) {
            if (cVar.a() >= 11) {
                int b9 = cVar.b(11);
                sb2.append(f(b9 / 45));
                sb2.append(f(b9 % 45));
                i10 -= 2;
            } else {
                throw FormatException.a();
            }
        }
        if (i10 == 1) {
            if (cVar.a() >= 6) {
                sb2.append(f(cVar.b(6)));
            } else {
                throw FormatException.a();
            }
        }
        if (z10) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i11 = length + 1;
                        if (sb2.charAt(i11) == '%') {
                            sb2.deleteCharAt(i11);
                        }
                    }
                    sb2.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0143, code lost:
    
        if (r1 == 2) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0147, code lost:
    
        if ((r17 * 10) >= r23) goto L130;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void b(zh.c cVar, StringBuilder sb2, int i10, zh.d dVar, ArrayList arrayList, Map map) {
        byte[] bArr;
        String name;
        boolean z10;
        boolean z11;
        byte[] bArr2;
        if ((i10 << 3) <= cVar.a()) {
            byte[] bArr3 = new byte[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                bArr3[i12] = (byte) cVar.b(8);
            }
            if (dVar == null) {
                String str = zh.h.f38410a;
                if (map != null) {
                    sh.b bVar = sh.b.CHARACTER_SET;
                    if (map.containsKey(bVar)) {
                        name = map.get(bVar).toString();
                        bArr = bArr3;
                    }
                }
                boolean z12 = true;
                if (i10 > 3 && bArr3[0] == -17 && bArr3[1] == -69 && bArr3[2] == -65) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                int i20 = 0;
                int i21 = 0;
                int i22 = 0;
                int i23 = 0;
                boolean z13 = true;
                boolean z14 = true;
                while (i14 < i10 && (z12 || z13 || z14)) {
                    int i24 = bArr3[i14] & 255;
                    if (z14) {
                        if (i15 > 0) {
                            bArr2 = bArr3;
                            if ((i24 & 128) != 0) {
                                i15--;
                            }
                            z14 = false;
                        } else {
                            bArr2 = bArr3;
                            if ((i24 & 128) != 0) {
                                if ((i24 & 64) != 0) {
                                    i15++;
                                    if ((i24 & 32) == 0) {
                                        i17++;
                                    } else {
                                        i15++;
                                        if ((i24 & 16) == 0) {
                                            i18++;
                                        } else {
                                            i15++;
                                            if ((i24 & 8) == 0) {
                                                i19++;
                                            }
                                        }
                                    }
                                }
                                z14 = false;
                            }
                        }
                    } else {
                        bArr2 = bArr3;
                    }
                    if (z12) {
                        if (i24 > 127 && i24 < 160) {
                            z12 = false;
                        } else if (i24 > 159 && (i24 < 192 || i24 == 215 || i24 == 247)) {
                            i21++;
                        }
                    }
                    if (z13) {
                        if (i16 > 0) {
                            if (i24 >= 64 && i24 != 127 && i24 <= 252) {
                                i16--;
                            }
                            z13 = false;
                        } else {
                            if (i24 != 128 && i24 != 160 && i24 <= 239) {
                                if (i24 > 160 && i24 < 224) {
                                    i13++;
                                    int i25 = i23 + 1;
                                    if (i25 > i20) {
                                        i20 = i25;
                                    }
                                    i23 = i25;
                                    i22 = 0;
                                } else {
                                    if (i24 > 127) {
                                        i16++;
                                        int i26 = i22 + 1;
                                        if (i26 > i11) {
                                            i11 = i26;
                                            i22 = i11;
                                        } else {
                                            i22 = i26;
                                        }
                                    } else {
                                        i22 = 0;
                                    }
                                    i23 = 0;
                                }
                            }
                            z13 = false;
                        }
                    }
                    i14++;
                    bArr3 = bArr2;
                }
                bArr = bArr3;
                if (z14 && i15 > 0) {
                    z14 = false;
                }
                if (z13 && i16 > 0) {
                    z11 = false;
                } else {
                    z11 = z13;
                }
                if (!z14 || (!z10 && i17 + i18 + i19 <= 0)) {
                    if (!z11 || (!zh.h.f38411b && i20 < 3 && i11 < 3)) {
                        if (z12 && z11) {
                            if (i20 == 2) {
                            }
                        } else {
                            if (!z12) {
                                if (!z11) {
                                    if (!z14) {
                                        name = zh.h.f38410a;
                                    }
                                }
                            }
                            name = "ISO8859_1";
                        }
                    }
                    name = "SJIS";
                }
                name = "UTF8";
            } else {
                bArr = bArr3;
                name = dVar.name();
            }
            try {
                byte[] bArr4 = bArr;
                sb2.append(new String(bArr4, name));
                arrayList.add(bArr4);
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.a();
            }
        }
        throw FormatException.a();
    }

    public static void c(zh.c cVar, StringBuilder sb2, int i10) {
        int i11;
        if (i10 * 13 <= cVar.a()) {
            byte[] bArr = new byte[i10 * 2];
            int i12 = 0;
            while (i10 > 0) {
                int b9 = cVar.b(13);
                int i13 = (b9 % 96) | ((b9 / 96) << 8);
                if (i13 < 2560) {
                    i11 = 41377;
                } else {
                    i11 = 42657;
                }
                int i14 = i13 + i11;
                bArr[i12] = (byte) (i14 >> 8);
                bArr[i12 + 1] = (byte) i14;
                i12 += 2;
                i10--;
            }
            try {
                sb2.append(new String(bArr, "GB2312"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.a();
            }
        }
        throw FormatException.a();
    }

    public static void d(zh.c cVar, StringBuilder sb2, int i10) {
        int i11;
        if (i10 * 13 <= cVar.a()) {
            byte[] bArr = new byte[i10 * 2];
            int i12 = 0;
            while (i10 > 0) {
                int b9 = cVar.b(13);
                int i13 = (b9 % 192) | ((b9 / 192) << 8);
                if (i13 < 7936) {
                    i11 = 33088;
                } else {
                    i11 = 49472;
                }
                int i14 = i13 + i11;
                bArr[i12] = (byte) (i14 >> 8);
                bArr[i12 + 1] = (byte) i14;
                i12 += 2;
                i10--;
            }
            try {
                sb2.append(new String(bArr, "SJIS"));
                return;
            } catch (UnsupportedEncodingException unused) {
                throw FormatException.a();
            }
        }
        throw FormatException.a();
    }

    public static void e(zh.c cVar, StringBuilder sb2, int i10) {
        while (i10 >= 3) {
            if (cVar.a() >= 10) {
                int b9 = cVar.b(10);
                if (b9 < 1000) {
                    sb2.append(f(b9 / 100));
                    sb2.append(f((b9 / 10) % 10));
                    sb2.append(f(b9 % 10));
                    i10 -= 3;
                } else {
                    throw FormatException.a();
                }
            } else {
                throw FormatException.a();
            }
        }
        if (i10 == 2) {
            if (cVar.a() >= 7) {
                int b10 = cVar.b(7);
                if (b10 < 100) {
                    sb2.append(f(b10 / 10));
                    sb2.append(f(b10 % 10));
                    return;
                }
                throw FormatException.a();
            }
            throw FormatException.a();
        }
        if (i10 == 1) {
            if (cVar.a() >= 4) {
                int b11 = cVar.b(4);
                if (b11 < 10) {
                    sb2.append(f(b11));
                    return;
                }
                throw FormatException.a();
            }
            throw FormatException.a();
        }
    }

    public static char f(int i10) {
        char[] cArr = f29696a;
        if (i10 < cArr.length) {
            return cArr[i10];
        }
        throw FormatException.a();
    }
}
