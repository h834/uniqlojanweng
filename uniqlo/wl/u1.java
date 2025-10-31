package wl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class u1 extends ms.j implements Function1<String, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34794a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(i1 i1Var) {
        super(1);
        this.f34794a = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(String str) {
        String token = str;
        Intrinsics.checkNotNullParameter(token, "token");
        boolean f10 = lj.o0.f(token);
        i1 i1Var = this.f34794a;
        if (f10) {
            f fVar = i1Var.G;
            String str2 = i1Var.f34557h3;
            if (str2 != null) {
                hr.h0 r10 = fVar.z2(str2, token).r(i1Var.R);
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, s1.f34775a, null, new t1(i1Var), 2), i1Var.f29715i);
            } else {
                Intrinsics.k("productId");
                throw null;
            }
        } else {
            i1Var.f34541d4.s(false);
            i1Var.f34531b4.s(true);
            i1Var.f34536c4.s(false);
            i1.G(i1Var);
        }
        return Unit.f21786a;
    }
}
