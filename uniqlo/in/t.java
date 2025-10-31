package in;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationSettingFragment.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<List<? extends uj.f>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gp.l f17141a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ uj.i f17142b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(gp.l lVar, uj.i iVar) {
        super(1);
        this.f17141a = lVar;
        this.f17142b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends uj.f> list) {
        List<? extends uj.f> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator<T> it2 = it.iterator();
        while (it2.hasNext()) {
            this.f17141a.q(new u(this.f17142b, (uj.f) it2.next()));
        }
        return Unit.f21786a;
    }
}
