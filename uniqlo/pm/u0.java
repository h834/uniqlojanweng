package pm;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class u0 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27730a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(l0 l0Var) {
        super(1);
        this.f27730a = l0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        Boolean neverShowAgain = bool;
        Intrinsics.checkNotNullParameter(neverShowAgain, "neverShowAgain");
        this.f27730a.g0 = neverShowAgain.booleanValue();
        return Unit.f21786a;
    }
}
