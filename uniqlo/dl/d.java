package dl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: MaintenanceModeViewModel.kt */
/* loaded from: classes2.dex */
public final class d extends j implements Function1<String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12002a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(h hVar) {
        super(1);
        this.f12002a = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        String it = str;
        Intrinsics.checkNotNullParameter(it, "it");
        h hVar = this.f12002a;
        hVar.u.s(it);
        hVar.f12013x.s(true);
        return Unit.f21786a;
    }
}
