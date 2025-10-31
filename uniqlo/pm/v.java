package pm;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StoreListFilterViewModel.kt */
/* loaded from: classes2.dex */
public final class v extends ms.j implements Function1<qm.d, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f27731a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(s sVar) {
        super(1);
        this.f27731a = sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(qm.d dVar) {
        ArrayList<qm.e> arrayList;
        Iterable iterable;
        boolean z10;
        qm.d it = dVar;
        Intrinsics.checkNotNullParameter(it, "it");
        List b9 = zr.o.b(gk.y.f14869d);
        List<qm.e> list = it.f28559b;
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (((qm.e) obj).f28561b != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        s sVar = this.f27731a;
        sVar.getClass();
        if (arrayList == null) {
            iterable = zr.b0.f39229a;
        } else {
            ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
            for (qm.e eVar : arrayList) {
                int i10 = eVar.f28560a;
                String str = eVar.f28561b;
                if (str == null) {
                    str = "";
                }
                arrayList2.add(new gk.y(str, i10, null));
            }
            iterable = arrayList2;
        }
        sVar.f27718t.c(zr.z.D(iterable, b9));
        return Unit.f21786a;
    }
}
