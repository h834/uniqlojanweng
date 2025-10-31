package zl;

import am.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import vt.a;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class x1 extends ms.j implements Function1<y8.a, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1.n f39001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m1 f39002b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(h1.n nVar, m1 m1Var) {
        super(1);
        this.f39001a = nVar;
        this.f39002b = m1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0103, code lost:
    
        if (r6 != false) goto L48;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(y8.a aVar) {
        String str;
        boolean z10;
        String str2;
        String str3;
        boolean z11;
        String str4;
        e.c cVar;
        am.e eVar;
        String str5;
        boolean z12;
        String str6;
        y8.a it = aVar;
        Intrinsics.checkNotNullParameter(it, "it");
        a.C0488a c0488a = vt.a.f33658a;
        h1.n nVar = this.f39001a;
        boolean z13 = nVar.f15069b;
        m1 m1Var = this.f39002b;
        e.g gVar = m1Var.f38793z.f15070b;
        if (gVar != null) {
            str = gVar.f1254a;
        } else {
            str = null;
        }
        h1.o<e.c> oVar = m1Var.A;
        boolean z14 = false;
        c0488a.a("getStoreSelectionObservable :" + z13 + " : " + str + " : " + it + " : " + oVar.f15070b, new Object[0]);
        String b9 = ms.z.a(m1Var.getClass()).b();
        h1.n nVar2 = m1Var.K0;
        boolean z15 = nVar2.f15069b ^ true;
        if (it.f36720a.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        h1.o<e.g> oVar2 = m1Var.Q;
        e.g gVar2 = oVar2.f15070b;
        if (gVar2 != null) {
            str2 = gVar2.f1254a;
        } else {
            str2 = null;
        }
        String str7 = it.f36720a;
        c0488a.a("getStoreSelectionObservable :" + b9 + ":" + z15 + " && " + z10 + " && " + (!Intrinsics.a(str7, str2)), new Object[0]);
        if (nVar.f15069b && !nVar2.f15069b) {
            if (str7.length() > 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                e.g gVar3 = oVar2.f15070b;
                if (gVar3 != null) {
                    str6 = gVar3.f1254a;
                } else {
                    str6 = null;
                }
                if (!Intrinsics.a(str7, str6)) {
                    m1.x(this.f39002b, true, false, null, null, false, 62);
                }
            }
        }
        h1.o<e.g> oVar3 = m1Var.f38793z;
        e.g gVar4 = oVar3.f15070b;
        if (gVar4 != null) {
            str3 = gVar4.f1254a;
        } else {
            str3 = null;
        }
        if (str3 != null && str3.length() != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        String str8 = "";
        String str9 = it.f36721b;
        if (!z11 || !lj.o0.f(str7)) {
            if (str7.length() == 0) {
                z14 = true;
            }
        }
        if (lj.o0.f(str7)) {
            if (m1Var.K()) {
                cVar = e.c.STORE_ONLY;
            } else {
                cVar = m1Var.g0;
                if (cVar == null) {
                    cVar = e.c.STORE_AND_ONLINE;
                }
            }
        } else {
            cVar = e.c.ONLINE_ONLY;
        }
        m1Var.g0 = cVar;
        oVar.s(cVar);
        am.e eVar2 = m1Var.f38755d0;
        if (eVar2 != null) {
            if (str9 == null) {
                str5 = "";
            } else {
                str5 = str9;
            }
            eVar = am.e.a(eVar2, new e.g(str7, str5), cVar);
        } else {
            eVar = null;
        }
        m1Var.f38755d0 = eVar;
        if (str9 == null) {
            str4 = "";
        } else {
            str4 = str9;
        }
        oVar3.s(new e.g(str7, str4));
        m1Var.L0.s(m1Var.J());
        m1Var.M0.c(Boolean.valueOf(m1Var.J()));
        if (str9 != null) {
            str8 = str9;
        }
        oVar2.s(new e.g(str7, str8));
        return Unit.f21786a;
    }
}
