package dm;

import gk.o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: ProductSearchUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class l extends ms.j implements Function0<Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f12053a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h hVar) {
        super(0);
        this.f12053a = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        Boolean bool = Boolean.TRUE;
        h hVar = this.f12053a;
        hVar.F5(hVar.f12024g.J(bool, true), o.c.RETRY, new l(hVar));
        return Unit.f21786a;
    }
}
