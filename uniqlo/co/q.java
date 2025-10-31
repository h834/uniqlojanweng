package co;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeFragment.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f7647a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(n nVar) {
        super(0);
        this.f7647a = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        tl.j jVar = this.f7647a.f7606m0;
        if (jVar != null) {
            jVar.z();
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
