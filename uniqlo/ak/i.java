package ak;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CategoryViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<Pair<? extends ek.m, ? extends Integer>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1170a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(d dVar) {
        super(1);
        this.f1170a = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends ek.m, ? extends Integer> pair) {
        Pair<? extends ek.m, ? extends Integer> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        ek.m mVar = (ek.m) it.f21784a;
        if (mVar != null) {
            this.f1170a.E.c(new Pair<>(mVar, it.f21785b));
        }
        return Unit.f21786a;
    }
}
