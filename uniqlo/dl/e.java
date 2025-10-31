package dl;

import h1.n;
import h1.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.j;

/* compiled from: MaintenanceModeViewModel.kt */
/* loaded from: classes2.dex */
public final class e extends j implements Function1<zm.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12003a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar) {
        super(1);
        this.f12003a = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(zm.a aVar) {
        boolean z10;
        zm.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        h hVar = this.f12003a;
        hVar.f12011v.s(it.f39054e);
        o<String> oVar = hVar.f12012w;
        String str = it.f39053d;
        oVar.s(str);
        n nVar = hVar.f12014y;
        boolean z11 = true;
        if (it.f39054e.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.s(z10);
        n nVar2 = hVar.f12015z;
        if (str.length() <= 0) {
            z11 = false;
        }
        nVar2.s(z11);
        return Unit.f21786a;
    }
}
