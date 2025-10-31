package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendationProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class w3 extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x3 f38990a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(x3 x3Var) {
        super(1);
        this.f38990a = x3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        int i10;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        x3 x3Var = this.f38990a;
        h1.o<String> oVar = x3Var.f39006p1;
        if (oVar.f15070b == null) {
            String str = it.f1260c;
            if (str == null) {
                str = "";
            }
            oVar.s(str);
        }
        Integer num = it.f1259b;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        x3Var.I0.s(i10);
        x3Var.X(it);
        return Unit.f21786a;
    }
}
