package qo;

import am.e;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qo.h1;

/* compiled from: SingleFilterFragment.kt */
/* loaded from: classes2.dex */
public final class j1 extends ms.j implements Function1<an.o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f28700a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(h1 h1Var) {
        super(1);
        this.f28700a = h1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0161  */
    /* JADX WARN: Type inference failed for: r14v2, types: [hj.j] */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1, types: [int] */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(an.o1 o1Var) {
        String str;
        int i10;
        int i11;
        ?? r19;
        int i12;
        Integer num;
        int i13 = h1.f28684n0;
        h1 h1Var = this.f28700a;
        zl.m1 v02 = h1Var.v0();
        int i14 = h1.b.f28692a[h1Var.s0().ordinal()];
        Integer num2 = null;
        h1.o<e.h> oVar = v02.G;
        h1.o<e.c> oVar2 = v02.A;
        h1.o<List<e.b>> oVar3 = v02.H;
        h1.o<List<e.d>> oVar4 = v02.D;
        h1.o<List<e.a>> oVar5 = v02.B;
        h1.o<List<e.f>> oVar6 = v02.C;
        h1.o<e.h> oVar7 = v02.F;
        h1.o<e.h> oVar8 = v02.E;
        switch (i14) {
            case 1:
                dm.y yVar = h1Var.f28687i0;
                if (yVar != null) {
                    v02.f38793z.s(yVar.S);
                    dm.y yVar2 = h1Var.f28687i0;
                    if (yVar2 != null) {
                        oVar2.s(yVar2.T);
                        break;
                    } else {
                        Intrinsics.k("searchFilterViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 2:
                dm.y yVar3 = h1Var.f28687i0;
                if (yVar3 != null) {
                    oVar6.s(yVar3.U);
                    v02.S0.s(Boolean.TRUE);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 3:
                dm.y yVar4 = h1Var.f28687i0;
                if (yVar4 != null) {
                    oVar5.s(yVar4.V);
                    v02.P0.s(Boolean.TRUE);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 4:
                dm.y yVar5 = h1Var.f28687i0;
                if (yVar5 != null) {
                    oVar8.s(yVar5.f12111f0);
                    dm.y yVar6 = h1Var.f28687i0;
                    if (yVar6 != null) {
                        oVar7.s(yVar6.g0);
                        dm.y yVar7 = h1Var.f28687i0;
                        if (yVar7 != null) {
                            oVar.s(yVar7.f12112h0);
                            break;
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
            case 5:
                dm.y yVar8 = h1Var.f28687i0;
                if (yVar8 != null) {
                    oVar4.s(yVar8.X);
                    v02.R0.s(Boolean.TRUE);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 6:
                v02.Q0.s(Boolean.TRUE);
                dm.y yVar9 = h1Var.f28687i0;
                if (yVar9 != null) {
                    oVar3.s(yVar9.W);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
        }
        dm.y yVar10 = h1Var.f28687i0;
        if (yVar10 != null) {
            yVar10.I(h1Var.v0().f38749a0, h1Var.v0().L);
            if (h1Var.u0()) {
                zl.m1.z((zl.n) v02, true, false, null, null, null, null, 104);
            } else {
                ((zl.c) v02).a0(false);
            }
            boolean z10 = h1Var.v0() instanceof zl.c;
            ?? r14 = v02.u;
            if (h1Var.u0()) {
                str = "search";
            } else if (h1Var.t0()) {
                str = "product_pick_up";
            } else {
                str = "l3";
            }
            e.c cVar = oVar2.f15070b;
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
                    if (!h1Var.u0()) {
                        e.h hVar2 = oVar7.f15070b;
                        if (hVar2 != null) {
                            num2 = Integer.valueOf(hVar2.f1256a);
                        }
                        if (num2 != null) {
                            r19 = 1;
                        } else {
                            r19 = 0;
                        }
                    } else {
                        r19 = !h1Var.t0();
                    }
                    int i15 = !lj.h.c(oVar5.f15070b) ? 1 : 0;
                    int i16 = !lj.h.c(oVar6.f15070b) ? 1 : 0;
                    int i17 = !lj.h.c(oVar4.f15070b) ? 1 : 0;
                    if (!lj.h.c(oVar3.f15070b) && oVar8.f15070b == null && oVar7.f15070b == null && oVar.f15070b == null) {
                        i12 = 0;
                    } else {
                        i12 = 1;
                    }
                    r14.p(str, "each_filter_setting", i10, i11, r19, i15, i16, i17, i12);
                    v02.I.c(an.o1.f1589a);
                    return Unit.f21786a;
                }
            }
            i11 = 1;
            if (!h1Var.u0()) {
            }
            int i152 = !lj.h.c(oVar5.f15070b) ? 1 : 0;
            int i162 = !lj.h.c(oVar6.f15070b) ? 1 : 0;
            int i172 = !lj.h.c(oVar4.f15070b) ? 1 : 0;
            if (!lj.h.c(oVar3.f15070b)) {
            }
            i12 = 1;
            r14.p(str, "each_filter_setting", i10, i11, r19, i152, i162, i172, i12);
            v02.I.c(an.o1.f1589a);
            return Unit.f21786a;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }
}
