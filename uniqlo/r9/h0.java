package r9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class h0 extends ms.j implements Function1<y9.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29529a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(w wVar) {
        super(1);
        this.f29529a = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(y9.g gVar) {
        y9.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        w wVar = this.f29529a;
        wVar.D = true;
        int i10 = wVar.G - 1;
        wVar.G = i10;
        if (i10 > 0) {
            wVar.S.c(y9.g.f36739a);
        } else {
            wVar.G = 3;
            wVar.f29584t.s("");
            wVar.R.c(y9.g.f36739a);
        }
        return Unit.f21786a;
    }
}
