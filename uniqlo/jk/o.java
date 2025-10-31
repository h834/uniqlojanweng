package jk;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CouponListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class o extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f20365a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(j jVar) {
        super(1);
        this.f20365a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        Boolean it = bool;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            j jVar = this.f20365a;
            gk.a.G5(jVar, jVar.f20351k.T(System.currentTimeMillis()), null, 3);
        }
        return Unit.f21786a;
    }
}
