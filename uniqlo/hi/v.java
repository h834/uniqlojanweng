package hi;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: UPCEANReader.java */
/* loaded from: classes2.dex */
public abstract class v extends q {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f15889d = {1, 1, 1};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f15890e = {1, 1, 1, 1, 1};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f15891f = {1, 1, 1, 1, 1, 1};

    /* renamed from: g, reason: collision with root package name */
    public static final int[][] f15892g;
    public static final int[][] h;

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f15893a = new StringBuilder(20);

    /* renamed from: b, reason: collision with root package name */
    public final u f15894b = new u();

    /* renamed from: c, reason: collision with root package name */
    public final l2.o f15895c = new l2.o(3);

    static {
        int[][] iArr = {new int[]{3, 2, 1, 1}, new int[]{2, 2, 2, 1}, new int[]{2, 1, 2, 2}, new int[]{1, 4, 1, 1}, new int[]{1, 1, 3, 2}, new int[]{1, 2, 3, 1}, new int[]{1, 1, 1, 4}, new int[]{1, 3, 1, 2}, new int[]{1, 2, 1, 3}, new int[]{3, 1, 1, 2}};
        f15892g = iArr;
        int[][] iArr2 = new int[20];
        h = iArr2;
        System.arraycopy(iArr, 0, iArr2, 0, 10);
        for (int i10 = 10; i10 < 20; i10++) {
            int[] iArr3 = f15892g[i10 - 10];
            int[] iArr4 = new int[iArr3.length];
            for (int i11 = 0; i11 < iArr3.length; i11++) {
                iArr4[i11] = iArr3[(iArr3.length - i11) - 1];
            }
            h[i10] = iArr4;
        }
    }

    public static boolean i(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return false;
        }
        int i10 = length - 1;
        if (q(charSequence.subSequence(0, i10)) != Character.digit(charSequence.charAt(i10), 10)) {
            return false;
        }
        return true;
    }

    public static int j(zh.a aVar, int[] iArr, int i10, int[][] iArr2) {
        q.f(i10, aVar, iArr);
        int length = iArr2.length;
        float f10 = 0.48f;
        int i11 = -1;
        for (int i12 = 0; i12 < length; i12++) {
            float e10 = q.e(iArr, iArr2[i12], 0.7f);
            if (e10 < f10) {
                i11 = i12;
                f10 = e10;
            }
        }
        if (i11 >= 0) {
            return i11;
        }
        throw NotFoundException.f10502c;
    }

    public static int[] n(zh.a aVar, int i10, boolean z10, int[] iArr, int[] iArr2) {
        int f10;
        int i11 = aVar.f38383b;
        if (z10) {
            f10 = aVar.g(i10);
        } else {
            f10 = aVar.f(i10);
        }
        int length = iArr.length;
        boolean z11 = z10;
        int i12 = 0;
        int i13 = f10;
        while (f10 < i11) {
            if (aVar.e(f10) != z11) {
                iArr2[i12] = iArr2[i12] + 1;
            } else {
                if (i12 == length - 1) {
                    if (q.e(iArr2, iArr, 0.7f) < 0.48f) {
                        return new int[]{i13, f10};
                    }
                    i13 += iArr2[0] + iArr2[1];
                    int i14 = i12 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i12] = 0;
                    i12 = i14;
                } else {
                    i12++;
                }
                iArr2[i12] = 1;
                z11 = !z11;
            }
            f10++;
        }
        throw NotFoundException.f10502c;
    }

    public static int[] o(zh.a aVar) {
        int[] iArr = new int[3];
        int[] iArr2 = null;
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            Arrays.fill(iArr, 0, 3, 0);
            iArr2 = n(aVar, i10, false, f15889d, iArr);
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            int i13 = i11 - (i12 - i11);
            if (i13 >= 0) {
                z10 = aVar.i(i13, i11);
            }
            i10 = i12;
        }
        return iArr2;
    }

    public static int q(CharSequence charSequence) {
        int length = charSequence.length();
        int i10 = 0;
        for (int i11 = length - 1; i11 >= 0; i11 -= 2) {
            int charAt = charSequence.charAt(i11) - '0';
            if (charAt >= 0 && charAt <= 9) {
                i10 += charAt;
            } else {
                throw FormatException.a();
            }
        }
        int i12 = i10 * 3;
        for (int i13 = length - 2; i13 >= 0; i13 -= 2) {
            int charAt2 = charSequence.charAt(i13) - '0';
            if (charAt2 >= 0 && charAt2 <= 9) {
                i12 += charAt2;
            } else {
                throw FormatException.a();
            }
        }
        return (1000 - i12) % 10;
    }

    @Override // hi.q
    public sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        return m(i10, aVar, o(aVar), map);
    }

    public boolean h(String str) {
        return i(str);
    }

    public int[] k(int i10, zh.a aVar) {
        return n(aVar, i10, false, f15889d, new int[3]);
    }

    public abstract int l(zh.a aVar, int[] iArr, StringBuilder sb2);

    public sh.k m(int i10, zh.a aVar, int[] iArr, Map<sh.b, ?> map) {
        sh.n nVar;
        int i11;
        int[] iArr2;
        boolean z10;
        String str = null;
        if (map == null) {
            nVar = null;
        } else {
            nVar = (sh.n) map.get(sh.b.NEED_RESULT_POINT_CALLBACK);
        }
        if (nVar != null) {
            nVar.a(new sh.m((iArr[0] + iArr[1]) / 2.0f, i10));
        }
        StringBuilder sb2 = this.f15893a;
        sb2.setLength(0);
        int l10 = l(aVar, iArr, sb2);
        if (nVar != null) {
            nVar.a(new sh.m(l10, i10));
        }
        int[] k10 = k(l10, aVar);
        if (nVar != null) {
            nVar.a(new sh.m((k10[0] + k10[1]) / 2.0f, i10));
        }
        int i12 = k10[1];
        int i13 = (i12 - k10[0]) + i12;
        if (i13 < aVar.f38383b && aVar.i(i12, i13)) {
            String sb3 = sb2.toString();
            if (sb3.length() >= 8) {
                if (h(sb3)) {
                    sh.a p10 = p();
                    float f10 = i10;
                    sh.k kVar = new sh.k(sb3, null, new sh.m[]{new sh.m((iArr[1] + iArr[0]) / 2.0f, f10), new sh.m((k10[1] + k10[0]) / 2.0f, f10)}, p10);
                    try {
                        sh.k a10 = this.f15894b.a(i10, k10[1], aVar);
                        String str2 = a10.f30819a;
                        kVar.b(sh.l.UPC_EAN_EXTENSION, str2);
                        kVar.a(a10.f30823e);
                        sh.m[] mVarArr = a10.f30821c;
                        sh.m[] mVarArr2 = kVar.f30821c;
                        if (mVarArr2 == null) {
                            kVar.f30821c = mVarArr;
                        } else if (mVarArr != null && mVarArr.length > 0) {
                            sh.m[] mVarArr3 = new sh.m[mVarArr2.length + mVarArr.length];
                            System.arraycopy(mVarArr2, 0, mVarArr3, 0, mVarArr2.length);
                            System.arraycopy(mVarArr, 0, mVarArr3, mVarArr2.length, mVarArr.length);
                            kVar.f30821c = mVarArr3;
                        }
                        i11 = str2.length();
                    } catch (ReaderException unused) {
                        i11 = 0;
                    }
                    if (map == null) {
                        iArr2 = null;
                    } else {
                        iArr2 = (int[]) map.get(sh.b.ALLOWED_EAN_EXTENSIONS);
                    }
                    if (iArr2 != null) {
                        int length = iArr2.length;
                        int i14 = 0;
                        while (true) {
                            if (i14 < length) {
                                if (i11 == iArr2[i14]) {
                                    z10 = true;
                                    break;
                                }
                                i14++;
                            } else {
                                z10 = false;
                                break;
                            }
                        }
                        if (!z10) {
                            throw NotFoundException.f10502c;
                        }
                    }
                    if (p10 == sh.a.EAN_13 || p10 == sh.a.UPC_A) {
                        l2.o oVar = this.f15895c;
                        oVar.c();
                        int parseInt = Integer.parseInt(sb3.substring(0, 3));
                        List list = (List) oVar.f22141b;
                        int size = list.size();
                        int i15 = 0;
                        while (true) {
                            if (i15 < size) {
                                int[] iArr3 = (int[]) list.get(i15);
                                int i16 = iArr3[0];
                                if (parseInt < i16) {
                                    break;
                                }
                                if (iArr3.length != 1) {
                                    i16 = iArr3[1];
                                }
                                if (parseInt <= i16) {
                                    str = (String) ((List) oVar.f22142c).get(i15);
                                    break;
                                }
                                i15++;
                            } else {
                                break;
                            }
                        }
                        if (str != null) {
                            kVar.b(sh.l.POSSIBLE_COUNTRY, str);
                        }
                    }
                    return kVar;
                }
                throw ChecksumException.a();
            }
            throw FormatException.a();
        }
        throw NotFoundException.f10502c;
    }

    public abstract sh.a p();
}
