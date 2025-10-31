package li;

import a7.g;
import com.google.android.gms.common.api.a;
import com.google.zxing.ChecksumException;
import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import mi.c;
import mi.d;
import mi.f;
import mi.h;
import mp.t;
import qe.f1;
import sh.j;
import sh.k;
import sh.m;
import yb.q3;
import zh.e;

/* compiled from: PDF417Reader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: a, reason: collision with root package name */
    public static final k[] f22498a = new k[0];

    public static int c(m mVar, m mVar2) {
        if (mVar != null && mVar2 != null) {
            return (int) Math.abs(mVar.f30824a - mVar2.f30824a);
        }
        return 0;
    }

    public static int d(m mVar, m mVar2) {
        if (mVar != null && mVar2 != null) {
            return (int) Math.abs(mVar.f30824a - mVar2.f30824a);
        }
        return a.e.API_PRIORITY_OTHER;
    }

    @Override // sh.j
    public final k a(q3 q3Var) {
        return b(q3Var, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:223:0x06c6, code lost:
    
        r1 = new sh.k(r0.f38392b, null, r3, sh.a.PDF_417);
        r1.b(sh.l.ERROR_CORRECTION_LEVEL, r0.f38394d);
        r0 = (li.b) r0.f38395e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x06db, code lost:
    
        if (r0 == null) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x06dd, code lost:
    
        r1.b(sh.l.PDF417_EXTRA_METADATA, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x06e2, code lost:
    
        r11 = r25;
        r11.add(r1);
        r6 = 2;
        r0 = r11;
        r2 = r24;
        r1 = r32;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0717, code lost:
    
        r9 = r10;
        r25 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x014f, code lost:
    
        if (r12.f23202e != r7.f23202e) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x05a7 A[LOOP:20: B:290:0x0584->B:300:0x05a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0725 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0234  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // sh.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k b(q3 q3Var, Map<sh.b, ?> map) {
        k kVar;
        c cVar;
        f fVar;
        mi.a l10;
        f1 f1Var;
        c cVar2;
        int i10;
        int i11;
        boolean z10;
        char c10;
        q3 q3Var2;
        int i12;
        d[] dVarArr;
        d[] dVarArr2;
        int i13;
        boolean z11;
        q3 q3Var3;
        int i14;
        ArrayList arrayList;
        ArrayList arrayList2;
        d[] dVarArr3;
        ArrayList arrayList3;
        d[] dVarArr4;
        int i15;
        boolean z12;
        int i16;
        int i17;
        d[] dVarArr5;
        boolean z13;
        int i18;
        d dVar;
        int i19;
        zh.b bVar;
        Iterator it;
        int i20;
        int i21;
        int i22;
        int i23;
        Object obj;
        c cVar3;
        int i24;
        int i25;
        q3 fVar2;
        boolean z14;
        int i26;
        int i27;
        boolean z15;
        int i28;
        d dVar2;
        boolean z16;
        boolean z17;
        int i29;
        int i30;
        int i31;
        zh.b bVar2;
        int i32;
        Object obj2;
        c cVar4;
        int i33;
        int i34;
        int i35;
        ArrayList arrayList4 = new ArrayList();
        zh.b e10 = q3Var.e();
        ArrayList k10 = t.k(e10);
        ?? r52 = 0;
        char c11 = 2;
        if (k10.isEmpty()) {
            int[] iArr = (int[]) e10.f38387d.clone();
            int i36 = e10.f38386c;
            int i37 = e10.f38384a;
            int i38 = e10.f38385b;
            zh.b bVar3 = new zh.b(i37, i38, i36, iArr);
            zh.a aVar = new zh.a(i37);
            zh.a aVar2 = new zh.a(i37);
            int i39 = (i38 + 1) / 2;
            for (int i40 = 0; i40 < i39; i40++) {
                aVar = bVar3.e(i40, aVar);
                int i41 = (i38 - 1) - i40;
                aVar2 = bVar3.e(i41, aVar2);
                aVar.j();
                aVar2.j();
                int[] iArr2 = aVar2.f38382a;
                int i42 = bVar3.f38386c;
                int[] iArr3 = bVar3.f38387d;
                System.arraycopy(iArr2, 0, iArr3, i40 * i42, i42);
                System.arraycopy(aVar.f38382a, 0, iArr3, i41 * i42, i42);
            }
            k10 = t.k(bVar3);
            e10 = bVar3;
        }
        Iterator it2 = k10.iterator();
        while (it2.hasNext()) {
            m[] mVarArr = (m[]) it2.next();
            m mVar = mVarArr[4];
            m mVar2 = mVarArr[5];
            m mVar3 = mVarArr[6];
            m mVar4 = mVarArr[7];
            int min = Math.min(Math.min(d(mVarArr[r52], mVar), (d(mVarArr[6], mVarArr[c11]) * 17) / 18), Math.min(d(mVarArr[1], mVarArr[5]), (d(mVarArr[7], mVarArr[3]) * 17) / 18));
            int max = Math.max(Math.max(c(mVarArr[r52], mVarArr[4]), (c(mVarArr[6], mVarArr[c11]) * 17) / 18), Math.max(c(mVarArr[1], mVarArr[5]), (c(mVarArr[7], mVarArr[3]) * 17) / 18));
            hb.b bVar4 = h.f23223a;
            f fVar3 = null;
            f fVar4 = null;
            c cVar5 = new c(e10, mVar, mVar2, mVar3, mVar4);
            boolean z18 = true;
            while (true) {
                if (mVar != null) {
                    cVar = cVar5;
                    fVar3 = h.d(e10, cVar5, mVar, true, min, max);
                } else {
                    cVar = cVar5;
                }
                fVar = fVar3;
                if (mVar3 != null) {
                    fVar4 = h.d(e10, cVar, mVar3, false, min, max);
                }
                if (fVar != null || fVar4 != null) {
                    if (fVar != null && (l10 = fVar.l()) != null) {
                        if (fVar4 != null) {
                            mi.a l11 = fVar4.l();
                            if (l11 != null) {
                                if (l10.f23198a != l11.f23198a) {
                                    if (l10.f23199b != l11.f23199b) {
                                    }
                                }
                            }
                        }
                        if (l10 != null) {
                        }
                    } else {
                        if (fVar4 != null) {
                            l10 = fVar4.l();
                            if (l10 != null) {
                                c a10 = h.a(fVar);
                                c a11 = h.a(fVar4);
                                if (a10 == null) {
                                    a10 = a11;
                                } else if (a11 != null) {
                                    a10 = new c(a10.f23204a, a10.f23205b, a10.f23206c, a11.f23207d, a11.f23208e);
                                }
                                f1Var = new f1(l10, a10);
                                if (f1Var == null) {
                                    cVar5 = (c) f1Var.f28361e;
                                    cVar2 = cVar;
                                    i10 = cVar2.h;
                                    i11 = cVar2.f23211i;
                                    if (!z18 || cVar5 == null || (cVar5.h >= i10 && cVar5.f23211i <= i11)) {
                                        break;
                                    }
                                    z18 = r52;
                                    fVar3 = fVar;
                                } else {
                                    throw NotFoundException.f10502c;
                                }
                            }
                        }
                        l10 = null;
                        if (l10 != null) {
                        }
                    }
                }
                f1Var = null;
                if (f1Var == null) {
                }
            }
            f1Var.f28361e = cVar2;
            int i43 = f1Var.f28358b;
            int i44 = i43 + 1;
            Object obj3 = f1Var.f28360d;
            ((q3[]) obj3)[r52] = fVar;
            ((q3[]) obj3)[i44] = fVar4;
            if (fVar != null) {
                z10 = true;
            } else {
                z10 = r52;
            }
            int i45 = 1;
            while (i45 <= i44) {
                if (z10) {
                    i19 = i45;
                } else {
                    i19 = i44 - i45;
                }
                if (((q3[]) obj3)[i19] == null) {
                    if (i19 != 0 && i19 != i44) {
                        fVar2 = new q3(cVar2);
                    } else {
                        if (i19 == 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        fVar2 = new f(cVar2, z14);
                    }
                    ((q3[]) obj3)[i19] = fVar2;
                    it = it2;
                    int i46 = min;
                    int i47 = i10;
                    int i48 = -1;
                    while (i47 <= i11) {
                        int i49 = i45;
                        if (z10) {
                            i26 = 1;
                        } else {
                            i26 = -1;
                        }
                        int i50 = i19 - i26;
                        if (i50 >= 0) {
                            i27 = i11;
                            if (i50 <= i43 + 1) {
                                z15 = true;
                                if (!z15) {
                                    q3 q3Var4 = ((q3[]) obj3)[i50];
                                    i28 = i10;
                                    dVar2 = ((d[]) q3Var4.f37226c)[q3Var4.g(i47)];
                                } else {
                                    i28 = i10;
                                    dVar2 = null;
                                }
                                if (dVar2 == null) {
                                    if (z10) {
                                        i30 = dVar2.f23213b;
                                    } else {
                                        i30 = dVar2.f23212a;
                                    }
                                } else {
                                    d f10 = ((q3[]) obj3)[i19].f(i47);
                                    if (f10 != null) {
                                        if (z10) {
                                            i30 = f10.f23212a;
                                        } else {
                                            i30 = f10.f23213b;
                                        }
                                    } else {
                                        if (i50 >= 0 && i50 <= i43 + 1) {
                                            z16 = true;
                                        } else {
                                            z16 = false;
                                        }
                                        if (z16) {
                                            f10 = ((q3[]) obj3)[i50].f(i47);
                                        }
                                        if (f10 != null) {
                                            if (z10) {
                                                i30 = f10.f23213b;
                                            } else {
                                                i30 = f10.f23212a;
                                            }
                                        } else {
                                            int i51 = i19;
                                            int i52 = 0;
                                            while (true) {
                                                int i53 = i51 - i26;
                                                if (i53 >= 0 && i53 <= i43 + 1) {
                                                    z17 = true;
                                                } else {
                                                    z17 = false;
                                                }
                                                if (z17) {
                                                    d[] dVarArr6 = (d[]) ((q3[]) obj3)[i53].f37226c;
                                                    i29 = i19;
                                                    int length = dVarArr6.length;
                                                    int i54 = 0;
                                                    while (i54 < length) {
                                                        int i55 = length;
                                                        d dVar3 = dVarArr6[i54];
                                                        if (dVar3 != null) {
                                                            int i56 = dVar3.f23213b;
                                                            int i57 = dVar3.f23212a;
                                                            if (z10) {
                                                                i31 = i56;
                                                            } else {
                                                                i31 = i57;
                                                            }
                                                            i30 = ((i56 - i57) * i26 * i52) + i31;
                                                        } else {
                                                            i54++;
                                                            length = i55;
                                                        }
                                                    }
                                                    i52++;
                                                    i19 = i29;
                                                    i51 = i53;
                                                } else {
                                                    i29 = i19;
                                                    if (z10) {
                                                        i30 = ((c) f1Var.f28361e).f23209f;
                                                    } else {
                                                        i30 = ((c) f1Var.f28361e).f23210g;
                                                    }
                                                }
                                            }
                                            if (i30 < 0 && i30 <= cVar2.f23210g) {
                                                i35 = i30;
                                            } else if (i48 != -1) {
                                                i35 = i48;
                                            } else {
                                                bVar2 = e10;
                                                i32 = i48;
                                                obj2 = obj3;
                                                cVar4 = cVar2;
                                                i33 = i44;
                                                i34 = i43;
                                                max = max;
                                                i47++;
                                                i44 = i33;
                                                i43 = i34;
                                                i45 = i49;
                                                i11 = i27;
                                                i10 = i28;
                                                i19 = i29;
                                                obj3 = obj2;
                                                cVar2 = cVar4;
                                                e10 = bVar2;
                                                i48 = i32;
                                            }
                                            zh.b bVar5 = e10;
                                            obj2 = obj3;
                                            cVar4 = cVar2;
                                            bVar2 = e10;
                                            i33 = i44;
                                            i32 = i48;
                                            i34 = i43;
                                            d c12 = h.c(bVar5, cVar2.f23209f, cVar2.f23210g, z10, i35, i47, i46, max);
                                            if (c12 != null) {
                                                ((d[]) fVar2.f37226c)[fVar2.g(i47)] = c12;
                                                int i58 = c12.f23213b - c12.f23212a;
                                                i46 = Math.min(i46, i58);
                                                max = Math.max(max, i58);
                                                i32 = i35;
                                                i47++;
                                                i44 = i33;
                                                i43 = i34;
                                                i45 = i49;
                                                i11 = i27;
                                                i10 = i28;
                                                i19 = i29;
                                                obj3 = obj2;
                                                cVar2 = cVar4;
                                                e10 = bVar2;
                                                i48 = i32;
                                            }
                                            max = max;
                                            i47++;
                                            i44 = i33;
                                            i43 = i34;
                                            i45 = i49;
                                            i11 = i27;
                                            i10 = i28;
                                            i19 = i29;
                                            obj3 = obj2;
                                            cVar2 = cVar4;
                                            e10 = bVar2;
                                            i48 = i32;
                                        }
                                    }
                                }
                                i29 = i19;
                                if (i30 < 0) {
                                }
                                if (i48 != -1) {
                                }
                            }
                        } else {
                            i27 = i11;
                        }
                        z15 = false;
                        if (!z15) {
                        }
                        if (dVar2 == null) {
                        }
                        i29 = i19;
                        if (i30 < 0) {
                        }
                        if (i48 != -1) {
                        }
                    }
                    bVar = e10;
                    i21 = i45;
                    i22 = i11;
                    i23 = i10;
                    obj = obj3;
                    cVar3 = cVar2;
                    i24 = i44;
                    i25 = i43;
                    i20 = i46;
                } else {
                    bVar = e10;
                    it = it2;
                    i20 = min;
                    i21 = i45;
                    i22 = i11;
                    i23 = i10;
                    obj = obj3;
                    cVar3 = cVar2;
                    i24 = i44;
                    i25 = i43;
                }
                i45 = i21 + 1;
                i44 = i24;
                i43 = i25;
                i11 = i22;
                i10 = i23;
                obj3 = obj;
                cVar2 = cVar3;
                e10 = bVar;
                min = i20;
                it2 = it;
            }
            zh.b bVar6 = e10;
            Iterator it3 = it2;
            Object obj4 = obj3;
            int i59 = i44;
            int i60 = i43;
            Object obj5 = f1Var.f28359c;
            mi.b[][] bVarArr = (mi.b[][]) Array.newInstance((Class<?>) mi.b.class, ((mi.a) obj5).f23202e, i60 + 2);
            for (mi.b[] bVarArr2 : bVarArr) {
                int i61 = 0;
                while (true) {
                    if (i61 < bVarArr2.length) {
                        bVarArr2[i61] = new mi.b();
                        i61++;
                    }
                }
            }
            q3[] q3VarArr = (q3[]) obj4;
            char c13 = 0;
            f1Var.a(q3VarArr[0]);
            f1Var.a(q3VarArr[i59]);
            int i62 = 928;
            while (true) {
                q3 q3Var5 = q3VarArr[c13];
                if (q3Var5 != null) {
                    q3 q3Var6 = q3VarArr[i59];
                    if (q3Var6 == null) {
                        c10 = 0;
                        q3Var2 = q3VarArr[c10];
                        if (q3Var2 != null) {
                            i12 = 0;
                        } else {
                            d[] dVarArr7 = (d[]) q3Var2.f37226c;
                            int i63 = 0;
                            i12 = 0;
                            while (i63 < dVarArr7.length) {
                                d dVar4 = dVarArr7[i63];
                                if (dVar4 != null) {
                                    int i64 = dVar4.f23216e;
                                    int i65 = i12;
                                    int i66 = 0;
                                    int i67 = 1;
                                    while (i67 < i59 && i66 < 2) {
                                        d dVar5 = ((d[]) q3VarArr[i67].f37226c)[i63];
                                        if (dVar5 != null) {
                                            if (!dVar5.a()) {
                                                if (i64 != -1) {
                                                    dVarArr2 = dVarArr7;
                                                    if (dVar5.f23214c == (i64 % 3) * 3) {
                                                        z11 = true;
                                                        if (!z11) {
                                                            dVar5.f23216e = i64;
                                                            i13 = 0;
                                                        } else {
                                                            i13 = i66 + 1;
                                                        }
                                                    }
                                                } else {
                                                    dVarArr2 = dVarArr7;
                                                }
                                                z11 = false;
                                                if (!z11) {
                                                }
                                            } else {
                                                dVarArr2 = dVarArr7;
                                                i13 = i66;
                                            }
                                            if (!dVar5.a()) {
                                                i65++;
                                            }
                                            i66 = i13;
                                        } else {
                                            dVarArr2 = dVarArr7;
                                        }
                                        i67++;
                                        dVarArr7 = dVarArr2;
                                    }
                                    dVarArr = dVarArr7;
                                    i12 = i65;
                                } else {
                                    dVarArr = dVarArr7;
                                }
                                i63++;
                                dVarArr7 = dVarArr;
                            }
                        }
                        q3Var3 = q3VarArr[i59];
                        if (q3Var3 != null) {
                            arrayList = arrayList4;
                            i14 = 0;
                        } else {
                            d[] dVarArr8 = (d[]) q3Var3.f37226c;
                            int i68 = 0;
                            i14 = 0;
                            while (i68 < dVarArr8.length) {
                                d dVar6 = dVarArr8[i68];
                                if (dVar6 != null) {
                                    int i69 = dVar6.f23216e;
                                    int i70 = i59;
                                    int i71 = i14;
                                    int i72 = 0;
                                    while (i70 > 0 && i72 < 2) {
                                        d dVar7 = ((d[]) q3VarArr[i70].f37226c)[i68];
                                        if (dVar7 != null) {
                                            if (!dVar7.a()) {
                                                dVarArr4 = dVarArr8;
                                                if (i69 != -1) {
                                                    arrayList3 = arrayList4;
                                                    if (dVar7.f23214c == (i69 % 3) * 3) {
                                                        z12 = true;
                                                        if (!z12) {
                                                            dVar7.f23216e = i69;
                                                            i15 = 0;
                                                        } else {
                                                            i15 = i72 + 1;
                                                        }
                                                    }
                                                } else {
                                                    arrayList3 = arrayList4;
                                                }
                                                z12 = false;
                                                if (!z12) {
                                                }
                                            } else {
                                                arrayList3 = arrayList4;
                                                dVarArr4 = dVarArr8;
                                                i15 = i72;
                                            }
                                            if (!dVar7.a()) {
                                                i71++;
                                            }
                                            i72 = i15;
                                        } else {
                                            arrayList3 = arrayList4;
                                            dVarArr4 = dVarArr8;
                                        }
                                        i70--;
                                        dVarArr8 = dVarArr4;
                                        arrayList4 = arrayList3;
                                    }
                                    arrayList2 = arrayList4;
                                    dVarArr3 = dVarArr8;
                                    i14 = i71;
                                } else {
                                    arrayList2 = arrayList4;
                                    dVarArr3 = dVarArr8;
                                }
                                i68++;
                                dVarArr8 = dVarArr3;
                                arrayList4 = arrayList2;
                            }
                            arrayList = arrayList4;
                        }
                        i16 = i12 + i14;
                        if (i16 != 0) {
                            i16 = 0;
                        } else {
                            for (int i73 = 1; i73 < i59; i73++) {
                                d[] dVarArr9 = (d[]) q3VarArr[i73].f37226c;
                                int i74 = 0;
                                while (i74 < dVarArr9.length) {
                                    d dVar8 = dVarArr9[i74];
                                    if (dVar8 != null && !dVar8.a()) {
                                        d dVar9 = dVarArr9[i74];
                                        d[] dVarArr10 = (d[]) q3VarArr[i73 - 1].f37226c;
                                        q3 q3Var7 = q3VarArr[i73 + 1];
                                        if (q3Var7 != null) {
                                            dVarArr5 = (d[]) q3Var7.f37226c;
                                        } else {
                                            dVarArr5 = dVarArr10;
                                        }
                                        d[] dVarArr11 = new d[14];
                                        dVarArr11[2] = dVarArr10[i74];
                                        dVarArr11[3] = dVarArr5[i74];
                                        if (i74 > 0) {
                                            int i75 = i74 - 1;
                                            dVarArr11[0] = dVarArr9[i75];
                                            dVarArr11[4] = dVarArr10[i75];
                                            dVarArr11[5] = dVarArr5[i75];
                                        }
                                        if (i74 > 1) {
                                            int i76 = i74 - 2;
                                            dVarArr11[8] = dVarArr9[i76];
                                            dVarArr11[10] = dVarArr10[i76];
                                            dVarArr11[11] = dVarArr5[i76];
                                        }
                                        if (i74 < dVarArr9.length - 1) {
                                            int i77 = i74 + 1;
                                            dVarArr11[1] = dVarArr9[i77];
                                            dVarArr11[6] = dVarArr10[i77];
                                            dVarArr11[7] = dVarArr5[i77];
                                        }
                                        if (i74 < dVarArr9.length - 2) {
                                            int i78 = i74 + 2;
                                            dVarArr11[9] = dVarArr9[i78];
                                            dVarArr11[12] = dVarArr10[i78];
                                            dVarArr11[13] = dVarArr5[i78];
                                        }
                                        int i79 = 0;
                                        while (true) {
                                            if (i79 < 14) {
                                                d dVar10 = dVarArr11[i79];
                                                if (dVar10 != null && dVar10.a()) {
                                                    i17 = i16;
                                                    if (dVar10.f23214c == dVar9.f23214c) {
                                                        dVar9.f23216e = dVar10.f23216e;
                                                        z13 = true;
                                                        if (!z13) {
                                                            break;
                                                        }
                                                        i79++;
                                                        i16 = i17;
                                                    }
                                                } else {
                                                    i17 = i16;
                                                }
                                                z13 = false;
                                                if (!z13) {
                                                }
                                            } else {
                                                i17 = i16;
                                                break;
                                            }
                                        }
                                    } else {
                                        i17 = i16;
                                    }
                                    i74++;
                                    i16 = i17;
                                }
                            }
                        }
                        if (i16 <= 0 || i16 >= i62) {
                            break;
                        }
                        i62 = i16;
                        arrayList4 = arrayList;
                        c13 = 0;
                    } else {
                        d[] dVarArr12 = (d[]) q3Var5.f37226c;
                        d[] dVarArr13 = (d[]) q3Var6.f37226c;
                        for (int i80 = 0; i80 < dVarArr12.length; i80++) {
                            d dVar11 = dVarArr12[i80];
                            if (dVar11 != null && (dVar = dVarArr13[i80]) != null && dVar11.f23216e == dVar.f23216e) {
                                for (int i81 = 1; i81 <= i60; i81++) {
                                    d dVar12 = ((d[]) q3VarArr[i81].f37226c)[i80];
                                    if (dVar12 != null) {
                                        dVar12.f23216e = dVarArr12[i80].f23216e;
                                        if (!dVar12.a()) {
                                            ((d[]) q3VarArr[i81].f37226c)[i80] = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                c10 = 0;
                q3Var2 = q3VarArr[c10];
                if (q3Var2 != null) {
                }
                q3Var3 = q3VarArr[i59];
                if (q3Var3 != null) {
                }
                i16 = i12 + i14;
                if (i16 != 0) {
                }
                if (i16 <= 0) {
                    break;
                }
                break;
            }
            int i82 = 0;
            for (q3 q3Var8 : q3VarArr) {
                if (q3Var8 != null) {
                    for (d dVar13 : (d[]) q3Var8.f37226c) {
                        if (dVar13 != null && (i18 = dVar13.f23216e) >= 0 && i18 < bVarArr.length) {
                            bVarArr[i18][i82].b(dVar13.f23215d);
                        }
                    }
                }
                i82++;
            }
            mi.b bVar7 = bVarArr[0][1];
            int[] a12 = bVar7.a();
            int i83 = (((mi.a) obj5).f23202e * i60) - (2 << ((mi.a) obj5).f23199b);
            if (a12.length == 0) {
                if (i83 > 0 && i83 <= 928) {
                    bVar7.b(i83);
                } else {
                    throw NotFoundException.f10502c;
                }
            } else if (a12[0] != i83 && i83 > 0 && i83 <= 928) {
                bVar7.b(i83);
            }
            ArrayList arrayList5 = new ArrayList();
            int[] iArr4 = new int[((mi.a) obj5).f23202e * i60];
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            for (int i84 = 0; i84 < ((mi.a) obj5).f23202e; i84++) {
                int i85 = 0;
                while (i85 < i60) {
                    int i86 = i85 + 1;
                    int[] a13 = bVarArr[i84][i86].a();
                    int i87 = (i84 * i60) + i85;
                    if (a13.length == 0) {
                        arrayList5.add(Integer.valueOf(i87));
                    } else if (a13.length == 1) {
                        iArr4[i87] = a13[0];
                    } else {
                        arrayList7.add(Integer.valueOf(i87));
                        arrayList6.add(a13);
                    }
                    i85 = i86;
                }
            }
            int size = arrayList6.size();
            int[][] iArr5 = new int[size];
            for (int i88 = 0; i88 < size; i88++) {
                iArr5[i88] = (int[]) arrayList6.get(i88);
            }
            int i89 = ((mi.a) obj5).f23199b;
            int[] R = g.R(arrayList5);
            int[] R2 = g.R(arrayList7);
            int length2 = R2.length;
            int[] iArr6 = new int[length2];
            int i90 = 100;
            while (true) {
                int i91 = i90 - 1;
                if (i90 > 0) {
                    for (int i92 = 0; i92 < length2; i92++) {
                        iArr4[R2[i92]] = iArr5[i92][iArr6[i92]];
                    }
                    try {
                        e b9 = h.b(i89, iArr4, R);
                        break;
                    } catch (ChecksumException unused) {
                        ArrayList arrayList8 = arrayList;
                        if (length2 != 0) {
                            int i93 = 0;
                            while (true) {
                                if (i93 >= length2) {
                                    break;
                                }
                                int i94 = iArr6[i93];
                                if (i94 < iArr5[i93].length - 1) {
                                    iArr6[i93] = i94 + 1;
                                    break;
                                }
                                iArr6[i93] = 0;
                                if (i93 != length2 - 1) {
                                    i93++;
                                } else {
                                    throw ChecksumException.a();
                                }
                            }
                        } else {
                            throw ChecksumException.a();
                        }
                    }
                } else {
                    throw ChecksumException.a();
                }
            }
        }
        k[] kVarArr = (k[]) arrayList4.toArray(f22498a);
        if (kVarArr.length != 0 && (kVar = kVarArr[0]) != null) {
            return kVar;
        }
        throw NotFoundException.f10502c;
    }

    @Override // sh.j
    public final void reset() {
    }
}
