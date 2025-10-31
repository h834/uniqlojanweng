package pk;

import an.o1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.d0;
import xl.l0;
import xl.s0;
import xl.w0;
import xl.y;
import xl.y0;
import zr.b0;
import zr.q;
import zr.z;

/* compiled from: FavoriteSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<y, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f27563a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f27564b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, String str) {
        super(1);
        this.f27563a = str;
        this.f27564b = kVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:168:0x0239, code lost:
    
        if (r7 != false) goto L152;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v16, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(y yVar) {
        List list;
        ArrayList arrayList;
        boolean z10;
        Map<String, l0> map;
        boolean z11;
        String str;
        Map<String, l0> map2;
        Collection<l0> values;
        l0 l0Var;
        Map<String, l0> map3;
        l0 l0Var2;
        boolean z12;
        List<y0> list2;
        String str2;
        String str3;
        String str4;
        boolean z13;
        String str5;
        b bVar;
        String str6;
        Boolean bool;
        String str7;
        String str8;
        boolean z14;
        String str9;
        ?? r1;
        String str10;
        Object obj;
        String str11;
        String str12;
        String str13;
        boolean z15;
        Boolean bool2;
        String str14;
        boolean z16;
        y it = yVar;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.a(it.f36182k, this.f27563a)) {
            k kVar = this.f27564b;
            kVar.f27572w = it;
            ArrayList arrayList2 = kVar.f27573x;
            if (arrayList2.isEmpty()) {
                List<y0> list3 = it.f36184m;
                if (list3 != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : list3) {
                        d0 d0Var = ((y0) obj2).f36201b;
                        if (d0Var != null) {
                            str14 = d0Var.f35845b;
                        } else {
                            str14 = null;
                        }
                        if (str14 != null) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            arrayList3.add(obj2);
                        }
                    }
                    r1 = new ArrayList(q.i(arrayList3));
                    Iterator it2 = arrayList3.iterator();
                    str10 = null;
                    while (it2.hasNext()) {
                        y0 y0Var = (y0) it2.next();
                        boolean z17 = y0Var.f36218t;
                        d0 d0Var2 = y0Var.f36201b;
                        if (z17) {
                            if (d0Var2 != null) {
                                str10 = d0Var2.f35844a;
                            } else {
                                str10 = null;
                            }
                        }
                        if (d0Var2 != null) {
                            str11 = d0Var2.f35847d;
                        } else {
                            str11 = null;
                        }
                        if (d0Var2 == null || (str12 = d0Var2.f35844a) == null) {
                            str12 = "";
                        }
                        if (d0Var2 == null || (str13 = d0Var2.f35845b) == null) {
                            str13 = "";
                        }
                        if (d0Var2 != null && (bool2 = d0Var2.f35849f) != null) {
                            z15 = bool2.booleanValue();
                        } else {
                            z15 = true;
                        }
                        r1.add(new a(str11, str12, str13, z15));
                    }
                } else {
                    r1 = 0;
                    str10 = null;
                }
                if (r1 == 0) {
                    r1 = b0.f39229a;
                }
                List q10 = z.q((Iterable) r1);
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : q10) {
                    if (!((a) obj3).f27543d) {
                        arrayList4.add(obj3);
                    }
                }
                List G = z.G(new l(), arrayList4);
                Iterator it3 = G.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj = it3.next();
                        if (Intrinsics.a(((a) obj).f27541b, str10)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                arrayList2.clear();
                arrayList2.addAll(G);
            }
            ArrayList arrayList5 = new ArrayList(q.i(arrayList2));
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                a aVar = (a) it4.next();
                y yVar2 = kVar.f27572w;
                if (yVar2 != null && (list2 = yVar2.f36184m) != null) {
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj4 : list2) {
                        y0 y0Var2 = (y0) obj4;
                        d0 d0Var3 = y0Var2.f36201b;
                        if (d0Var3 != null) {
                            str8 = d0Var3.f35844a;
                        } else {
                            str8 = null;
                        }
                        if (Intrinsics.a(str8, aVar.f27541b)) {
                            w0 w0Var = y0Var2.h;
                            if (w0Var != null) {
                                str9 = w0Var.f36161b;
                            } else {
                                str9 = null;
                            }
                            if (str9 != null) {
                                z14 = true;
                                if (!z14) {
                                    arrayList6.add(obj4);
                                }
                            }
                        }
                        z14 = false;
                        if (!z14) {
                        }
                    }
                    ArrayList arrayList7 = new ArrayList(q.i(arrayList6));
                    Iterator it5 = arrayList6.iterator();
                    while (it5.hasNext()) {
                        y0 y0Var3 = (y0) it5.next();
                        w0 w0Var2 = y0Var3.h;
                        if (w0Var2 != null) {
                            str2 = w0Var2.f36162c;
                        } else {
                            str2 = null;
                        }
                        if (w0Var2 == null || (str3 = w0Var2.f36160a) == null) {
                            str3 = "";
                        }
                        if (w0Var2 == null || (str7 = w0Var2.f36161b) == null) {
                            str4 = "";
                        } else {
                            str4 = str7;
                        }
                        boolean z18 = y0Var3.f36212n;
                        if (w0Var2 != null && (bool = w0Var2.f36163d) != null) {
                            z13 = bool.booleanValue();
                        } else {
                            z13 = true;
                        }
                        s0 s0Var = y0Var3.f36208j;
                        if (s0Var != null) {
                            str5 = s0Var.f36072b;
                        } else {
                            str5 = null;
                        }
                        if (str5 != null && Intrinsics.a(s0Var.f36074d, Boolean.FALSE)) {
                            String str15 = s0Var.f36073c;
                            String str16 = s0Var.f36071a;
                            if (str16 == null) {
                                str6 = "";
                            } else {
                                str6 = str16;
                            }
                            bVar = new b(str15, str6, s0Var.f36072b, s0Var.f36074d.booleanValue(), y0Var3.f36212n);
                        } else {
                            bVar = null;
                        }
                        arrayList7.add(new p(str2, str3, str4, z18, z13, bVar));
                    }
                    list = z.G(new m(), arrayList7);
                } else {
                    list = null;
                }
                if (list != null) {
                    arrayList = new ArrayList();
                    for (Object obj5 : list) {
                        if (!((p) obj5).f27585e) {
                            arrayList.add(obj5);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList != null && !arrayList.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    if (list != null && list.size() == 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                }
                if (arrayList == null) {
                    list = b0.f39229a;
                } else {
                    list = arrayList;
                }
                ArrayList O = z.O(list);
                String str17 = aVar.f27542c;
                y yVar3 = kVar.f27572w;
                if (yVar3 != null) {
                    map = yVar3.f36176d;
                } else {
                    map = null;
                }
                if (map != null && !map.isEmpty()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    y yVar4 = kVar.f27572w;
                    if (yVar4 == null || (map3 = yVar4.f36176d) == null || (l0Var2 = map3.get(str17)) == null || (str = l0Var2.f35966a) == null) {
                        y yVar5 = kVar.f27572w;
                        if (yVar5 != null && (map2 = yVar5.f36176d) != null && (values = map2.values()) != null && (l0Var = (l0) z.s(values)) != null) {
                            str = l0Var.f35966a;
                        }
                    }
                    arrayList5.add(new c(aVar, O, str));
                }
                str = null;
                arrayList5.add(new c(aVar, O, str));
            }
            ArrayList arrayList8 = kVar.f27570t;
            ArrayList arrayList9 = new ArrayList();
            Iterator it6 = arrayList5.iterator();
            while (it6.hasNext()) {
                Object next = it6.next();
                if (!((c) next).f27551b.isEmpty()) {
                    arrayList9.add(next);
                }
            }
            arrayList8.addAll(arrayList9);
            kVar.u.c(o1.f1589a);
        }
        return Unit.f21786a;
    }
}
