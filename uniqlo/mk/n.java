package mk;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.i0;
import xl.g0;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<nk.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23272a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(v vVar) {
        super(1);
        this.f23272a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(nk.e eVar) {
        nk.b bVar;
        boolean z10;
        boolean z11;
        boolean z12;
        nk.e it = eVar;
        Intrinsics.checkNotNullParameter(it, "it");
        int i10 = it.f24509a;
        int i11 = -1;
        if (i10 != -1) {
            i11 = it.f24510b + i10;
        }
        v vVar = this.f23272a;
        ArrayList<nk.b> arrayList = vVar.D;
        ArrayList a10 = it.a();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = a10.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((nk.c) next).G != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            nk.c cVar = (nk.c) it3.next();
            nk.b bVar2 = new nk.b(cVar.f24485a, cVar.f24486b, cVar.f24487c, cVar.f24488d, cVar.f24489e, cVar.f24490f, cVar.f24491g, cVar.h, cVar.f24492i, cVar.f24493j, cVar.f24496m, cVar.f24494k, cVar.f24495l, cVar.f24499p, cVar.f24498o, cVar.f24497n, cVar.f24500q, cVar.f24503t, cVar.f24502s, cVar.f24501r, cVar.u, cVar.f24504v, cVar.f24505w, cVar.f24506x, cVar.f24507y, false, cVar.A, cVar.B, cVar.C, cVar.D, cVar.F, cVar.E, cVar.I, cVar.J, cVar.K);
            Iterator<nk.b> it4 = arrayList.iterator();
            while (true) {
                if (it4.hasNext()) {
                    bVar = it4.next();
                    nk.b bVar3 = bVar;
                    if (Intrinsics.a(bVar3.f24461a, cVar.f24485a) && Intrinsics.a(bVar3.f24472m, cVar.f24495l) && Intrinsics.a(bVar3.f24475p, cVar.f24497n) && Intrinsics.a(bVar3.f24479t, cVar.f24501r)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        break;
                    }
                } else {
                    bVar = null;
                    break;
                }
            }
            nk.b bVar4 = bVar;
            if (bVar4 != null) {
                z10 = bVar4.J;
            } else {
                z10 = true;
            }
            bVar2.J = z10;
            arrayList3.add(bVar2);
        }
        boolean t7 = vVar.f23280p.t();
        ArrayList<nk.b> arrayList4 = vVar.D;
        if (t7) {
            Intrinsics.checkNotNullParameter(arrayList3, "<this>");
            ArrayList arrayList5 = new ArrayList(zr.q.i(arrayList3));
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                nk.b bVar5 = (nk.b) it5.next();
                List<g0> list = bVar5.f24481w;
                ArrayList arrayList6 = new ArrayList();
                for (Object obj : list) {
                    if (!((g0) obj).a()) {
                        arrayList6.add(obj);
                    }
                }
                nk.b a11 = nk.b.a(bVar5, arrayList6);
                a11.J = bVar5.J;
                arrayList5.add(a11);
            }
            i0.a(arrayList4, arrayList5);
        } else {
            i0.a(arrayList4, arrayList3);
        }
        vVar.G.c(arrayList4);
        if (i11 > 999) {
            i11 = 999;
        }
        vVar.P.s(i11);
        return Unit.f21786a;
    }
}
