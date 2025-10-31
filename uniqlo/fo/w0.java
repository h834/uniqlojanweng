package fo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class w0 extends ms.j implements Function1<al.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14380a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(t0 t0Var) {
        super(1);
        this.f14380a = t0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(al.b bVar) {
        zk.d dVar = this.f14380a.G0;
        if (dVar != null) {
            dVar.f38514s.s(dVar.f38515t);
            return Unit.f21786a;
        }
        Intrinsics.k("liveStationBannerViewModel");
        throw null;
    }
}
