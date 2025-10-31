package in;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class n extends ms.j implements Function1<Integer, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f17135a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(l lVar) {
        super(1);
        this.f17135a = lVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        Integer num2 = num;
        vt.a.f33658a.a("notificationSettingSaved : " + num2, new Object[0]);
        this.f17135a.f17132j0.q(num2.intValue() + (-1));
        return Unit.f21786a;
    }
}
