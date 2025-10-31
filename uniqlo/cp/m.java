package cp;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StyleHintFilterModelHeightList.kt */
/* loaded from: classes2.dex */
public final class m extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f11217a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(1);
        this.f11217a = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        wm.e eVar2 = eVar;
        n nVar = this.f11217a;
        nVar.f11219e.F();
        gp.e<gp.h> eVar3 = nVar.f11219e;
        List<wm.h> list = eVar2.f34813a.f34805b;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (wm.h hVar : list) {
            arrayList.add(new l(hVar, nVar.f11218d, Intrinsics.a(eVar2.f34814b.f34822b, hVar)));
        }
        eVar3.E(arrayList);
        return Unit.f21786a;
    }
}
