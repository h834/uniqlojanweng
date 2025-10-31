package e6;

import f6.c;
import java.util.ArrayList;

/* compiled from: KeyframesParser.java */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final c.a f12537a = c.a.a("k");

    public static ArrayList a(float f10, u5.c cVar, d0 d0Var, f6.c cVar2) {
        ArrayList arrayList = new ArrayList();
        if (cVar2.s0() == c.b.STRING) {
            cVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar2.h();
        while (cVar2.e0()) {
            if (cVar2.u0(f12537a) != 0) {
                cVar2.B0();
            } else if (cVar2.s0() == c.b.BEGIN_ARRAY) {
                cVar2.a();
                if (cVar2.s0() == c.b.NUMBER) {
                    arrayList.add(n.a(cVar2, cVar, f10, d0Var, false));
                } else {
                    while (cVar2.e0()) {
                        arrayList.add(n.a(cVar2, cVar, f10, d0Var, true));
                    }
                }
                cVar2.C();
            } else {
                arrayList.add(n.a(cVar2, cVar, f10, d0Var, false));
            }
        }
        cVar2.M();
        b(arrayList);
        return arrayList;
    }

    public static void b(ArrayList arrayList) {
        int i10;
        T t7;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            h6.a aVar = (h6.a) arrayList.get(i11);
            i11++;
            h6.a aVar2 = (h6.a) arrayList.get(i11);
            aVar.f15577f = Float.valueOf(aVar2.f15576e);
            if (aVar.f15574c == 0 && (t7 = aVar2.f15573b) != 0) {
                aVar.f15574c = t7;
                if (aVar instanceof x5.g) {
                    ((x5.g) aVar).d();
                }
            }
        }
        h6.a aVar3 = (h6.a) arrayList.get(i10);
        if ((aVar3.f15573b == 0 || aVar3.f15574c == 0) && arrayList.size() > 1) {
            arrayList.remove(aVar3);
        }
    }
}
