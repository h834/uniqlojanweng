package qo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28712a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a aVar) {
        super(1);
        this.f28712a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        zl.m1 m1Var = this.f28712a.C0;
        if (m1Var != null) {
            Intrinsics.c(num2);
            m1Var.T0.s(num2.intValue());
            return Unit.f21786a;
        }
        Intrinsics.k("productListViewModel");
        throw null;
    }
}
