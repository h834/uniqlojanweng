package hi;

import com.facebook.stetho.server.http.HttpStatus;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: Code93Reader.java */
/* loaded from: classes2.dex */
public final class g extends q {

    /* renamed from: c, reason: collision with root package name */
    public static final char[] f15860c = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".toCharArray();

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f15861d;

    /* renamed from: e, reason: collision with root package name */
    public static final int f15862e;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f15863a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public final int[] f15864b = new int[6];

    static {
        int[] iArr = {276, 328, 324, 322, 296, 292, 290, 336, 274, 266, 424, 420, 418, HttpStatus.HTTP_NOT_FOUND, 402, 394, 360, 356, 354, 308, 282, 344, 332, 326, 300, 278, 436, 434, 428, 422, 406, 410, 364, 358, 310, 314, 302, 468, 466, 458, 366, 374, 430, 294, 474, 470, 306, 350};
        f15861d = iArr;
        f15862e = iArr[47];
    }

    public static void h(StringBuilder sb2, int i10, int i11) {
        int i12 = 0;
        int i13 = 1;
        for (int i14 = i10 - 1; i14 >= 0; i14--) {
            i12 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(sb2.charAt(i14)) * i13;
            i13++;
            if (i13 > i11) {
                i13 = 1;
            }
        }
        if (sb2.charAt(i10) != f15860c[i12 % 47]) {
            throw ChecksumException.a();
        }
    }

    public static int i(int[] iArr) {
        int i10 = 0;
        for (int i11 : iArr) {
            i10 += i11;
        }
        int length = iArr.length;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int round = Math.round((iArr[i13] * 9.0f) / i10);
            if (round > 0 && round <= 4) {
                if ((i13 & 1) == 0) {
                    for (int i14 = 0; i14 < round; i14++) {
                        i12 = (i12 << 1) | 1;
                    }
                } else {
                    i12 <<= round;
                }
            } else {
                return -1;
            }
        }
        return i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0138, code lost:
    
        if (r9 < 'X') goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x013a, code lost:
    
        if (r9 > 'Z') goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x013c, code lost:
    
        r8 = 127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0143, code lost:
    
        throw com.google.zxing.FormatException.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0144, code lost:
    
        if (r9 < 'A') goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0146, code lost:
    
        if (r9 > 'Z') goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0148, code lost:
    
        r9 = r9 - '@';
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0150, code lost:
    
        throw com.google.zxing.FormatException.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0151, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x015a, code lost:
    
        throw com.google.zxing.FormatException.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x015b, code lost:
    
        r5.append(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0161, code lost:
    
        r8 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x018d, code lost:
    
        return new sh.k(r5.toString(), null, new sh.m[]{new sh.m((r2[1] + r2[0]) / 2.0f, r8), new sh.m((r12 / 2.0f) + r4, r8)}, sh.a.CODE_93);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0190, code lost:
    
        throw com.google.zxing.NotFoundException.f10502c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0193, code lost:
    
        throw com.google.zxing.NotFoundException.f10502c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005a, code lost:
    
        r8 = hi.g.f15860c[r9];
        r7.append(r8);
        r9 = r5.length;
        r10 = 0;
        r12 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r10 >= r9) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        r12 = r12 + r5[r10];
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        r9 = r18.f(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r8 != '*') goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0074, code lost:
    
        r7.deleteCharAt(r7.length() - 1);
        r8 = r5.length;
        r10 = 0;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007f, code lost:
    
        if (r10 >= r8) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        r12 = r12 + r5[r10];
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (r9 == r6) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        if (r18.e(r9) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0093, code lost:
    
        if (r7.length() < 2) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0095, code lost:
    
        r1 = r7.length();
        h(r7, r1 - 2, 20);
        h(r7, r1 - 1, 15);
        r7.setLength(r7.length() - 2);
        r1 = r7.length();
        r5 = new java.lang.StringBuilder(r1);
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b9, code lost:
    
        if (r6 >= r1) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bb, code lost:
    
        r8 = r7.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c1, code lost:
    
        if (r8 < 'a') goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c5, code lost:
    
        if (r8 > 'd') goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c9, code lost:
    
        if (r6 >= (r1 - 1)) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00cb, code lost:
    
        r6 = r6 + 1;
        r9 = r7.charAt(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d7, code lost:
    
        switch(r8) {
            case 97: goto L88;
            case 98: goto L55;
            case 99: goto L48;
            case 100: goto L43;
            default: goto L94;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00dc, code lost:
    
        if (r9 < 'A') goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00de, code lost:
    
        if (r9 > 'Z') goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e0, code lost:
    
        r9 = r9 + ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014a, code lost:
    
        r8 = (char) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0152, code lost:
    
        r5.append(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015e, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e8, code lost:
    
        throw com.google.zxing.FormatException.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e9, code lost:
    
        if (r9 < 'A') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00eb, code lost:
    
        if (r9 > 'O') goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ed, code lost:
    
        r9 = r9 - ' ';
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f0, code lost:
    
        if (r9 != 'Z') goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f2, code lost:
    
        r8 = ':';
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00fa, code lost:
    
        throw com.google.zxing.FormatException.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00fb, code lost:
    
        if (r9 < 'A') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x00ff, code lost:
    
        if (r9 > 'E') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0101, code lost:
    
        r9 = r9 - '&';
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0106, code lost:
    
        if (r9 < 'F') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x010a, code lost:
    
        if (r9 > 'J') goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x010c, code lost:
    
        r9 = r9 - 11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0111, code lost:
    
        if (r9 < 'K') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0113, code lost:
    
        if (r9 > 'O') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0115, code lost:
    
        r9 = r9 + 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x011a, code lost:
    
        if (r9 < 'P') goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x011e, code lost:
    
        if (r9 > 'T') goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0120, code lost:
    
        r9 = r9 + '+';
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0125, code lost:
    
        if (r9 != 'U') goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x012a, code lost:
    
        if (r9 != 'V') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x012c, code lost:
    
        r8 = '@';
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0131, code lost:
    
        if (r9 != 'W') goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0133, code lost:
    
        r8 = '`';
     */
    @Override // hi.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        int f10;
        int i11 = aVar.f38383b;
        int f11 = aVar.f(0);
        int[] iArr = this.f15864b;
        Arrays.fill(iArr, 0);
        int length = iArr.length;
        boolean z10 = false;
        int i12 = 0;
        int i13 = f11;
        while (f11 < i11) {
            if (aVar.e(f11) != z10) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    if (i(iArr) == f15862e) {
                        int[] iArr2 = {i13, f11};
                        int f12 = aVar.f(f11);
                        int i14 = aVar.f38383b;
                        Arrays.fill(iArr, 0);
                        StringBuilder sb2 = this.f15863a;
                        sb2.setLength(0);
                        while (true) {
                            q.f(f12, aVar, iArr);
                            int i15 = i(iArr);
                            if (i15 >= 0) {
                                int i16 = 0;
                                while (true) {
                                    int[] iArr3 = f15861d;
                                    if (i16 < iArr3.length) {
                                        if (iArr3[i16] == i15) {
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        throw NotFoundException.f10502c;
                                    }
                                }
                            } else {
                                throw NotFoundException.f10502c;
                            }
                            f12 = f10;
                        }
                    } else {
                        i13 += iArr[0] + iArr[1];
                        int i17 = i12 - 1;
                        System.arraycopy(iArr, 2, iArr, 0, i17);
                        iArr[i17] = 0;
                        iArr[i12] = 0;
                        i12 = i17;
                    }
                } else {
                    i12++;
                }
                iArr[i12] = 1;
                z10 = !z10;
            }
            f11++;
        }
        throw NotFoundException.f10502c;
    }
}
