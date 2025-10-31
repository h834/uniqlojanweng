package pm;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class z0 extends ms.j implements Function1<jm.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27739a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(l0 l0Var) {
        super(1);
        this.f27739a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(jm.b bVar) {
        List<qm.g> list;
        gk.x xVar;
        jm.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean z10 = !it.f20431b.isEmpty();
        l0 l0Var = this.f27739a;
        if (z10) {
            l0Var.f27663o0.s(true);
        }
        tr.a<List<qm.g>> aVar = l0Var.M;
        List<jm.a> list2 = it.f20431b;
        if (list2 == null) {
            list = zr.b0.f39229a;
        } else {
            List<jm.a> list3 = list2;
            ArrayList arrayList = new ArrayList(zr.q.i(list3));
            for (jm.a aVar2 : list3) {
                String str = aVar2.f20429k;
                Boolean bool = null;
                uk.c cVar = aVar2.f20423d;
                if (cVar != null) {
                    xVar = cVar.f32669b;
                } else {
                    xVar = null;
                }
                if (cVar != null) {
                    bool = Boolean.valueOf(cVar.f32668a);
                }
                arrayList.add(new qm.g(str, null, null, null, null, null, xVar, null, false, bool, aVar2.f20422c, aVar2.h, gk.l.RECOMMEND));
            }
            list = arrayList;
        }
        aVar.c(list);
        return Unit.f21786a;
    }
}
