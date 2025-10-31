package jk;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListViewModel.kt */
/* loaded from: classes2.dex */
public final class v extends ms.j implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f20381a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar) {
        super(1);
        this.f20381a = wVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends Boolean, ? extends Boolean> pair) {
        boolean z10;
        Pair<? extends Boolean, ? extends Boolean> pair2 = pair;
        Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
        boolean booleanValue = ((Boolean) pair2.f21784a).booleanValue();
        boolean booleanValue2 = ((Boolean) pair2.f21785b).booleanValue();
        w wVar = this.f20381a;
        wVar.A.s(booleanValue);
        boolean z11 = false;
        if (booleanValue2 && booleanValue) {
            z10 = false;
        } else {
            z10 = true;
        }
        tr.a<Boolean> aVar = wVar.f20387v;
        if (Intrinsics.a(aVar.F(), Boolean.TRUE) && z10) {
            aVar.c(Boolean.FALSE);
        } else {
            aVar.c(Boolean.valueOf(z10));
            if (booleanValue2 && booleanValue) {
                z11 = true;
            }
            wVar.u.c(Boolean.valueOf(z11));
        }
        return Unit.f21786a;
    }
}
