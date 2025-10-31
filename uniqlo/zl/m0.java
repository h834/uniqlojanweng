package zl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class m0<T, R> implements yq.j {

    /* renamed from: a, reason: collision with root package name */
    public static final m0<T, R> f38748a = new m0<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0147 A[EDGE_INSN: B:52:0x0147->B:32:0x0147 BREAK  A[LOOP:1: B:19:0x0106->B:29:0x0144], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b0  */
    @Override // yq.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        String str;
        String str2;
        String str3;
        Integer num;
        int i10;
        Float f10;
        float f11;
        xl.b0 b0Var;
        Iterator<T> it;
        boolean hasNext;
        xl.b0 b0Var2;
        String str4;
        nk.c cVar;
        boolean z10;
        List<String> list;
        boolean z11;
        boolean z12;
        boolean z13;
        String str5;
        yr.l lVar = (yr.l) obj;
        Intrinsics.checkNotNullParameter(lVar, "<name for destructuring parameter 0>");
        am.f fVar = (am.f) lVar.f37747a;
        nk.a aVar = (nk.a) lVar.f37748b;
        List list2 = (List) lVar.f37749c;
        ArrayList b9 = fVar.b();
        ArrayList arrayList = new ArrayList(zr.q.i(b9));
        Iterator it2 = b9.iterator();
        while (it2.hasNext()) {
            am.c cVar2 = (am.c) it2.next();
            String str6 = cVar2.f1209a;
            String str7 = cVar2.f1213e;
            String str8 = cVar2.f1214f;
            String str9 = cVar2.f1219l;
            String str10 = cVar2.f1212d;
            List<xl.g0> list3 = cVar2.f1220m;
            boolean z14 = cVar2.f1224q;
            List<String> list4 = cVar2.f1216i;
            String str11 = cVar2.f1215g;
            String str12 = cVar2.h;
            String str13 = cVar2.f1225r;
            Iterator it3 = it2;
            Float f12 = cVar2.f1226s;
            ArrayList arrayList2 = arrayList;
            String str14 = cVar2.f1227t;
            nk.a aVar2 = aVar;
            String str15 = cVar2.f1217j;
            List list5 = list2;
            List<am.i> list6 = cVar2.f1221n;
            List<am.d> list7 = cVar2.f1228v;
            nk.c cVar3 = null;
            if (list6 != null) {
                str = str12;
                int size = list6.size();
                if (size != 0 && size != 1) {
                    str2 = str11;
                    str5 = ag.x.h(((am.i) zr.z.t(list6)).f1270b, "-", ((am.i) zr.z.A(list6)).f1270b);
                } else {
                    str2 = str11;
                    am.i iVar = (am.i) zr.z.v(list6);
                    if (iVar != null) {
                        str5 = iVar.f1270b;
                    } else {
                        str5 = null;
                    }
                    if (str5 == null) {
                        str5 = "";
                    }
                }
                if (str5 != null) {
                    str3 = str5;
                    num = cVar2.f1223p;
                    if (num == null) {
                        i10 = num.intValue();
                    } else {
                        i10 = 0;
                    }
                    int i11 = i10;
                    String str16 = cVar2.f1230x;
                    f10 = cVar2.f1222o;
                    if (f10 == null) {
                        f11 = f10.floatValue();
                    } else {
                        f11 = 0.0f;
                    }
                    b0Var = r9;
                    xl.b0 b0Var3 = new xl.b0(str6, str7, str10, Float.valueOf(cVar2.f1210b), str8, list3, Boolean.valueOf(cVar2.f1211c), Boolean.valueOf(z14), list4, str2, str9, str, str13, f12, str14, str15, list6, list7, str3, Integer.valueOf(i11), str16, Float.valueOf(f11), 32768);
                    it = list5.iterator();
                    while (true) {
                        hasNext = it.hasNext();
                        b0Var2 = b0Var;
                        str4 = b0Var2.f35823l;
                        if (hasNext) {
                            break;
                        }
                        T next = it.next();
                        nk.c cVar4 = (nk.c) next;
                        if (!cVar4.H ? !(!Intrinsics.a(b0Var2.f35821j, cVar4.f24487c) || !Intrinsics.a(b0Var2.f35822k, cVar4.f24494k)) : !(!Intrinsics.a(str4, cVar4.f24489e) || !cVar4.B)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13) {
                            cVar3 = next;
                            break;
                        }
                        b0Var = b0Var2;
                    }
                    cVar = cVar3;
                    if (cVar == null) {
                        z10 = cVar.f24508z;
                    } else {
                        z10 = false;
                    }
                    list = aVar2.f24460a;
                    if (list == null) {
                        z11 = zr.z.p(list, str4);
                    } else {
                        z11 = false;
                    }
                    if (z10 && !z11) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    b0Var2.h = Boolean.valueOf(z12);
                    b0Var2.f35834x.s(z12);
                    arrayList2.add(b0Var2);
                    arrayList = arrayList2;
                    aVar = aVar2;
                    list2 = list5;
                    it2 = it3;
                }
            } else {
                str = str12;
                str2 = str11;
            }
            str3 = "";
            num = cVar2.f1223p;
            if (num == null) {
            }
            int i112 = i10;
            String str162 = cVar2.f1230x;
            f10 = cVar2.f1222o;
            if (f10 == null) {
            }
            b0Var = b0Var3;
            xl.b0 b0Var32 = new xl.b0(str6, str7, str10, Float.valueOf(cVar2.f1210b), str8, list3, Boolean.valueOf(cVar2.f1211c), Boolean.valueOf(z14), list4, str2, str9, str, str13, f12, str14, str15, list6, list7, str3, Integer.valueOf(i112), str162, Float.valueOf(f11), 32768);
            it = list5.iterator();
            while (true) {
                hasNext = it.hasNext();
                b0Var2 = b0Var;
                str4 = b0Var2.f35823l;
                if (hasNext) {
                }
                b0Var = b0Var2;
            }
            cVar = cVar3;
            if (cVar == null) {
            }
            list = aVar2.f24460a;
            if (list == null) {
            }
            if (z10) {
            }
            z12 = true;
            b0Var2.h = Boolean.valueOf(z12);
            b0Var2.f35834x.s(z12);
            arrayList2.add(b0Var2);
            arrayList = arrayList2;
            aVar = aVar2;
            list2 = list5;
            it2 = it3;
        }
        return new xl.a0(arrayList);
    }
}
