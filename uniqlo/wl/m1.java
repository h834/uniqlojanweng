package wl;

import com.fastretailing.data.product.entity.Breadcrumbs;
import com.fastretailing.data.product.entity.BreadcrumbsData;
import com.fastretailing.data.product.entity.Model;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.j1;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class m1 extends ms.j implements Function1<xl.y, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34748a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(i1 i1Var) {
        super(1);
        this.f34748a = i1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x084e, code lost:
    
        if (r0 != null) goto L470;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0147 A[LOOP:7: B:260:0x011b->B:269:0x0147, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0150 A[EDGE_INSN: B:270:0x0150->B:271:0x0150 BREAK  A[LOOP:7: B:260:0x011b->B:269:0x0147], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x064a  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:576:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:596:0x0306  */
    /* JADX WARN: Type inference failed for: r0v86, types: [U, java.lang.Object, fo.h0] */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v91, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v20, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v43, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r3v45, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(xl.y yVar) {
        boolean z10;
        Map<String, xl.u> map;
        boolean z11;
        boolean z12;
        String str;
        boolean z13;
        ?? r32;
        Object obj;
        String str2;
        boolean z14;
        ?? r33;
        Object obj2;
        xl.x0 x0Var;
        String str3;
        String str4;
        boolean z15;
        boolean z16;
        xl.y yVar2;
        xl.y yVar3;
        ArrayList arrayList;
        Map<String, xl.l0> map2;
        h1.o<xl.e0> oVar;
        boolean z17;
        h1.o<xl.e0> oVar2;
        Object obj3;
        String str5;
        boolean z18;
        xl.j jVar;
        Map<String, xl.j> map3;
        boolean z19;
        xl.i iVar;
        Map<String, xl.j> map4;
        xl.j jVar2;
        Map<String, xl.i> map5;
        List<xl.y0> list;
        Iterator it;
        boolean z20;
        String str6;
        String str7;
        xl.y yVar4;
        Iterator it2;
        ArrayList arrayList2;
        Map<String, xl.l0> map6;
        h1.o<xl.e0> oVar3;
        String str8;
        String str9;
        String str10;
        String str11;
        xl.j jVar3;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        Map<String, xl.i> map7;
        String str19;
        String str20;
        boolean z21;
        zr.b0 b0Var;
        Iterator it3;
        String str21;
        xl.e0 e0Var;
        String str22;
        xl.w0 w0Var;
        boolean z22;
        xl.w0 w0Var2;
        boolean z23;
        boolean z24;
        xl.y yVar5;
        boolean z25;
        boolean z26;
        Object obj4;
        String str23;
        String str24;
        float f10;
        String str25;
        Float f11;
        float f12;
        List<xl.g0> list2;
        float f13;
        Float f14;
        int i10;
        String str26;
        boolean z27;
        boolean z28;
        boolean z29;
        String str27;
        boolean z30;
        BreadcrumbsData subcategory;
        String str28;
        boolean z31;
        Object obj5;
        String str29;
        String str30;
        String str31;
        boolean z32;
        xl.y it4 = yVar;
        Intrinsics.checkNotNullParameter(it4, "it");
        i1 i1Var = this.f34748a;
        i1Var.getClass();
        i1Var.f34605r3 = it4;
        h1.n nVar = i1Var.U1;
        if (it4 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.s(z10);
        h1.n nVar2 = i1Var.V1;
        xl.y yVar6 = i1Var.f34605r3;
        if (yVar6 != null) {
            map = yVar6.D;
        } else {
            map = null;
        }
        if (map != null && !map.isEmpty()) {
            z11 = false;
        } else {
            z11 = true;
        }
        nVar2.s(!z11);
        i1Var.f34524a2.s(!i1Var.C1());
        String str32 = it4.f36191t;
        if (str32 != null && str32.length() != 0) {
            z12 = false;
        } else {
            z12 = true;
        }
        ArrayList arrayList3 = i1Var.f34547f1;
        ArrayList arrayList4 = i1Var.f34542e1;
        String str33 = it4.f36191t;
        Map<String, xl.l0> map8 = it4.f36176d;
        h1.o<xl.e0> oVar4 = i1Var.f34565j1;
        if (z12) {
            yVar3 = it4;
            arrayList = arrayList3;
            map2 = map8;
            oVar2 = oVar4;
        } else {
            boolean isEmpty = arrayList4.isEmpty();
            String str34 = "";
            List<xl.w0> list3 = it4.u;
            Map<String, String> map9 = it4.f36178f;
            List<xl.d0> list4 = it4.f36190s;
            if (!isEmpty) {
                if (list4 != null) {
                    List<xl.d0> list5 = list4;
                    if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                        for (xl.d0 d0Var : list5) {
                            ArrayList arrayList5 = new ArrayList(zr.q.i(arrayList4));
                            Iterator it5 = arrayList4.iterator();
                            while (it5.hasNext()) {
                                arrayList5.add(((xl.e0) it5.next()).f35859c);
                            }
                            if (!zr.z.p(zr.z.M(arrayList5), d0Var.f35845b)) {
                                z21 = true;
                                break;
                            }
                        }
                    }
                }
                z21 = false;
                if (!z21) {
                    arrayList4.clear();
                    if (list4 == null) {
                        str = "";
                        b0Var = null;
                    } else {
                        ?? arrayList6 = new ArrayList();
                        Iterator it6 = list4.iterator();
                        while (it6.hasNext()) {
                            xl.d0 d0Var2 = (xl.d0) it6.next();
                            String str35 = d0Var2.f35845b;
                            if (str35 != null) {
                                xl.l0 l0Var = map8.get(str35);
                                String str36 = d0Var2.f35847d;
                                String str37 = d0Var2.f35844a;
                                it3 = it6;
                                String str38 = d0Var2.f35846c;
                                if (str38 == null) {
                                    str22 = str34;
                                } else {
                                    str22 = str38;
                                }
                                String str39 = map9.get(str35);
                                if (list3 != null) {
                                    Iterator it7 = list3.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            w0Var2 = it7.next();
                                            Iterator it8 = it7;
                                            xl.w0 w0Var3 = (xl.w0) w0Var2;
                                            str21 = str34;
                                            xl.y0 c10 = it4.c(str35, w0Var3.f36161b);
                                            if (w0Var3.f36161b != null) {
                                                if (c10 != null) {
                                                    z24 = c10.c();
                                                } else {
                                                    z24 = false;
                                                }
                                                if (z24) {
                                                    z23 = true;
                                                    if (!z23) {
                                                        break;
                                                    }
                                                    it7 = it8;
                                                    str34 = str21;
                                                }
                                            }
                                            z23 = false;
                                            if (!z23) {
                                            }
                                        } else {
                                            str21 = str34;
                                            w0Var2 = 0;
                                            break;
                                        }
                                    }
                                    w0Var = w0Var2;
                                } else {
                                    str21 = str34;
                                    w0Var = null;
                                }
                                if (w0Var != null) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                e0Var = new xl.e0(str36, str37, str35, str22, l0Var, str39, z22, d0Var2.f35848e);
                            } else {
                                it3 = it6;
                                str21 = str34;
                                e0Var = null;
                            }
                            if (e0Var != null) {
                                arrayList6.add(e0Var);
                            }
                            it6 = it3;
                            str34 = str21;
                        }
                        str = str34;
                        b0Var = arrayList6;
                    }
                    if (b0Var == null) {
                        b0Var = zr.b0.f39229a;
                    }
                    arrayList4.addAll(zr.z.G(new v1(), b0Var));
                    if (!arrayList3.isEmpty() || i1Var.Y1(it4)) {
                        if (list3 == null) {
                            ArrayList arrayList7 = new ArrayList();
                            for (Object obj6 : list3) {
                                if (((xl.w0) obj6).f36161b != null) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (z16) {
                                    arrayList7.add(obj6);
                                }
                            }
                            r33 = new ArrayList(zr.q.i(arrayList7));
                            Iterator it9 = arrayList7.iterator();
                            while (it9.hasNext()) {
                                xl.w0 w0Var4 = (xl.w0) it9.next();
                                String str40 = it4.f36180i;
                                String str41 = w0Var4.f36162c;
                                String str42 = w0Var4.f36160a;
                                if (str42 == null) {
                                    str3 = str;
                                } else {
                                    str3 = str42;
                                }
                                String str43 = w0Var4.f36161b;
                                if (str43 == null) {
                                    str4 = str;
                                } else {
                                    str4 = str43;
                                }
                                Boolean bool = w0Var4.f36163d;
                                if (bool != null) {
                                    z15 = bool.booleanValue();
                                } else {
                                    z15 = true;
                                }
                                r33.add(new xl.x0(str40, str41, str3, str4, z15, true, false));
                            }
                        } else {
                            r33 = 0;
                        }
                        if (r33 == 0) {
                            r33 = zr.b0.f39229a;
                        }
                        List G = zr.z.G(new b2(), (Iterable) r33);
                        arrayList3.clear();
                        ArrayList arrayList8 = new ArrayList();
                        for (Object obj7 : G) {
                            if (!((xl.x0) obj7).f36170e) {
                                arrayList8.add(obj7);
                            }
                        }
                        arrayList3.addAll(arrayList8);
                        if (!arrayList3.isEmpty()) {
                            Iterator it10 = arrayList3.iterator();
                            while (true) {
                                if (it10.hasNext()) {
                                    obj2 = it10.next();
                                    if (Intrinsics.a(((xl.x0) obj2).f36169d, i1Var.f34584n1)) {
                                        break;
                                    }
                                } else {
                                    obj2 = null;
                                    break;
                                }
                            }
                            xl.x0 x0Var2 = (xl.x0) obj2;
                            if (x0Var2 == null) {
                                int size = arrayList3.size() - 1;
                                if (size > 2) {
                                    size = 2;
                                }
                                x0Var2 = (xl.x0) arrayList3.get(size);
                            }
                            i1Var.f34584n1 = x0Var2.f36169d;
                            Integer valueOf = Integer.valueOf(G.indexOf(x0Var2));
                            i1Var.f34599q1 = valueOf;
                            if (valueOf != null) {
                                x0Var = (xl.x0) G.get(valueOf.intValue());
                            } else {
                                x0Var = null;
                            }
                            i1Var.f34570k1.s(x0Var);
                            i1Var.M();
                        }
                    }
                    if (!i1Var.f34551g1.isEmpty() || i1Var.Y1(it4)) {
                        i1Var.X1(it4);
                    }
                    yVar2 = i1Var.f34605r3;
                    LinkedHashMap linkedHashMap = i1Var.C4;
                    if (yVar2 != null && (list = yVar2.f36184m) != null) {
                        it = list.iterator();
                        while (it.hasNext()) {
                            xl.y0 y0Var = (xl.y0) it.next();
                            List<xl.g0> list6 = y0Var.f36207i;
                            if (!(list6 instanceof Collection) || !list6.isEmpty()) {
                                Iterator it11 = list6.iterator();
                                while (it11.hasNext()) {
                                    if (Intrinsics.a(((xl.g0) it11.next()).f35883b, a0.COMING_SOON.getValue())) {
                                        z20 = true;
                                        break;
                                    }
                                }
                            }
                            z20 = false;
                            xl.d0 d0Var3 = y0Var.f36201b;
                            if (d0Var3 != null) {
                                str6 = d0Var3.f35844a;
                            } else {
                                str6 = null;
                            }
                            xl.h hVar = (xl.h) linkedHashMap.get(str6);
                            xl.s0 s0Var = y0Var.f36208j;
                            if (s0Var != null) {
                                str7 = s0Var.f36071a;
                            } else {
                                str7 = null;
                            }
                            xl.i iVar2 = new xl.i(str7, z20);
                            xl.w0 w0Var5 = y0Var.h;
                            if (hVar != null) {
                                Map<String, xl.j> map10 = hVar.f35905c;
                                it2 = it;
                                if (map10 != null) {
                                    if (w0Var5 != null) {
                                        str20 = w0Var5.f36160a;
                                    } else {
                                        str20 = null;
                                    }
                                    jVar3 = map10.get(str20);
                                } else {
                                    jVar3 = null;
                                }
                                if (jVar3 != null) {
                                    if (w0Var5 != null) {
                                        str16 = w0Var5.f36160a;
                                    } else {
                                        str16 = null;
                                    }
                                    xl.j jVar4 = map10.get(str16);
                                    if (jVar4 != null) {
                                        jVar4.f35928b = Boolean.valueOf(z20);
                                    }
                                    if (jVar4 != null && (map7 = jVar4.f35929c) != null) {
                                        if (s0Var != null) {
                                            str19 = s0Var.f36071a;
                                        } else {
                                            str19 = null;
                                        }
                                        map7.put(str19, iVar2);
                                    }
                                    if (jVar4 != null) {
                                        if (w0Var5 != null) {
                                            str18 = w0Var5.f36160a;
                                        } else {
                                            str18 = null;
                                        }
                                        map10.put(str18, jVar4);
                                    }
                                    if (jVar4 != null) {
                                        if (w0Var5 != null) {
                                            str17 = w0Var5.f36160a;
                                        } else {
                                            str17 = null;
                                        }
                                        map10.put(str17, jVar4);
                                    }
                                    yVar4 = it4;
                                    arrayList2 = arrayList3;
                                    map6 = map8;
                                    oVar3 = oVar4;
                                } else {
                                    if (w0Var5 != null) {
                                        arrayList2 = arrayList3;
                                        str12 = w0Var5.f36160a;
                                    } else {
                                        arrayList2 = arrayList3;
                                        str12 = null;
                                    }
                                    Boolean valueOf2 = Boolean.valueOf(z20);
                                    yVar4 = it4;
                                    map6 = map8;
                                    Pair[] pairArr = new Pair[1];
                                    if (s0Var != null) {
                                        str13 = s0Var.f36071a;
                                        oVar3 = oVar4;
                                    } else {
                                        oVar3 = oVar4;
                                        str13 = null;
                                    }
                                    pairArr[0] = new Pair(str13, iVar2);
                                    LinkedHashMap g4 = zr.l0.g(pairArr);
                                    xl.j jVar5 = new xl.j(str12, valueOf2, g4);
                                    if (s0Var != null) {
                                        str14 = s0Var.f36071a;
                                    } else {
                                        str14 = null;
                                    }
                                    g4.put(str14, iVar2);
                                    if (map10 != null) {
                                        if (w0Var5 != null) {
                                            str15 = w0Var5.f36160a;
                                        } else {
                                            str15 = null;
                                        }
                                        map10.put(str15, jVar5);
                                    }
                                }
                                if (d0Var3 != null) {
                                    linkedHashMap.put(d0Var3.f35844a, hVar);
                                }
                            } else {
                                yVar4 = it4;
                                it2 = it;
                                arrayList2 = arrayList3;
                                map6 = map8;
                                oVar3 = oVar4;
                                Pair[] pairArr2 = new Pair[1];
                                if (w0Var5 != null) {
                                    str8 = w0Var5.f36160a;
                                } else {
                                    str8 = null;
                                }
                                if (w0Var5 != null) {
                                    str9 = w0Var5.f36160a;
                                } else {
                                    str9 = null;
                                }
                                Boolean valueOf3 = Boolean.valueOf(z20);
                                Pair[] pairArr3 = new Pair[1];
                                if (s0Var != null) {
                                    str10 = s0Var.f36071a;
                                } else {
                                    str10 = null;
                                }
                                pairArr3[0] = new Pair(str10, iVar2);
                                pairArr2[0] = new Pair(str8, new xl.j(str9, valueOf3, zr.l0.g(pairArr3)));
                                LinkedHashMap g10 = zr.l0.g(pairArr2);
                                if (d0Var3 != null) {
                                    str11 = d0Var3.f35844a;
                                } else {
                                    str11 = null;
                                }
                                xl.h hVar2 = new xl.h(str11, Boolean.valueOf(z20), g10);
                                if (d0Var3 != null) {
                                    linkedHashMap.put(d0Var3.f35844a, hVar2);
                                }
                            }
                            it = it2;
                            arrayList3 = arrayList2;
                            it4 = yVar4;
                            map8 = map6;
                            oVar4 = oVar3;
                        }
                    }
                    yVar3 = it4;
                    arrayList = arrayList3;
                    map2 = map8;
                    oVar = oVar4;
                    z17 = true;
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        String str44 = (String) entry.getKey();
                        xl.h hVar3 = (xl.h) entry.getValue();
                        Map<String, xl.j> map11 = hVar3.f35905c;
                        if (map11 != null) {
                            z18 = true;
                            for (Map.Entry<String, xl.j> entry2 : map11.entrySet()) {
                                String key = entry2.getKey();
                                xl.j value = entry2.getValue();
                                Map<String, xl.i> map12 = value.f35929c;
                                if (map12 != null) {
                                    z19 = true;
                                    for (Map.Entry<String, xl.i> entry3 : map12.entrySet()) {
                                        entry3.getKey();
                                        if (!entry3.getValue().f35910b) {
                                            z19 = false;
                                        }
                                    }
                                } else {
                                    z19 = true;
                                }
                                if (z19) {
                                    Map<String, xl.i> map13 = value.f35929c;
                                    if (map13 != null) {
                                        for (Map.Entry<String, xl.i> entry4 : map13.entrySet()) {
                                            String key2 = entry4.getKey();
                                            entry4.getValue();
                                            xl.h hVar4 = (xl.h) linkedHashMap.get(str44);
                                            if (hVar4 != null && (map4 = hVar4.f35905c) != null && (jVar2 = map4.get(key)) != null && (map5 = jVar2.f35929c) != null) {
                                                iVar = map5.get(key2);
                                            } else {
                                                iVar = null;
                                            }
                                            if (iVar != null) {
                                                iVar.f35910b = false;
                                            }
                                        }
                                    }
                                } else {
                                    z18 = false;
                                }
                                if (Intrinsics.a(value.f35928b, Boolean.FALSE)) {
                                    z18 = false;
                                }
                            }
                        } else {
                            z18 = true;
                        }
                        if (z18) {
                            Map<String, xl.j> map14 = hVar3.f35905c;
                            if (map14 != null) {
                                for (Map.Entry<String, xl.j> entry5 : map14.entrySet()) {
                                    String key3 = entry5.getKey();
                                    entry5.getValue();
                                    xl.h hVar5 = (xl.h) linkedHashMap.get(str44);
                                    if (hVar5 != null && (map3 = hVar5.f35905c) != null) {
                                        jVar = map3.get(key3);
                                    } else {
                                        jVar = null;
                                    }
                                    if (jVar != null) {
                                        jVar.f35928b = Boolean.FALSE;
                                    }
                                }
                            }
                        } else {
                            z17 = false;
                        }
                        if (Intrinsics.a(hVar3.f35904b, Boolean.FALSE)) {
                            z17 = false;
                        }
                    }
                    if (z17) {
                        for (Map.Entry entry6 : linkedHashMap.entrySet()) {
                            String str45 = (String) entry6.getKey();
                            xl.h hVar6 = (xl.h) linkedHashMap.get(str45);
                            if (hVar6 != null) {
                                hVar6.f35904b = Boolean.FALSE;
                            }
                        }
                    }
                    if (!lj.o0.f(str33) && i1Var.J3) {
                        Iterator it12 = arrayList4.iterator();
                        while (true) {
                            if (it12.hasNext()) {
                                obj3 = it12.next();
                                if (Intrinsics.a(((xl.e0) obj3).f35859c, str33)) {
                                    break;
                                }
                            } else {
                                obj3 = null;
                                break;
                            }
                        }
                        xl.e0 e0Var2 = (xl.e0) obj3;
                        oVar2 = oVar;
                        if (e0Var2 == null) {
                            e0Var2 = oVar2.f15070b;
                        }
                        oVar2.s(e0Var2);
                        if (e0Var2 != null) {
                            str5 = e0Var2.f35859c;
                        } else {
                            str5 = null;
                        }
                        i1Var.f34580m1 = str5;
                        Intrinsics.checkNotNullParameter(arrayList4, "<this>");
                        i1Var.f34594p1 = Integer.valueOf(arrayList4.indexOf(e0Var2));
                    } else {
                        oVar2 = oVar;
                    }
                }
            }
            str = "";
            String str46 = i1Var.f34562i3;
            if (str46 != null) {
                if (str46.length() == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                i1Var.J3 = z13;
                if (list4 != null) {
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj8 : list4) {
                        if (((xl.d0) obj8).f35845b != null) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14) {
                            arrayList9.add(obj8);
                        }
                    }
                    r32 = new ArrayList(zr.q.i(arrayList9));
                    Iterator it13 = arrayList9.iterator();
                    while (it13.hasNext()) {
                        xl.d0 d0Var4 = (xl.d0) it13.next();
                        String str47 = d0Var4.f35847d;
                        String str48 = d0Var4.f35844a;
                        String str49 = d0Var4.f35845b;
                        Intrinsics.c(str49);
                        Iterator it14 = it13;
                        String str50 = d0Var4.f35846c;
                        if (str50 == null) {
                            str2 = str;
                        } else {
                            str2 = str50;
                        }
                        r32.add(new xl.e0(str47, str48, str49, str2, map8.get(str49), map9.get(str49), true, d0Var4.f35848e));
                        it13 = it14;
                    }
                } else {
                    r32 = 0;
                }
                if (r32 == 0) {
                    r32 = zr.b0.f39229a;
                }
                List G2 = zr.z.G(new a2(), (Iterable) r32);
                arrayList4.clear();
                arrayList4.addAll(G2);
                if (!arrayList4.isEmpty()) {
                    Iterator it15 = arrayList4.iterator();
                    while (true) {
                        if (it15.hasNext()) {
                            obj = it15.next();
                            if (Intrinsics.a(((xl.e0) obj).f35859c, i1Var.f34580m1)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    xl.e0 e0Var3 = (xl.e0) obj;
                    if (e0Var3 == null) {
                        e0Var3 = (xl.e0) zr.z.t(arrayList4);
                    }
                    oVar4.s(e0Var3);
                    i1Var.f34580m1 = e0Var3.f35859c;
                    i1Var.f34594p1 = Integer.valueOf(arrayList4.indexOf(e0Var3));
                }
                if (!arrayList3.isEmpty()) {
                }
                if (list3 == null) {
                }
                if (r33 == 0) {
                }
                List G3 = zr.z.G(new b2(), (Iterable) r33);
                arrayList3.clear();
                ArrayList arrayList82 = new ArrayList();
                while (r3.hasNext()) {
                }
                arrayList3.addAll(arrayList82);
                if (!arrayList3.isEmpty()) {
                }
                if (!i1Var.f34551g1.isEmpty()) {
                }
                i1Var.X1(it4);
                yVar2 = i1Var.f34605r3;
                LinkedHashMap linkedHashMap2 = i1Var.C4;
                if (yVar2 != null) {
                    it = list.iterator();
                    while (it.hasNext()) {
                    }
                }
                yVar3 = it4;
                arrayList = arrayList3;
                map2 = map8;
                oVar = oVar4;
                z17 = true;
                while (r0.hasNext()) {
                }
                if (z17) {
                }
                if (!lj.o0.f(str33)) {
                }
                oVar2 = oVar;
            } else {
                Intrinsics.k("initialColorDisplayCode");
                throw null;
            }
        }
        ArrayList arrayList10 = i1Var.f34566j2;
        arrayList10.clear();
        if (!map2.isEmpty()) {
            Map<String, xl.l0> map15 = map2;
            xl.l0 l0Var2 = map15.get(i1Var.f34580m1);
            yVar5 = yVar3;
            List<xl.l0> list7 = yVar5.f36177e;
            if (l0Var2 != null) {
                xl.l0 l0Var3 = map15.get(i1Var.f34580m1);
                if (l0Var3 != null) {
                    arrayList10.add(l0Var3);
                    arrayList10.addAll(list7);
                }
            } else if (!lj.h.c(list7)) {
                xl.l0 l0Var4 = (xl.l0) zr.z.t(list7);
                String imageUrl = l0Var4.f35966a;
                String videoUrl = l0Var4.f35967b;
                String str51 = l0Var4.f35968c;
                String str52 = l0Var4.f35969d;
                List<Model> list8 = l0Var4.f35971f;
                String imageText = l0Var4.f35972g;
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
                Intrinsics.checkNotNullParameter(imageText, "imageText");
                arrayList10.add(new xl.l0(imageUrl, videoUrl, str51, str52, imageText, list8, true));
                ArrayList arrayList11 = new ArrayList();
                for (Object obj9 : list7) {
                    if (!Intrinsics.a(((xl.l0) obj9).f35966a, r13.f35966a)) {
                        arrayList11.add(obj9);
                    }
                }
                arrayList10.addAll(arrayList11);
            }
        } else {
            yVar5 = yVar3;
        }
        i1Var.H();
        h1.n nVar3 = i1Var.W1;
        boolean booleanValue = ((Boolean) yVar5.U.getValue()).booleanValue();
        an.a0 a0Var = i1Var.L;
        if (booleanValue && a0Var.P()) {
            z25 = true;
        } else {
            z25 = false;
        }
        nVar3.s(z25);
        h1.n nVar4 = i1Var.X1;
        if (((Boolean) yVar5.V.getValue()).booleanValue() && a0Var.P()) {
            z26 = true;
        } else {
            z26 = false;
        }
        nVar4.s(z26);
        h1.l lVar = i1Var.f34571k2;
        if (!lVar.isEmpty()) {
            xl.l0 l0Var5 = (xl.l0) zr.z.t(lVar);
            if (l0Var5 != null) {
                str30 = l0Var5.f35968c;
            } else {
                str30 = null;
            }
            i1Var.f34555h1.s(str30);
            xl.l0 l0Var6 = (xl.l0) zr.z.t(lVar);
            if (l0Var6 != null) {
                str31 = l0Var6.f35969d;
            } else {
                str31 = null;
            }
            i1Var.f34560i1.s(str31);
            h1.n nVar5 = i1Var.f34530b3;
            xl.l0 l0Var7 = (xl.l0) zr.z.t(lVar);
            if (l0Var7 != null) {
                z32 = l0Var7.b();
            } else {
                z32 = false;
            }
            nVar5.s(z32);
        }
        if (!a0Var.G0() || !i1Var.f34556h2) {
            Iterator it16 = arrayList4.iterator();
            while (true) {
                if (it16.hasNext()) {
                    obj4 = it16.next();
                    String str53 = ((xl.e0) obj4).f35859c;
                    xl.e0 e0Var4 = oVar2.f15070b;
                    if (e0Var4 == null || (str23 = e0Var4.f35859c) == null) {
                        str23 = i1Var.f34580m1;
                    }
                    if (Intrinsics.a(str53, str23)) {
                        break;
                    }
                } else {
                    obj4 = null;
                    break;
                }
            }
            xl.e0 e0Var5 = (xl.e0) obj4;
            if (e0Var5 == null) {
                e0Var5 = (xl.e0) zr.z.v(arrayList4);
            }
            if (e0Var5 != null) {
                i1Var.I(e0Var5, true);
            }
        }
        List<xl.y0> list9 = yVar5.f36184m;
        if (list9 != null) {
            Iterator it17 = list9.iterator();
            while (true) {
                if (it17.hasNext()) {
                    obj5 = it17.next();
                    xl.d0 d0Var5 = ((xl.y0) obj5).f36201b;
                    if (d0Var5 != null) {
                        str29 = d0Var5.f35845b;
                    } else {
                        str29 = null;
                    }
                    if (Intrinsics.a(str29, str33)) {
                        break;
                    }
                } else {
                    obj5 = null;
                    break;
                }
            }
            xl.y0 y0Var2 = (xl.y0) obj5;
            if (y0Var2 != null) {
                str24 = y0Var2.f36200a;
            }
        }
        str24 = yVar5.F;
        i1Var.D1.s(str24);
        xl.y0 b9 = yVar5.b();
        if (b9 != null) {
            f10 = (float) b9.f36205f;
        } else {
            Float f15 = yVar5.E;
            if (f15 != null) {
                f10 = f15.floatValue();
            } else {
                f10 = 0.0f;
            }
        }
        h1.p pVar = i1Var.C1;
        pVar.s(f10);
        xl.y0 b10 = yVar5.b();
        if (b10 == null || (str25 = b10.f36219v) == null) {
            str25 = yVar5.H;
        }
        i1Var.I1.s(str25);
        xl.y0 b11 = yVar5.b();
        if ((b11 != null && (f11 = b11.u) != null) || (f11 = yVar5.G) != null) {
            f12 = f11.floatValue();
        } else {
            f12 = 0.0f;
        }
        i1Var.H1.s(f12);
        h1.l lVar2 = i1Var.f34576l2;
        lVar2.clear();
        xl.y0 b12 = yVar5.b();
        if (b12 == null || (list2 = b12.f36207i) == null) {
            list2 = yVar5.f36196z;
        }
        if (list2 != null) {
            lVar2.addAll(list2);
        }
        h1.o<String> oVar5 = i1Var.J1;
        String str54 = yVar5.h;
        oVar5.s(str54);
        i1Var.K1.s(yVar5.f36186o);
        h1.o<String> oVar6 = i1Var.L1;
        String str55 = yVar5.f36182k;
        oVar6.s(str55);
        xl.u0 u0Var = yVar5.f36195y;
        if (u0Var != null) {
            f13 = u0Var.f36139a;
        } else {
            f13 = 0.0f;
        }
        i1Var.N1.s(f13);
        if (u0Var != null) {
            f14 = Float.valueOf(u0Var.f36139a);
        } else {
            f14 = null;
        }
        i1Var.O1.s(i1.b0(f14));
        if (u0Var != null) {
            i10 = u0Var.f36140b;
        } else {
            i10 = 0;
        }
        i1Var.P1.s(i10);
        if (u0Var != null) {
            str26 = u0Var.f36146i;
        } else {
            str26 = null;
        }
        i1Var.Q1.s(str26);
        i1Var.S1.s(yVar5.A);
        h1.o<String> oVar7 = i1Var.R1;
        String str56 = yVar5.f36174b;
        oVar7.s(str56);
        i1Var.f34636y.V1(str56, yVar5.f36181j);
        i1Var.V1(yVar5);
        i1Var.V2.s(yVar5.L);
        h1.n nVar6 = i1Var.T1;
        ArrayList arrayList12 = arrayList;
        if ((arrayList12 instanceof Collection) && arrayList12.isEmpty()) {
            z27 = false;
        } else {
            Iterator it18 = arrayList12.iterator();
            while (true) {
                if (it18.hasNext()) {
                    if (!((xl.x0) it18.next()).f36170e) {
                        z27 = true;
                        break;
                    }
                } else {
                    z27 = false;
                    break;
                }
            }
        }
        nVar6.s(z27);
        if (!yVar5.D.isEmpty()) {
            i1Var.I0.c(an.o1.f1589a);
            i1Var.Z3.f1812b.getValue();
        }
        if (yVar5.M) {
            i1Var.f34611s4.f1812b.getValue();
        }
        if (lj.o0.f(i1Var.D3) && lj.o0.f(str54)) {
            if (pVar.f15071b == 0.0f) {
                z31 = true;
            } else {
                z31 = false;
            }
            if (!z31 && lj.o0.f(str55) && lj.o0.f(str56)) {
                String str57 = i1Var.D3;
                Intrinsics.c(str57);
                Intrinsics.c(str54);
                String valueOf4 = String.valueOf(pVar.f15071b);
                Intrinsics.c(str55);
                Intrinsics.c(str56);
                ?? arg = new fo.h0(str57, str54, valueOf4, str55, str56);
                an.y0<Unit, fo.h0> y0Var3 = i1Var.f34615t4;
                y0Var3.getClass();
                Intrinsics.checkNotNullParameter(arg, "arg");
                y0Var3.f1864b = arg;
                y0Var3.f1865c.getValue();
            }
        }
        an.o1 o1Var = an.o1.f1589a;
        i1Var.K2.c(o1Var);
        boolean C1 = i1Var.C1();
        h1.n nVar7 = i1Var.f34646z3;
        if (C1) {
            i1Var.L2.c(o1Var);
            i1Var.f34640y3.c(o1Var);
            nVar7.s(true);
            z28 = false;
        } else {
            z28 = false;
            nVar7.s(false);
        }
        xl.h1 h1Var = yVar5.P;
        if (h1Var != null) {
            if (!i1Var.f34548f2) {
                hj.j jVar6 = i1Var.I;
                String str58 = i1Var.f34557h3;
                if (str58 != null) {
                    hj.j.t(jVar6, "pdp_similar_products", "display_similar_products", str58, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    z29 = true;
                    i1Var.f34548f2 = true;
                } else {
                    Intrinsics.k("productId");
                    throw null;
                }
            } else {
                z29 = true;
            }
            i1Var.f34539d2.c(j1.a.c(h1Var, a0Var));
        } else {
            z29 = true;
        }
        Breadcrumbs breadcrumbs = yVar5.Q;
        if (breadcrumbs != null) {
            BreadcrumbsData subcategory2 = breadcrumbs.getSubcategory();
            if (subcategory2 != null) {
                str28 = subcategory2.getLocale();
            } else {
                str28 = null;
            }
            i1Var.f34543e2.s(str28);
        }
        if (breadcrumbs != null && (subcategory = breadcrumbs.getSubcategory()) != null) {
            str27 = subcategory.getLocale();
        } else {
            str27 = null;
        }
        if (str27 != null) {
            z30 = z29;
        } else {
            z30 = z28;
        }
        i1Var.f34552g2.s(Boolean.valueOf(z30));
        xl.d dVar = yVar5.R;
        if (dVar != null) {
            i1Var.G4.c(dVar);
            i1Var.H4 = dVar;
        }
        i1Var.updateStatus();
        return Unit.f21786a;
    }
}
