package zl;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class n1 extends ms.j implements Function1<am.b, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f38836a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(m1 m1Var) {
        super(1);
        this.f38836a = m1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.b bVar) {
        b bVar2;
        am.b receiveBannerData = bVar;
        Intrinsics.checkNotNullParameter(receiveBannerData, "receiveBannerData");
        if (!receiveBannerData.f1208a.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (am.a aVar : receiveBannerData.f1208a) {
                arrayList.add(new a(aVar.f1204a, aVar.f1205b, aVar.f1206c, aVar.f1207d));
            }
            bVar2 = new b(arrayList);
        } else {
            bVar2 = b.f38525b;
        }
        this.f38836a.R.c(bVar2);
        return Unit.f21786a;
    }
}
