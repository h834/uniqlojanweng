package co;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreModeFragment.kt */
/* loaded from: classes2.dex */
public final class p extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f7645a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7646b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(n nVar, String str) {
        super(0);
        this.f7645a = nVar;
        this.f7646b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        tl.j jVar = this.f7645a.f7606m0;
        if (jVar != null) {
            String paymentCode = this.f7646b;
            Intrinsics.checkNotNullParameter(paymentCode, "paymentCode");
            xq.b m4 = jVar.u.w(paymentCode, true).l().m();
            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
            or.a.a(m4, jVar.f29715i);
            jVar.updateStatus();
            return Unit.f21786a;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
