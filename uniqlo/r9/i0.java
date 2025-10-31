package r9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SMSAuthViewModel.kt */
/* loaded from: classes.dex */
public final class i0 extends ms.j implements Function1<Exception, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f29536a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(w wVar) {
        super(1);
        this.f29536a = wVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Exception exc) {
        Exception it = exc;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f29536a.O.c(it);
        return Unit.f21786a;
    }
}
