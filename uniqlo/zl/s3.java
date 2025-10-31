package zl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecentlyViewedProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class s3 extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t3 f38921a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(t3 t3Var) {
        super(1);
        this.f38921a = t3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        int i10;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        t3 t3Var = this.f38921a;
        h1.o<String> oVar = t3Var.f38935p1;
        String str = it.f1260c;
        if (str == null) {
            str = "";
        }
        oVar.s(str);
        Integer num = it.f1259b;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        t3Var.I0.s(i10);
        t3Var.X(it);
        return Unit.f21786a;
    }
}
