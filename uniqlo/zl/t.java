package zl;

import am.e;
import hj.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zl.n;

/* compiled from: KeywordProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f38922a;

    /* compiled from: KeywordProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f38923a;

        static {
            int[] iArr = new int[im.e.values().length];
            try {
                iArr[im.e.Keyword.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[im.e.HistoryKeyword.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f38923a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(n nVar) {
        super(1);
        this.f38922a = nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v49, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r8v52, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        int i10;
        int i11;
        String str;
        am.e eVar;
        List list;
        List list2;
        ?? r82;
        int i12;
        Object obj;
        Object obj2;
        Object obj3;
        int i13;
        int i14;
        int i15;
        gk.w wVar;
        int i16;
        boolean z10;
        boolean z11;
        Object obj4;
        List L;
        String str2;
        String str3;
        boolean z12;
        Integer num;
        String str4;
        List list3;
        int i17;
        String str5;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        n nVar = this.f38922a;
        boolean f10 = lj.o0.f(nVar.t1);
        h1.q qVar = nVar.I0;
        if (f10) {
            ArrayList b9 = it.b();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = b9.iterator();
            while (it2.hasNext()) {
                String str6 = ((am.c) it2.next()).f1209a;
                if (str6 != null) {
                    arrayList.add(str6);
                }
            }
            nVar.f38813o1.b(nVar.t1, arrayList);
            hj.a.b(nVar.f38782t, "Search", "Search", nVar.t1, qVar.f15072b, null, null, null, null, null, null, null, null, null, null, 131056);
            hj.d dVar = nVar.f38785v;
            Integer num2 = it.f1259b;
            if (num2 != null) {
                i17 = num2.intValue();
            } else {
                i17 = 0;
            }
            if (i17 > 0) {
                str5 = "APPSEARCH";
            } else {
                str5 = "APPNOSEARCH";
            }
            d.a.a(dVar, ag.x.h(str5, "/", nVar.t1), null, null, null, 14);
        }
        Integer num3 = it.f1259b;
        if (num3 != null) {
            i10 = num3.intValue();
        } else {
            i10 = 0;
        }
        qVar.s(i10);
        List list4 = null;
        if (i10 == it.f1258a.size() && nVar.f38787w.Y0()) {
            List<String> list5 = it.f1262e;
            if (list5 != null) {
                str2 = zr.z.z(list5, ",", null, null, null, 62);
            } else {
                str2 = null;
            }
            Pair<? extends List<String>, ? extends List<m3>> pair = nVar.f38761h0;
            if (pair != null && (list3 = (List) pair.f21784a) != null) {
                str3 = zr.z.z(list3, ",", null, null, null, 62);
            } else {
                str3 = null;
            }
            if (!Intrinsics.a(str2, str3)) {
                if (list5 != null) {
                    num = Integer.valueOf(list5.size());
                } else {
                    num = null;
                }
                Intrinsics.c(num);
                if (num.intValue() > 1) {
                    str4 = zr.z.z(list5, ",", null, null, null, 62);
                } else {
                    str4 = null;
                }
                nVar.f38763i0 = str4;
                if (str4 != null) {
                    String str7 = nVar.t1;
                    String str8 = nVar.f38822z1;
                    if (str8 != null) {
                        nVar.f38811m1.o0(str7, str4, str8);
                    } else {
                        Intrinsics.k("key");
                        throw null;
                    }
                } else {
                    nVar.V.c(zr.b0.f39229a);
                }
            }
            List<String> list6 = list5;
            if (list6 != null && !list6.isEmpty()) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (!z12) {
                Intrinsics.checkNotNullParameter(list5, "<set-?>");
                nVar.r1 = list5;
            }
        }
        im.e eVar2 = nVar.f38817u1;
        if (eVar2 == null) {
            i11 = -1;
        } else {
            i11 = a.f38923a[eVar2.ordinal()];
        }
        if (i11 != 1) {
            if (i11 != 2) {
                str = null;
            } else {
                str = "click_search_history";
            }
        } else {
            str = "click_search_box";
        }
        if (str != null) {
            nVar.u.q(i10, nVar.t1, str);
        }
        nVar.f38817u1 = null;
        n.a aVar = nVar.A1;
        if (aVar != null && (eVar = it.f1261d) != null) {
            nVar.t1 = aVar.f38823a;
            String str9 = aVar.f38826d;
            if (str9 != null) {
                list = kotlin.text.r.L(str9, new String[]{","});
            } else {
                list = null;
            }
            if (list == null) {
                list = zr.b0.f39229a;
            }
            String str10 = aVar.f38825c;
            if (str10 != null) {
                list2 = kotlin.text.r.L(str10, new String[]{","});
            } else {
                list2 = null;
            }
            if (list2 == null) {
                list2 = zr.b0.f39229a;
            }
            String str11 = aVar.f38827e;
            if (str11 != null) {
                list4 = kotlin.text.r.L(str11, new String[]{","});
            }
            if (list4 == null) {
                list4 = zr.b0.f39229a;
            }
            List<e.a> list7 = eVar.f1236d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj5 : list7) {
                if (list.contains(((e.a) obj5).f1245e)) {
                    arrayList2.add(obj5);
                }
            }
            nVar.B.s(arrayList2);
            List<e.f> list8 = eVar.f1235c;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj6 : list8) {
                Set<String> set = ((e.f) obj6).f1252a;
                List elements = list2;
                Intrinsics.checkNotNullParameter(set, "<this>");
                Intrinsics.checkNotNullParameter(elements, "other");
                Set Q = zr.z.Q(set);
                Intrinsics.checkNotNullParameter(Q, "<this>");
                Intrinsics.checkNotNullParameter(elements, "elements");
                Intrinsics.checkNotNullParameter(elements, "<this>");
                if (!(elements instanceof Collection)) {
                    elements = zr.z.M(elements);
                }
                Q.retainAll(elements);
                if (!Q.isEmpty()) {
                    arrayList3.add(obj6);
                }
            }
            nVar.C.s(arrayList3);
            List<e.b> list9 = eVar.f1238f;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj7 : list9) {
                if (list4.contains(((e.b) obj7).f1246a)) {
                    arrayList4.add(obj7);
                }
            }
            nVar.H.s(arrayList4);
            String str12 = aVar.f38824b;
            if (str12 != null && (L = kotlin.text.r.L(str12, new String[]{"-"})) != null) {
                r82 = new ArrayList();
                Iterator it3 = L.iterator();
                while (it3.hasNext()) {
                    Float e10 = kotlin.text.l.e((String) it3.next());
                    if (e10 != null) {
                        r82.add(e10);
                    }
                }
            } else {
                r82 = 0;
            }
            if (r82 == 0) {
                r82 = zr.b0.f39229a;
            }
            ArrayList O = zr.z.O((Collection) r82);
            if (O.size() == 2) {
                i12 = 0;
                if (((Number) O.get(0)).floatValue() == ((Number) O.get(1)).floatValue()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (((Number) O.get(1)).floatValue() == 0.0f) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        O.set(1, Float.valueOf(Float.MAX_VALUE));
                    }
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = O.iterator();
                    while (it4.hasNext()) {
                        float floatValue = ((Number) it4.next()).floatValue();
                        Iterator it5 = eVar.f1237e.iterator();
                        if (!it5.hasNext()) {
                            obj4 = null;
                        } else {
                            Object next = it5.next();
                            if (it5.hasNext()) {
                                float abs = Math.abs(floatValue - ((e.d) next).f1249b);
                                do {
                                    Object next2 = it5.next();
                                    float abs2 = Math.abs(floatValue - ((e.d) next2).f1249b);
                                    if (Float.compare(abs, abs2) > 0) {
                                        next = next2;
                                        abs = abs2;
                                    }
                                } while (it5.hasNext());
                            }
                            obj4 = next;
                        }
                        e.d dVar2 = (e.d) obj4;
                        if (dVar2 != null) {
                            arrayList5.add(dVar2);
                        }
                    }
                    nVar.D.s(arrayList5);
                }
            } else {
                i12 = 0;
            }
            Integer num4 = aVar.f38828f;
            if (num4 != null) {
                int intValue = num4.intValue();
                gk.w.Companion.getClass();
                gk.w[] values = gk.w.values();
                int length = values.length;
                int i18 = i12;
                while (true) {
                    if (i18 < length) {
                        wVar = values[i18];
                        if (wVar.getValue() == intValue) {
                            i16 = 1;
                        } else {
                            i16 = i12;
                        }
                        if (i16 != 0) {
                            break;
                        }
                        i18++;
                    } else {
                        wVar = null;
                        break;
                    }
                }
                if (wVar != null) {
                    nVar.G0.s(wVar);
                }
            }
            Iterator it6 = eVar.f1239g.iterator();
            while (true) {
                if (it6.hasNext()) {
                    obj = it6.next();
                    int i19 = ((e.h) obj).f1256a;
                    Integer num5 = aVar.f38829i;
                    if (num5 != null && i19 == num5.intValue()) {
                        i15 = 1;
                    } else {
                        i15 = i12;
                    }
                    if (i15 != 0) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            nVar.E.s(obj);
            Iterator it7 = eVar.h.iterator();
            while (true) {
                if (it7.hasNext()) {
                    obj2 = it7.next();
                    int i20 = ((e.h) obj2).f1256a;
                    Integer num6 = aVar.f38830p;
                    if (num6 != null && i20 == num6.intValue()) {
                        i14 = 1;
                    } else {
                        i14 = i12;
                    }
                    if (i14 != 0) {
                        break;
                    }
                } else {
                    obj2 = null;
                    break;
                }
            }
            nVar.F.s(obj2);
            Iterator it8 = eVar.f1240i.iterator();
            while (true) {
                if (it8.hasNext()) {
                    obj3 = it8.next();
                    int i21 = ((e.h) obj3).f1256a;
                    Integer num7 = aVar.f38831q;
                    if (num7 != null && i21 == num7.intValue()) {
                        i13 = 1;
                    } else {
                        i13 = i12;
                    }
                    if (i13 != 0) {
                        break;
                    }
                } else {
                    obj3 = null;
                    break;
                }
            }
            nVar.G.s(obj3);
            nVar.f38793z.s(eVar.f1233a);
            nVar.A.s(eVar.f1234b);
            nVar.A1 = null;
        }
        nVar.L0.s(nVar.J());
        nVar.M0.c(Boolean.valueOf(nVar.J()));
        nVar.X(it);
        return Unit.f21786a;
    }
}
