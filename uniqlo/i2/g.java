package i2;

import ag.o0;
import ag.q0;
import ag.v0;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay;
import d2.j;
import hq.a;
import i2.b;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import rh.e;
import w2.h;
import xd.m0;
import xd.n0;
import xd.t;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g implements j.a, j.b, h.g.a, FirebaseInAppMessagingDisplay, fq.c, fq.d, Continuation, v0.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16814a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16815b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f16816c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f16814a = i10;
        this.f16815b = obj;
        this.f16816c = obj2;
    }

    @Override // w2.h.g.a
    public final n0 a(int i10, androidx.media3.common.u uVar, int[] iArr) {
        h.c cVar = (h.c) this.f16815b;
        String str = (String) this.f16816c;
        m0<Integer> m0Var = w2.h.f33757j;
        t.b bVar = xd.t.f35504b;
        t.a aVar = new t.a();
        for (int i11 = 0; i11 < uVar.f4240a; i11++) {
            aVar.b(new h.f(i10, uVar, i11, cVar, iArr[i11], str));
        }
        return aVar.e();
    }

    @Override // fq.c, ba.g
    public final Object apply(Object obj) {
        int i10 = this.f16814a;
        int i11 = 1;
        Object obj2 = this.f16816c;
        Object obj3 = this.f16815b;
        switch (i10) {
            case 6:
                ag.z zVar = (ag.z) obj3;
                String str = (String) obj2;
                qh.c cVar = (qh.c) obj;
                zVar.getClass();
                if (!cVar.J() && str.equals("ON_FOREGROUND")) {
                    q0 q0Var = zVar.h;
                    bq.i h = q0Var.a().h(bq.i.e(o0.H()));
                    eg.n nVar = zVar.f981i;
                    int i12 = 9;
                    oq.b bVar = new oq.b(new mq.l(new mq.e(new mq.n(h, new y(4, q0Var, nVar)), new g(i12, q0Var, nVar))), new ag.w(i11));
                    Boolean bool = Boolean.FALSE;
                    if (bool != null) {
                        return new mq.n(new mq.f(new oq.d(bVar, new a.g(new oq.c(bool))), new a2.b(16)), new a1.g(cVar, i12));
                    }
                    throw new NullPointerException("value is null");
                }
                return bq.i.e(cVar);
            default:
                ag.z zVar2 = (ag.z) obj3;
                bq.i iVar = (bq.i) obj2;
                rh.b bVar2 = (rh.b) obj;
                if (!zVar2.f986n.a()) {
                    mp.t.E("Automatic data collection is disabled, not attempting campaign fetch from service.");
                    e.b K = rh.e.K();
                    K.s();
                    rh.e.G((rh.e) K.f10483b, 1L);
                    return bq.i.e(K.q());
                }
                a2.b bVar3 = new a2.b(17);
                iVar.getClass();
                mq.n nVar2 = new mq.n(new mq.e(iVar, bVar3), new c(7, zVar2, bVar2));
                e.b K2 = rh.e.K();
                K2.s();
                rh.e.G((rh.e) K2.f10483b, 1L);
                bq.i h10 = nVar2.h(bq.i.e(K2.q()));
                ag.v vVar = new ag.v(i11);
                a.c cVar2 = hq.a.f16138d;
                mq.q qVar = new mq.q(new mq.q(h10, vVar, cVar2), new a1.d(zVar2, 3), cVar2);
                ag.b bVar4 = zVar2.f982j;
                Objects.requireNonNull(bVar4);
                mq.q qVar2 = new mq.q(qVar, new a1.a(bVar4, i11), cVar2);
                v0 v0Var = zVar2.f983k;
                Objects.requireNonNull(v0Var);
                return new mq.q(new mq.q(qVar2, new a1.e(v0Var, i11), cVar2), cVar2, new a2.b(2)).f(mq.d.f23617a);
        }
    }

    @Override // v0.u
    public final v0.v0 b(View view, v0.v0 windowInsets) {
        Function1 margin = (Function1) this.f16815b;
        View navigationView = (View) this.f16816c;
        Intrinsics.checkNotNullParameter(margin, "$margin");
        Intrinsics.checkNotNullParameter(navigationView, "$navigationView");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        m0.b a10 = windowInsets.a(7);
        Intrinsics.checkNotNullExpressionValue(a10, "getInsets(...)");
        int i10 = a10.f23017d;
        if (i10 > 0) {
            margin.invoke(Integer.valueOf(i10));
            ViewGroup.LayoutParams layoutParams = navigationView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = a10.f23017d;
                marginLayoutParams.leftMargin = a10.f23014a;
                marginLayoutParams.rightMargin = a10.f23016c;
                navigationView.setLayoutParams(marginLayoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        return windowInsets;
    }

    @Override // com.google.firebase.inappmessaging.FirebaseInAppMessagingDisplay
    public final void displayMessage(eg.i iVar, qf.p pVar) {
        sf.a aVar = (sf.a) this.f16815b;
        Activity activity = (Activity) this.f16816c;
        if (aVar.f30767r == null && !aVar.f30758a.f28471d) {
            aVar.f30767r = iVar;
            aVar.f30768s = pVar;
            aVar.b(activity);
            return;
        }
        mp.t.x("Active FIAM exists. Skipping trigger");
    }

    @Override // d2.j.b
    public final void i(Object obj, androidx.media3.common.h hVar) {
        b bVar = (b) obj;
        bVar.f((androidx.media3.common.p) this.f16816c, new b.C0231b(hVar, ((c0) this.f16815b).f16782e));
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        switch (this.f16814a) {
            case 0:
                ((b) obj).getClass();
                return;
            default:
                ((b) obj).getClass();
                return;
        }
    }

    @Override // fq.d
    public final boolean test(Object obj) {
        boolean z10;
        q0 q0Var = (q0) this.f16815b;
        eg.n nVar = (eg.n) this.f16816c;
        ag.n0 n0Var = (ag.n0) obj;
        o0 o0Var = q0.f942d;
        if (q0Var.f944b.a() - n0Var.K() > nVar.c()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || n0Var.L() < nVar.a()) {
            return true;
        }
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        switch (this.f16814a) {
            case 10:
                com.google.firebase.messaging.z zVar = (com.google.firebase.messaging.z) this.f16815b;
                String str = (String) this.f16816c;
                synchronized (zVar) {
                    zVar.f10069b.remove(str);
                }
                return task;
            default:
                com.google.firebase.remoteconfig.internal.b bVar = (com.google.firebase.remoteconfig.internal.b) this.f16815b;
                Map map = (Map) this.f16816c;
                int[] iArr = com.google.firebase.remoteconfig.internal.b.f10143j;
                return bVar.c(0L, task, map);
        }
    }
}
