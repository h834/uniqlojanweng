package vm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.d1;

/* compiled from: StylingListViewModel.kt */
/* loaded from: classes2.dex */
public final class u extends ms.j implements Function1<d1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f33560a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar) {
        super(1);
        this.f33560a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(d1 d1Var) {
        d1 it = d1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f33560a.f33563r.c(it);
        return Unit.f21786a;
    }
}
