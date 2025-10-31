package ii;

import ac.g;
import aj.t;
import com.google.zxing.NotFoundException;
import hi.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import sh.k;
import sh.m;
import sh.n;

/* compiled from: RSS14Reader.java */
/* loaded from: classes2.dex */
public final class e extends a {

    /* renamed from: i, reason: collision with root package name */
    public static final int[] f17014i = {1, 10, 34, 70, 126};

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f17015j = {4, 20, 48, 81};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f17016k = {0, 161, 961, 2015, 2715};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f17017l = {0, 336, 1036, 1516};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f17018m = {8, 6, 4, 3, 1};

    /* renamed from: n, reason: collision with root package name */
    public static final int[] f17019n = {2, 4, 6, 8};

    /* renamed from: o, reason: collision with root package name */
    public static final int[][] f17020o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f17021g = new ArrayList();
    public final ArrayList h = new ArrayList();

    public static void k(ArrayList arrayList, d dVar) {
        boolean z10;
        if (dVar == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                d dVar2 = (d) it.next();
                if (dVar2.f17007a == dVar.f17007a) {
                    z10 = true;
                    dVar2.f17013d++;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            arrayList.add(dVar);
        }
    }

    @Override // hi.q
    public final k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        boolean z10;
        d m4 = m(aVar, false, i10, map);
        ArrayList arrayList = this.f17021g;
        k(arrayList, m4);
        aVar.j();
        d m7 = m(aVar, true, i10, map);
        ArrayList arrayList2 = this.h;
        k(arrayList2, m7);
        aVar.j();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (dVar.f17013d > 1) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    d dVar2 = (d) it2.next();
                    if (dVar2.f17013d > 1) {
                        int i11 = ((dVar2.f17008b * 16) + dVar.f17008b) % 79;
                        c cVar = dVar.f17012c;
                        int i12 = cVar.f17009a * 9;
                        c cVar2 = dVar2.f17012c;
                        int i13 = i12 + cVar2.f17009a;
                        if (i13 > 72) {
                            i13--;
                        }
                        if (i13 > 8) {
                            i13--;
                        }
                        if (i11 == i13) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            String valueOf = String.valueOf((dVar.f17007a * 4537077) + dVar2.f17007a);
                            StringBuilder sb2 = new StringBuilder(14);
                            for (int length = 13 - valueOf.length(); length > 0; length--) {
                                sb2.append('0');
                            }
                            sb2.append(valueOf);
                            int i14 = 0;
                            for (int i15 = 0; i15 < 13; i15++) {
                                int charAt = sb2.charAt(i15) - '0';
                                if ((i15 & 1) == 0) {
                                    charAt *= 3;
                                }
                                i14 += charAt;
                            }
                            int i16 = 10 - (i14 % 10);
                            if (i16 == 10) {
                                i16 = 0;
                            }
                            sb2.append(i16);
                            String sb3 = sb2.toString();
                            m[] mVarArr = cVar.f17011c;
                            m[] mVarArr2 = cVar2.f17011c;
                            return new k(sb3, null, new m[]{mVarArr[0], mVarArr[1], mVarArr2[0], mVarArr2[1]}, sh.a.RSS_14);
                        }
                    }
                }
            }
        }
        throw NotFoundException.f10502c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x00a9, code lost:
    
        r17 = false;
        r16 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x00a7, code lost:
    
        if (r5 < 4) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008e, code lost:
    
        if (r5 < 4) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
    
        r16 = false;
        r17 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b l(zh.a aVar, c cVar, boolean z10) {
        int i10;
        float[] fArr;
        float[] fArr2;
        int[] iArr;
        int[] iArr2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int[] iArr3 = this.f17002b;
        Arrays.fill(iArr3, 0);
        int[] iArr4 = cVar.f17010b;
        if (z10) {
            q.g(iArr4[0], aVar, iArr3);
        } else {
            q.f(iArr4[1], aVar, iArr3);
            int i11 = 0;
            for (int length = iArr3.length - 1; i11 < length; length--) {
                int i12 = iArr3[i11];
                iArr3[i11] = iArr3[length];
                iArr3[length] = i12;
                i11++;
            }
        }
        if (z10) {
            i10 = 16;
        } else {
            i10 = 15;
        }
        float E = g.E(iArr3) / i10;
        int i13 = 0;
        while (true) {
            int length2 = iArr3.length;
            fArr = this.f17004d;
            fArr2 = this.f17003c;
            iArr = this.f17006f;
            iArr2 = this.f17005e;
            if (i13 >= length2) {
                break;
            }
            float f10 = iArr3[i13] / E;
            int i14 = (int) (0.5f + f10);
            if (i14 <= 0) {
                i14 = 1;
            } else if (i14 > 8) {
                i14 = 8;
            }
            int i15 = i13 / 2;
            if ((i13 & 1) == 0) {
                iArr2[i15] = i14;
                fArr2[i15] = f10 - i14;
            } else {
                iArr[i15] = i14;
                fArr[i15] = f10 - i14;
            }
            i13++;
        }
        int E2 = g.E(iArr2);
        int E3 = g.E(iArr);
        if (z10) {
            if (E2 > 12) {
                z12 = false;
                z11 = true;
            } else {
                z11 = false;
                if (E2 < 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            if (E3 <= 12) {
            }
            z13 = false;
            z14 = true;
        } else {
            if (E2 > 11) {
                z12 = false;
                z11 = true;
            } else if (E2 < 5) {
                z11 = false;
                z12 = true;
            } else {
                z11 = false;
                z12 = false;
            }
            if (E3 <= 10) {
            }
            z13 = false;
            z14 = true;
        }
        int i16 = (E2 + E3) - i10;
        if ((E2 & 1) == z10) {
            z15 = true;
        } else {
            z15 = false;
        }
        if ((E3 & 1) == 1) {
            z16 = true;
        } else {
            z16 = false;
        }
        if (i16 != -1) {
            if (i16 != 0) {
                if (i16 == 1) {
                    if (z15) {
                        if (!z16) {
                            z11 = true;
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    } else if (z16) {
                        z14 = true;
                    } else {
                        throw NotFoundException.f10502c;
                    }
                } else {
                    throw NotFoundException.f10502c;
                }
            } else if (z15) {
                if (z16) {
                    if (E2 < E3) {
                        z12 = true;
                        z14 = true;
                    } else {
                        z11 = true;
                        z13 = true;
                    }
                } else {
                    throw NotFoundException.f10502c;
                }
            } else if (z16) {
                throw NotFoundException.f10502c;
            }
        } else if (z15) {
            if (!z16) {
                z12 = true;
            } else {
                throw NotFoundException.f10502c;
            }
        } else if (z16) {
            z13 = true;
        } else {
            throw NotFoundException.f10502c;
        }
        if (z12) {
            if (!z11) {
                a.i(fArr2, iArr2);
            } else {
                throw NotFoundException.f10502c;
            }
        }
        if (z11) {
            a.h(fArr2, iArr2);
        }
        if (z13) {
            if (!z14) {
                a.i(fArr2, iArr);
            } else {
                throw NotFoundException.f10502c;
            }
        }
        if (z14) {
            a.h(fArr, iArr);
        }
        int i17 = 0;
        int i18 = 0;
        for (int length3 = iArr2.length - 1; length3 >= 0; length3--) {
            int i19 = iArr2[length3];
            i17 = (i17 * 9) + i19;
            i18 += i19;
        }
        int i20 = 0;
        int i21 = 0;
        for (int length4 = iArr.length - 1; length4 >= 0; length4--) {
            int i22 = iArr[length4];
            i20 = (i20 * 9) + i22;
            i21 += i22;
        }
        int i23 = (i20 * 3) + i17;
        if (z10) {
            if ((i18 & 1) == 0 && i18 <= 12 && i18 >= 4) {
                int i24 = (12 - i18) / 2;
                int i25 = f17018m[i24];
                int i26 = 9 - i25;
                return new b((t.O(iArr2, i25, false) * f17014i[i24]) + t.O(iArr, i26, true) + f17016k[i24], i23);
            }
            throw NotFoundException.f10502c;
        }
        if ((i21 & 1) == 0 && i21 <= 10 && i21 >= 4) {
            int i27 = (10 - i21) / 2;
            int i28 = f17019n[i27];
            return new b((t.O(iArr, 9 - i28, false) * f17015j[i27]) + t.O(iArr2, i28, true) + f17017l[i27], i23);
        }
        throw NotFoundException.f10502c;
    }

    public final d m(zh.a aVar, boolean z10, int i10, Map<sh.b, ?> map) {
        n nVar;
        try {
            c o10 = o(aVar, i10, z10, n(aVar, z10));
            if (map == null) {
                nVar = null;
            } else {
                nVar = (n) map.get(sh.b.NEED_RESULT_POINT_CALLBACK);
            }
            if (nVar != null) {
                int[] iArr = o10.f17010b;
                float f10 = ((iArr[0] + iArr[1]) - 1) / 2.0f;
                if (z10) {
                    f10 = (aVar.f38383b - 1) - f10;
                }
                nVar.a(new m(f10, i10));
            }
            b l10 = l(aVar, o10, true);
            b l11 = l(aVar, o10, false);
            return new d((l10.f17007a * 1597) + l11.f17007a, (l11.f17008b * 4) + l10.f17008b, o10);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final int[] n(zh.a aVar, boolean z10) {
        int[] iArr = this.f17001a;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        int i10 = aVar.f38383b;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < i10) {
            z11 = !aVar.e(i11);
            if (z10 == z11) {
                break;
            }
            i11++;
        }
        int i12 = 0;
        int i13 = i11;
        while (i11 < i10) {
            if (aVar.e(i11) != z11) {
                iArr[i12] = iArr[i12] + 1;
            } else {
                if (i12 == 3) {
                    if (a.j(iArr)) {
                        return new int[]{i13, i11};
                    }
                    i13 += iArr[0] + iArr[1];
                    iArr[0] = iArr[2];
                    iArr[1] = iArr[3];
                    iArr[2] = 0;
                    iArr[3] = 0;
                    i12--;
                } else {
                    i12++;
                }
                iArr[i12] = 1;
                z11 = !z11;
            }
            i11++;
        }
        throw NotFoundException.f10502c;
    }

    public final c o(zh.a aVar, int i10, boolean z10, int[] iArr) {
        int i11;
        int i12;
        boolean e10 = aVar.e(iArr[0]);
        int i13 = iArr[0] - 1;
        while (i13 >= 0 && e10 != aVar.e(i13)) {
            i13--;
        }
        int i14 = i13 + 1;
        int i15 = iArr[0] - i14;
        int[] iArr2 = this.f17001a;
        System.arraycopy(iArr2, 0, iArr2, 1, iArr2.length - 1);
        iArr2[0] = i15;
        int[][] iArr3 = f17020o;
        for (int i16 = 0; i16 < 9; i16++) {
            if (q.e(iArr2, iArr3[i16], 0.45f) < 0.2f) {
                int i17 = iArr[1];
                if (z10) {
                    int i18 = aVar.f38383b;
                    i11 = (i18 - 1) - i17;
                    i12 = (i18 - 1) - i14;
                } else {
                    i11 = i17;
                    i12 = i14;
                }
                return new c(i16, i12, i11, i10, new int[]{i14, i17});
            }
        }
        throw NotFoundException.f10502c;
    }

    @Override // hi.q, sh.j
    public final void reset() {
        this.f17021g.clear();
        this.h.clear();
    }
}
