package r9;

import h9.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class f0 extends ms.j implements Function1<y9.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29524a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(w wVar) {
        super(1);
        this.f29524a = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(y9.g gVar) {
        y9.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        w wVar = this.f29524a;
        h9.q qVar = wVar.f29580p;
        dr.s o10 = new dr.r(w7.s.a(qVar.f15692b.b(new k9.v(qVar.i())), qVar.f15691a, true, new p0(qVar)), new x(wVar)).o(sr.a.f31337c);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        or.a.a(or.c.f(o10, new y(wVar), new z(wVar)), wVar.f14664d);
        return Unit.f21786a;
    }
}
