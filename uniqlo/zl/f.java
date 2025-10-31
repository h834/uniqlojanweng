package zl;

import am.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zl.c;

/* compiled from: CategoryProductListViewModel.kt */
/* loaded from: classes2.dex */
public final class f extends ms.j implements Function1<am.f, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ek.b1 f38591a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f38592b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c.a f38593c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ek.b1 b1Var, c cVar, c.a aVar) {
        super(1);
        this.f38591a = b1Var;
        this.f38592b = cVar;
        this.f38593c = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ed, code lost:
    
        if (r10.f1264g == false) goto L72;
     */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Unit invoke(am.f fVar) {
        boolean z10;
        Integer num;
        int i10;
        int i11;
        int i12;
        boolean z11;
        boolean z12;
        int i13;
        String str;
        Integer f10;
        boolean z13;
        am.f it = fVar;
        Intrinsics.checkNotNullParameter(it, "it");
        ek.b1 b1Var = this.f38591a;
        int i14 = 0;
        if (b1Var.f13015f != null && (!r1.isEmpty())) {
            z10 = true;
        } else {
            z10 = false;
        }
        c cVar = this.f38592b;
        if (z10) {
            if (!it.b().isEmpty()) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13 && !b1Var.f13022v) {
                b1Var.f13022v = true;
                cVar.r1.c(new Pair<>(zr.o.b(new ek.n(new ek.k1(ek.l1.SPACING_06), zr.b0.f39229a)), Boolean.FALSE));
            }
        }
        e.g gVar = null;
        String str2 = b1Var.f13018q;
        if (str2 != null) {
            num = kotlin.text.m.f(str2);
        } else {
            num = null;
        }
        ek.n0 n0Var = (ek.n0) lj.g.a(cVar.f38766j1);
        if (n0Var != null && (str = n0Var.f13140f) != null && (f10 = kotlin.text.m.f(str)) != null) {
            i10 = f10.intValue();
        } else {
            i10 = 0;
        }
        if (num != null && i10 == num.intValue()) {
            Integer num2 = it.f1259b;
            if (num2 != null) {
                i13 = num2.intValue();
            } else {
                i13 = 0;
            }
            cVar.J0.s(i13);
        }
        am.e eVar = it.f1261d;
        if (eVar != null) {
            gVar = eVar.f1233a;
        }
        cVar.Q.s(gVar);
        cVar.K0.s(false);
        Integer num3 = it.f1259b;
        if (num3 != null) {
            i11 = num3.intValue();
        } else {
            i11 = 0;
        }
        cVar.P.c(new Pair<>(new am.g(i11, zr.z.O(m1.Y(it))), String.valueOf(num)));
        if (num3 != null) {
            i12 = num3.intValue();
        } else {
            i12 = 0;
        }
        List<am.c> list = it.f1258a;
        if (i12 == list.size()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            if (num3 != null) {
                i14 = num3.intValue();
            }
            if (i14 > list.size()) {
            }
        }
        this.f38593c.f38544b = true;
        b1Var.f13021t = true;
        if (!b1Var.f13024x) {
            ArrayList arrayList = cVar.H1;
            arrayList.clear();
            b1Var.f13024x = true;
            List<ek.o> list2 = b1Var.f13011b;
            if (list2 != null) {
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new ek.n((ek.o) it2.next()));
                }
            }
        }
        return Unit.f21786a;
    }
}
