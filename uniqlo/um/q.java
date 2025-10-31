package um;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreSelectionViewModel.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<Pair<? extends Double, ? extends Double>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f32744a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(z zVar) {
        super(1);
        this.f32744a = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Double, ? extends Double> pair) {
        Pair<? extends Double, ? extends Double> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        z zVar = this.f32744a;
        zVar.Q = it;
        zVar.A(false);
        return Unit.f21786a;
    }
}
