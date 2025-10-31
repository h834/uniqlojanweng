package si;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import sh.n;

/* compiled from: FinderPatternFinder.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: f, reason: collision with root package name */
    public static final a f30837f = new a();

    /* renamed from: a, reason: collision with root package name */
    public final zh.b f30838a;

    /* renamed from: c, reason: collision with root package name */
    public boolean f30840c;

    /* renamed from: e, reason: collision with root package name */
    public final n f30842e;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f30839b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final int[] f30841d = new int[5];

    /* compiled from: FinderPatternFinder.java */
    /* loaded from: classes2.dex */
    public static final class a implements Serializable, Comparator<c> {
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            return Float.compare(cVar.f30835c, cVar2.f30835c);
        }
    }

    public d(zh.b bVar, n nVar) {
        this.f30838a = bVar;
        this.f30842e = nVar;
    }

    public static float a(int[] iArr, int i10) {
        return ((i10 - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean b(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            int i12 = iArr[i11];
            if (i12 == 0) {
                return false;
            }
            i10 += i12;
        }
        if (i10 < 7) {
            return false;
        }
        float f10 = i10 / 7.0f;
        float f11 = f10 / 2.0f;
        if (Math.abs(f10 - iArr[0]) >= f11 || Math.abs(f10 - iArr[1]) >= f11 || Math.abs((f10 * 3.0f) - iArr[2]) >= 3.0f * f11 || Math.abs(f10 - iArr[3]) >= f11 || Math.abs(f10 - iArr[4]) >= f11) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0316 A[LOOP:19: B:198:0x02bd->B:210:0x0316, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x032d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(int i10, int i11, int[] iArr) {
        float f10;
        float f11;
        boolean z10;
        ArrayList arrayList;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = iArr[0] + iArr[1] + iArr[2] + iArr[3] + iArr[4];
        int a10 = (int) a(iArr, i11);
        int i17 = iArr[2];
        zh.b bVar = this.f30838a;
        int i18 = bVar.f38385b;
        int[] iArr2 = this.f30841d;
        Arrays.fill(iArr2, 0);
        int i19 = i10;
        while (i19 >= 0 && bVar.c(a10, i19)) {
            iArr2[2] = iArr2[2] + 1;
            i19--;
        }
        if (i19 >= 0) {
            while (i19 >= 0 && !bVar.c(a10, i19)) {
                int i20 = iArr2[1];
                if (i20 > i17) {
                    break;
                }
                iArr2[1] = i20 + 1;
                i19--;
            }
            if (i19 >= 0 && iArr2[1] <= i17) {
                while (i19 >= 0 && bVar.c(a10, i19)) {
                    int i21 = iArr2[0];
                    if (i21 > i17) {
                        break;
                    }
                    iArr2[0] = i21 + 1;
                    i19--;
                }
                if (iArr2[0] <= i17) {
                    int i22 = i10 + 1;
                    while (i22 < i18 && bVar.c(a10, i22)) {
                        iArr2[2] = iArr2[2] + 1;
                        i22++;
                    }
                    if (i22 != i18) {
                        while (i22 < i18 && !bVar.c(a10, i22)) {
                            int i23 = iArr2[3];
                            if (i23 >= i17) {
                                break;
                            }
                            iArr2[3] = i23 + 1;
                            i22++;
                        }
                        if (i22 != i18 && iArr2[3] < i17) {
                            while (i22 < i18 && bVar.c(a10, i22)) {
                                int i24 = iArr2[4];
                                if (i24 >= i17) {
                                    break;
                                }
                                iArr2[4] = i24 + 1;
                                i22++;
                            }
                            int i25 = iArr2[4];
                            if (i25 < i17 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[2]) + iArr2[3]) + i25) - i16) * 5 < i16 * 2 && b(iArr2)) {
                                f10 = a(iArr2, i22);
                                if (Float.isNaN(f10)) {
                                    int i26 = (int) f10;
                                    int i27 = iArr[2];
                                    Arrays.fill(iArr2, 0);
                                    int i28 = a10;
                                    while (i28 >= 0 && bVar.c(i28, i26)) {
                                        iArr2[2] = iArr2[2] + 1;
                                        i28--;
                                    }
                                    int i29 = bVar.f38384a;
                                    if (i28 >= 0) {
                                        while (i28 >= 0 && !bVar.c(i28, i26)) {
                                            int i30 = iArr2[1];
                                            if (i30 > i27) {
                                                break;
                                            }
                                            iArr2[1] = i30 + 1;
                                            i28--;
                                        }
                                        if (i28 >= 0 && iArr2[1] <= i27) {
                                            while (i28 >= 0 && bVar.c(i28, i26)) {
                                                int i31 = iArr2[0];
                                                if (i31 > i27) {
                                                    break;
                                                }
                                                iArr2[0] = i31 + 1;
                                                i28--;
                                            }
                                            if (iArr2[0] <= i27) {
                                                int i32 = a10 + 1;
                                                while (i32 < i29 && bVar.c(i32, i26)) {
                                                    iArr2[2] = iArr2[2] + 1;
                                                    i32++;
                                                }
                                                if (i32 != i29) {
                                                    while (i32 < i29 && !bVar.c(i32, i26)) {
                                                        int i33 = iArr2[3];
                                                        if (i33 >= i27) {
                                                            break;
                                                        }
                                                        iArr2[3] = i33 + 1;
                                                        i32++;
                                                    }
                                                    if (i32 != i29 && iArr2[3] < i27) {
                                                        while (i32 < i29 && bVar.c(i32, i26)) {
                                                            int i34 = iArr2[4];
                                                            if (i34 >= i27) {
                                                                break;
                                                            }
                                                            iArr2[4] = i34 + 1;
                                                            i32++;
                                                        }
                                                        int i35 = iArr2[4];
                                                        if (i35 < i27 && Math.abs(((((iArr2[0] + iArr2[1]) + iArr2[2]) + iArr2[3]) + i35) - i16) * 5 < i16 && b(iArr2)) {
                                                            f11 = a(iArr2, i32);
                                                            if (Float.isNaN(f11)) {
                                                                int i36 = (int) f11;
                                                                Arrays.fill(iArr2, 0);
                                                                int i37 = 0;
                                                                while (i26 >= i37 && i36 >= i37 && bVar.c(i36 - i37, i26 - i37)) {
                                                                    iArr2[2] = iArr2[2] + 1;
                                                                    i37++;
                                                                }
                                                                if (iArr2[2] != 0) {
                                                                    while (i26 >= i37 && i36 >= i37 && !bVar.c(i36 - i37, i26 - i37)) {
                                                                        iArr2[1] = iArr2[1] + 1;
                                                                        i37++;
                                                                    }
                                                                    if (iArr2[1] != 0) {
                                                                        while (i26 >= i37 && i36 >= i37 && bVar.c(i36 - i37, i26 - i37)) {
                                                                            iArr2[0] = iArr2[0] + 1;
                                                                            i37++;
                                                                        }
                                                                        if (iArr2[0] != 0) {
                                                                            int i38 = 1;
                                                                            while (true) {
                                                                                int i39 = i26 + i38;
                                                                                i12 = bVar.f38385b;
                                                                                if (i39 >= i12 || (i15 = i36 + i38) >= i29 || !bVar.c(i15, i39)) {
                                                                                    break;
                                                                                }
                                                                                iArr2[2] = iArr2[2] + 1;
                                                                                i38++;
                                                                            }
                                                                            while (true) {
                                                                                int i40 = i26 + i38;
                                                                                if (i40 >= i12 || (i14 = i36 + i38) >= i29 || bVar.c(i14, i40)) {
                                                                                    break;
                                                                                }
                                                                                iArr2[3] = iArr2[3] + 1;
                                                                                i38++;
                                                                            }
                                                                            if (iArr2[3] != 0) {
                                                                                while (true) {
                                                                                    int i41 = i26 + i38;
                                                                                    if (i41 >= i12 || (i13 = i36 + i38) >= i29 || !bVar.c(i13, i41)) {
                                                                                        break;
                                                                                    }
                                                                                    iArr2[4] = iArr2[4] + 1;
                                                                                    i38++;
                                                                                }
                                                                                if (iArr2[4] != 0) {
                                                                                    int i42 = 0;
                                                                                    int i43 = 0;
                                                                                    while (true) {
                                                                                        if (i42 < 5) {
                                                                                            int i44 = iArr2[i42];
                                                                                            if (i44 == 0) {
                                                                                                break;
                                                                                            }
                                                                                            i43 += i44;
                                                                                            i42++;
                                                                                        } else if (i43 >= 7) {
                                                                                            float f12 = i43 / 7.0f;
                                                                                            float f13 = f12 / 1.333f;
                                                                                            if (Math.abs(f12 - iArr2[0]) < f13 && Math.abs(f12 - iArr2[1]) < f13 && Math.abs((f12 * 3.0f) - iArr2[2]) < 3.0f * f13 && Math.abs(f12 - iArr2[3]) < f13 && Math.abs(f12 - iArr2[4]) < f13) {
                                                                                                z10 = true;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            z10 = false;
                                                                            if (!z10) {
                                                                                float f14 = i16 / 7.0f;
                                                                                int i45 = 0;
                                                                                while (true) {
                                                                                    arrayList = this.f30839b;
                                                                                    if (i45 < arrayList.size()) {
                                                                                        c cVar = (c) arrayList.get(i45);
                                                                                        float abs = Math.abs(f10 - cVar.f30825b);
                                                                                        float f15 = cVar.f30835c;
                                                                                        float f16 = cVar.f30824a;
                                                                                        if (abs <= f14 && Math.abs(f11 - f16) <= f14) {
                                                                                            float abs2 = Math.abs(f14 - f15);
                                                                                            if (abs2 <= 1.0f || abs2 <= f15) {
                                                                                                z12 = true;
                                                                                                if (!z12) {
                                                                                                    int i46 = cVar.f30836d;
                                                                                                    int i47 = i46 + 1;
                                                                                                    float f17 = i46;
                                                                                                    float f18 = i47;
                                                                                                    arrayList.set(i45, new c(((f16 * f17) + f11) / f18, ((cVar.f30825b * f17) + f10) / f18, ((f17 * f15) + f14) / f18, i47));
                                                                                                    z11 = true;
                                                                                                    break;
                                                                                                }
                                                                                                i45++;
                                                                                            }
                                                                                        }
                                                                                        z12 = false;
                                                                                        if (!z12) {
                                                                                        }
                                                                                    } else {
                                                                                        z11 = false;
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                if (!z11) {
                                                                                    c cVar2 = new c(f11, f10, f14, 1);
                                                                                    arrayList.add(cVar2);
                                                                                    n nVar = this.f30842e;
                                                                                    if (nVar != null) {
                                                                                        nVar.a(cVar2);
                                                                                    }
                                                                                }
                                                                                return true;
                                                                            }
                                                                            return false;
                                                                        }
                                                                    }
                                                                }
                                                                z10 = false;
                                                                if (!z10) {
                                                                }
                                                            } else {
                                                                return false;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    f11 = Float.NaN;
                                    if (Float.isNaN(f11)) {
                                    }
                                } else {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        f10 = Float.NaN;
        if (Float.isNaN(f10)) {
        }
    }

    public final boolean d() {
        ArrayList arrayList = this.f30839b;
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        float f10 = 0.0f;
        int i10 = 0;
        float f11 = 0.0f;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f30836d >= 2) {
                i10++;
                f11 += cVar.f30835c;
            }
        }
        if (i10 < 3) {
            return false;
        }
        float f12 = f11 / size;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            f10 += Math.abs(((c) it2.next()).f30835c - f12);
        }
        if (f10 > f11 * 0.05f) {
            return false;
        }
        return true;
    }
}
