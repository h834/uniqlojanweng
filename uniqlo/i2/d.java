package i2;

import ag.i;
import ag.j0;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import d2.j;
import fg.a;
import ha.c;
import hq.a;
import hr.h;
import ij.la;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ma.a;
import qf.p;
import rh.b;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements j.a, OnFailureListener, a.InterfaceC0310a, a.InterfaceC0183a, fq.a, fq.c, gp.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16794b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16795c;

    public /* synthetic */ d(int i10, Object obj, Object obj2) {
        this.f16793a = i10;
        this.f16794b = obj;
        this.f16795c = obj2;
    }

    @Override // fq.c, ba.g
    public final Object apply(Object obj) {
        a.c cVar = hq.a.f16138d;
        final int i10 = 1;
        int i11 = this.f16793a;
        Object obj2 = this.f16795c;
        Object obj3 = this.f16794b;
        switch (i11) {
            case 10:
                final ag.t tVar = (ag.t) obj3;
                rh.b bVar = ag.t.f954c;
                tVar.getClass();
                b.C0411b K = rh.b.K((rh.b) obj);
                K.s();
                rh.b.G((rh.a) obj2, (rh.b) K.f10483b);
                final rh.b q10 = K.q();
                j0 j0Var = tVar.f955a;
                j0Var.getClass();
                final int i12 = 0;
                return new kq.f(new kq.d(new g9.e(1, j0Var, q10)), cVar, new fq.a() { // from class: ag.s
                    @Override // fq.a
                    public final void run() {
                        int i13 = i12;
                        rh.b bVar2 = q10;
                        t tVar2 = tVar;
                        switch (i13) {
                            case 0:
                                tVar2.getClass();
                                tVar2.f956b = bq.i.e(bVar2);
                                return;
                            default:
                                tVar2.getClass();
                                tVar2.f956b = bq.i.e(bVar2);
                                return;
                        }
                    }
                });
            default:
                final ag.t tVar2 = (ag.t) obj3;
                HashSet hashSet = (HashSet) obj2;
                rh.b bVar2 = (rh.b) obj;
                rh.b bVar3 = ag.t.f954c;
                tVar2.getClass();
                mp.t.z("Existing impressions: " + bVar2.toString());
                b.C0411b J = rh.b.J();
                for (rh.a aVar : bVar2.H()) {
                    if (!hashSet.contains(aVar.I())) {
                        J.s();
                        rh.b.G(aVar, (rh.b) J.f10483b);
                    }
                }
                final rh.b q11 = J.q();
                mp.t.z("New cleared impression list: " + q11.toString());
                j0 j0Var2 = tVar2.f955a;
                j0Var2.getClass();
                return new kq.f(new kq.d(new g9.e(1, j0Var2, q11)), cVar, new fq.a() { // from class: ag.s
                    @Override // fq.a
                    public final void run() {
                        int i13 = i10;
                        rh.b bVar22 = q11;
                        t tVar22 = tVar2;
                        switch (i13) {
                            case 0:
                                tVar22.getClass();
                                tVar22.f956b = bq.i.e(bVar22);
                                return;
                            default:
                                tVar22.getClass();
                                tVar22.f956b = bq.i.e(bVar22);
                                return;
                        }
                    }
                });
        }
    }

    @Override // gp.k
    public final void d(gp.i item, View view) {
        xl.e0 e0Var;
        fo.d0 this$0 = (fo.d0) this.f16794b;
        la viewBinding = (la) this.f16795c;
        int i10 = fo.d0.f14050j;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(view, "view");
        this$0.f14054g = true;
        viewBinding.C.getClass();
        this$0.h.p1(RecyclerView.J(view), (viewBinding.C.getWidth() / 2) - (view.getWidth() / 2));
        fo.e eVar = null;
        lj.b.b(null, view);
        if (item instanceof fo.e) {
            eVar = (fo.e) item;
        }
        if (eVar != null && (e0Var = eVar.f14062e) != null) {
            this$0.f14052e.invoke(e0Var);
        }
    }

    @Override // ma.a.InterfaceC0310a
    public final Object execute() {
        int i10 = this.f16793a;
        Object obj = this.f16795c;
        Object obj2 = this.f16794b;
        switch (i10) {
            case 6:
                return Boolean.valueOf(((ka.h) obj2).f20769c.l0((ea.s) obj));
            default:
                ka.h hVar = (ka.h) obj2;
                hVar.getClass();
                Iterator it = ((Map) obj).entrySet().iterator();
                while (it.hasNext()) {
                    hVar.f20774i.a(((Integer) r1.getValue()).intValue(), c.a.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
                }
                return null;
        }
    }

    @Override // fg.a.InterfaceC0183a
    public final void f(fg.b bVar) {
        a.InterfaceC0183a interfaceC0183a = (a.InterfaceC0183a) this.f16794b;
        a.InterfaceC0183a interfaceC0183a2 = (a.InterfaceC0183a) this.f16795c;
        interfaceC0183a.f(bVar);
        interfaceC0183a2.f(bVar);
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16793a) {
            case 0:
                ((b) obj).getClass();
                return;
            case 1:
                ((b) obj).getClass();
                return;
            case 2:
                ((b) obj).getClass();
                return;
            case 3:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).getClass();
                return;
        }
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception e10) {
        h8.d this$0 = (h8.d) this.f16794b;
        wq.k emitter = (wq.k) this.f16795c;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "$emitter");
        Intrinsics.checkNotNullParameter(e10, "it");
        k7.a aVar = this$0.f15625b;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Intrinsics.checkNotNullParameter(e10, "error");
        if (!((h.a) emitter).c(e10)) {
            Intrinsics.checkNotNullParameter(e10, "e");
            aVar.f20608a.c(e10);
        }
    }

    @Override // fq.a
    public final void run() {
        ag.m mVar = (ag.m) this.f16794b;
        p.a aVar = (p.a) this.f16795c;
        ag.g0 g0Var = mVar.f926f;
        g0Var.getClass();
        eg.i iVar = mVar.h;
        if (!iVar.f12938b.f12926c) {
            g0Var.f884c.getId().addOnSuccessListener(g0Var.f888g, new ag.e0(0, g0Var, iVar, aVar));
            g0Var.c(iVar, "fiam_dismiss", false);
        }
        ag.i iVar2 = g0Var.f887f;
        for (i.b bVar : iVar2.f894c.values()) {
            bVar.getClass();
            iVar2.f892a.execute(new l0.g(12, bVar, iVar));
        }
    }
}
