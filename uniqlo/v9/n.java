package v9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CardRegistrationViewModel.kt */
/* loaded from: classes.dex */
public final class n extends ms.j implements Function1<Throwable, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f33246a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(d0 d0Var) {
        super(1);
        this.f33246a = d0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th2) {
        Throwable it = th2;
        Intrinsics.checkNotNullParameter(it, "it");
        d0 d0Var = this.f33246a;
        d0Var.L.s(false);
        d0Var.s(new y9.b(g9.b.w(it), 13));
        return Unit.f21786a;
    }
}
