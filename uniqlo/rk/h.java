package rk;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FlexibleUpdateViewModel.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f29761a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nd.a f29762b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, nd.a aVar) {
        super(1);
        this.f29761a = iVar;
        this.f29762b = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
        Pair<? extends Boolean, ? extends Boolean> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        Boolean bool = (Boolean) pair2.f21784a;
        Boolean bool2 = (Boolean) pair2.f21785b;
        Intrinsics.c(bool);
        if (bool.booleanValue()) {
            Intrinsics.c(bool2);
            if (bool2.booleanValue()) {
                i iVar = this.f29761a;
                iVar.f29767i.c(new sk.r(iVar.f29764d, this.f29762b));
            }
        }
        return Unit.f21786a;
    }
}
