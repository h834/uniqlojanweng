package ko;

import an.i1;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ij.qn;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentlyViewedListTabFragment.kt */
/* loaded from: classes2.dex */
public final class m0 extends ms.j implements Function1<List<? extends gk.n>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f21686a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(o0 o0Var) {
        super(1);
        this.f21686a = o0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends gk.n> list) {
        Integer num;
        List<? extends gk.n> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        ts.h<Object>[] hVarArr = o0.f21693w0;
        o0 o0Var = this.f21686a;
        o0Var.getClass();
        gk.n nVar = (gk.n) zr.z.v(it);
        if (nVar != null) {
            num = nVar.f14836b;
        } else {
            num = null;
        }
        if (num != null) {
            CoordinatorLayout snackbarContainer = ((qn) o0Var.f21695t0.a(o0Var, o0.f21693w0[0])).C;
            Intrinsics.checkNotNullExpressionValue(snackbarContainer, "snackbarContainer");
            i1 i1Var = o0Var.f21694s0;
            if (i1Var != null) {
                lj.o.h(o0Var, nVar, snackbarContainer, i1Var, new n0(o0Var), null, 0, 240);
            } else {
                Intrinsics.k("networkStateObserver");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
