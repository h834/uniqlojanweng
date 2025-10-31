package pm;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class s0 extends ms.j implements Function1<qm.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27725a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(l0 l0Var) {
        super(1);
        this.f27725a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(qm.b bVar) {
        List<String> list;
        qm.b it = bVar;
        Intrinsics.checkNotNullParameter(it, "it");
        l0 l0Var = this.f27725a;
        l0Var.G0.s(it.f28554a);
        h1.l lVar = l0Var.H0;
        lVar.clear();
        qm.a aVar = it.f28555b;
        if (aVar != null) {
            list = aVar.a();
        } else {
            list = null;
        }
        if (list == null) {
            list = zr.b0.f39229a;
        }
        lVar.addAll(list);
        if (!lVar.isEmpty()) {
            l0Var.L.c(Boolean.TRUE);
        }
        return Unit.f21786a;
    }
}
