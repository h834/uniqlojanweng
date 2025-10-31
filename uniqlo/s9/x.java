package s9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaymentCardViewModel.kt */
/* loaded from: classes.dex */
public final class x extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f30631a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(k kVar) {
        super(1);
        this.f30631a = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        Boolean it = bool;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f30631a.A.s(it.booleanValue());
        return Unit.f21786a;
    }
}
