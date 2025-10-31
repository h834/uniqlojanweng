package fo;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class x0 extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14384a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(t0 t0Var) {
        super(0);
        this.f14384a = t0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.f14384a.f0().onBackPressed();
        return Unit.f21786a;
    }
}
