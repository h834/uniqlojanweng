package wl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.t;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class q1 extends ms.j implements Function1<xl.t, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34761a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(i1 i1Var) {
        super(1);
        this.f34761a = i1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if (r6 != false) goto L12;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(xl.t tVar) {
        boolean z10;
        boolean z11;
        boolean z12;
        xl.t data = tVar;
        Intrinsics.checkNotNullParameter(data, "data");
        List<t.f> list = data.f36078a;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z13 = false;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            t.f fVar = (t.f) next;
            if (!(fVar instanceof t.e)) {
                if (fVar.c().length() > 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            z13 = true;
            if (z13) {
                arrayList.add(next);
            }
        }
        i1 i1Var = this.f34761a;
        i1Var.O0.c(arrayList);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            t.f fVar2 = (t.f) it2.next();
            hj.j.t(i1Var.I, fVar2.a(), "display_banner", fVar2.b(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
        List<t.f> list2 = data.f36079b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list2) {
            if (((t.f) obj).c().length() > 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                arrayList2.add(obj);
            }
        }
        i1Var.P0.c(arrayList2);
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            t.f fVar3 = (t.f) it3.next();
            hj.j.t(i1Var.I, fVar3.a(), "display_banner", fVar3.b(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
        List<t.f> list3 = data.f36080c;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list3) {
            if (((t.f) obj2).c().length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                arrayList3.add(obj2);
            }
        }
        i1Var.Q0.c(zr.z.I(arrayList3, 5));
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            t.f fVar4 = (t.f) it4.next();
            hj.j.t(i1Var.I, fVar4.a(), "display_banner", fVar4.b(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
        return Unit.f21786a;
    }
}
