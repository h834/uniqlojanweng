package hn;

import an.i1;
import android.view.View;
import gk.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;

/* compiled from: AccountSettingFragment.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function1<n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16067a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(e eVar) {
        super(1);
        this.f16067a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(n nVar) {
        n it = nVar;
        Intrinsics.checkNotNullParameter(it, "it");
        e eVar = this.f16067a;
        View i02 = eVar.i0();
        Intrinsics.checkNotNullExpressionValue(i02, "requireView(...)");
        sj.f v02 = eVar.v0();
        i1 i1Var = eVar.f16049f0;
        if (i1Var != null) {
            o.i(eVar, it, i02, v02, i1Var, 0, false, 48);
            return Unit.f21786a;
        }
        Intrinsics.k("networkStateObserver");
        throw null;
    }
}
