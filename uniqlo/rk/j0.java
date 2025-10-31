package rk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class j0 extends ms.j implements Function1<sk.v, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29776a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(u0 u0Var) {
        super(1);
        this.f29776a = u0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(sk.v vVar) {
        sk.v homeBusinessModel = vVar;
        Intrinsics.checkNotNullParameter(homeBusinessModel, "homeBusinessModel");
        this.f29776a.f29833c0.c(homeBusinessModel.f31102a);
        return Unit.f21786a;
    }
}
