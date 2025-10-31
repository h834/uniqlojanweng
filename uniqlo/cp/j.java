package cp;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: StyleHintFilterGenderList.kt */
/* loaded from: classes2.dex */
public final class j extends ms.j implements Function1<wm.e, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f11210a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(1);
        this.f11210a = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(wm.e eVar) {
        boolean z10;
        wm.e eVar2 = eVar;
        k kVar = this.f11210a;
        kVar.f11212e.F();
        gp.e<gp.h> eVar3 = kVar.f11212e;
        List<wm.g> list = eVar2.f34813a.f34804a;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (wm.g gVar : list) {
            if (eVar2.f34814b.f34821a == gVar) {
                z10 = true;
            } else {
                z10 = false;
            }
            arrayList.add(new i(gVar, kVar.f11211d, z10));
        }
        eVar3.E(arrayList);
        return Unit.f21786a;
    }
}
