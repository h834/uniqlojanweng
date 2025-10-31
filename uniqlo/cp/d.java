package cp;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: StyleHintFilterClothesSizeList.kt */
/* loaded from: classes2.dex */
public final class d extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f11195a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar) {
        super(1);
        this.f11195a = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        wm.e eVar2 = eVar;
        e eVar3 = this.f11195a;
        eVar3.f11197e.F();
        gp.e<gp.h> eVar4 = eVar3.f11197e;
        List<wm.b> list = eVar2.f34813a.f34807d;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (wm.b bVar : list) {
            arrayList.add(new c(bVar, eVar3.f11196d, eVar2.f34814b.f34824d.contains(bVar)));
        }
        eVar4.E(arrayList);
        return Unit.f21786a;
    }
}
