package zo;

import gk.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zo.a;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<List<? extends y>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f39193a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(a aVar) {
        super(1);
        this.f39193a = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends y> list) {
        List<? extends y> list2 = list;
        Intrinsics.c(list2);
        List<? extends y> list3 = list2;
        ArrayList arrayList = new ArrayList(zr.q.i(list3));
        Iterator<T> it = list3.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            a aVar = this.f39193a;
            if (hasNext) {
                y yVar = (y) it.next();
                pm.s sVar = aVar.f39181z0;
                if (sVar != null) {
                    arrayList.add(new s(sVar, yVar));
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                pm.r rVar = pm.r.PREFECTURE;
                a.C0552a c0552a = a.E0;
                aVar.C0(rVar).A(arrayList);
                return Unit.f21786a;
            }
        }
    }
}
