package wl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class t0 extends ms.j implements Function1<Boolean, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34788a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ wm.i f34789b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(e0 e0Var, wm.i iVar) {
        super(1);
        this.f34788a = e0Var;
        this.f34789b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        wq.b d5;
        if (bool.booleanValue()) {
            e0 e0Var = this.f34788a;
            r8.c1<xl.z0, xl.a1, xl.o> c1Var = e0Var.f34411o;
            String str = e0Var.C;
            if (str != null) {
                dr.p l10 = c1Var.a(20, str).l();
                Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
                gk.a.G5(e0Var, l10, null, 3);
                r8.c1<xl.z0, xl.a1, xl.o> c1Var2 = e0Var.f34411o;
                String str2 = e0Var.C;
                if (str2 != null) {
                    wm.i iVar = this.f34789b;
                    String a10 = vm.k.a(iVar.f34821a);
                    wm.h hVar = iVar.f34822b;
                    d5 = c1Var2.d(str2, a10, hVar.f34815a, hVar.f34816b, vm.k.b(hVar.f34819e), 20);
                    dr.p l11 = d5.l();
                    Intrinsics.checkNotNullExpressionValue(l11, "onErrorComplete(...)");
                    gk.a.G5(e0Var, l11, null, 3);
                } else {
                    Intrinsics.k("productId");
                    throw null;
                }
            } else {
                Intrinsics.k("productId");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
