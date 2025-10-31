package ji;

import aj.t;
import com.facebook.stetho.server.http.HttpStatus;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.zxing.NotFoundException;
import hi.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ki.d;
import ki.e;
import ki.g;
import ki.j;
import sh.k;
import sh.m;
import yb.w5;

/* compiled from: RSSExpandedReader.java */
/* loaded from: classes2.dex */
public final class c extends ii.a {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f18066k = {7, 5, 4, 3, 1};

    /* renamed from: l, reason: collision with root package name */
    public static final int[] f18067l = {4, 20, 52, 104, 204};

    /* renamed from: m, reason: collision with root package name */
    public static final int[] f18068m = {0, 348, 1388, 2948, 3988};

    /* renamed from: n, reason: collision with root package name */
    public static final int[][] f18069n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};

    /* renamed from: o, reason: collision with root package name */
    public static final int[][] f18070o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, HttpStatus.HTTP_OK, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, ModuleDescriptor.MODULE_VERSION, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};

    /* renamed from: p, reason: collision with root package name */
    public static final int[][] f18071p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f18072g = new ArrayList(11);
    public final ArrayList h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final int[] f18073i = new int[2];

    /* renamed from: j, reason: collision with root package name */
    public boolean f18074j;

    public static k n(List<a> list) {
        j aVar;
        int size = (list.size() << 1) - 1;
        if (list.get(list.size() - 1).f18061b == null) {
            size--;
        }
        zh.a aVar2 = new zh.a(size * 12);
        int i10 = list.get(0).f18061b.f17007a;
        int i11 = 0;
        for (int i12 = 11; i12 >= 0; i12--) {
            if (((1 << i12) & i10) != 0) {
                aVar2.k(i11);
            }
            i11++;
        }
        for (int i13 = 1; i13 < list.size(); i13++) {
            a aVar3 = list.get(i13);
            int i14 = aVar3.f18060a.f17007a;
            for (int i15 = 11; i15 >= 0; i15--) {
                if (((1 << i15) & i14) != 0) {
                    aVar2.k(i11);
                }
                i11++;
            }
            ii.b bVar = aVar3.f18061b;
            if (bVar != null) {
                for (int i16 = 11; i16 >= 0; i16--) {
                    if (((1 << i16) & bVar.f17007a) != 0) {
                        aVar2.k(i11);
                    }
                    i11++;
                }
            }
        }
        if (aVar2.e(1)) {
            aVar = new g(aVar2);
        } else if (!aVar2.e(2)) {
            aVar = new ki.k(aVar2);
        } else {
            int e10 = w5.e(1, 4, aVar2);
            if (e10 != 4) {
                if (e10 != 5) {
                    int e11 = w5.e(1, 5, aVar2);
                    if (e11 != 12) {
                        if (e11 != 13) {
                            switch (w5.e(1, 7, aVar2)) {
                                case 56:
                                    aVar = new e(aVar2, "310", "11");
                                    break;
                                case 57:
                                    aVar = new e(aVar2, "320", "11");
                                    break;
                                case 58:
                                    aVar = new e(aVar2, "310", "13");
                                    break;
                                case 59:
                                    aVar = new e(aVar2, "320", "13");
                                    break;
                                case 60:
                                    aVar = new e(aVar2, "310", "15");
                                    break;
                                case 61:
                                    aVar = new e(aVar2, "320", "15");
                                    break;
                                case 62:
                                    aVar = new e(aVar2, "310", "17");
                                    break;
                                case 63:
                                    aVar = new e(aVar2, "320", "17");
                                    break;
                                default:
                                    throw new IllegalStateException("unknown decoder: ".concat(String.valueOf(aVar2)));
                            }
                        } else {
                            aVar = new d(aVar2);
                        }
                    } else {
                        aVar = new ki.c(aVar2);
                    }
                } else {
                    aVar = new ki.b(aVar2);
                }
            } else {
                aVar = new ki.a(aVar2);
            }
        }
        String a10 = aVar.a();
        m[] mVarArr = list.get(0).f18062c.f17011c;
        m[] mVarArr2 = list.get(list.size() - 1).f18062c.f17011c;
        return new k(a10, null, new m[]{mVarArr[0], mVarArr[1], mVarArr2[0], mVarArr2[1]}, sh.a.RSS_EXPANDED);
    }

    @Override // hi.q
    public final k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        ArrayList arrayList = this.f18072g;
        arrayList.clear();
        this.f18074j = false;
        try {
            return n(p(i10, aVar));
        } catch (NotFoundException unused) {
            arrayList.clear();
            this.f18074j = true;
            return n(p(i10, aVar));
        }
    }

    public final boolean k() {
        ArrayList arrayList = this.f18072g;
        a aVar = (a) arrayList.get(0);
        ii.b bVar = aVar.f18060a;
        ii.b bVar2 = aVar.f18061b;
        if (bVar2 == null) {
            return false;
        }
        int i10 = bVar2.f17008b;
        int i11 = 2;
        for (int i12 = 1; i12 < arrayList.size(); i12++) {
            a aVar2 = (a) arrayList.get(i12);
            i10 += aVar2.f18060a.f17008b;
            i11++;
            ii.b bVar3 = aVar2.f18061b;
            if (bVar3 != null) {
                i10 += bVar3.f17008b;
                i11++;
            }
        }
        if (((i11 - 4) * 211) + (i10 % 211) != bVar.f17007a) {
            return false;
        }
        return true;
    }

    public final List l(int i10, ArrayList arrayList) {
        boolean z10;
        while (true) {
            ArrayList arrayList2 = this.h;
            if (i10 < arrayList2.size()) {
                b bVar = (b) arrayList2.get(i10);
                ArrayList arrayList3 = this.f18072g;
                arrayList3.clear();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList3.addAll(((b) it.next()).f18063a);
                }
                arrayList3.addAll(bVar.f18063a);
                int[][] iArr = f18071p;
                boolean z11 = false;
                int i11 = 0;
                while (true) {
                    if (i11 >= 10) {
                        break;
                    }
                    int[] iArr2 = iArr[i11];
                    if (arrayList3.size() <= iArr2.length) {
                        int i12 = 0;
                        while (true) {
                            if (i12 < arrayList3.size()) {
                                if (((a) arrayList3.get(i12)).f18062c.f17009a != iArr2[i12]) {
                                    z10 = false;
                                    break;
                                }
                                i12++;
                            } else {
                                z10 = true;
                                break;
                            }
                        }
                        if (z10) {
                            z11 = true;
                            break;
                        }
                    }
                    i11++;
                }
                if (z11) {
                    if (k()) {
                        return arrayList3;
                    }
                    ArrayList arrayList4 = new ArrayList(arrayList);
                    arrayList4.add(bVar);
                    try {
                        return l(i10 + 1, arrayList4);
                    } catch (NotFoundException unused) {
                        continue;
                    }
                }
                i10++;
            } else {
                throw NotFoundException.f10502c;
            }
        }
    }

    public final List<a> m(boolean z10) {
        ArrayList arrayList = this.h;
        List<a> list = null;
        if (arrayList.size() > 25) {
            arrayList.clear();
            return null;
        }
        this.f18072g.clear();
        if (z10) {
            Collections.reverse(arrayList);
        }
        try {
            list = l(0, new ArrayList());
        } catch (NotFoundException unused) {
        }
        if (z10) {
            Collections.reverse(arrayList);
        }
        return list;
    }

    public final ii.b o(zh.a aVar, ii.c cVar, boolean z10, boolean z11) {
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        int i10;
        int[][] iArr;
        boolean z18;
        boolean z19;
        int[] iArr2 = this.f17002b;
        Arrays.fill(iArr2, 0);
        if (z11) {
            q.g(cVar.f17010b[0], aVar, iArr2);
        } else {
            q.f(cVar.f17010b[1], aVar, iArr2);
            int i11 = 0;
            for (int length = iArr2.length - 1; i11 < length; length--) {
                int i12 = iArr2[i11];
                iArr2[i11] = iArr2[length];
                iArr2[length] = i12;
                i11++;
            }
        }
        float E = ac.g.E(iArr2) / 17.0f;
        int[] iArr3 = cVar.f17010b;
        float f10 = (iArr3[1] - iArr3[0]) / 15.0f;
        if (Math.abs(E - f10) / f10 <= 0.3f) {
            int i13 = 0;
            while (true) {
                int length2 = iArr2.length;
                float[] fArr = this.f17004d;
                float[] fArr2 = this.f17003c;
                int[] iArr4 = this.f17006f;
                int[] iArr5 = this.f17005e;
                if (i13 < length2) {
                    float f11 = (iArr2[i13] * 1.0f) / E;
                    int i14 = (int) (0.5f + f11);
                    if (i14 <= 0) {
                        if (f11 >= 0.3f) {
                            i14 = 1;
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    } else if (i14 > 8) {
                        if (f11 <= 8.7f) {
                            i14 = 8;
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    }
                    int i15 = i13 / 2;
                    if ((i13 & 1) == 0) {
                        iArr5[i15] = i14;
                        fArr2[i15] = f11 - i14;
                    } else {
                        iArr4[i15] = i14;
                        fArr[i15] = f11 - i14;
                    }
                    i13++;
                } else {
                    int E2 = ac.g.E(iArr5);
                    int E3 = ac.g.E(iArr4);
                    if (E2 > 13) {
                        z12 = false;
                        z13 = true;
                    } else {
                        boolean z20 = false;
                        if (E2 < 4) {
                            z12 = true;
                            z13 = z20;
                        } else {
                            z12 = false;
                            z13 = z20;
                        }
                    }
                    if (E3 > 13) {
                        z14 = false;
                        z15 = true;
                    } else if (E3 < 4) {
                        z15 = false;
                        z14 = true;
                    } else {
                        z14 = false;
                        z15 = false;
                    }
                    int i16 = (E2 + E3) - 17;
                    if ((E2 & 1) == 1) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if ((E3 & 1) == 0) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean z21 = z13;
                    boolean z22 = z12;
                    boolean z23 = z14;
                    boolean z24 = z15;
                    if (i16 != -1) {
                        if (i16 != 0) {
                            if (i16 == 1) {
                                if (z16) {
                                    if (!z17) {
                                        z21 = true;
                                        z22 = z12;
                                        z23 = z14;
                                        z24 = z15;
                                    } else {
                                        throw NotFoundException.f10502c;
                                    }
                                } else if (z17) {
                                    z24 = true;
                                    z21 = z13;
                                    z22 = z12;
                                    z23 = z14;
                                } else {
                                    throw NotFoundException.f10502c;
                                }
                            } else {
                                throw NotFoundException.f10502c;
                            }
                        } else if (z16) {
                            if (z17) {
                                if (E2 < E3) {
                                    z22 = true;
                                    z24 = true;
                                    z21 = z13;
                                    z23 = z14;
                                } else {
                                    z21 = true;
                                    z23 = true;
                                    z22 = z12;
                                    z24 = z15;
                                }
                            } else {
                                throw NotFoundException.f10502c;
                            }
                        } else if (z17) {
                            throw NotFoundException.f10502c;
                        }
                    } else if (z16) {
                        if (!z17) {
                            z22 = true;
                            z21 = z13;
                            z23 = z14;
                            z24 = z15;
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    } else if (z17) {
                        z23 = true;
                        z21 = z13;
                        z22 = z12;
                        z24 = z15;
                    } else {
                        throw NotFoundException.f10502c;
                    }
                    if (z22) {
                        if (!z21) {
                            ii.a.i(fArr2, iArr5);
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    }
                    if (z21) {
                        ii.a.h(fArr2, iArr5);
                    }
                    if (z23) {
                        if (!z24) {
                            ii.a.i(fArr2, iArr4);
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    }
                    if (z24) {
                        ii.a.h(fArr, iArr4);
                    }
                    int i17 = cVar.f17009a;
                    int i18 = i17 * 4;
                    if (z10) {
                        i10 = 0;
                    } else {
                        i10 = 2;
                    }
                    int i19 = ((i18 + i10) + (!z11 ? 1 : 0)) - 1;
                    int length3 = iArr5.length - 1;
                    int i20 = 0;
                    int i21 = 0;
                    while (true) {
                        iArr = f18070o;
                        if (length3 < 0) {
                            break;
                        }
                        if (i17 == 0 && z10 && z11) {
                            z19 = false;
                        } else {
                            z19 = true;
                        }
                        if (z19) {
                            i20 += iArr5[length3] * iArr[i19][length3 * 2];
                        }
                        i21 += iArr5[length3];
                        length3--;
                    }
                    int i22 = 0;
                    for (int length4 = iArr4.length - 1; length4 >= 0; length4--) {
                        if (i17 == 0 && z10 && z11) {
                            z18 = false;
                        } else {
                            z18 = true;
                        }
                        if (z18) {
                            i22 += iArr4[length4] * iArr[i19][(length4 * 2) + 1];
                        }
                    }
                    int i23 = i20 + i22;
                    if ((i21 & 1) == 0 && i21 <= 13 && i21 >= 4) {
                        int i24 = (13 - i21) / 2;
                        int i25 = f18066k[i24];
                        int i26 = 9 - i25;
                        return new ii.b((t.O(iArr5, i25, true) * f18067l[i24]) + t.O(iArr4, i26, false) + f18068m[i24], i23);
                    }
                    throw NotFoundException.f10502c;
                }
            }
        } else {
            throw NotFoundException.f10502c;
        }
    }

    public final List<a> p(int i10, zh.a aVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15 = false;
        while (true) {
            ArrayList arrayList = this.f18072g;
            if (!z15) {
                try {
                    arrayList.add(q(aVar, arrayList, i10));
                } catch (NotFoundException e10) {
                    if (!arrayList.isEmpty()) {
                        z15 = true;
                    } else {
                        throw e10;
                    }
                }
            } else {
                if (k()) {
                    return arrayList;
                }
                ArrayList arrayList2 = this.h;
                boolean z16 = !arrayList2.isEmpty();
                int i11 = 0;
                boolean z17 = false;
                while (true) {
                    if (i11 < arrayList2.size()) {
                        b bVar = (b) arrayList2.get(i11);
                        int i12 = bVar.f18064b;
                        ArrayList arrayList3 = bVar.f18063a;
                        if (i12 > i10) {
                            z10 = arrayList3.equals(arrayList);
                            break;
                        }
                        z17 = arrayList3.equals(arrayList);
                        i11++;
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10 && !z17) {
                    Iterator it = arrayList2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            b bVar2 = (b) it.next();
                            Iterator it2 = arrayList.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    a aVar2 = (a) it2.next();
                                    Iterator it3 = bVar2.f18063a.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (aVar2.equals((a) it3.next())) {
                                                z14 = true;
                                                break;
                                            }
                                        } else {
                                            z14 = false;
                                            break;
                                        }
                                    }
                                    if (!z14) {
                                        z13 = false;
                                        break;
                                    }
                                } else {
                                    z13 = true;
                                    break;
                                }
                            }
                            if (z13) {
                                z11 = true;
                                break;
                            }
                        } else {
                            z11 = false;
                            break;
                        }
                    }
                    if (!z11) {
                        arrayList2.add(i11, new b(i10, arrayList));
                        Iterator it4 = arrayList2.iterator();
                        while (it4.hasNext()) {
                            b bVar3 = (b) it4.next();
                            if (bVar3.f18063a.size() != arrayList.size()) {
                                Iterator it5 = bVar3.f18063a.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        if (!arrayList.contains((a) it5.next())) {
                                            z12 = false;
                                            break;
                                        }
                                    } else {
                                        z12 = true;
                                        break;
                                    }
                                }
                                if (z12) {
                                    it4.remove();
                                }
                            }
                        }
                    }
                }
                if (z16) {
                    List<a> m4 = m(false);
                    if (m4 != null) {
                        return m4;
                    }
                    List<a> m7 = m(true);
                    if (m7 != null) {
                        return m7;
                    }
                }
                throw NotFoundException.f10502c;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:48|49|(9:103|57|58|59|(4:62|63|(4:66|67|(3:69|(1:71)(1:93)|72)(1:94)|(8:75|76|(3:78|(1:80)(1:85)|(2:82|83))|86|87|88|89|90)(1:74))(1:65)|60)|95|96|97|99)|(2:51|(1:53)(1:102))|56|57|58|59|(1:60)|95|96|97|99) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0106, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9 A[Catch: NotFoundException -> 0x0106, TRY_LEAVE, TryCatch #1 {NotFoundException -> 0x0106, blocks: (B:59:0x00d3, B:62:0x00d9, B:96:0x0103, B:97:0x0105), top: B:58:0x00d3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a q(zh.a aVar, ArrayList arrayList, int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int g4;
        int i16;
        boolean z11;
        int g10;
        int i17;
        int i18 = 2;
        int i19 = 0;
        int i20 = 1;
        if (arrayList.size() % 2 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f18074j) {
            z10 = !z10;
        }
        boolean z12 = true;
        int i21 = -1;
        while (true) {
            int[] iArr = this.f17001a;
            iArr[i19] = i19;
            iArr[i20] = i19;
            iArr[i18] = i19;
            int i22 = 3;
            iArr[3] = i19;
            int i23 = aVar.f38383b;
            if (i21 >= 0) {
                i11 = i21;
            } else if (arrayList.isEmpty()) {
                i11 = i19;
            } else {
                i11 = ((a) arrayList.get(arrayList.size() - i20)).f18062c.f17010b[i20];
            }
            if (arrayList.size() % i18 != 0) {
                i12 = i20;
            } else {
                i12 = i19;
            }
            if (this.f18074j) {
                i12 ^= 1;
            }
            int i24 = i19;
            while (i11 < i23) {
                i24 = aVar.e(i11) ^ i20;
                if (i24 == 0) {
                    break;
                }
                i11++;
            }
            boolean z13 = i24;
            int i25 = i11;
            while (i11 < i23) {
                if (aVar.e(i11) != z13) {
                    iArr[i19] = iArr[i19] + i20;
                    i13 = i22;
                    i14 = i20;
                } else {
                    if (i19 == i22) {
                        if (i12 != 0) {
                            int length = iArr.length;
                            for (int i26 = 0; i26 < length / 2; i26++) {
                                int i27 = iArr[i26];
                                int i28 = (length - i26) - 1;
                                iArr[i26] = iArr[i28];
                                iArr[i28] = i27;
                            }
                        }
                        if (ii.a.j(iArr)) {
                            int[] iArr2 = this.f18073i;
                            iArr2[0] = i25;
                            iArr2[1] = i11;
                            if (!z10) {
                                i15 = 1;
                                g4 = aVar.g(i11 + 1);
                                i16 = g4 - iArr2[1];
                                int i29 = g4;
                                int i30 = i25;
                                System.arraycopy(iArr, 0, iArr, i15, iArr.length - i15);
                                iArr[0] = i16;
                                ii.b bVar = null;
                                int[][] iArr3 = f18069n;
                                for (i17 = 0; i17 < 6; i17++) {
                                    if (q.e(iArr, iArr3[i17], 0.45f) < 0.2f) {
                                        ii.c cVar = new ii.c(i17, i30, i29, i10, new int[]{i30, i29});
                                        if (cVar == null) {
                                            int i31 = iArr2[0];
                                            if (aVar.e(i31)) {
                                                g10 = aVar.f(aVar.g(i31));
                                            } else {
                                                g10 = aVar.g(aVar.f(i31));
                                            }
                                            i21 = g10;
                                        } else {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            ii.b o10 = o(aVar, cVar, z10, true);
                                            if (!arrayList.isEmpty()) {
                                                if (((a) arrayList.get(arrayList.size() - 1)).f18061b == null) {
                                                    z11 = true;
                                                } else {
                                                    z11 = false;
                                                }
                                                if (z11) {
                                                    throw NotFoundException.f10502c;
                                                }
                                            }
                                            try {
                                                bVar = o(aVar, cVar, z10, false);
                                            } catch (NotFoundException unused) {
                                            }
                                            return new a(o10, bVar, cVar);
                                        }
                                        i18 = 2;
                                        i19 = 0;
                                        i20 = 1;
                                    }
                                }
                                throw NotFoundException.f10502c;
                                break;
                            }
                            do {
                                i25--;
                                if (i25 < 0) {
                                    break;
                                }
                            } while (!aVar.e(i25));
                            i25++;
                            i16 = iArr2[0] - i25;
                            i15 = 1;
                            g4 = iArr2[1];
                            int i292 = g4;
                            int i302 = i25;
                            System.arraycopy(iArr, 0, iArr, i15, iArr.length - i15);
                            iArr[0] = i16;
                            ii.b bVar2 = null;
                            int[][] iArr32 = f18069n;
                            while (i17 < 6) {
                            }
                            throw NotFoundException.f10502c;
                            break;
                            break;
                        }
                        if (i12 != 0) {
                            int length2 = iArr.length;
                            for (int i32 = 0; i32 < length2 / 2; i32++) {
                                int i33 = iArr[i32];
                                int i34 = (length2 - i32) - 1;
                                iArr[i32] = iArr[i34];
                                iArr[i34] = i33;
                            }
                        }
                        i14 = 1;
                        i25 += iArr[0] + iArr[1];
                        iArr[0] = iArr[2];
                        i13 = 3;
                        iArr[1] = iArr[3];
                        iArr[2] = 0;
                        iArr[3] = 0;
                        i19--;
                    } else {
                        i13 = i22;
                        i14 = i20;
                        i19++;
                    }
                    iArr[i19] = i14;
                    z13 = !z13;
                }
                i11++;
                i20 = i14;
                i22 = i13;
            }
            throw NotFoundException.f10502c;
        }
    }

    @Override // hi.q, sh.j
    public final void reset() {
        this.f18072g.clear();
        this.h.clear();
    }
}
