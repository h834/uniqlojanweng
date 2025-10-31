package jk;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListViewModel.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<Pair<? extends Boolean, ? extends c>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f20379a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar) {
        super(1);
        this.f20379a = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Boolean, ? extends c> pair) {
        Pair<? extends Boolean, ? extends c> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        boolean booleanValue = ((Boolean) pair2.f21784a).booleanValue();
        c cVar = (c) pair2.f21785b;
        w wVar = this.f20379a;
        wVar.D.s(booleanValue);
        tr.a<c> aVar = wVar.f20388w;
        c F = aVar.F();
        if (F != null) {
            w.x(cVar.f20336a, F.f20336a);
            w.x(cVar.f20337b, F.f20337b);
            w.x(cVar.f20338c, F.f20338c);
        }
        aVar.c(cVar);
        return Unit.f21786a;
    }
}
