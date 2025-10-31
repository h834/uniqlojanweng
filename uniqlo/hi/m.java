package hi;

import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.Map;

/* compiled from: ITFReader.java */
/* loaded from: classes2.dex */
public final class m extends q {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f15869b = {6, 8, 10, 12, 14};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f15870c = {1, 1, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f15871d = {new int[]{1, 1, 2}, new int[]{1, 1, 3}};

    /* renamed from: e, reason: collision with root package name */
    public static final int[][] f15872e = {new int[]{1, 1, 2, 2, 1}, new int[]{2, 1, 1, 1, 2}, new int[]{1, 2, 1, 1, 2}, new int[]{2, 2, 1, 1, 1}, new int[]{1, 1, 2, 1, 2}, new int[]{2, 1, 2, 1, 1}, new int[]{1, 2, 2, 1, 1}, new int[]{1, 1, 1, 2, 2}, new int[]{2, 1, 1, 2, 1}, new int[]{1, 2, 1, 2, 1}, new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    /* renamed from: a, reason: collision with root package name */
    public int f15873a = -1;

    public static int h(int[] iArr) {
        float f10 = 0.38f;
        int i10 = -1;
        for (int i11 = 0; i11 < 20; i11++) {
            float e10 = q.e(iArr, f15872e[i11], 0.5f);
            if (e10 < f10) {
                i10 = i11;
                f10 = e10;
            } else if (e10 == f10) {
                i10 = -1;
            }
        }
        if (i10 >= 0) {
            return i10 % 10;
        }
        throw NotFoundException.f10502c;
    }

    public static int[] i(int i10, zh.a aVar, int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        int i11 = aVar.f38383b;
        int i12 = i10;
        boolean z10 = false;
        int i13 = 0;
        while (i10 < i11) {
            if (aVar.e(i10) != z10) {
                iArr2[i13] = iArr2[i13] + 1;
            } else {
                if (i13 == length - 1) {
                    if (q.e(iArr2, iArr, 0.5f) < 0.38f) {
                        return new int[]{i12, i10};
                    }
                    i12 += iArr2[0] + iArr2[1];
                    int i14 = i13 - 1;
                    System.arraycopy(iArr2, 2, iArr2, 0, i14);
                    iArr2[i14] = 0;
                    iArr2[i13] = 0;
                    i13--;
                } else {
                    i13++;
                }
                iArr2[i13] = 1;
                z10 = !z10;
            }
            i10++;
        }
        throw NotFoundException.f10502c;
    }

    @Override // hi.q
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        int[] i11;
        int[] iArr;
        boolean z10;
        int i12 = aVar.f38383b;
        int f10 = aVar.f(0);
        if (f10 != i12) {
            int[] i13 = i(f10, aVar, f15870c);
            int i14 = i13[1];
            int i15 = i13[0];
            this.f15873a = (i14 - i15) / 4;
            j(i15, aVar);
            int[][] iArr2 = f15871d;
            aVar.j();
            try {
                int i16 = aVar.f38383b;
                int f11 = aVar.f(0);
                if (f11 != i16) {
                    try {
                        i11 = i(f11, aVar, iArr2[0]);
                    } catch (NotFoundException unused) {
                        i11 = i(f11, aVar, iArr2[1]);
                    }
                    j(i11[0], aVar);
                    int i17 = i11[0];
                    int i18 = aVar.f38383b;
                    i11[0] = i18 - i11[1];
                    i11[1] = i18 - i17;
                    aVar.j();
                    StringBuilder sb2 = new StringBuilder(20);
                    int i19 = i13[1];
                    int i20 = i11[0];
                    int[] iArr3 = new int[10];
                    int[] iArr4 = new int[5];
                    int[] iArr5 = new int[5];
                    while (i19 < i20) {
                        q.f(i19, aVar, iArr3);
                        for (int i21 = 0; i21 < 5; i21++) {
                            int i22 = i21 * 2;
                            iArr4[i21] = iArr3[i22];
                            iArr5[i21] = iArr3[i22 + 1];
                        }
                        sb2.append((char) (h(iArr4) + 48));
                        sb2.append((char) (h(iArr5) + 48));
                        for (int i23 = 0; i23 < 10; i23++) {
                            i19 += iArr3[i23];
                        }
                    }
                    String sb3 = sb2.toString();
                    if (map != null) {
                        iArr = (int[]) map.get(sh.b.ALLOWED_LENGTHS);
                    } else {
                        iArr = null;
                    }
                    if (iArr == null) {
                        iArr = f15869b;
                    }
                    int length = sb3.length();
                    int length2 = iArr.length;
                    int i24 = 0;
                    int i25 = 0;
                    while (true) {
                        if (i24 < length2) {
                            int i26 = iArr[i24];
                            if (length == i26) {
                                z10 = true;
                                break;
                            }
                            if (i26 > i25) {
                                i25 = i26;
                            }
                            i24++;
                        } else {
                            z10 = false;
                            break;
                        }
                    }
                    if (!z10 && length > i25) {
                        z10 = true;
                    }
                    if (z10) {
                        float f12 = i10;
                        return new sh.k(sb3, null, new sh.m[]{new sh.m(i13[1], f12), new sh.m(i11[0], f12)}, sh.a.ITF);
                    }
                    throw FormatException.a();
                }
                throw NotFoundException.f10502c;
            } catch (Throwable th2) {
                aVar.j();
                throw th2;
            }
        }
        throw NotFoundException.f10502c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(int i10, zh.a aVar) {
        int min = Math.min(this.f15873a * 10, i10);
        for (int i11 = i10 - 1; min > 0 && i11 >= 0 && !aVar.e(i11); i11--) {
            min--;
        }
        throw NotFoundException.f10502c;
    }
}
