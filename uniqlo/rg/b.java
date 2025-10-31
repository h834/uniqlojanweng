package rg;

import a0.f;
import ac.g;
import aj.t;
import b3.b0;
import com.google.zxing.WriterException;
import com.uniqlo.ja.catalogue.screen.storelist.StoreListUseCaseImpl;
import ei.c;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.text.DecimalFormat;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import pi.c;
import sh.o;
import wq.p;
import yq.j;
import yq.k;
import zh.d;

/* compiled from: LogWrapper.java */
/* loaded from: classes2.dex */
public final class b implements j, dagger.android.a, yq.b, o, ei.b, k {

    /* renamed from: a, reason: collision with root package name */
    public static b f29679a;

    /* renamed from: b, reason: collision with root package name */
    public static final b f29680b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f29681c = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    /* renamed from: d, reason: collision with root package name */
    public static final b f29682d = new b();

    /* renamed from: e, reason: collision with root package name */
    public static final b f29683e = new b();

    public static zh.b b(int i10, byte[][] bArr) {
        int i11 = i10 * 2;
        int length = bArr[0].length + i11;
        int length2 = bArr.length + i11;
        zh.b bVar = new zh.b(length, length2);
        int[] iArr = bVar.f38387d;
        int length3 = iArr.length;
        for (int i12 = 0; i12 < length3; i12++) {
            iArr[i12] = 0;
        }
        int i13 = (length2 - i10) - 1;
        int i14 = 0;
        while (i14 < bArr.length) {
            byte[] bArr2 = bArr[i14];
            for (int i15 = 0; i15 < bArr[0].length; i15++) {
                if (bArr2[i15] == 1) {
                    bVar.g(i15 + i10, i13);
                }
            }
            i14++;
            i13--;
        }
        return bVar;
    }

    public static String c(StringBuilder sb2) {
        char c10;
        char c11;
        int length = sb2.length();
        if (length != 0) {
            char c12 = 0;
            char charAt = sb2.charAt(0);
            if (length >= 2) {
                c10 = sb2.charAt(1);
            } else {
                c10 = 0;
            }
            if (length >= 3) {
                c11 = sb2.charAt(2);
            } else {
                c11 = 0;
            }
            if (length >= 4) {
                c12 = sb2.charAt(3);
            }
            int i10 = (charAt << 18) + (c10 << '\f') + (c11 << 6) + c12;
            char c13 = (char) ((i10 >> 16) & 255);
            char c14 = (char) ((i10 >> 8) & 255);
            char c15 = (char) (i10 & 255);
            StringBuilder sb3 = new StringBuilder(3);
            sb3.append(c13);
            if (length >= 2) {
                sb3.append(c14);
            }
            if (length >= 3) {
                sb3.append(c15);
            }
            return sb3.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }

    public static int d(byte[] bArr, byte[] bArr2) {
        int i10;
        if (bArr2.length != 0) {
            int i11 = 0;
            for (int i12 = 0; i12 < bArr2.length; i12++) {
                int i13 = bArr2[i12] - 1;
                if (((1 << (5 - (i13 % 6))) & bArr[i13 / 6]) == 0) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
                i11 += i10 << ((bArr2.length - i12) - 1);
            }
            return i11;
        }
        throw new IllegalArgumentException();
    }

    public static String g(byte[] bArr, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = i10;
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        while (i12 < i10 + i11) {
            char charAt = f29681c[i14].charAt(bArr[i12]);
            switch (charAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i15 = i14;
                    i14 = charAt - 65520;
                    i13 = 1;
                    break;
                case 65525:
                    i13 = 2;
                    break;
                case 65526:
                    i13 = 3;
                    break;
                case 65527:
                    i13 = -1;
                    i14 = i15;
                    break;
                case 65528:
                    i13 = -1;
                    i14 = 1;
                    break;
                case 65529:
                    i13 = -1;
                    break;
                case 65530:
                default:
                    sb2.append(charAt);
                    break;
                case 65531:
                    int i16 = i12 + 1;
                    int i17 = bArr[i16] << 24;
                    int i18 = i16 + 1;
                    int i19 = i17 + (bArr[i18] << 18);
                    int i20 = i18 + 1;
                    int i21 = i19 + (bArr[i20] << 12);
                    int i22 = i20 + 1;
                    int i23 = i21 + (bArr[i22] << 6);
                    i12 = i22 + 1;
                    sb2.append(new DecimalFormat("000000000").format(i23 + bArr[i12]));
                    break;
            }
            i15 = i14;
            i14 = 0;
            int i24 = i13 - 1;
            if (i13 == 0) {
                i14 = i15;
            }
            i12++;
            i13 = i24;
        }
        while (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == 65532) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static byte[][] h(byte[][] bArr) {
        byte[][] bArr2 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, bArr[0].length, bArr.length);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            int length = (bArr.length - i10) - 1;
            for (int i11 = 0; i11 < bArr[0].length; i11++) {
                bArr2[i11][length] = bArr[i10][i11];
            }
        }
        return bArr2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0051, code lost:
    
        ac.g.r(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0054, code lost:
    
        throw null;
     */
    @Override // ei.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(c cVar) {
        String str;
        StringBuilder sb2;
        boolean z10;
        StringBuilder sb3 = new StringBuilder();
        while (true) {
            boolean c10 = cVar.c();
            str = cVar.f12969a;
            sb2 = cVar.f12973e;
            z10 = true;
            if (!c10) {
                break;
            }
            char b9 = cVar.b();
            if (b9 >= ' ' && b9 <= '?') {
                sb3.append(b9);
            } else if (b9 < '@' || b9 > '^') {
                break;
            } else {
                sb3.append((char) (b9 - '@'));
            }
            cVar.f12974f++;
            if (sb3.length() >= 4) {
                sb2.append(c(sb3));
                sb3.delete(0, 4);
                if (g.v(str, cVar.f12974f, 4) != 4) {
                    cVar.f12975g = 0;
                    break;
                }
            }
        }
        sb3.append((char) 31);
        try {
            int length = sb3.length();
            if (length != 0) {
                if (length == 1) {
                    cVar.d(cVar.a());
                    int a10 = cVar.h.f12983b - cVar.a();
                    int length2 = (str.length() - cVar.f12976i) - cVar.f12974f;
                    if (length2 > a10) {
                        cVar.d(cVar.a() + 1);
                        a10 = cVar.h.f12983b - cVar.a();
                    }
                    if (length2 <= a10 && a10 <= 2) {
                        return;
                    }
                }
                if (length <= 4) {
                    int i10 = length - 1;
                    String c11 = c(sb3);
                    if (!(!cVar.c()) || i10 > 2) {
                        z10 = false;
                    }
                    if (i10 <= 2) {
                        cVar.d(cVar.a() + i10);
                        if (cVar.h.f12983b - cVar.a() >= 3) {
                            cVar.d(cVar.a() + c11.length());
                            z10 = false;
                        }
                    }
                    if (z10) {
                        cVar.h = null;
                        cVar.f12974f -= i10;
                    } else {
                        sb2.append(c11);
                    }
                    return;
                }
                throw new IllegalStateException("Count must not exceed 4");
            }
        } finally {
            cVar.f12975g = 0;
        }
    }

    @Override // yq.b
    public Object apply(Object obj, Object obj2) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        jk.c couponsData = (jk.c) obj2;
        Intrinsics.checkNotNullParameter(couponsData, "couponsData");
        return new Pair(Boolean.valueOf(booleanValue), couponsData);
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0450 A[LOOP:13: B:223:0x044e->B:224:0x0450, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04fa  */
    @Override // sh.o
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zh.b e(String str, sh.a aVar, int i10, int i11, HashMap hashMap) {
        Charset charset;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        d characterSetECIByName;
        boolean z11;
        int i18;
        int i19;
        int i20;
        char c10;
        int i21;
        int i22;
        boolean z12;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int[][] iArr;
        int i28;
        boolean z13;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        if (aVar == sh.a.PDF_417) {
            pi.a aVar2 = pi.a.AUTO;
            if (hashMap != null) {
                sh.d dVar = sh.d.PDF417_COMPACT;
                z10 = hashMap.containsKey(dVar) ? Boolean.parseBoolean(hashMap.get(dVar).toString()) : false;
                sh.d dVar2 = sh.d.PDF417_COMPACTION;
                if (hashMap.containsKey(dVar2)) {
                    aVar2 = pi.a.valueOf(hashMap.get(dVar2).toString());
                }
                sh.d dVar3 = sh.d.PDF417_DIMENSIONS;
                if (hashMap.containsKey(dVar3)) {
                    ((pi.b) hashMap.get(dVar3)).getClass();
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    i15 = 0;
                } else {
                    i12 = 2;
                    i13 = 30;
                    i14 = 2;
                    i15 = 30;
                }
                sh.d dVar4 = sh.d.MARGIN;
                i16 = hashMap.containsKey(dVar4) ? Integer.parseInt(hashMap.get(dVar4).toString()) : 30;
                sh.d dVar5 = sh.d.ERROR_CORRECTION;
                i17 = hashMap.containsKey(dVar5) ? Integer.parseInt(hashMap.get(dVar5).toString()) : 2;
                sh.d dVar6 = sh.d.CHARACTER_SET;
                charset = hashMap.containsKey(dVar6) ? Charset.forName(hashMap.get(dVar6).toString()) : null;
            } else {
                charset = null;
                z10 = false;
                i12 = 2;
                i13 = 30;
                i14 = 2;
                i15 = 30;
                i16 = 30;
                i17 = 2;
            }
            if (i17 >= 0 && i17 <= 8) {
                int i35 = 1 << (i17 + 1);
                byte[] bArr = pi.c.f27519a;
                StringBuilder sb2 = new StringBuilder(str.length());
                Charset charset2 = pi.c.f27523e;
                if (charset == null) {
                    charset = charset2;
                } else if (!charset2.equals(charset) && (characterSetECIByName = d.getCharacterSetECIByName(charset.name())) != null) {
                    int value = characterSetECIByName.getValue();
                    if (value >= 0 && value < 900) {
                        sb2.append((char) 927);
                        sb2.append((char) value);
                    } else if (value < 810900) {
                        sb2.append((char) 926);
                        sb2.append((char) ((value / 900) - 1));
                        sb2.append((char) (value % 900));
                    } else if (value < 811800) {
                        sb2.append((char) 925);
                        sb2.append((char) (810900 - value));
                    } else {
                        throw new WriterException("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(value)));
                    }
                }
                int length = str.length();
                int i36 = c.a.f27524a[aVar2.ordinal()];
                if (i36 == 1) {
                    z11 = z10;
                    i18 = i12;
                    i19 = i16;
                    i20 = i17;
                    pi.c.c(str, 0, length, sb2, 0);
                } else if (i36 == 2) {
                    z11 = z10;
                    i18 = i12;
                    i19 = i16;
                    i20 = i17;
                    byte[] bytes = str.getBytes(charset);
                    pi.c.a(bytes, bytes.length, 1, sb2);
                } else if (i36 != 3) {
                    int i37 = 0;
                    int i38 = 0;
                    loop0: while (true) {
                        int i39 = 0;
                        while (i37 < length) {
                            i28 = i16;
                            int length2 = str.length();
                            if (i37 < length2) {
                                i29 = 0;
                                char c11 = '0';
                                char charAt = str.charAt(i37);
                                z13 = z10;
                                int i40 = i37;
                                while (true) {
                                    if (!(charAt >= c11 && charAt <= '9') || i40 >= length2) {
                                        break;
                                    }
                                    i29++;
                                    i40++;
                                    if (i40 < length2) {
                                        charAt = str.charAt(i40);
                                    }
                                    c11 = '0';
                                }
                            } else {
                                z13 = z10;
                                i29 = 0;
                            }
                            i30 = i29;
                            char c12 = '\r';
                            if (i30 >= 13) {
                                break;
                            }
                            int length3 = str.length();
                            int i41 = i37;
                            while (true) {
                                if (i41 >= length3) {
                                    i31 = i12;
                                    i32 = i17;
                                    break;
                                }
                                i31 = i12;
                                int i42 = 0;
                                i32 = i17;
                                char charAt2 = str.charAt(i41);
                                while (i42 < c12) {
                                    if (!(charAt2 >= '0' && charAt2 <= '9') || i41 >= length3) {
                                        c12 = '\r';
                                        break;
                                    }
                                    i42++;
                                    i41++;
                                    if (i41 < length3) {
                                        charAt2 = str.charAt(i41);
                                    }
                                    c12 = '\r';
                                }
                                if (i42 >= c12) {
                                    i33 = (i41 - i37) - i42;
                                    break;
                                }
                                if (i42 <= 0) {
                                    char charAt3 = str.charAt(i41);
                                    if (!(charAt3 == '\t' || charAt3 == '\n' || charAt3 == c12 || (charAt3 >= ' ' && charAt3 <= '~'))) {
                                        break;
                                    }
                                    i41++;
                                    c12 = '\r';
                                }
                                i17 = i32;
                                i12 = i31;
                            }
                            i33 = i41 - i37;
                            if (i33 < 5 && i30 != length) {
                                CharsetEncoder newEncoder = charset.newEncoder();
                                int length4 = str.length();
                                int i43 = i37;
                                while (i43 < length4) {
                                    char charAt4 = str.charAt(i43);
                                    int i44 = 0;
                                    while (i44 < 13) {
                                        if (!(charAt4 >= '0' && charAt4 <= '9') || (i34 = i43 + (i44 = i44 + 1)) >= length4) {
                                            break;
                                        }
                                        charAt4 = str.charAt(i34);
                                    }
                                    if (i44 >= 13) {
                                        break;
                                    }
                                    char charAt5 = str.charAt(i43);
                                    if (!newEncoder.canEncode(charAt5)) {
                                        throw new WriterException("Non-encodable character detected: " + charAt5 + " (Unicode: " + ((int) charAt5) + ')');
                                    }
                                    i43++;
                                }
                                int i45 = i43 - i37;
                                if (i45 == 0) {
                                    i45 = 1;
                                }
                                int i46 = i37 + i45;
                                byte[] bytes2 = str.substring(i37, i46).getBytes(charset);
                                if (bytes2.length == 1 && i38 == 0) {
                                    pi.c.a(bytes2, 1, 0, sb2);
                                } else {
                                    pi.c.a(bytes2, bytes2.length, i38, sb2);
                                    i38 = 1;
                                    i39 = 0;
                                }
                                i16 = i28;
                                i37 = i46;
                                z10 = z13;
                                i17 = i32;
                                i12 = i31;
                            } else {
                                if (i38 != 0) {
                                    sb2.append((char) 900);
                                    i39 = 0;
                                    i38 = 0;
                                }
                                i39 = pi.c.c(str, i37, i33, sb2, i39);
                                i37 += i33;
                                i16 = i28;
                                z10 = z13;
                                i17 = i32;
                                i12 = i31;
                            }
                        }
                        z11 = z10;
                        i18 = i12;
                        i19 = i16;
                        i20 = i17;
                        sb2.append((char) 902);
                        pi.c.b(i37, i30, str, sb2);
                        i37 += i30;
                        i38 = 2;
                        i16 = i28;
                        z10 = z13;
                    }
                } else {
                    z11 = z10;
                    i18 = i12;
                    i19 = i16;
                    i20 = i17;
                    sb2.append((char) 902);
                    pi.c.b(0, length, str, sb2);
                }
                String sb3 = sb2.toString();
                int length5 = sb3.length();
                float f10 = 0.0f;
                int[] iArr2 = null;
                for (int i47 = i18; i47 <= i13; i47++) {
                    int i48 = length5 + 1 + i35;
                    int i49 = (i48 / i47) + 1;
                    if (i47 * i49 >= i48 + i47) {
                        i49--;
                    }
                    if (i49 < i14) {
                        break;
                    }
                    if (i49 <= i15) {
                        float f11 = (((i47 * 17) + 69) * 0.357f) / (i49 * 2.0f);
                        if (iArr2 == null || Math.abs(f11 - 3.0f) <= Math.abs(f10 - 3.0f)) {
                            iArr2 = new int[]{i47, i49};
                            f10 = f11;
                        }
                    }
                }
                if (iArr2 == null) {
                    int i50 = length5 + 1 + i35;
                    int i51 = (i50 / i18) + 1;
                    if (i18 * i51 >= i50 + i18) {
                        i51--;
                    }
                    if (i51 < i14) {
                        c10 = 0;
                        i21 = 1;
                        iArr2 = new int[]{i18, i14};
                        if (iArr2 == null) {
                            int i52 = iArr2[c10];
                            int i53 = iArr2[i21];
                            int i54 = (i52 * i53) - i35 > length5 + 1 ? (r6 - length5) - 1 : 0;
                            if (i35 + length5 + i21 <= 929) {
                                int i55 = length5 + i54 + i21;
                                StringBuilder sb4 = new StringBuilder(i55);
                                sb4.append((char) i55);
                                sb4.append(sb3);
                                for (int i56 = 0; i56 < i54; i56++) {
                                    sb4.append((char) 900);
                                }
                                String sb5 = sb4.toString();
                                if (i20 >= 0 && (i22 = i20) <= 8) {
                                    char[] cArr = new char[i35];
                                    int length6 = sb5.length();
                                    for (int i57 = 0; i57 < length6; i57++) {
                                        int i58 = i35 - 1;
                                        int charAt6 = (sb5.charAt(i57) + cArr[i58]) % 929;
                                        while (true) {
                                            iArr = t.f1127v;
                                            if (i58 > 0) {
                                                int i59 = i58 - 1;
                                                cArr[i58] = (char) ((cArr[i59] + (929 - ((iArr[i22][i58] * charAt6) % 929))) % 929);
                                                i58 = i59;
                                            }
                                        }
                                        cArr[0] = (char) ((929 - ((charAt6 * iArr[i22][0]) % 929)) % 929);
                                    }
                                    StringBuilder sb6 = new StringBuilder(i35);
                                    while (true) {
                                        i35--;
                                        if (i35 < 0) {
                                            break;
                                        }
                                        char c13 = cArr[i35];
                                        if (c13 != 0) {
                                            cArr[i35] = (char) (929 - c13);
                                        }
                                        sb6.append(cArr[i35]);
                                    }
                                    String sb7 = sb6.toString();
                                    b0 b0Var = new b0(i53, i52);
                                    String h = f.h(sb5, sb7);
                                    int i60 = 0;
                                    for (int i61 = 0; i61 < i53; i61++) {
                                        int i62 = i61 % 3;
                                        b0Var.f6425a++;
                                        a7.g.H(130728, 17, b0Var.d());
                                        if (i62 == 0) {
                                            i25 = (i61 / 3) * 30;
                                            i23 = ((i53 - 1) / 3) + i25;
                                            i26 = i52 - 1;
                                        } else if (i62 == 1) {
                                            i25 = (i61 / 3) * 30;
                                            int i63 = i53 - 1;
                                            i23 = (i22 * 3) + i25 + (i63 % 3);
                                            i26 = i63 / 3;
                                        } else {
                                            int i64 = (i61 / 3) * 30;
                                            i23 = (i52 - 1) + i64;
                                            i24 = (i22 * 3) + i64 + ((i53 - 1) % 3);
                                            int[][] iArr3 = a7.g.A;
                                            a7.g.H(iArr3[i62][i23], 17, b0Var.d());
                                            for (i27 = 0; i27 < i52; i27++) {
                                                a7.g.H(iArr3[i62][h.charAt(i60)], 17, b0Var.d());
                                                i60++;
                                            }
                                            if (!z11) {
                                                a7.g.H(260649, 1, b0Var.d());
                                            } else {
                                                a7.g.H(iArr3[i62][i24], 17, b0Var.d());
                                                a7.g.H(260649, 18, b0Var.d());
                                            }
                                        }
                                        i24 = i26 + i25;
                                        int[][] iArr32 = a7.g.A;
                                        a7.g.H(iArr32[i62][i23], 17, b0Var.d());
                                        while (i27 < i52) {
                                        }
                                        if (!z11) {
                                        }
                                    }
                                    byte[][] e10 = b0Var.e(1, 4);
                                    if ((i11 > i10) != (e10[0].length < e10.length)) {
                                        e10 = h(e10);
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    int min = Math.min(i10 / e10[0].length, i11 / e10.length);
                                    if (min > 1) {
                                        byte[][] e11 = b0Var.e(min, min << 2);
                                        if (z12) {
                                            e11 = h(e11);
                                        }
                                        return b(i19, e11);
                                    }
                                    return b(i19, e10);
                                }
                                throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
                            }
                            throw new WriterException("Encoded message contains too many code words, message too big (" + str.length() + " bytes)");
                        }
                        throw new WriterException("Unable to fit message in columns");
                    }
                }
                c10 = 0;
                i21 = 1;
                if (iArr2 == null) {
                }
            } else {
                throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
            }
        } else {
            throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(aVar)));
        }
    }

    @Override // dagger.android.a
    public /* bridge */ /* synthetic */ void f(Object obj) {
    }

    @Override // yq.k
    public boolean test(Object obj) {
        return !Intrinsics.a((Pair) obj, StoreListUseCaseImpl.f10666y);
    }

    @Override // yq.j
    public Object apply(Object obj) {
        zm.a it = (zm.a) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return p.f(Boolean.valueOf(!it.f39072y));
    }
}
