package zl;

import am.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class t1 extends ms.j implements Function1<am.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f38926a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(n nVar) {
        super(1);
        this.f38926a = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.e eVar) {
        am.e it = eVar;
        Intrinsics.checkNotNullParameter(it, "it");
        List<e.a> list = it.f1236d;
        m1 m1Var = this.f38926a;
        m1Var.getClass();
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        m1Var.L = list;
        return Unit.f21786a;
    }
}
