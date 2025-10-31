package rk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class n<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final n<T, R> f29782a = new n<>();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yq.j
    public final Object apply(Object obj) {
        float f10;
        boolean z10;
        xl.b0 b0Var;
        String str;
        T t7;
        boolean z11;
        boolean z12;
        boolean z13;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        am.f fVar = (am.f) lVar.f37747a;
        nk.a aVar = (nk.a) lVar.f37748b;
        List list = (List) lVar.f37749c;
        ArrayList b9 = fVar.b();
        ArrayList arrayList = new ArrayList(zr.q.i(b9));
        Iterator it = b9.iterator();
        while (it.hasNext()) {
            am.c cVar = (am.c) it.next();
            String str2 = cVar.f1209a;
            String str3 = cVar.f1213e;
            String str4 = cVar.f1214f;
            String str5 = cVar.f1219l;
            String str6 = cVar.f1212d;
            List<xl.g0> list2 = cVar.f1220m;
            boolean z14 = cVar.f1224q;
            List<String> list3 = cVar.f1216i;
            String str7 = cVar.f1215g;
            String str8 = cVar.h;
            String str9 = cVar.f1225r;
            Iterator it2 = it;
            Float f11 = cVar.f1226s;
            ArrayList arrayList2 = arrayList;
            String str10 = cVar.f1227t;
            Float f12 = cVar.f1222o;
            if (f12 != null) {
                f10 = f12.floatValue();
            } else {
                f10 = 0.0f;
            }
            xl.b0 b0Var2 = r5;
            xl.b0 b0Var3 = new xl.b0(str2, str3, str6, Float.valueOf(cVar.f1210b), str4, list2, Boolean.valueOf(cVar.f1211c), Boolean.valueOf(z14), list3, str7, str5, str8, str9, f11, str10, (String) null, (List) null, (List) null, (String) null, (Integer) null, (String) null, Float.valueOf(f10), 4161536);
            Iterator<T> it3 = list.iterator();
            while (true) {
                boolean hasNext = it3.hasNext();
                z10 = true;
                b0Var = b0Var2;
                str = b0Var.f35823l;
                if (hasNext) {
                    t7 = it3.next();
                    nk.c cVar2 = (nk.c) t7;
                    if (!cVar2.H ? !(!Intrinsics.a(b0Var.f35821j, cVar2.f24487c) || !Intrinsics.a(b0Var.f35822k, cVar2.f24494k)) : !(!Intrinsics.a(str, cVar2.f24489e) || !cVar2.B)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        break;
                    }
                    b0Var2 = b0Var;
                } else {
                    t7 = (T) null;
                    break;
                }
            }
            nk.c cVar3 = t7;
            if (cVar3 != null) {
                z11 = cVar3.f24508z;
            } else {
                z11 = false;
            }
            List<String> list4 = aVar.f24460a;
            if (list4 != null) {
                z12 = zr.z.p(list4, str);
            } else {
                z12 = false;
            }
            if (!z11 && !z12) {
                z10 = false;
            }
            b0Var.h = Boolean.valueOf(z10);
            b0Var.f35834x.s(z10);
            arrayList2.add(b0Var);
            arrayList = arrayList2;
            it = it2;
        }
        return new xl.a0(arrayList);
    }
}
