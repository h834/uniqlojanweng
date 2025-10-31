package mk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class o extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23273a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(v vVar) {
        super(1);
        this.f23273a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        d9.h mVar;
        Boolean it = bool;
        Intrinsics.checkNotNullParameter(it, "it");
        v vVar = this.f23273a;
        vVar.Q.s(it.booleanValue());
        if (!it.booleanValue()) {
            mVar = new d9.l();
        } else {
            mVar = new d9.m();
        }
        vVar.O.c(mVar);
        return Unit.f21786a;
    }
}
