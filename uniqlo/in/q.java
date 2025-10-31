package in;

import in.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<gk.n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f17138a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(l lVar) {
        super(1);
        this.f17138a = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(gk.n nVar) {
        gk.n error = nVar;
        Intrinsics.checkNotNullParameter(error, "error");
        vt.a.f33658a.a("networkError : " + error, new Object[0]);
        l.a aVar = l.f17127l0;
        androidx.appcompat.app.b s02 = this.f17138a.s0(error, null);
        if (s02 != null) {
            s02.show();
        }
        return Unit.f21786a;
    }
}
