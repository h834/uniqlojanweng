package cp;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: StyleHintFilterColorList.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f11203a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar) {
        super(1);
        this.f11203a = hVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        wm.e eVar2 = eVar;
        h hVar = this.f11203a;
        hVar.f11205e.F();
        gp.e<gp.h> eVar3 = hVar.f11205e;
        List<wm.d> list = eVar2.f34813a.f34806c;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (wm.d dVar : list) {
            arrayList.add(new f(dVar, hVar.f11204d, eVar2.f34814b.f34823c.contains(dVar)));
        }
        eVar3.E(arrayList);
        return Unit.f21786a;
    }
}
