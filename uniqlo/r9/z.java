package r9;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class z extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29593a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(w wVar) {
        super(0);
        this.f29593a = wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        w wVar = this.f29593a;
        h9.q qVar = wVar.f29580p;
        dr.o k10 = qVar.A(true).c(qVar.y(n9.j.ENABLE)).g(b0.f29494a).k(vq.b.a());
        cr.f fVar = new cr.f(new o7.b(wVar, 4));
        k10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        xq.a aVar = wVar.f14664d;
        or.a.a(fVar, aVar);
        dr.p l10 = wVar.f29580p.G(true).k(vq.b.a()).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        or.a.a(or.c.j(l10, null, new a0(wVar), 1), aVar);
        return Unit.f21786a;
    }
}
