package zl;

import am.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CategoryProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f38662a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(c cVar) {
        super(1);
        this.f38662a = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        int i10;
        List<e.a> colors;
        h1.o<List<e.a>> oVar;
        List<e.b> list;
        int i11;
        ArrayList arrayList;
        List<e.f> list2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        c cVar = this.f38662a;
        h1.q qVar = cVar.I0;
        Integer num = it.f1259b;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        qVar.s(i10);
        am.e eVar = it.f1261d;
        if (eVar != null) {
            colors = eVar.f1236d;
        } else {
            colors = null;
        }
        if (colors == null) {
            colors = zr.b0.f39229a;
        }
        Intrinsics.checkNotNullParameter(colors, "<set-?>");
        cVar.L = colors;
        Integer num2 = cVar.f38749a0;
        cVar.f38780s.getClass();
        Intrinsics.checkNotNullParameter(colors, "colors");
        if (num2 != null) {
        }
        cVar.L0.s(cVar.J());
        cVar.M0.c(Boolean.valueOf(cVar.J()));
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        List<e.a> list3 = cVar.L;
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj : list3) {
            if (hashSet.add(((e.a) obj).f1245e)) {
                arrayList7.add(obj);
            }
        }
        int a10 = zr.k0.a(zr.q.i(arrayList7));
        if (a10 < 16) {
            a10 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(a10);
        Iterator it2 = arrayList7.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            oVar = cVar.B;
            if (!hasNext) {
                break;
            }
            Object next = it2.next();
            e.a aVar = (e.a) next;
            List<e.a> list4 = oVar.f15070b;
            if (list4 != null) {
                List<e.a> list5 = list4;
                arrayList3 = new ArrayList(zr.q.i(list5));
                for (e.a aVar2 : list5) {
                    if (Intrinsics.a(aVar2.f1245e, aVar.f1245e) || Intrinsics.a(aVar2.f1241a, aVar.f1241a)) {
                        arrayList4.add(aVar);
                    }
                    arrayList3.add(Unit.f21786a);
                }
            } else {
                arrayList3 = null;
            }
            linkedHashMap.put(next, arrayList3);
        }
        if (!arrayList4.isEmpty()) {
            oVar.s(arrayList4);
        }
        h1.o<List<e.f>> oVar2 = cVar.C;
        if (eVar != null && (list2 = eVar.f1235c) != null) {
            List<e.f> list6 = list2;
            int a11 = zr.k0.a(zr.q.i(list6));
            if (a11 < 16) {
                a11 = 16;
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(a11);
            for (Object obj2 : list6) {
                e.f fVar2 = (e.f) obj2;
                List<e.f> list7 = oVar2.f15070b;
                if (list7 != null) {
                    List<e.f> list8 = list7;
                    arrayList2 = new ArrayList(zr.q.i(list8));
                    Iterator<T> it3 = list8.iterator();
                    while (it3.hasNext()) {
                        if (Intrinsics.a(((e.f) it3.next()).f1252a, fVar2.f1252a)) {
                            arrayList6.add(fVar2);
                        }
                        arrayList2.add(Unit.f21786a);
                    }
                } else {
                    arrayList2 = null;
                }
                linkedHashMap2.put(obj2, arrayList2);
            }
        }
        if (!arrayList6.isEmpty()) {
            oVar2.s(arrayList6);
        }
        h1.o<List<e.b>> oVar3 = cVar.H;
        if (eVar != null && (list = eVar.f1238f) != null) {
            List<e.b> list9 = list;
            int a12 = zr.k0.a(zr.q.i(list9));
            if (a12 < 16) {
                i11 = 16;
            } else {
                i11 = a12;
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(i11);
            for (Object obj3 : list9) {
                e.b bVar = (e.b) obj3;
                List<e.b> list10 = oVar3.f15070b;
                if (list10 != null) {
                    List<e.b> list11 = list10;
                    arrayList = new ArrayList(zr.q.i(list11));
                    Iterator<T> it4 = list11.iterator();
                    while (it4.hasNext()) {
                        if (Intrinsics.a(((e.b) it4.next()).f1246a, bVar.f1246a)) {
                            arrayList5.add(bVar);
                        }
                        arrayList.add(Unit.f21786a);
                    }
                } else {
                    arrayList = null;
                }
                linkedHashMap3.put(obj3, arrayList);
            }
        }
        if (!arrayList5.isEmpty()) {
            oVar3.s(arrayList5);
        }
        cVar.X(it);
        return Unit.f21786a;
    }
}
