package xk;

import ag.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import xl.g0;
import xl.p;
import xl.v0;
import zr.q;
import zr.z;

/* compiled from: ItemRecommendationViewModel.kt */
/* loaded from: classes2.dex */
public final class i extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f35792a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(1);
        this.f35792a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(am.f fVar) {
        int i10;
        String str;
        String str2;
        List<String> list;
        String str3;
        String str4;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        j jVar = this.f35792a;
        jVar.getClass();
        Integer num = it.f1259b;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        ArrayList b9 = it.b();
        ArrayList arrayList = new ArrayList(q.i(b9));
        Iterator it2 = b9.iterator();
        while (it2.hasNext()) {
            am.c cVar = (am.c) it2.next();
            String str5 = cVar.f1209a;
            String str6 = cVar.f1213e;
            String str7 = cVar.f1212d;
            String str8 = cVar.f1214f;
            List<g0> list2 = cVar.f1220m;
            boolean z10 = cVar.f1224q;
            List<String> list3 = cVar.f1216i;
            String str9 = cVar.f1215g;
            String str10 = cVar.f1219l;
            String str11 = cVar.h;
            Iterator it3 = it2;
            String str12 = cVar.f1225r;
            j jVar2 = jVar;
            Float f10 = cVar.f1226s;
            int i11 = i10;
            String str13 = cVar.f1227t;
            am.f fVar2 = it;
            List<am.i> list4 = cVar.f1221n;
            ArrayList arrayList2 = arrayList;
            String str14 = cVar.f1217j;
            Float f11 = cVar.f1222o;
            Integer num2 = cVar.f1223p;
            if (list4 != null) {
                str = str10;
                int size = list4.size();
                str2 = str9;
                if (size != 0 && size != 1) {
                    list = list3;
                    str4 = x.h(((am.i) z.t(list4)).f1270b, "-", ((am.i) z.A(list4)).f1270b);
                } else {
                    list = list3;
                    am.i iVar = (am.i) z.v(list4);
                    if (iVar != null) {
                        str4 = iVar.f1270b;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                }
                if (str4 != null) {
                    str3 = str4;
                    Boolean valueOf = Boolean.valueOf(cVar.f1211c);
                    List<String> list5 = list;
                    Boolean valueOf2 = Boolean.valueOf(z10);
                    arrayList2.add(new p(str5, str6, str7, Float.valueOf(cVar.f1210b), str8, list2, valueOf, valueOf2, list5, str2, str, str11, f10, str13, str12, f11, num2, list4, str3, str14));
                    it2 = it3;
                    arrayList = arrayList2;
                    jVar = jVar2;
                    i10 = i11;
                    it = fVar2;
                }
            } else {
                str = str10;
                str2 = str9;
                list = list3;
            }
            str3 = "";
            Boolean valueOf3 = Boolean.valueOf(cVar.f1211c);
            List<String> list52 = list;
            Boolean valueOf22 = Boolean.valueOf(z10);
            arrayList2.add(new p(str5, str6, str7, Float.valueOf(cVar.f1210b), str8, list2, valueOf3, valueOf22, list52, str2, str, str11, f10, str13, str12, f11, num2, list4, str3, str14));
            it2 = it3;
            arrayList = arrayList2;
            jVar = jVar2;
            i10 = i11;
            it = fVar2;
        }
        am.f fVar3 = it;
        v0 v0Var = new v0(i10, fVar3.f1260c, z.O(arrayList));
        jVar.f35802z.c(v0Var);
        return Unit.f21786a;
    }
}
