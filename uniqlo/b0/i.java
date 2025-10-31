package b0;

import a0.g;
import java.util.ArrayList;

/* compiled from: Grouping.java */
/* loaded from: classes.dex */
public final class i {
    public static o a(a0.g gVar, int i10, ArrayList<o> arrayList, o oVar) {
        int i11;
        boolean z10;
        int i12;
        if (i10 == 0) {
            i11 = gVar.f63q0;
        } else {
            i11 = gVar.f65r0;
        }
        int i13 = 0;
        if (i11 != -1 && (oVar == null || i11 != oVar.f6370b)) {
            int i14 = 0;
            while (true) {
                if (i14 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i14);
                if (oVar2.f6370b == i11) {
                    if (oVar != null) {
                        oVar.c(i10, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i14++;
                }
            }
        } else if (i11 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if (gVar instanceof a0.l) {
                a0.l lVar = (a0.l) gVar;
                int i15 = 0;
                while (true) {
                    if (i15 < lVar.f111t0) {
                        a0.g gVar2 = lVar.f110s0[i15];
                        if ((i10 == 0 && (i12 = gVar2.f63q0) != -1) || (i10 == 1 && (i12 = gVar2.f65r0) != -1)) {
                            break;
                        }
                        i15++;
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                if (i12 != -1) {
                    int i16 = 0;
                    while (true) {
                        if (i16 >= arrayList.size()) {
                            break;
                        }
                        o oVar3 = arrayList.get(i16);
                        if (oVar3.f6370b == i12) {
                            oVar = oVar3;
                            break;
                        }
                        i16++;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i10);
            }
            arrayList.add(oVar);
        }
        ArrayList<a0.g> arrayList2 = oVar.f6369a;
        if (arrayList2.contains(gVar)) {
            z10 = false;
        } else {
            arrayList2.add(gVar);
            z10 = true;
        }
        if (z10) {
            if (gVar instanceof a0.j) {
                a0.j jVar = (a0.j) gVar;
                a0.e eVar = jVar.f106v0;
                if (jVar.f107w0 == 0) {
                    i13 = 1;
                }
                eVar.c(i13, oVar, arrayList);
            }
            int i17 = oVar.f6370b;
            if (i10 == 0) {
                gVar.f63q0 = i17;
                gVar.K.c(i10, oVar, arrayList);
                gVar.M.c(i10, oVar, arrayList);
            } else {
                gVar.f65r0 = i17;
                gVar.L.c(i10, oVar, arrayList);
                gVar.O.c(i10, oVar, arrayList);
                gVar.N.c(i10, oVar, arrayList);
            }
            gVar.R.c(i10, oVar, arrayList);
        }
        return oVar;
    }

    public static boolean b(g.b bVar, g.b bVar2, g.b bVar3, g.b bVar4) {
        boolean z10;
        boolean z11;
        g.b bVar5;
        g.b bVar6;
        g.b bVar7 = g.b.FIXED;
        if (bVar3 != bVar7 && bVar3 != (bVar6 = g.b.WRAP_CONTENT) && (bVar3 != g.b.MATCH_PARENT || bVar == bVar6)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (bVar4 != bVar7 && bVar4 != (bVar5 = g.b.WRAP_CONTENT) && (bVar4 != g.b.MATCH_PARENT || bVar2 == bVar5)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 && !z11) {
            return false;
        }
        return true;
    }
}
