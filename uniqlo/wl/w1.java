package wl;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import wl.b0;

/* compiled from: ProductViewModel.kt */
/* loaded from: classes2.dex */
public final class w1 extends ms.j implements Function1<hl.d, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f34797a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(i1 i1Var) {
        super(1);
        this.f34797a = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(hl.d dVar) {
        Unit unit;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        hl.d pdpCmsBusinessModel = dVar;
        Intrinsics.checkNotNullParameter(pdpCmsBusinessModel, "pdpCmsBusinessModel");
        i1 i1Var = this.f34797a;
        i1Var.getClass();
        List<hl.e> list = pdpCmsBusinessModel.f15969a;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        for (hl.e eVar : list) {
            String str6 = eVar.f15971b;
            boolean a10 = Intrinsics.a(str6, "Ticker");
            androidx.datastore.preferences.protobuf.m mVar = eVar.f15970a;
            if (a10) {
                Intrinsics.d(mVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.member.businessmodel.PdpTickerData");
                hl.g gVar = (hl.g) mVar;
                String str7 = "";
                String str8 = gVar.f15986a;
                if (str8 == null) {
                    str8 = "";
                }
                String str9 = gVar.f15987b;
                if (str9 != null) {
                    str7 = str9;
                }
                hl.h hVar = new hl.h(str8, str7, eVar.f15972c, eVar.f15973d);
                if (i1Var.L.X0()) {
                    i1Var.D4.s(Boolean.TRUE);
                    i1Var.I4 = hVar;
                    i1Var.F4.s(hVar.f15989b);
                    i1Var.E4.s(Boolean.valueOf(lj.o0.f(hVar.f15988a)));
                }
                unit = Unit.f21786a;
            } else if (Intrinsics.a(str6, "Certona")) {
                Intrinsics.d(mVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.member.businessmodel.PdpRecommendedItems");
                hl.f fVar = (hl.f) mVar;
                i1Var.M4.add(fVar);
                String str10 = fVar.f15976c;
                if (str10 != null) {
                    if (Intrinsics.a(str10, yk.b.PRODUCT_DETAIL_PAGE.getPageType()) && (str = fVar.f15979f) != null) {
                        boolean a11 = Intrinsics.a(str, "association_purchase");
                        String str11 = fVar.f15974a;
                        if (a11) {
                            Boolean bool = fVar.f15981i;
                            Boolean bool2 = fVar.f15985m;
                            if (str11 == null) {
                                str5 = "Frequently Bought Together";
                            } else {
                                str5 = str11;
                            }
                            i1Var.K4 = new sk.u1(bool, bool2, fVar.f15984l, str, str5);
                        } else {
                            Boolean bool3 = fVar.f15981i;
                            Boolean bool4 = fVar.f15985m;
                            if (str11 == null) {
                                str2 = "Frequently Bought Together";
                            } else {
                                str2 = str11;
                            }
                            i1Var.L4 = new sk.u1(bool3, bool4, fVar.f15984l, str, str2);
                        }
                        if (Intrinsics.a(i1Var.f34567j3, "ProductRecommendation")) {
                            str3 = "product_r";
                        } else {
                            str3 = "product";
                        }
                        String str12 = str3;
                        String g0 = i1Var.g0();
                        Boolean bool5 = fVar.f15981i;
                        if (Intrinsics.a(str, "association_purchase")) {
                            str4 = "screen_pdp_frequently_bought_together";
                        } else {
                            str4 = "screen_pdp_people_also_viewed";
                        }
                        i1Var.f34636y.G2(new b0.a(str12, str, g0, 10, bool5, str4, i1Var.w1(), fVar.f15985m, fVar.f15984l));
                    }
                    unit = Unit.f21786a;
                } else {
                    unit = null;
                }
            } else {
                unit = Unit.f21786a;
            }
            arrayList.add(unit);
        }
        return Unit.f21786a;
    }
}
