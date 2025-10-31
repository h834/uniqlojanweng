package zl;

import bk.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import zl.g3;

/* compiled from: ProductCatalogL3ListViewModel.kt */
/* loaded from: classes2.dex */
public final class z<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f39041a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f39042b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f39043c;

    public z(y yVar, boolean z10, x xVar) {
        this.f39041a = yVar;
        this.f39042b = z10;
        this.f39043c = xVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x042e A[LOOP:12: B:221:0x0428->B:223:0x042e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0160 A[EDGE_INSN: B:61:0x0160->B:62:0x0160 BREAK  A[LOOP:5: B:52:0x0126->B:74:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[LOOP:5: B:52:0x0126->B:74:?, LOOP_END, SYNTHETIC] */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        Integer num;
        Pair pair;
        Object obj2;
        fl.a aVar;
        boolean z10;
        Integer num2;
        Iterator it;
        Pair pair2;
        String str;
        em.a y10;
        boolean z11;
        Integer num3;
        Object obj3;
        String str2;
        boolean z12;
        em.a y11;
        boolean z13;
        T t7;
        boolean z14;
        T t10;
        Object obj4;
        Integer num4;
        Object obj5;
        Integer num5;
        Object obj6;
        boolean z15;
        Object obj7;
        Integer num6;
        Integer num7;
        char c10;
        boolean z16;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        em.j jVar = (em.j) lVar.f37747a;
        bk.a aVar2 = (bk.a) lVar.f37748b;
        List list = (List) lVar.f37749c;
        an.l x10 = this.f39041a.f39016q.x();
        an.l lVar2 = an.l.V2;
        Integer num8 = null;
        int i10 = 2;
        char c11 = 0;
        x xVar = this.f39043c;
        if (x10 == lVar2) {
            if (this.f39042b) {
                Intrinsics.c(aVar2);
                List<a.c> list2 = aVar2.f6836a;
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        t7 = it2.next();
                        if (Intrinsics.a(((a.c) t7).f6846b, xVar.f38992b)) {
                            break;
                        }
                    } else {
                        t7 = (T) null;
                        break;
                    }
                }
                if (t7 != null) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                if (z14) {
                    Intrinsics.c(jVar);
                    Iterator<T> it3 = list2.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            t10 = it3.next();
                            if (Intrinsics.a(((a.c) t10).f6846b, xVar.f38992b)) {
                                break;
                            }
                        } else {
                            t10 = (T) null;
                            break;
                        }
                    }
                    a.c cVar = t10;
                    if (cVar == null) {
                        return new Pair(null, xVar.f38991a);
                    }
                    List<a.C0076a> list3 = cVar.f6847c;
                    String str3 = ((a.C0076a) zr.z.t(list3)).f6841e.f6842a;
                    Iterator it4 = jVar.a(gk.c0.GENDER, null).iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            obj4 = it4.next();
                            if (Intrinsics.a(((em.a) obj4).f13286c, str3)) {
                                break;
                            }
                        } else {
                            obj4 = null;
                            break;
                        }
                    }
                    em.a aVar3 = (em.a) obj4;
                    if (aVar3 != null) {
                        num4 = Integer.valueOf(aVar3.f13284a);
                    } else {
                        num4 = null;
                    }
                    Iterator it5 = jVar.a(gk.c0.CLASS, null).iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj5 = it5.next();
                            em.a aVar4 = (em.a) obj5;
                            if (Intrinsics.a(aVar4.f13286c, ((a.C0076a) zr.z.t(list3)).f6841e.f6843b) && aVar4.f13288e.contains(str3)) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                break;
                            }
                        } else {
                            obj5 = null;
                            break;
                        }
                    }
                    em.a aVar5 = (em.a) obj5;
                    if (aVar5 != null) {
                        num5 = Integer.valueOf(aVar5.f13284a);
                    } else {
                        num5 = null;
                    }
                    List<a.C0076a> list4 = list3;
                    ArrayList arrayList = new ArrayList(zr.q.i(list4));
                    for (a.C0076a c0076a : list4) {
                        Iterator it6 = jVar.a(gk.c0.CATEGORY, num8).iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                obj7 = it6.next();
                                em.a aVar6 = (em.a) obj7;
                                if (Intrinsics.a(aVar6.f13286c, c0076a.f6841e.f6844c)) {
                                    String[] strArr = new String[i10];
                                    strArr[c11] = xVar.f38992b;
                                    strArr[1] = xVar.f38991a;
                                    if (aVar6.f13288e.containsAll(zr.p.e(strArr))) {
                                        c10 = 1;
                                        if (c10 == 0) {
                                            break;
                                        }
                                    }
                                }
                                c10 = c11;
                                if (c10 == 0) {
                                }
                            } else {
                                obj7 = null;
                                break;
                            }
                        }
                        em.a aVar7 = (em.a) obj7;
                        if (aVar7 != null) {
                            num6 = Integer.valueOf(aVar7.f13284a);
                        } else {
                            num6 = null;
                        }
                        if (num6 == null) {
                            num7 = num5;
                        } else {
                            num7 = num6;
                        }
                        if (num7 != null) {
                            int intValue = num7.intValue();
                            String str4 = c0076a.f6837a;
                            a.b bVar = c0076a.f6841e;
                            ArrayList arrayList2 = arrayList;
                            arrayList2.add(new g3.a(intValue, str4, num4, num5, num6, null, bVar.f6843b, bVar.f6842a, null, null, null, null, null, null, null, 32544));
                            num8 = null;
                            arrayList = arrayList2;
                            i10 = 2;
                            c11 = 0;
                        } else {
                            return new Pair(null, xVar.f38991a);
                        }
                    }
                    ArrayList arrayList3 = arrayList;
                    Iterator it7 = jVar.a(gk.c0.CATEGORY, num8).iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            obj6 = it7.next();
                            em.a aVar8 = (em.a) obj6;
                            if (Intrinsics.a(aVar8.f13286c, xVar.f38993c) && aVar8.f13288e.containsAll(zr.p.e(xVar.f38992b, xVar.f38991a))) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                break;
                            }
                        } else {
                            obj6 = null;
                            break;
                        }
                    }
                    em.a aVar9 = (em.a) obj6;
                    if (aVar9 != null) {
                        num5 = Integer.valueOf(aVar9.f13284a);
                    }
                    return new Pair(new g3(cVar.f6845a, arrayList3, num5, 2), null);
                }
            }
            Intrinsics.c(jVar);
            ArrayList a10 = jVar.a(gk.c0.CATEGORY, null);
            ArrayList arrayList4 = new ArrayList();
            Iterator it8 = a10.iterator();
            while (it8.hasNext()) {
                Object next = it8.next();
                em.a aVar10 = (em.a) next;
                if (aVar10.f13288e.contains(xVar.f38991a) && aVar10.f13288e.contains(xVar.f38992b)) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    arrayList4.add(next);
                }
            }
            if (arrayList4.isEmpty()) {
                pair2 = new Pair(null, null);
            } else {
                em.a aVar11 = (em.a) zr.z.v(arrayList4);
                if (aVar11 == null) {
                    pair = new Pair(null, xVar.f38991a);
                    return pair;
                }
                Pair x11 = y.x(jVar, aVar11);
                int intValue2 = ((Number) x11.f21784a).intValue();
                int intValue3 = ((Number) x11.f21785b).intValue();
                ArrayList arrayList5 = new ArrayList(zr.q.i(arrayList4));
                Iterator it9 = arrayList4.iterator();
                while (it9.hasNext()) {
                    em.a aVar12 = (em.a) it9.next();
                    int i11 = aVar12.f13284a;
                    arrayList5.add(new g3.a(i11, aVar12.f13285b, Integer.valueOf(intValue2), Integer.valueOf(intValue3), Integer.valueOf(i11), null, xVar.f38992b, xVar.f38991a, null, null, null, null, null, null, null, 32544));
                }
                ArrayList a11 = jVar.a(gk.c0.CATEGORY, Integer.valueOf(intValue3));
                ArrayList arrayList6 = new ArrayList();
                Iterator it10 = arrayList4.iterator();
                while (it10.hasNext()) {
                    Object next2 = it10.next();
                    if (Intrinsics.a(((em.a) next2).f13286c, xVar.f38993c)) {
                        arrayList6.add(next2);
                    }
                }
                em.a aVar13 = (em.a) zr.z.v(arrayList6);
                if (aVar13 != null && (y11 = y.y(aVar13.f13285b, a11, false)) != null) {
                    num3 = Integer.valueOf(y11.f13284a);
                } else {
                    num3 = null;
                }
                Iterator it11 = jVar.a(gk.c0.CLASS, Integer.valueOf(intValue2)).iterator();
                while (true) {
                    if (it11.hasNext()) {
                        obj3 = it11.next();
                        if (((em.a) obj3).f13284a == intValue3) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                em.a aVar14 = (em.a) obj3;
                if (aVar14 != null) {
                    str2 = aVar14.f13285b;
                } else {
                    str2 = null;
                }
                pair2 = new Pair(new g3(str2, arrayList5, num3, 2), null);
            }
            return pair2;
        }
        ArrayList arrayList7 = new ArrayList();
        for (T t11 : list) {
            fl.a aVar15 = (fl.a) t11;
            if (Intrinsics.a(aVar15.f14006a, xVar.f38991a) && Intrinsics.a(aVar15.f14007b, xVar.f38992b)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                arrayList7.add(t11);
            }
        }
        fl.a aVar16 = (fl.a) zr.z.v(arrayList7);
        if (aVar16 == null) {
            return new Pair(null, xVar.f38991a);
        }
        em.a y12 = y.y(aVar16.f14006a, jVar.a(gk.c0.GENDER, null), true);
        if (y12 != null) {
            num = Integer.valueOf(y12.f13284a);
        } else {
            num = null;
        }
        ArrayList a12 = jVar.a(gk.c0.CLASS, num);
        String str5 = aVar16.f14009d;
        em.a y13 = y.y(str5, a12, false);
        if (y13 != null) {
            gk.c0 c0Var = gk.c0.CATEGORY;
            int i12 = y13.f13284a;
            ArrayList a13 = jVar.a(c0Var, Integer.valueOf(i12));
            String str6 = xVar.f38993c;
            if (str6 == null) {
                aVar = null;
            } else {
                Iterator it12 = arrayList7.iterator();
                while (true) {
                    if (it12.hasNext()) {
                        obj2 = it12.next();
                        if (Intrinsics.a(((fl.a) obj2).f14008c, str6)) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                aVar = (fl.a) obj2;
                if (aVar == null) {
                    z10 = false;
                    vt.a.f33658a.a(a0.f.i("we can't find ", str6, "."), new Object[0]);
                    if (aVar == null && (str = aVar.f14010e) != null && (y10 = y.y(str, a13, z10)) != null) {
                        num2 = Integer.valueOf(y10.f13284a);
                    } else {
                        num2 = null;
                    }
                    ArrayList arrayList8 = new ArrayList(zr.q.i(a13));
                    it = a13.iterator();
                    while (it.hasNext()) {
                        em.a aVar17 = (em.a) it.next();
                        arrayList8.add(new g3.a(aVar17.f13284a, aVar17.f13285b, num, Integer.valueOf(i12), Integer.valueOf(aVar17.f13284a), null, null, null, null, null, null, null, null, null, null, 32736));
                    }
                    pair2 = new Pair(new g3(str5, arrayList8, num2, 2), null);
                    return pair2;
                }
            }
            z10 = false;
            if (aVar == null) {
            }
            num2 = null;
            ArrayList arrayList82 = new ArrayList(zr.q.i(a13));
            it = a13.iterator();
            while (it.hasNext()) {
            }
            pair2 = new Pair(new g3(str5, arrayList82, num2, 2), null);
            return pair2;
        }
        pair = new Pair(null, xVar.f38991a);
        return pair;
    }
}
