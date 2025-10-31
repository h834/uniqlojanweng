package hn;

import an.o1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountSettingFragment.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16064a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar) {
        super(1);
        this.f16064a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        e target = this.f16064a;
        fn.a u02 = target.u0();
        Intrinsics.checkNotNullParameter(target, "target");
        wi.a a10 = u02.a();
        if (a10 != null) {
            a.f16032l0.getClass();
            Intrinsics.checkNotNullParameter(target, "target");
            a aVar = new a();
            aVar.n0(12, target);
            a10.n(aVar, a10.f34271d);
        }
        return Unit.f21786a;
    }
}
