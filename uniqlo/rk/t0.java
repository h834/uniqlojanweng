package rk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class t0 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29829a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var) {
        super(1);
        this.f29829a = u0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        this.f29829a.f29841m0.s(bool.booleanValue());
        return Unit.f21786a;
    }
}
