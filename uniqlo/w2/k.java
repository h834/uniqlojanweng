package w2;

import android.os.Looper;
import android.util.Pair;
import androidx.media3.common.u;
import androidx.media3.common.v;
import androidx.media3.common.x;
import d2.y;
import h2.f1;
import h2.g1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import t2.s;
import w2.a;
import w2.h;
import w2.i;
import xd.c0;
import xd.i0;
import xd.j0;
import xd.l0;
import xd.n0;
import xd.t;

/* compiled from: MappingTrackSelector.java */
/* loaded from: classes.dex */
public abstract class k extends n {

    /* compiled from: MappingTrackSelector.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f33837a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f33838b;

        /* renamed from: c, reason: collision with root package name */
        public final s[] f33839c;

        /* renamed from: d, reason: collision with root package name */
        public final int[] f33840d;

        /* renamed from: e, reason: collision with root package name */
        public final int[][][] f33841e;

        /* renamed from: f, reason: collision with root package name */
        public final s f33842f;

        public a(int[] iArr, s[] sVarArr, int[] iArr2, int[][][] iArr3, s sVar) {
            this.f33838b = iArr;
            this.f33839c = sVarArr;
            this.f33841e = iArr3;
            this.f33840d = iArr2;
            this.f33842f = sVar;
            this.f33837a = iArr.length;
        }
    }

    @Override // w2.n
    public final void b(Object obj) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:340:0x0598, code lost:
    
        if (r4 != 2) goto L281;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // w2.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o d(f1[] f1VarArr, s sVar) {
        h.c cVar;
        s[] sVarArr;
        int[] iArr;
        boolean z10;
        String str;
        s[] sVarArr2;
        boolean z11;
        boolean z12;
        n0 n0Var;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        g1 g1Var;
        i aVar;
        n0 e10;
        int[][][] iArr2;
        a aVar2;
        x2.d dVar;
        long j10;
        double d5;
        long j11;
        boolean z18;
        h.d dVar2;
        i.a aVar3;
        i.a aVar4;
        s[] sVarArr3;
        int[] iArr3;
        i.a aVar5;
        u uVar;
        int[] iArr4;
        h.e eVar;
        boolean z19;
        int[] iArr5;
        boolean z20;
        s sVar2 = sVar;
        boolean z21 = true;
        int[] iArr6 = new int[f1VarArr.length + 1];
        int length = f1VarArr.length + 1;
        u[][] uVarArr = new u[length];
        int[][][] iArr7 = new int[f1VarArr.length + 1][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = sVar2.f31465a;
            uVarArr[i10] = new u[i11];
            iArr7[i10] = new int[i11];
        }
        int length2 = f1VarArr.length;
        int[] iArr8 = new int[length2];
        for (int i12 = 0; i12 < length2; i12++) {
            iArr8[i12] = f1VarArr[i12].p();
        }
        int i13 = 0;
        while (i13 < sVar2.f31465a) {
            u a10 = sVar2.a(i13);
            if (a10.f4242c == 5) {
                z19 = z21;
            } else {
                z19 = false;
            }
            int length3 = f1VarArr.length;
            boolean z22 = z21;
            int i14 = 0;
            for (int i15 = 0; i15 < f1VarArr.length; i15++) {
                f1 f1Var = f1VarArr[i15];
                int i16 = 0;
                for (int i17 = 0; i17 < a10.f4240a; i17++) {
                    i16 = Math.max(i16, f1Var.e(a10.f4243d[i17]) & 7);
                }
                if (iArr6[i15] == 0) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if (i16 > i14 || (i16 == i14 && z19 && !z22 && z20)) {
                    z22 = z20;
                    i14 = i16;
                    length3 = i15;
                }
            }
            if (length3 == f1VarArr.length) {
                iArr5 = new int[a10.f4240a];
            } else {
                f1 f1Var2 = f1VarArr[length3];
                int[] iArr9 = new int[a10.f4240a];
                for (int i18 = 0; i18 < a10.f4240a; i18++) {
                    iArr9[i18] = f1Var2.e(a10.f4243d[i18]);
                }
                iArr5 = iArr9;
            }
            int i19 = iArr6[length3];
            uVarArr[length3][i19] = a10;
            iArr7[length3][i19] = iArr5;
            iArr6[length3] = i19 + 1;
            i13++;
            sVar2 = sVar;
            z21 = true;
        }
        s[] sVarArr4 = new s[f1VarArr.length];
        String[] strArr = new String[f1VarArr.length];
        int[] iArr10 = new int[f1VarArr.length];
        for (int i20 = 0; i20 < f1VarArr.length; i20++) {
            int i21 = iArr6[i20];
            sVarArr4[i20] = new s((u[]) y.M(i21, uVarArr[i20]));
            iArr7[i20] = (int[][]) y.M(i21, iArr7[i20]);
            strArr[i20] = f1VarArr[i20].getName();
            iArr10[i20] = ((h2.e) f1VarArr[i20]).f15230a;
        }
        a aVar6 = new a(iArr10, sVarArr4, iArr8, iArr7, new s((u[]) y.M(iArr6[f1VarArr.length], uVarArr[f1VarArr.length])));
        h hVar = (h) this;
        synchronized (hVar.f33759c) {
            cVar = hVar.f33763g;
            if (cVar.f33791s0 && y.f11361a >= 32 && (eVar = hVar.h) != null) {
                Looper myLooper = Looper.myLooper();
                ac.g.j(myLooper);
                eVar.b(hVar, myLooper);
            }
        }
        int i22 = aVar6.f33837a;
        i.a[] aVarArr = new i.a[i22];
        int i23 = 2;
        Pair l10 = h.l(2, aVar6, iArr7, new i2.c(4, cVar, iArr8), new d(1));
        if (l10 != null) {
            aVarArr[((Integer) l10.second).intValue()] = (i.a) l10.first;
        }
        int i24 = 0;
        while (true) {
            int i25 = aVar6.f33837a;
            sVarArr = aVar6.f33839c;
            iArr = aVar6.f33838b;
            if (i24 < i25) {
                if (2 == iArr[i24] && sVarArr[i24].f31465a > 0) {
                    z10 = true;
                    break;
                }
                i24++;
            } else {
                z10 = false;
                break;
            }
        }
        Pair l11 = h.l(1, aVar6, iArr7, new f(hVar, cVar, z10), new k2.a(1));
        if (l11 != null) {
            aVarArr[((Integer) l11.second).intValue()] = (i.a) l11.first;
        }
        if (l11 == null) {
            str = null;
        } else {
            i.a aVar7 = (i.a) l11.first;
            str = aVar7.f33834a.f4243d[aVar7.f33835b[0]].f3964c;
        }
        int i26 = 3;
        Pair l12 = h.l(3, aVar6, iArr7, new i2.g(i26, cVar, str), new s0.d(1));
        if (l12 != null) {
            aVarArr[((Integer) l12.second).intValue()] = (i.a) l12.first;
        }
        int i27 = 0;
        while (i27 < i22) {
            int i28 = iArr[i27];
            if (i28 != i23 && i28 != 1 && i28 != i26) {
                s sVar3 = sVarArr[i27];
                int[][] iArr11 = iArr7[i27];
                u uVar2 = null;
                int i29 = 0;
                int i30 = 0;
                h.b bVar = null;
                while (i29 < sVar3.f31465a) {
                    u a11 = sVar3.a(i29);
                    int[] iArr12 = iArr11[i29];
                    u uVar3 = uVar2;
                    h.b bVar2 = bVar;
                    int i31 = 0;
                    while (i31 < a11.f4240a) {
                        s[] sVarArr5 = sVarArr;
                        if (h.i(iArr12[i31], cVar.f33792t0)) {
                            uVar = a11;
                            h.b bVar3 = new h.b(a11.f4243d[i31], iArr12[i31]);
                            if (bVar2 != null) {
                                iArr4 = iArr;
                                if (xd.n.f35464a.c(bVar3.f33779b, bVar2.f33779b).c(bVar3.f33778a, bVar2.f33778a).e() <= 0) {
                                }
                            } else {
                                iArr4 = iArr;
                            }
                            i30 = i31;
                            bVar2 = bVar3;
                            uVar3 = uVar;
                        } else {
                            uVar = a11;
                            iArr4 = iArr;
                        }
                        i31++;
                        sVarArr = sVarArr5;
                        a11 = uVar;
                        iArr = iArr4;
                    }
                    i29++;
                    bVar = bVar2;
                    uVar2 = uVar3;
                }
                sVarArr3 = sVarArr;
                iArr3 = iArr;
                if (uVar2 == null) {
                    aVar5 = null;
                } else {
                    aVar5 = new i.a(0, uVar2, new int[]{i30});
                }
                aVarArr[i27] = aVar5;
            } else {
                sVarArr3 = sVarArr;
                iArr3 = iArr;
            }
            i27++;
            sVarArr = sVarArr3;
            iArr = iArr3;
            i23 = 2;
            i26 = 3;
        }
        int i32 = aVar6.f33837a;
        HashMap hashMap = new HashMap();
        int i33 = 0;
        while (true) {
            sVarArr2 = aVar6.f33839c;
            if (i33 >= i32) {
                break;
            }
            h.g(sVarArr2[i33], cVar, hashMap);
            i33++;
        }
        h.g(aVar6.f33842f, cVar, hashMap);
        for (int i34 = 0; i34 < i32; i34++) {
            v vVar = (v) hashMap.get(Integer.valueOf(aVar6.f33838b[i34]));
            if (vVar != null) {
                t<Integer> tVar = vVar.f4261b;
                if (!tVar.isEmpty()) {
                    s sVar4 = sVarArr2[i34];
                    u uVar4 = vVar.f4260a;
                    if (sVar4.b(uVar4) != -1) {
                        aVar4 = new i.a(0, uVar4, ae.a.d(tVar));
                        aVarArr[i34] = aVar4;
                    }
                }
                aVar4 = null;
                aVarArr[i34] = aVar4;
            }
        }
        int i35 = aVar6.f33837a;
        for (int i36 = 0; i36 < i35; i36++) {
            s sVar5 = aVar6.f33839c[i36];
            Map<s, h.d> map = cVar.f33795w0.get(i36);
            if (map != null && map.containsKey(sVar5)) {
                z18 = true;
            } else {
                z18 = false;
            }
            if (z18) {
                Map<s, h.d> map2 = cVar.f33795w0.get(i36);
                if (map2 != null) {
                    dVar2 = map2.get(sVar5);
                } else {
                    dVar2 = null;
                }
                if (dVar2 != null) {
                    int[] iArr13 = dVar2.f33802b;
                    if (iArr13.length != 0) {
                        aVar3 = new i.a(dVar2.f33803c, sVar5.a(dVar2.f33801a), iArr13);
                        aVarArr[i36] = aVar3;
                    }
                }
                aVar3 = null;
                aVarArr[i36] = aVar3;
            }
        }
        for (int i37 = 0; i37 < i22; i37++) {
            int i38 = aVar6.f33838b[i37];
            if (cVar.f33796x0.get(i37) || cVar.H.contains(Integer.valueOf(i38))) {
                aVarArr[i37] = null;
            }
        }
        i.b bVar4 = hVar.f33761e;
        x2.d dVar3 = hVar.f33844b;
        ac.g.j(dVar3);
        ((a.b) bVar4).getClass();
        ArrayList arrayList = new ArrayList();
        for (int i39 = 0; i39 < i22; i39++) {
            i.a aVar8 = aVarArr[i39];
            if (aVar8 != null && aVar8.f33835b.length > 1) {
                t.b bVar5 = t.f35504b;
                t.a aVar9 = new t.a();
                aVar9.b(new a.C0490a(0L, 0L));
                arrayList.add(aVar9);
            } else {
                arrayList.add(null);
            }
        }
        long[][] jArr = new long[i22];
        for (int i40 = 0; i40 < i22; i40++) {
            i.a aVar10 = aVarArr[i40];
            if (aVar10 == null) {
                jArr[i40] = new long[0];
            } else {
                int[] iArr14 = aVar10.f33835b;
                jArr[i40] = new long[iArr14.length];
                for (int i41 = 0; i41 < iArr14.length; i41++) {
                    long j12 = aVar10.f33834a.f4243d[iArr14[i41]].f3969p;
                    long[] jArr2 = jArr[i40];
                    if (j12 == -1) {
                        j12 = 0;
                    }
                    jArr2[i41] = j12;
                }
                Arrays.sort(jArr[i40]);
            }
        }
        int[] iArr15 = new int[i22];
        long[] jArr3 = new long[i22];
        for (int i42 = 0; i42 < i22; i42++) {
            long[] jArr4 = jArr[i42];
            if (jArr4.length == 0) {
                j11 = 0;
            } else {
                j11 = jArr4[0];
            }
            jArr3[i42] = j11;
        }
        w2.a.v(arrayList, jArr3);
        l0 l0Var = l0.f35462a;
        l0Var.getClass();
        c0.b(2, "expectedValuesPerKey");
        j0 j0Var = new j0(new TreeMap(l0Var), new i0(2));
        int i43 = 0;
        while (i43 < i22) {
            long[] jArr5 = jArr[i43];
            if (jArr5.length <= 1) {
                dVar = dVar3;
                iArr2 = iArr7;
                j10 = -1;
                aVar2 = aVar6;
            } else {
                int length4 = jArr5.length;
                double[] dArr = new double[length4];
                int i44 = 0;
                while (true) {
                    long[] jArr6 = jArr[i43];
                    iArr2 = iArr7;
                    double d10 = 0.0d;
                    if (i44 >= jArr6.length) {
                        break;
                    }
                    a aVar11 = aVar6;
                    x2.d dVar4 = dVar3;
                    long j13 = jArr6[i44];
                    if (j13 != -1) {
                        d10 = Math.log(j13);
                    }
                    dArr[i44] = d10;
                    i44++;
                    aVar6 = aVar11;
                    iArr7 = iArr2;
                    dVar3 = dVar4;
                }
                aVar2 = aVar6;
                dVar = dVar3;
                j10 = -1;
                int i45 = length4 - 1;
                double d11 = dArr[i45] - dArr[0];
                int i46 = 0;
                while (i46 < i45) {
                    double d12 = dArr[i46];
                    i46++;
                    double d13 = (d12 + dArr[i46]) * 0.5d;
                    if (d11 == 0.0d) {
                        d5 = 1.0d;
                    } else {
                        d5 = (d13 - dArr[0]) / d11;
                    }
                    Double valueOf = Double.valueOf(d5);
                    double d14 = d11;
                    Integer valueOf2 = Integer.valueOf(i43);
                    Map<K, Collection<V>> map3 = j0Var.f35342d;
                    int i47 = i45;
                    Collection collection = (Collection) map3.get(valueOf);
                    if (collection == null) {
                        List list = (List) j0Var.f35440f.get();
                        if (list.add(valueOf2)) {
                            j0Var.f35343e++;
                            map3.put(valueOf, list);
                        } else {
                            throw new AssertionError("New Collection violated the Collection spec");
                        }
                    } else if (collection.add(valueOf2)) {
                        j0Var.f35343e++;
                    }
                    d11 = d14;
                    i45 = i47;
                }
            }
            i43++;
            aVar6 = aVar2;
            iArr7 = iArr2;
            dVar3 = dVar;
        }
        x2.d dVar5 = dVar3;
        int[][][] iArr16 = iArr7;
        a aVar12 = aVar6;
        t q10 = t.q(j0Var.g());
        for (int i48 = 0; i48 < q10.size(); i48++) {
            int intValue = ((Integer) q10.get(i48)).intValue();
            int i49 = iArr15[intValue] + 1;
            iArr15[intValue] = i49;
            jArr3[intValue] = jArr[intValue][i49];
            w2.a.v(arrayList, jArr3);
        }
        for (int i50 = 0; i50 < i22; i50++) {
            if (arrayList.get(i50) != null) {
                jArr3[i50] = jArr3[i50] * 2;
            }
        }
        w2.a.v(arrayList, jArr3);
        t.a aVar13 = new t.a();
        for (int i51 = 0; i51 < arrayList.size(); i51++) {
            t.a aVar14 = (t.a) arrayList.get(i51);
            if (aVar14 == null) {
                e10 = n0.f35468e;
            } else {
                e10 = aVar14.e();
            }
            aVar13.b(e10);
        }
        n0 e11 = aVar13.e();
        i[] iVarArr = new i[i22];
        for (int i52 = 0; i52 < i22; i52++) {
            i.a aVar15 = aVarArr[i52];
            if (aVar15 != null) {
                int[] iArr17 = aVar15.f33835b;
                if (iArr17.length != 0) {
                    if (iArr17.length == 1) {
                        aVar = new j(iArr17[0], aVar15.f33836c, aVar15.f33834a);
                    } else {
                        long j14 = 25000;
                        aVar = new w2.a(aVar15.f33834a, iArr17, aVar15.f33836c, dVar5, 10000, j14, j14, (t) e11.get(i52));
                    }
                    iVarArr[i52] = aVar;
                }
            }
        }
        g1[] g1VarArr = new g1[i22];
        for (int i53 = 0; i53 < i22; i53++) {
            int i54 = aVar12.f33838b[i53];
            if (!cVar.f33796x0.get(i53) && !cVar.H.contains(Integer.valueOf(i54))) {
                z16 = false;
            } else {
                z16 = true;
            }
            if (!z16 && (aVar12.f33838b[i53] == -2 || iVarArr[i53] != null)) {
                z17 = true;
            } else {
                z17 = false;
            }
            if (z17) {
                g1Var = g1.f15262b;
            } else {
                g1Var = null;
            }
            g1VarArr[i53] = g1Var;
        }
        if (cVar.f33793u0) {
            int i55 = -1;
            int i56 = -1;
            for (int i57 = 0; i57 < aVar12.f33837a; i57++) {
                int i58 = aVar12.f33838b[i57];
                i iVar = iVarArr[i57];
                if (i58 == 1) {
                }
                if (iVar != null) {
                    int[][] iArr18 = iArr16[i57];
                    int b9 = aVar12.f33839c[i57].b(iVar.c());
                    int i59 = 0;
                    while (true) {
                        if (i59 < iVar.length()) {
                            if ((iArr18[b9][iVar.k(i59)] & 32) != 32) {
                                z15 = false;
                                break;
                            }
                            i59++;
                        } else {
                            z15 = true;
                            break;
                        }
                    }
                    if (!z15) {
                        continue;
                    } else if (i58 == 1) {
                        if (i56 == -1) {
                            i56 = i57;
                        } else {
                            z13 = false;
                            break;
                        }
                    } else {
                        if (i55 != -1) {
                            z13 = false;
                            break;
                        }
                        i55 = i57;
                    }
                }
            }
            z13 = true;
            if (i56 != -1 && i55 != -1) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z13 & z14) {
                g1 g1Var2 = new g1(true);
                g1VarArr[i56] = g1Var2;
                g1VarArr[i55] = g1Var2;
            }
        }
        Pair create = Pair.create(g1VarArr, iVarArr);
        l[] lVarArr = (l[]) create.second;
        List[] listArr = new List[lVarArr.length];
        for (int i60 = 0; i60 < lVarArr.length; i60++) {
            l lVar = lVarArr[i60];
            if (lVar != null) {
                n0Var = t.w(lVar);
            } else {
                t.b bVar6 = t.f35504b;
                n0Var = n0.f35468e;
            }
            listArr[i60] = n0Var;
        }
        t.a aVar16 = new t.a();
        for (int i61 = 0; i61 < aVar12.f33837a; i61++) {
            s[] sVarArr6 = aVar12.f33839c;
            s sVar6 = sVarArr6[i61];
            List list2 = listArr[i61];
            int i62 = 0;
            while (i62 < sVar6.f31465a) {
                u a12 = sVar6.a(i62);
                int i63 = sVarArr6[i61].a(i62).f4240a;
                int[] iArr19 = new int[i63];
                int i64 = 0;
                for (int i65 = 0; i65 < i63; i65++) {
                    if ((aVar12.f33841e[i61][i62][i65] & 7) == 4) {
                        iArr19[i64] = i65;
                        i64++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr19, i64);
                int i66 = 16;
                String str2 = null;
                int i67 = 0;
                boolean z23 = false;
                int i68 = 0;
                while (i67 < copyOf.length) {
                    List[] listArr2 = listArr;
                    String str3 = sVarArr6[i61].a(i62).f4243d[copyOf[i67]].f3973t;
                    int i69 = i68 + 1;
                    if (i68 == 0) {
                        str2 = str3;
                    } else {
                        z23 = (!y.a(str2, str3)) | z23;
                    }
                    i66 = Math.min(i66, aVar12.f33841e[i61][i62][i67] & 24);
                    i67++;
                    i68 = i69;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                if (z23) {
                    i66 = Math.min(i66, aVar12.f33840d[i61]);
                }
                if (i66 != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                int i70 = a12.f4240a;
                int[] iArr20 = new int[i70];
                boolean[] zArr = new boolean[i70];
                for (int i71 = 0; i71 < a12.f4240a; i71++) {
                    iArr20[i71] = aVar12.f33841e[i61][i62][i71] & 7;
                    int i72 = 0;
                    while (true) {
                        if (i72 < list2.size()) {
                            l lVar2 = (l) list2.get(i72);
                            if (lVar2.c().equals(a12) && lVar2.u(i71) != -1) {
                                z12 = true;
                                break;
                            }
                            i72++;
                        } else {
                            z12 = false;
                            break;
                        }
                    }
                    zArr[i71] = z12;
                }
                aVar16.b(new x.a(a12, z11, iArr20, zArr));
                i62++;
                listArr = listArr3;
            }
        }
        int i73 = 0;
        while (true) {
            s sVar7 = aVar12.f33842f;
            if (i73 < sVar7.f31465a) {
                u a13 = sVar7.a(i73);
                int[] iArr21 = new int[a13.f4240a];
                Arrays.fill(iArr21, 0);
                aVar16.b(new x.a(a13, false, iArr21, new boolean[a13.f4240a]));
                i73++;
            } else {
                return new o((g1[]) create.first, (i[]) create.second, new x(aVar16.e()), aVar12);
            }
        }
    }
}
