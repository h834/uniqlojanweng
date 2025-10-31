package ol;

import an.i1;
import hr.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ol.a;
import org.jetbrains.annotations.NotNull;
import q8.w;
import zr.z;

/* compiled from: NewOnboardingUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d extends gk.a implements c {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w f26643g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f26643g = commonPreferencesDataManager;
    }

    @Override // ol.c
    @NotNull
    public final e0 d3(@NotNull ArrayList genderList) {
        Intrinsics.checkNotNullParameter(genderList, "genderList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(zr.q.i(genderList));
        Iterator it = genderList.iterator();
        while (it.hasNext()) {
            a.C0344a.c cVar = (a.C0344a.c) it.next();
            a.Companion.getClass();
            ArrayList b9 = a.C0344a.b(cVar);
            ArrayList arrayList3 = new ArrayList(zr.q.i(b9));
            Iterator it2 = b9.iterator();
            while (it2.hasNext()) {
                a.C0344a.b bVar = (a.C0344a.b) it2.next();
                arrayList3.add(new pl.b(bVar.getType(), bVar.getImg(), bVar.getGaLabel()));
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(new Pair(cVar.name(), z.O(arrayList3)));
            }
            arrayList2.add(Unit.f21786a);
        }
        if (arrayList.isEmpty()) {
            a.C0344a c0344a = a.Companion;
            a.C0344a.c cVar2 = a.C0344a.c.WOMEN;
            c0344a.getClass();
            ArrayList b10 = a.C0344a.b(cVar2);
            ArrayList arrayList4 = new ArrayList(zr.q.i(b10));
            Iterator it3 = b10.iterator();
            while (it3.hasNext()) {
                a.C0344a.b bVar2 = (a.C0344a.b) it3.next();
                arrayList4.add(new pl.b(bVar2.getType(), bVar2.getImg(), bVar2.getGaLabel()));
            }
            a.C0344a c0344a2 = a.Companion;
            a.C0344a.c cVar3 = a.C0344a.c.MEN;
            c0344a2.getClass();
            ArrayList b11 = a.C0344a.b(cVar3);
            ArrayList arrayList5 = new ArrayList(zr.q.i(b11));
            Iterator it4 = b11.iterator();
            while (it4.hasNext()) {
                a.C0344a.b bVar3 = (a.C0344a.b) it4.next();
                arrayList5.add(new pl.b(bVar3.getType(), bVar3.getImg(), bVar3.getGaLabel()));
            }
            arrayList.add(new Pair("WOMEN", z.O(arrayList4)));
            arrayList.add(new Pair("MEN", z.O(arrayList5)));
        }
        e0 p10 = wq.j.p(arrayList);
        Intrinsics.checkNotNullExpressionValue(p10, "just(...)");
        return p10;
    }

    @Override // ol.c
    @NotNull
    public final e0 g3(@NotNull ArrayList genderList) {
        List<a.C0344a.EnumC0345a> list;
        Intrinsics.checkNotNullParameter(genderList, "genderList");
        ArrayList arrayList = new ArrayList();
        a.Companion.getClass();
        Intrinsics.checkNotNullParameter(genderList, "genderList");
        ArrayList arrayList2 = new ArrayList();
        int size = genderList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) a.C0344a.a().get(((a.C0344a.c) genderList.get(i10)).name());
            if (bVar != null && (list = bVar.f26641a) != null) {
                arrayList2.addAll(z.O(list));
            }
        }
        ArrayList O = z.O(z.R(arrayList2));
        if (O.contains(a.C0344a.EnumC0345a.LOUNGEWEAR_AND_HOME)) {
            a.C0344a.EnumC0345a enumC0345a = a.C0344a.EnumC0345a.LOUNGEWEAR;
            if (O.contains(enumC0345a)) {
                O.remove(enumC0345a);
            }
        }
        Set<a.C0344a.EnumC0345a> R = z.R(O);
        ArrayList arrayList3 = new ArrayList(zr.q.i(R));
        for (a.C0344a.EnumC0345a enumC0345a2 : R) {
            arrayList3.add(Boolean.valueOf(arrayList.add(new pl.a(enumC0345a2.getGaLabel(), enumC0345a2.getType()))));
        }
        e0 p10 = wq.j.p(arrayList);
        Intrinsics.checkNotNullExpressionValue(p10, "just(...)");
        return p10;
    }

    @Override // ol.c
    @NotNull
    public final e0 j5() {
        a.C0344a.c[] values = a.C0344a.c.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (a.C0344a.c cVar : values) {
            arrayList.add(new pl.c(cVar.getType()));
        }
        e0 p10 = wq.j.p(arrayList);
        Intrinsics.checkNotNullExpressionValue(p10, "just(...)");
        return p10;
    }

    @Override // ol.c
    @NotNull
    public final ir.m l4(boolean z10) {
        List m4;
        List list;
        a.Companion.getClass();
        if (z10) {
            m4 = zr.o.b(a.NOTIFICATION);
        } else {
            m4 = zr.m.m(a.values());
        }
        Intrinsics.checkNotNullParameter(m4, "<set-?>");
        a.allNewOnboardings = m4;
        list = a.allNewOnboardings;
        ir.m f10 = wq.p.f(list);
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // ol.c
    public final void t5(@NotNull String selectedJsonData) {
        Intrinsics.checkNotNullParameter(selectedJsonData, "selectedJsonData");
        xq.b m4 = this.f26643g.G(selectedJsonData).m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // ol.c
    public final void w0() {
        xq.b m4 = this.f26643g.I0().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }
}
