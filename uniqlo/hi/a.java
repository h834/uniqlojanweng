package hi;

import com.google.android.gms.common.api.a;
import com.google.zxing.NotFoundException;
import java.util.Arrays;
import java.util.Map;

/* compiled from: CodaBarReader.java */
/* loaded from: classes2.dex */
public final class a extends q {

    /* renamed from: d, reason: collision with root package name */
    public static final char[] f15845d = "0123456789-$:/.+ABCD".toCharArray();

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f15846e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* renamed from: f, reason: collision with root package name */
    public static final char[] f15847f = {'A', 'B', 'C', 'D'};

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f15848a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public int[] f15849b = new int[80];

    /* renamed from: c, reason: collision with root package name */
    public int f15850c = 0;

    public static boolean h(char[] cArr, char c10) {
        if (cArr != null) {
            for (char c11 : cArr) {
                if (c11 == c10) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // hi.q
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        int[] iArr;
        Arrays.fill(this.f15849b, 0);
        this.f15850c = 0;
        int g4 = aVar.g(0);
        int i11 = aVar.f38383b;
        if (g4 < i11) {
            int i12 = 0;
            boolean z10 = true;
            while (g4 < i11) {
                if (aVar.e(g4) != z10) {
                    i12++;
                } else {
                    int[] iArr2 = this.f15849b;
                    int i13 = this.f15850c;
                    iArr2[i13] = i12;
                    int i14 = i13 + 1;
                    this.f15850c = i14;
                    if (i14 >= iArr2.length) {
                        int[] iArr3 = new int[i14 << 1];
                        System.arraycopy(iArr2, 0, iArr3, 0, i14);
                        this.f15849b = iArr3;
                    }
                    z10 = !z10;
                    i12 = 1;
                }
                g4++;
            }
            int[] iArr4 = this.f15849b;
            int i15 = this.f15850c;
            iArr4[i15] = i12;
            int i16 = i15 + 1;
            this.f15850c = i16;
            if (i16 >= iArr4.length) {
                int[] iArr5 = new int[i16 << 1];
                System.arraycopy(iArr4, 0, iArr5, 0, i16);
                this.f15849b = iArr5;
            }
            int i17 = 1;
            while (i17 < this.f15850c) {
                int i18 = i(i17);
                if (i18 != -1) {
                    char[] cArr = f15845d;
                    char c10 = cArr[i18];
                    char[] cArr2 = f15847f;
                    if (h(cArr2, c10)) {
                        int i19 = 0;
                        for (int i20 = i17; i20 < i17 + 7; i20++) {
                            i19 += this.f15849b[i20];
                        }
                        if (i17 == 1 || this.f15849b[i17 - 1] >= i19 / 2) {
                            StringBuilder sb2 = this.f15848a;
                            sb2.setLength(0);
                            int i21 = i17;
                            do {
                                int i22 = i(i21);
                                if (i22 != -1) {
                                    sb2.append((char) i22);
                                    i21 += 8;
                                    if (sb2.length() > 1 && h(cArr2, cArr[i22])) {
                                        break;
                                    }
                                } else {
                                    throw NotFoundException.f10502c;
                                }
                            } while (i21 < this.f15850c);
                            int i23 = i21 - 1;
                            int i24 = this.f15849b[i23];
                            int i25 = 0;
                            for (int i26 = -8; i26 < -1; i26++) {
                                i25 += this.f15849b[i21 + i26];
                            }
                            if (i21 < this.f15850c && i24 < i25 / 2) {
                                throw NotFoundException.f10502c;
                            }
                            int[] iArr6 = {0, 0, 0, 0};
                            int[] iArr7 = {0, 0, 0, 0};
                            int length = sb2.length() - 1;
                            int i27 = i17;
                            int i28 = 0;
                            while (true) {
                                char charAt = sb2.charAt(i28);
                                iArr = f15846e;
                                int i29 = iArr[charAt];
                                for (int i30 = 6; i30 >= 0; i30--) {
                                    int i31 = (i30 & 1) + ((i29 & 1) << 1);
                                    iArr6[i31] = iArr6[i31] + this.f15849b[i27 + i30];
                                    iArr7[i31] = iArr7[i31] + 1;
                                    i29 >>= 1;
                                }
                                if (i28 >= length) {
                                    break;
                                }
                                i27 += 8;
                                i28++;
                            }
                            float[] fArr = new float[4];
                            float[] fArr2 = new float[4];
                            int i32 = 0;
                            for (int i33 = 2; i32 < i33; i33 = 2) {
                                fArr2[i32] = 0.0f;
                                int i34 = i32 + 2;
                                float f10 = iArr6[i32] / iArr7[i32];
                                float f11 = iArr6[i34];
                                int[] iArr8 = iArr6;
                                float f12 = iArr7[i34];
                                float f13 = ((f11 / f12) + f10) / 2.0f;
                                fArr2[i34] = f13;
                                fArr[i32] = f13;
                                fArr[i34] = ((f11 * 2.0f) + 1.5f) / f12;
                                i32++;
                                iArr6 = iArr8;
                            }
                            int i35 = i17;
                            int i36 = 0;
                            loop8: while (true) {
                                int i37 = iArr[sb2.charAt(i36)];
                                for (int i38 = 6; i38 >= 0; i38--) {
                                    int i39 = (i38 & 1) + ((i37 & 1) << 1);
                                    float f14 = this.f15849b[i35 + i38];
                                    if (f14 < fArr2[i39] || f14 > fArr[i39]) {
                                        break loop8;
                                    }
                                    i37 >>= 1;
                                }
                                if (i36 < length) {
                                    i35 += 8;
                                    i36++;
                                } else {
                                    for (int i40 = 0; i40 < sb2.length(); i40++) {
                                        sb2.setCharAt(i40, cArr[sb2.charAt(i40)]);
                                    }
                                    if (h(cArr2, sb2.charAt(0))) {
                                        if (h(cArr2, sb2.charAt(sb2.length() - 1))) {
                                            if (sb2.length() > 3) {
                                                if (map == null || !map.containsKey(sh.b.RETURN_CODABAR_START_END)) {
                                                    sb2.deleteCharAt(sb2.length() - 1);
                                                    sb2.deleteCharAt(0);
                                                }
                                                int i41 = 0;
                                                for (int i42 = 0; i42 < i17; i42++) {
                                                    i41 += this.f15849b[i42];
                                                }
                                                float f15 = i41;
                                                while (i17 < i23) {
                                                    i41 += this.f15849b[i17];
                                                    i17++;
                                                }
                                                float f16 = i10;
                                                return new sh.k(sb2.toString(), null, new sh.m[]{new sh.m(f15, f16), new sh.m(i41, f16)}, sh.a.CODABAR);
                                            }
                                            throw NotFoundException.f10502c;
                                        }
                                        throw NotFoundException.f10502c;
                                    }
                                    throw NotFoundException.f10502c;
                                }
                            }
                            throw NotFoundException.f10502c;
                        }
                    } else {
                        continue;
                    }
                }
                i17 += 2;
            }
            throw NotFoundException.f10502c;
        }
        throw NotFoundException.f10502c;
    }

    public final int i(int i10) {
        int i11;
        int i12 = i10 + 7;
        if (i12 >= this.f15850c) {
            return -1;
        }
        int[] iArr = this.f15849b;
        int i13 = a.e.API_PRIORITY_OTHER;
        int i14 = 0;
        int i15 = Integer.MAX_VALUE;
        int i16 = 0;
        for (int i17 = i10; i17 < i12; i17 += 2) {
            int i18 = iArr[i17];
            if (i18 < i15) {
                i15 = i18;
            }
            if (i18 > i16) {
                i16 = i18;
            }
        }
        int i19 = (i15 + i16) / 2;
        int i20 = 0;
        for (int i21 = i10 + 1; i21 < i12; i21 += 2) {
            int i22 = iArr[i21];
            if (i22 < i13) {
                i13 = i22;
            }
            if (i22 > i20) {
                i20 = i22;
            }
        }
        int i23 = (i13 + i20) / 2;
        int i24 = 128;
        int i25 = 0;
        for (int i26 = 0; i26 < 7; i26++) {
            if ((i26 & 1) == 0) {
                i11 = i19;
            } else {
                i11 = i23;
            }
            i24 >>= 1;
            if (iArr[i10 + i26] > i11) {
                i25 |= i24;
            }
        }
        while (true) {
            int[] iArr2 = f15846e;
            if (i14 >= iArr2.length) {
                return -1;
            }
            if (iArr2[i14] == i25) {
                return i14;
            }
            i14++;
        }
    }
}
