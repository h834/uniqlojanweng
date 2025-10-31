package qj;

import an.i1;
import android.view.View;
import gk.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.j;
import pj.g;
import qj.a;

/* compiled from: WithdrawalFragment.kt */
/* loaded from: classes2.dex */
public final class d extends j implements Function1<n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28504a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(a aVar) {
        super(1);
        this.f28504a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(n nVar) {
        n it = nVar;
        Intrinsics.checkNotNullParameter(it, "it");
        a.C0387a c0387a = a.f28493n0;
        a aVar = this.f28504a;
        View view = aVar.s0().f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        g gVar = aVar.f28498j0;
        if (gVar != null) {
            i1 i1Var = aVar.f28497i0;
            if (i1Var != null) {
                o.i(aVar, it, view, gVar, i1Var, 0, false, 48);
                return Unit.f21786a;
            }
            Intrinsics.k("networkStateObserver");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
