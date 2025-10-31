package hi;

import com.google.android.gms.common.api.a;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: Code39Reader.java */
/* loaded from: classes2.dex */
public final class e extends q {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f15856d = {52, 289, 97, 352, 49, 304, 112, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, 168, 162, 138, 42};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15857a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f15858b = new StringBuilder(20);

    /* renamed from: c, reason: collision with root package name */
    public final int[] f15859c = new int[9];

    public e(boolean z10) {
        this.f15857a = z10;
    }

    public static int h(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            int i11 = a.e.API_PRIORITY_OTHER;
            for (int i12 : iArr) {
                if (i12 < i11 && i12 > i10) {
                    i11 = i12;
                }
            }
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < length; i16++) {
                int i17 = iArr[i16];
                if (i17 > i11) {
                    i14 |= 1 << ((length - 1) - i16);
                    i13++;
                    i15 += i17;
                }
            }
            if (i13 == 3) {
                for (int i18 = 0; i18 < length && i13 > 0; i18++) {
                    int i19 = iArr[i18];
                    if (i19 > i11) {
                        i13--;
                        if ((i19 << 1) >= i15) {
                            return -1;
                        }
                    }
                }
                return i14;
            }
            if (i13 <= 3) {
                return -1;
            }
            i10 = i11;
        }
    }

    @Override // hi.q
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        char c10;
        int[] iArr = this.f15859c;
        Arrays.fill(iArr, 0);
        StringBuilder sb2 = this.f15858b;
        sb2.setLength(0);
        int i11 = aVar.f38383b;
        int f10 = aVar.f(0);
        int length = iArr.length;
        boolean z10 = false;
        int i12 = 0;
        int i13 = f10;
        while (f10 < i11) {
            if (aVar.e(f10) != z10) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    int i14 = 148;
                    if (h(iArr) == 148 && aVar.i(Math.max(0, i13 - ((f10 - i13) / 2)), i13)) {
                        int[] iArr2 = {i13, f10};
                        int f11 = aVar.f(f10);
                        int i15 = aVar.f38383b;
                        while (true) {
                            q.f(f11, aVar, iArr);
                            int h = h(iArr);
                            if (h >= 0) {
                                int i16 = 0;
                                while (true) {
                                    if (i16 < 43) {
                                        if (f15856d[i16] == h) {
                                            c10 = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i16);
                                            break;
                                        }
                                        i16++;
                                    } else if (h == i14) {
                                        c10 = '*';
                                    } else {
                                        throw NotFoundException.f10502c;
                                    }
                                }
                                sb2.append(c10);
                                int i17 = f11;
                                for (int i18 : iArr) {
                                    i17 += i18;
                                }
                                int f12 = aVar.f(i17);
                                if (c10 == '*') {
                                    sb2.setLength(sb2.length() - 1);
                                    int i19 = 0;
                                    for (int i20 : iArr) {
                                        i19 += i20;
                                    }
                                    int i21 = (f12 - f11) - i19;
                                    if (f12 != i15 && (i21 << 1) < i19) {
                                        throw NotFoundException.f10502c;
                                    }
                                    if (this.f15857a) {
                                        int length2 = sb2.length() - 1;
                                        int i22 = 0;
                                        for (int i23 = 0; i23 < length2; i23++) {
                                            i22 += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(sb2.charAt(i23));
                                        }
                                        if (sb2.charAt(length2) == "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".charAt(i22 % 43)) {
                                            sb2.setLength(length2);
                                        } else {
                                            throw ChecksumException.a();
                                        }
                                    }
                                    if (sb2.length() != 0) {
                                        float f13 = i10;
                                        return new sh.k(sb2.toString(), null, new sh.m[]{new sh.m((iArr2[1] + iArr2[0]) / 2.0f, f13), new sh.m((i19 / 2.0f) + f11, f13)}, sh.a.CODE_39);
                                    }
                                    throw NotFoundException.f10502c;
                                }
                                f11 = f12;
                                i14 = 148;
                            } else {
                                throw NotFoundException.f10502c;
                            }
                        }
                    } else {
                        i13 += iArr[0] + iArr[1];
                        int i24 = i12 - 1;
                        System.arraycopy(iArr, 2, iArr, 0, i24);
                        iArr[i24] = 0;
                        iArr[i12] = 0;
                        i12 = i24;
                    }
                } else {
                    i12++;
                }
                iArr[i12] = 1;
                z10 = !z10;
            }
            f10++;
        }
        throw NotFoundException.f10502c;
    }
}
