package pm;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import om.a;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class x0 extends ms.j implements Function1<jm.c, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l0 f27736a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(l0 l0Var) {
        super(1);
        this.f27736a = l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fa  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(jm.c cVar) {
        List<qm.g> list;
        boolean z10;
        String str;
        gk.m mVar;
        boolean z11;
        boolean z12;
        jm.c it = cVar;
        Intrinsics.checkNotNullParameter(it, "it");
        l0 l0Var = this.f27736a;
        tr.a<List<qm.g>> aVar = l0Var.K;
        List<jm.d> list2 = it.f20433b;
        if (list2 == null) {
            list = zr.b0.f39229a;
        } else {
            Pair<Double, Double> pair = l0Var.Q;
            if (pair != null) {
                pair.f21784a.doubleValue();
                pair.f21785b.doubleValue();
            }
            List<jm.d> list3 = list2;
            ArrayList arrayList = new ArrayList(zr.q.i(list3));
            for (Iterator it2 = list3.iterator(); it2.hasNext(); it2 = it2) {
                jm.d dVar = (jm.d) it2.next();
                String str2 = dVar.f20448o;
                gk.b0 b0Var = dVar.f20441g;
                List<gk.q> list4 = dVar.f20437c;
                a.C0347a c0347a = om.a.Companion;
                int i10 = l0Var.f27672t.get(7);
                c0347a.getClass();
                om.a aVar2 = om.a.SUN;
                if (i10 != aVar2.getRawValue()) {
                    aVar2 = om.a.MON;
                    if (i10 != aVar2.getRawValue()) {
                        aVar2 = om.a.TUE;
                        if (i10 != aVar2.getRawValue()) {
                            aVar2 = om.a.WED;
                            if (i10 != aVar2.getRawValue()) {
                                aVar2 = om.a.THU;
                                if (i10 != aVar2.getRawValue()) {
                                    aVar2 = om.a.FRI;
                                    if (i10 != aVar2.getRawValue()) {
                                        aVar2 = om.a.SAT;
                                        if (i10 != aVar2.getRawValue()) {
                                            aVar2 = om.a.HOL;
                                            if (i10 != aVar2.getRawValue()) {
                                                aVar2 = null;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Map<om.a, String> map = dVar.f20442i;
                String str3 = map.get(aVar2);
                if (str3 != null && str3.length() != 0) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    Map<om.a, String> map2 = dVar.f20443j;
                    String str4 = map2.get(aVar2);
                    if (str4 != null && str4.length() != 0) {
                        z12 = false;
                    } else {
                        z12 = true;
                    }
                    if (!z12) {
                        str = ((Object) map.get(aVar2)) + " - " + ((Object) map2.get(aVar2));
                        String str5 = dVar.h;
                        if (!l0Var.f27677w.E()) {
                            mVar = gk.m.KM;
                        } else {
                            mVar = gk.m.MILE;
                        }
                        int format = mVar.getFormat();
                        gk.x xVar = dVar.f20444k;
                        if (!l0Var.f27662n0.f15069b && l0Var.Q != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        arrayList.add(new qm.g(str2, b0Var, list4, str, str5, Integer.valueOf(format), xVar, null, z11, Boolean.valueOf(dVar.f20445l), dVar.f20438d, null));
                    }
                }
                str = null;
                String str52 = dVar.h;
                if (!l0Var.f27677w.E()) {
                }
                int format2 = mVar.getFormat();
                gk.x xVar2 = dVar.f20444k;
                if (!l0Var.f27662n0.f15069b) {
                }
                z11 = false;
                arrayList.add(new qm.g(str2, b0Var, list4, str, str52, Integer.valueOf(format2), xVar2, null, z11, Boolean.valueOf(dVar.f20445l), dVar.f20438d, null));
            }
            list = arrayList;
        }
        aVar.c(list);
        return Unit.f21786a;
    }
}
