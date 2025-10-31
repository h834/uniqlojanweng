package rk;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class w extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u0 f29881a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(u0 u0Var) {
        super(0);
        this.f29881a = u0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        cr.g d5;
        u0 u0Var = this.f29881a;
        u0Var.K = false;
        d5 = or.c.d(u0Var.f29849y.K(), or.c.f26909b, new x(u0Var));
        or.a.a(d5, u0Var.f29715i);
        return Unit.f21786a;
    }
}
