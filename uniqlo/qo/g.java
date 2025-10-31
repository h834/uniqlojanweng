package qo;

import am.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllFiltersFragment.kt */
/* loaded from: classes2.dex */
public final class g extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f28661a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(a aVar) {
        super(1);
        this.f28661a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x018b  */
    /* JADX WARN: Type inference failed for: r15v1, types: [hj.j] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [int] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(an.o1 o1Var) {
        String str;
        String str2;
        int i10;
        int i11;
        ?? r20;
        int i12;
        Integer num;
        int i13 = a.I0;
        a aVar = this.f28661a;
        zl.m1 H0 = aVar.H0();
        boolean a12 = H0.f38787w.a1();
        Integer num2 = null;
        h1.o<e.c> oVar = H0.A;
        if (a12 && !aVar.F0()) {
            dm.y yVar = aVar.B0;
            if (yVar != null) {
                H0.f38793z.s(yVar.S);
                dm.y yVar2 = aVar.B0;
                if (yVar2 != null) {
                    oVar.s(yVar2.T);
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
        }
        dm.y yVar3 = aVar.B0;
        if (yVar3 != null) {
            H0.U0.s(yVar3.Y);
            dm.y yVar4 = aVar.B0;
            if (yVar4 != null) {
                ArrayList arrayList = yVar4.V;
                h1.o<List<e.a>> oVar2 = H0.B;
                oVar2.s(arrayList);
                Boolean bool = Boolean.TRUE;
                H0.P0.s(bool);
                H0.S0.s(bool);
                H0.R0.s(bool);
                H0.Q0.s(bool);
                dm.y yVar5 = aVar.B0;
                if (yVar5 != null) {
                    ArrayList arrayList2 = yVar5.U;
                    h1.o<List<e.f>> oVar3 = H0.C;
                    oVar3.s(arrayList2);
                    dm.y yVar6 = aVar.B0;
                    if (yVar6 != null) {
                        ArrayList arrayList3 = yVar6.X;
                        h1.o<List<e.d>> oVar4 = H0.D;
                        oVar4.s(arrayList3);
                        boolean F0 = aVar.F0();
                        h1.o<List<e.b>> oVar5 = H0.H;
                        if (!F0) {
                            dm.y yVar7 = aVar.B0;
                            if (yVar7 != null) {
                                oVar5.s(yVar7.W);
                            } else {
                                Intrinsics.k("searchFilterViewModel");
                                throw null;
                            }
                        }
                        boolean G0 = aVar.G0();
                        h1.o<e.h> oVar6 = H0.G;
                        h1.o<e.h> oVar7 = H0.F;
                        h1.o<e.h> oVar8 = H0.E;
                        if (G0) {
                            dm.y yVar8 = aVar.B0;
                            if (yVar8 != null) {
                                oVar8.s(yVar8.f12111f0);
                                dm.y yVar9 = aVar.B0;
                                if (yVar9 != null) {
                                    oVar7.s(yVar9.g0);
                                    dm.y yVar10 = aVar.B0;
                                    if (yVar10 != null) {
                                        oVar6.s(yVar10.f12112h0);
                                    } else {
                                        Intrinsics.k("searchFilterViewModel");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("searchFilterViewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("searchFilterViewModel");
                                throw null;
                            }
                        }
                        if (aVar.G0()) {
                            zl.m1.z((zl.n) H0, true, false, null, null, null, null, 104);
                        } else {
                            ((zl.c) H0).a0(false);
                        }
                        dm.y yVar11 = aVar.B0;
                        if (yVar11 != null) {
                            zl.m1 m1Var = aVar.C0;
                            if (m1Var != null) {
                                yVar11.I(m1Var.f38749a0, m1Var.L);
                                boolean z10 = aVar.H0() instanceof zl.c;
                                ?? r15 = H0.u;
                                if (aVar.G0()) {
                                    str = "search";
                                } else if (aVar.F0()) {
                                    str = "product_pick_up";
                                } else {
                                    str = "l3";
                                }
                                String str3 = str;
                                if (lj.h.c(oVar2.f15070b) && lj.h.c(oVar3.f15070b) && lj.h.c(oVar4.f15070b) && lj.h.c(oVar5.f15070b)) {
                                    str2 = "all_filter_setting";
                                } else {
                                    str2 = "each_filter_setting";
                                }
                                String str4 = str2;
                                e.c cVar = oVar.f15070b;
                                if (cVar != null) {
                                    i10 = cVar.getCode();
                                } else {
                                    i10 = 0;
                                }
                                if (!z10) {
                                    e.h hVar = oVar8.f15070b;
                                    if (hVar != null) {
                                        num = Integer.valueOf(hVar.f1256a);
                                    } else {
                                        num = null;
                                    }
                                    if (num == null) {
                                        i11 = 0;
                                        if (!aVar.G0()) {
                                            e.h hVar2 = oVar7.f15070b;
                                            if (hVar2 != null) {
                                                num2 = Integer.valueOf(hVar2.f1256a);
                                            }
                                            if (num2 != null) {
                                                r20 = 1;
                                            } else {
                                                r20 = 0;
                                            }
                                        } else {
                                            r20 = !aVar.F0();
                                        }
                                        int i14 = !lj.h.c(oVar2.f15070b) ? 1 : 0;
                                        int i15 = !lj.h.c(oVar3.f15070b) ? 1 : 0;
                                        int i16 = !lj.h.c(oVar4.f15070b) ? 1 : 0;
                                        if (!lj.h.c(oVar5.f15070b) && oVar8.f15070b == null && oVar7.f15070b == null && oVar6.f15070b == null) {
                                            i12 = 0;
                                        } else {
                                            i12 = 1;
                                        }
                                        r15.p(str3, str4, i10, i11, r20, i14, i15, i16, i12);
                                        H0.I.c(an.o1.f1589a);
                                        return Unit.f21786a;
                                    }
                                }
                                i11 = 1;
                                if (!aVar.G0()) {
                                }
                                int i142 = !lj.h.c(oVar2.f15070b) ? 1 : 0;
                                int i152 = !lj.h.c(oVar3.f15070b) ? 1 : 0;
                                int i162 = !lj.h.c(oVar4.f15070b) ? 1 : 0;
                                if (!lj.h.c(oVar5.f15070b)) {
                                }
                                i12 = 1;
                                r15.p(str3, str4, i10, i11, r20, i142, i152, i162, i12);
                                H0.I.c(an.o1.f1589a);
                                return Unit.f21786a;
                            }
                            Intrinsics.k("productListViewModel");
                            throw null;
                        }
                        Intrinsics.k("searchFilterViewModel");
                        throw null;
                    }
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
            Intrinsics.k("searchFilterViewModel");
            throw null;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
