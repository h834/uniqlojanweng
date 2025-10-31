package ok;

import a2.p;
import gk.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.i0;
import zr.q;

/* compiled from: FavoriteActionMenuViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<List<? extends nk.c>, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f25880a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(d dVar) {
        super(1);
        this.f25880a = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends nk.c> list) {
        String str;
        String str2;
        List<? extends nk.c> it = list;
        Intrinsics.checkNotNullParameter(it, "it");
        d dVar = this.f25880a;
        ArrayList<j> arrayList = dVar.f25873t;
        List<? extends nk.c> list2 = it;
        ArrayList arrayList2 = new ArrayList(q.i(list2));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            nk.c cVar = (nk.c) it2.next();
            Map<String, String> map = cVar.f24504v;
            String str3 = cVar.f24495l;
            String str4 = map.get(str3);
            if (str4 == null) {
                str = "";
            } else {
                str = str4;
            }
            StringBuilder m4 = p.m(str3, " ");
            m4.append(cVar.f24496m);
            String sb2 = m4.toString();
            String str5 = cVar.f24501r;
            String str6 = cVar.f24499p;
            Iterator it3 = it2;
            k kVar = new k(cVar.f24487c, cVar.f24494k, cVar.f24498o, cVar.f24502s, cVar.f24489e, false, cVar.f24485a);
            String str7 = cVar.E;
            if (str7 == null) {
                str2 = "";
            } else {
                str2 = str7;
            }
            arrayList2.add(new j(str, sb2, str6, str5, str2, kVar, cVar.B));
            it2 = it3;
        }
        i0.a(arrayList, arrayList2);
        dVar.u.c(dVar.f25873t);
        return Unit.f21786a;
    }
}
