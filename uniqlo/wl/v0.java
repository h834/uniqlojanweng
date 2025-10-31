package wl;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v8.a;

/* compiled from: ProductUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class v0 extends ms.j implements Function1<xl.r, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f34795a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(e0 e0Var) {
        super(1);
        this.f34795a = e0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(xl.r rVar) {
        xl.r it = rVar;
        Intrinsics.checkNotNullParameter(it, "it");
        List<xl.s> nextProductModels = it.f36052a;
        e0 e0Var = this.f34795a;
        e0Var.getClass();
        Intrinsics.checkNotNullParameter(nextProductModels, "nextProductModels");
        if (!nextProductModels.isEmpty()) {
            String str = "";
            String str2 = "";
            for (xl.s sVar : nextProductModels) {
                for (String str3 : sVar.f36070b) {
                    str = a0.a.n(a0.a.o(str), sVar.f36069a, ",");
                }
                str2 = ag.x.h(str2, zr.z.z(sVar.f36070b, ",", null, null, m0.f34747a, 30), ",");
            }
            v8.a<am.f, jm.c, jm.b, qm.f> aVar = e0Var.f34410n;
            String str4 = e0Var.C;
            if (str4 != null) {
                xq.b m4 = a.C0472a.a(aVar, "key_next_model_product-".concat(str4), 1, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, kotlin.text.u.W(str), kotlin.text.u.W(str2), e0Var.f34416t.e(), 20971512).o(e0Var.f14800a).l().m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, e0Var.f14805f);
            } else {
                Intrinsics.k("productId");
                throw null;
            }
        }
        return Unit.f21786a;
    }
}
