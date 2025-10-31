package in;

import in.l;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class s extends ms.j implements Function1<Pair<? extends gk.n, ? extends Integer>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f17140a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(l lVar) {
        super(1);
        this.f17140a = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Pair<? extends gk.n, ? extends Integer> pair) {
        Pair<? extends gk.n, ? extends Integer> it = pair;
        Intrinsics.checkNotNullParameter(it, "it");
        vt.a.f33658a.a(a2.p.i("networkError : ", it.f21784a), new Object[0]);
        gk.n nVar = (gk.n) it.f21784a;
        Integer num = (Integer) it.f21785b;
        l.a aVar = l.f17127l0;
        androidx.appcompat.app.b s02 = this.f17140a.s0(nVar, num);
        if (s02 != null) {
            s02.show();
        }
        return Unit.f21786a;
    }
}
