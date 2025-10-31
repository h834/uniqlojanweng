package s9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class v extends ms.j implements Function1<y9.g, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30629a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(k kVar) {
        super(1);
        this.f30629a = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(y9.g gVar) {
        y9.g it = gVar;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f30629a.X.c(y9.g.f36739a);
        return Unit.f21786a;
    }
}
