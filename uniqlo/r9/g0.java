package r9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class g0 extends ms.j implements Function1<Exception, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29527a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(w wVar) {
        super(1);
        this.f29527a = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Exception exc) {
        Exception it = exc;
        Intrinsics.checkNotNullParameter(it, "it");
        w wVar = this.f29527a;
        wVar.D = true;
        wVar.T.c(y9.g.f36739a);
        return Unit.f21786a;
    }
}
