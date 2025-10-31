package mk;

import gk.o;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.i0;

/* compiled from: FavoriteProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class t extends ms.j implements Function1<gk.n, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f23278a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(v vVar) {
        super(1);
        this.f23278a = vVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(gk.n nVar) {
        Integer num;
        gk.n it = nVar;
        Intrinsics.checkNotNullParameter(it, "it");
        v vVar = this.f23278a;
        vVar.A = true;
        vVar.Q.s(false);
        o.a aVar = it.h;
        if (aVar != null) {
            num = Integer.valueOf(aVar.getValue());
        } else {
            num = null;
        }
        vVar.O.c(new d9.k(num));
        if (it.h == o.a.OFFLINE) {
            ArrayList<nk.b> arrayList = vVar.D;
            i0.a(arrayList, nk.d.a(arrayList));
            vVar.G.c(arrayList);
            h1.q qVar = vVar.P;
            if (qVar.f15072b == -1) {
                int size = arrayList.size();
                if (size > 999) {
                    size = 999;
                }
                qVar.s(size);
            }
        }
        return Unit.f21786a;
    }
}
