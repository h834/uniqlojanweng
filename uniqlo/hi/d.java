package hi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* compiled from: Code128Writer.java */
/* loaded from: classes2.dex */
public final class d extends r {

    /* compiled from: Code128Writer.java */
    /* loaded from: classes2.dex */
    public enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    public static a g(int i10, CharSequence charSequence) {
        int length = charSequence.length();
        if (i10 >= length) {
            return a.UNCODABLE;
        }
        char charAt = charSequence.charAt(i10);
        if (charAt == 241) {
            return a.FNC_1;
        }
        if (charAt >= '0' && charAt <= '9') {
            int i11 = i10 + 1;
            if (i11 >= length) {
                return a.ONE_DIGIT;
            }
            char charAt2 = charSequence.charAt(i11);
            if (charAt2 >= '0' && charAt2 <= '9') {
                return a.TWO_DIGITS;
            }
            return a.ONE_DIGIT;
        }
        return a.UNCODABLE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
    
        if (r7 == 101) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x006d, code lost:
    
        if (r10 <= 244) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0098, code lost:
    
        if (g(r5 + 3, r17) == hi.d.a.TWO_DIGITS) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00bb, code lost:
    
        r13 = 99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00aa, code lost:
    
        if (r11 == hi.d.a.ONE_DIGIT) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00b9, code lost:
    
        if (r11 == hi.d.a.TWO_DIGITS) goto L67;
     */
    @Override // hi.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean[] c(String str) {
        int i10;
        a g4;
        int i11;
        int i12;
        int length = str.length();
        if (length > 0 && length <= 80) {
            for (int i13 = 0; i13 < length; i13++) {
                char charAt = str.charAt(i13);
                switch (charAt) {
                    case 241:
                    case 242:
                    case 243:
                    case 244:
                        break;
                    default:
                        if (charAt > 127) {
                            throw new IllegalArgumentException("Bad character in input: ".concat(String.valueOf(charAt)));
                        }
                        break;
                }
            }
            ArrayList arrayList = new ArrayList();
            int i14 = 1;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            while (true) {
                int[][] iArr = c.f15855a;
                if (i15 < length) {
                    a g10 = g(i15, str);
                    a aVar = a.ONE_DIGIT;
                    if (g10 != aVar) {
                        a aVar2 = a.UNCODABLE;
                        if (g10 == aVar2) {
                            if (i15 < str.length()) {
                                char charAt2 = str.charAt(i15);
                                if (charAt2 >= ' ') {
                                    if (i17 == 101) {
                                        if (charAt2 >= '`') {
                                            if (charAt2 >= 241) {
                                            }
                                        }
                                    }
                                }
                                i10 = 101;
                            }
                            i10 = 100;
                        } else {
                            if (i17 != 101 || g10 != a.FNC_1) {
                                i10 = 99;
                                if (i17 != 99) {
                                    if (i17 == 100) {
                                        a aVar3 = a.FNC_1;
                                        if (g10 != aVar3 && (g4 = g(i15 + 2, str)) != aVar2 && g4 != aVar) {
                                            if (g4 != aVar3) {
                                                int i18 = i15 + 4;
                                                while (true) {
                                                    a g11 = g(i18, str);
                                                    if (g11 == a.TWO_DIGITS) {
                                                        i18 += 2;
                                                    }
                                                }
                                            }
                                        }
                                        i10 = 100;
                                    } else if (g10 == a.FNC_1) {
                                        g10 = g(i15 + 1, str);
                                    }
                                }
                            }
                            i10 = 101;
                        }
                    }
                    if (i10 == i17) {
                        switch (str.charAt(i15)) {
                            case 241:
                                i12 = 102;
                                break;
                            case 242:
                                i12 = 97;
                                break;
                            case 243:
                                i12 = 96;
                                break;
                            case 244:
                                if (i17 == 101) {
                                    i12 = 101;
                                    break;
                                } else {
                                    i12 = 100;
                                    break;
                                }
                            default:
                                if (i17 == 100) {
                                    i12 = str.charAt(i15) - ' ';
                                    break;
                                } else if (i17 != 101) {
                                    i12 = Integer.parseInt(str.substring(i15, i15 + 2));
                                    i15++;
                                    break;
                                } else {
                                    i12 = str.charAt(i15) - ' ';
                                    if (i12 < 0) {
                                        i12 += 96;
                                        break;
                                    }
                                }
                                break;
                        }
                        i15++;
                    } else {
                        if (i17 == 0) {
                            if (i10 != 100) {
                                if (i10 != 101) {
                                    i11 = 105;
                                } else {
                                    i11 = 103;
                                }
                            } else {
                                i11 = 104;
                            }
                        } else {
                            i11 = i10;
                        }
                        i17 = i10;
                        i12 = i11;
                    }
                    arrayList.add(iArr[i12]);
                    i16 += i12 * i14;
                    if (i15 != 0) {
                        i14++;
                    }
                } else {
                    arrayList.add(iArr[i16 % 103]);
                    arrayList.add(iArr[106]);
                    Iterator it = arrayList.iterator();
                    int i19 = 0;
                    while (it.hasNext()) {
                        for (int i20 : (int[]) it.next()) {
                            i19 += i20;
                        }
                    }
                    boolean[] zArr = new boolean[i19];
                    Iterator it2 = arrayList.iterator();
                    int i21 = 0;
                    while (it2.hasNext()) {
                        i21 += r.a(zArr, i21, (int[]) it2.next(), true);
                    }
                    return zArr;
                }
            }
        } else {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got ".concat(String.valueOf(length)));
        }
    }

    @Override // hi.r
    public final Set f() {
        return Collections.singleton(sh.a.CODE_128);
    }
}
