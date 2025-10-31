package zo;

import gk.a0;
import gk.b0;
import gk.y;
import gk.z;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zo.a;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
/* loaded from: classes2.dex */
public final class h extends ms.j implements Function1<pm.r, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zo.a f39190a;

    /* compiled from: StoreListFilterBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39191a;

        static {
            int[] iArr = new int[pm.r.values().length];
            try {
                iArr[pm.r.STORE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pm.r.STORE_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pm.r.PARKING_LOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[pm.r.PREFECTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f39191a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(zo.a aVar) {
        super(1);
        this.f39190a = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [zo.q] */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(pm.r rVar) {
        int i10;
        ArrayList arrayList;
        ?? r02;
        boolean z10;
        pm.r rVar2 = rVar;
        if (rVar2 == null) {
            i10 = -1;
        } else {
            i10 = a.f39191a[rVar2.ordinal()];
        }
        int i11 = 0;
        zo.a aVar = this.f39190a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        s[] sVarArr = new s[2];
                        pm.s sVar = aVar.f39181z0;
                        if (sVar != null) {
                            sVarArr[0] = new s(sVar, y.f14869d);
                            pm.s sVar2 = aVar.f39181z0;
                            if (sVar2 != null) {
                                sVarArr[1] = new s(sVar2, y.f14870e);
                                r02 = zr.p.e(sVarArr);
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    a0[] values = a0.values();
                    ArrayList arrayList2 = new ArrayList();
                    for (a0 a0Var : values) {
                        if (a0Var != a0.FALSE) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            arrayList2.add(a0Var);
                        }
                    }
                    r02 = new ArrayList(zr.q.i(arrayList2));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        a0 a0Var2 = (a0) it.next();
                        pm.s sVar3 = aVar.f39181z0;
                        if (sVar3 != null) {
                            r02.add(new r(sVar3, a0Var2));
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                }
                Intrinsics.c(rVar2);
                a.C0552a c0552a = zo.a.E0;
                aVar.C0(rVar2).A(r02);
                zo.a.A0(aVar, rVar2, aVar.C0(rVar2).z());
                return Unit.f21786a;
            }
            b0[] values2 = b0.values();
            arrayList = new ArrayList(values2.length);
            int length = values2.length;
            while (i11 < length) {
                b0 b0Var = values2[i11];
                pm.s sVar4 = aVar.f39181z0;
                if (sVar4 != null) {
                    arrayList.add(new v(sVar4, b0Var));
                    i11++;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
        } else {
            z[] values3 = z.values();
            arrayList = new ArrayList(values3.length);
            int length2 = values3.length;
            while (i11 < length2) {
                z zVar = values3[i11];
                pm.s sVar5 = aVar.f39181z0;
                if (sVar5 != null) {
                    arrayList.add(new p(sVar5, zVar));
                    i11++;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
        }
        r02 = arrayList;
        Intrinsics.c(rVar2);
        a.C0552a c0552a2 = zo.a.E0;
        aVar.C0(rVar2).A(r02);
        zo.a.A0(aVar, rVar2, aVar.C0(rVar2).z());
        return Unit.f21786a;
    }
}
