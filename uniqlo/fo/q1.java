package fo;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductImageFragment.kt */
/* loaded from: classes2.dex */
public final class q1 implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f14209a;

    public q1(o1 o1Var) {
        this.f14209a = o1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        yl.a aVar = this.f14209a.g0;
        if (aVar != null) {
            aVar.f37608p.c(an.o1.f1589a);
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
