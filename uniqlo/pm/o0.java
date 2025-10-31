package pm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class o0 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27703a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(l0 l0Var) {
        super(1);
        this.f27703a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        d9.h mVar;
        Boolean it = bool;
        Intrinsics.checkNotNullParameter(it, "it");
        tr.b<d9.h> bVar = this.f27703a.f27661m0;
        if (!it.booleanValue()) {
            mVar = new d9.l();
        } else {
            mVar = new d9.m();
        }
        bVar.c(mVar);
        return Unit.f21786a;
    }
}
