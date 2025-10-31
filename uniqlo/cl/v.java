package cl;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewWebLoginViewModel.kt */
/* loaded from: classes2.dex */
public final class v extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f7536a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b0 b0Var) {
        super(1);
        this.f7536a = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        o1 it = o1Var;
        Intrinsics.checkNotNullParameter(it, "it");
        b0 b0Var = this.f7536a;
        or.a.a(or.c.f(b0Var.W.f14693a.H(), t.f7534a, new u(b0Var)), b0Var.f29715i);
        return Unit.f21786a;
    }
}
