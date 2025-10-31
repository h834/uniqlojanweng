package wo;

import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import pm.l;

/* compiled from: ChangeSkuBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class h extends j implements Function2<List<? extends Object>, pm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<b> f34857a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f34858b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(ArrayList arrayList, i iVar) {
        super(2);
        this.f34857a = arrayList;
        this.f34858b = iVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(List<? extends Object> list, pm.a aVar) {
        p0 b9;
        List<? extends Object> list2 = list;
        pm.a type = aVar;
        Intrinsics.checkNotNullParameter(list2, "list");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!list2.isEmpty()) {
            int i10 = i.D0;
            i iVar = this.f34858b;
            r0.b bVar = iVar.f34859v0;
            if (bVar != null) {
                String name = type.name();
                if (name == null) {
                    b9 = new r0(iVar, bVar).a(pm.e.class);
                } else {
                    b9 = new r0(iVar, bVar).b(pm.e.class, name);
                }
                pm.e viewModel = (pm.e) b9;
                viewModel.getClass();
                Intrinsics.checkNotNullParameter(type, "<set-?>");
                viewModel.f27613f = type;
                lj.g.d(viewModel.f27611d, iVar.y(type.getTitle()));
                l lVar = iVar.f34863z0;
                if (lVar != null) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    lVar.u.put(type, viewModel);
                    or.a.a(or.c.h(viewModel.f27614i, null, null, new pm.g(lVar, type), 3), lVar.f27649t);
                    this.f34857a.add(new b(viewModel));
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
