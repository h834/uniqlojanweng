package hn;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountSettingFragment.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16062a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar) {
        super(1);
        this.f16062a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        e eVar = this.f16062a;
        hj.j jVar = eVar.f16052j0;
        if (jVar != null) {
            hj.j.j(jVar, "/app/membership/login_newregistration", eVar.getClass().getName(), null, null, null, null, "membership", null, 188);
            eVar.u0().m(eVar, 11);
            return Unit.f21786a;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }
}
