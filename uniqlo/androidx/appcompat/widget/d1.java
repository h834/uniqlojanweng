package androidx.appcompat.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.widget.Toast;
import androidx.emoji2.text.g;
import androidx.work.d;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.appsflyer.AFLogger;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.uniqlo.sg.catalogue.R;
import g5.l;
import i9.a2;
import ij.io;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicMarkableReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mp.o0;
import n2.l;
import n2.n;
import np.r2;
import r5.a;
import wl.i1;
import yg.m;
import ze.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d1 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2548b;

    public /* synthetic */ d1(Object obj, int i10) {
        this.f2547a = i10;
        this.f2548b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        int i12 = 8;
        int i13 = 1;
        String str = null;
        Map<String, String> map = null;
        switch (this.f2547a) {
            case 0:
                ((e1) this.f2548b).b(false);
                return;
            case 1:
            default:
                r2 r2Var = r2.this;
                ((np.k) r2Var.f25254b).a(new r2.a());
                return;
            case 2:
                ((g.b) this.f2548b).c();
                return;
            case 3:
                ((l.a) ((n.a) this.f2548b)).a();
                return;
            case 4:
                androidx.media3.exoplayer.source.m mVar = (androidx.media3.exoplayer.source.m) this.f2548b;
                Map<String, String> map2 = androidx.media3.exoplayer.source.m.U;
                mVar.z();
                return;
            case 5:
                androidx.media3.ui.b bVar = (androidx.media3.ui.b) this.f2548b;
                int i14 = androidx.media3.ui.b.f5304a0;
                bVar.f(false);
                return;
            case 6:
                f4.q qVar = (f4.q) this.f2548b;
                ViewGroup viewGroup = qVar.f13533e;
                if (viewGroup != null) {
                    if (qVar.A) {
                        i11 = 0;
                    } else {
                        i11 = 4;
                    }
                    viewGroup.setVisibility(i11);
                }
                View view = qVar.f13537j;
                if (view != null) {
                    int dimensionPixelSize = qVar.f13529a.getResources().getDimensionPixelSize(R.dimen.exo_styled_progress_margin_bottom);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    if (marginLayoutParams != null) {
                        if (qVar.A) {
                            dimensionPixelSize = 0;
                        }
                        marginLayoutParams.bottomMargin = dimensionPixelSize;
                        view.setLayoutParams(marginLayoutParams);
                    }
                    if (view instanceof androidx.media3.ui.b) {
                        androidx.media3.ui.b bVar2 = (androidx.media3.ui.b) view;
                        if (qVar.A) {
                            ValueAnimator valueAnimator = bVar2.M;
                            if (valueAnimator.isStarted()) {
                                valueAnimator.cancel();
                            }
                            bVar2.O = true;
                            bVar2.N = 0.0f;
                            bVar2.invalidate(bVar2.f5305a);
                        } else {
                            int i15 = qVar.f13552z;
                            if (i15 == 1) {
                                ValueAnimator valueAnimator2 = bVar2.M;
                                if (valueAnimator2.isStarted()) {
                                    valueAnimator2.cancel();
                                }
                                bVar2.O = false;
                                bVar2.N = 0.0f;
                                bVar2.invalidate(bVar2.f5305a);
                            } else if (i15 != 3) {
                                ValueAnimator valueAnimator3 = bVar2.M;
                                if (valueAnimator3.isStarted()) {
                                    valueAnimator3.cancel();
                                }
                                bVar2.O = false;
                                bVar2.N = 1.0f;
                                bVar2.invalidate(bVar2.f5305a);
                            }
                        }
                    }
                }
                Iterator it = qVar.f13551y.iterator();
                while (it.hasNext()) {
                    View view2 = (View) it.next();
                    if (qVar.A && f4.q.j(view2)) {
                        i10 = 4;
                    } else {
                        i10 = 0;
                    }
                    view2.setVisibility(i10);
                }
                return;
            case 7:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new i.e((Context) this.f2548b, i13));
                return;
            case 8:
                ag.x.k(this.f2548b);
                Intrinsics.checkNotNullParameter(null, "this$0");
                throw null;
            case 9:
                n4.l this$0 = (n4.l) this.f2548b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getClass();
                throw null;
            case 10:
                n4.n this$02 = (n4.n) this.f2548b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.getClass();
                throw null;
            case 11:
                androidx.work.impl.background.systemalarm.c.d((androidx.work.impl.background.systemalarm.c) this.f2548b);
                return;
            case 12:
                ConstraintTrackingWorker this$03 = (ConstraintTrackingWorker) this.f2548b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                if (!(this$03.f6095p.f29015a instanceof a.b)) {
                    Object obj = this$03.f5994b.f5970b.f5991a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                    if (obj instanceof String) {
                        str = (String) obj;
                    }
                    g5.l d5 = g5.l.d();
                    Intrinsics.checkNotNullExpressionValue(d5, "get()");
                    if (str != null && str.length() != 0) {
                        i13 = 0;
                    }
                    if (i13 != 0) {
                        d5.b(t5.a.f31533a, "No worker to delegate to.");
                        r5.c<d.a> future = this$03.f6095p;
                        Intrinsics.checkNotNullExpressionValue(future, "future");
                        future.i(new d.a.C0058a());
                        return;
                    }
                    androidx.work.d b9 = this$03.f5994b.f5973e.b(this$03.f5993a, str, this$03.f6092e);
                    this$03.f6096q = b9;
                    if (b9 == null) {
                        d5.a(t5.a.f31533a, "No worker to delegate to.");
                        r5.c<d.a> future2 = this$03.f6095p;
                        Intrinsics.checkNotNullExpressionValue(future2, "future");
                        future2.i(new d.a.C0058a());
                        return;
                    }
                    h5.l0 c10 = h5.l0.c(this$03.f5993a);
                    Intrinsics.checkNotNullExpressionValue(c10, "getInstance(applicationContext)");
                    p5.t u = c10.f15494c.u();
                    String uuid = this$03.f5994b.f5969a.toString();
                    Intrinsics.checkNotNullExpressionValue(uuid, "id.toString()");
                    p5.s t7 = u.t(uuid);
                    if (t7 == null) {
                        r5.c<d.a> future3 = this$03.f6095p;
                        Intrinsics.checkNotNullExpressionValue(future3, "future");
                        String str2 = t5.a.f31533a;
                        future3.i(new d.a.C0058a());
                        return;
                    }
                    n5.l lVar = c10.f15500j;
                    Intrinsics.checkNotNullExpressionValue(lVar, "workManagerImpl.trackers");
                    l5.e eVar = new l5.e(lVar);
                    ws.h1 a10 = c10.f15495d.a();
                    Intrinsics.checkNotNullExpressionValue(a10, "workManagerImpl.workTask…r.taskCoroutineDispatcher");
                    this$03.f6095p.d(new androidx.activity.l(l5.h.a(eVar, t7, a10, this$03), 10), new q5.t());
                    if (eVar.a(t7)) {
                        d5.a(t5.a.f31533a, "Constraints met for delegate " + str);
                        try {
                            androidx.work.d dVar = this$03.f6096q;
                            Intrinsics.c(dVar);
                            r5.c d10 = dVar.d();
                            Intrinsics.checkNotNullExpressionValue(d10, "delegate!!.startWork()");
                            d10.d(new m2.a(5, this$03, d10), this$03.f5994b.f5971c);
                            return;
                        } catch (Throwable th2) {
                            String str3 = t5.a.f31533a;
                            String i16 = a0.f.i("Delegated worker ", str, " threw exception in startWork.");
                            if (((l.a) d5).f14615c <= 3) {
                                Log.d(str3, i16, th2);
                            }
                            synchronized (this$03.f6093f) {
                                if (this$03.f6094i) {
                                    d5.a(str3, "Constraints were unmet, Retrying.");
                                    r5.c<d.a> future4 = this$03.f6095p;
                                    Intrinsics.checkNotNullExpressionValue(future4, "future");
                                    future4.i(new d.a.b());
                                    return;
                                }
                                r5.c<d.a> future5 = this$03.f6095p;
                                Intrinsics.checkNotNullExpressionValue(future5, "future");
                                future5.i(new d.a.C0058a());
                                return;
                            }
                        }
                    }
                    d5.a(t5.a.f31533a, "Constraints not met for delegate " + str + ". Requesting retry.");
                    r5.c<d.a> future6 = this$03.f6095p;
                    Intrinsics.checkNotNullExpressionValue(future6, "future");
                    future6.i(new d.a.b());
                    return;
                }
                return;
            case 13:
                AFLogger.values((Function1) this.f2548b);
                return;
            case 14:
                p9.q0 this$04 = (p9.q0) this.f2548b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Toast.makeText(this$04.u(), "Failed ", 0).show();
                return;
            case 15:
                r9.c this$05 = (r9.c) this.f2548b;
                int i17 = r9.c.f29495k0;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                r9.d dVar2 = this$05.f29496h0;
                if (dVar2 != null) {
                    dVar2.f29508t.s(true);
                    a2 a2Var = this$05.f29497i0;
                    if (a2Var != null) {
                        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                        alphaAnimation.setDuration(1000L);
                        alphaAnimation.setFillAfter(true);
                        a2Var.E.startAnimation(alphaAnimation);
                        a2 a2Var2 = this$05.f29497i0;
                        if (a2Var2 != null) {
                            AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                            alphaAnimation2.setDuration(1000L);
                            alphaAnimation2.setFillAfter(true);
                            a2Var2.D.startAnimation(alphaAnimation2);
                            return;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            case 16:
                ka.j jVar = (ka.j) this.f2548b;
                jVar.getClass();
                jVar.f20786d.M(new a1.c(jVar, i12));
                return;
            case 17:
                ((TextInputLayout) this.f2548b).f9558d.requestLayout();
                return;
            case 18:
                l.a aVar = (l.a) this.f2548b;
                aVar.f38364b.set(null);
                synchronized (aVar) {
                    if (aVar.f38363a.isMarked()) {
                        ze.d reference = aVar.f38363a.getReference();
                        synchronized (reference) {
                            map = Collections.unmodifiableMap(new HashMap(reference.f38326a));
                        }
                        AtomicMarkableReference<ze.d> atomicMarkableReference = aVar.f38363a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    }
                }
                if (map != null) {
                    ze.l lVar2 = ze.l.this;
                    lVar2.f38356a.g(lVar2.f38358c, map, aVar.f38365c);
                    return;
                }
                return;
            case 19:
                AppStartTrace appStartTrace = (AppStartTrace) this.f2548b;
                com.google.firebase.perf.util.k kVar = AppStartTrace.E;
                appStartTrace.getClass();
                m.b Z = yg.m.Z();
                Z.z(com.google.firebase.perf.util.b.APP_START_TRACE_NAME.toString());
                Z.x(appStartTrace.a().f10119a);
                com.google.firebase.perf.util.k a11 = appStartTrace.a();
                com.google.firebase.perf.util.k kVar2 = appStartTrace.f10081t;
                a11.getClass();
                Z.y(kVar2.f10120b - a11.f10120b);
                ArrayList arrayList = new ArrayList(3);
                m.b Z2 = yg.m.Z();
                Z2.z(com.google.firebase.perf.util.b.ON_CREATE_TRACE_NAME.toString());
                Z2.x(appStartTrace.a().f10119a);
                com.google.firebase.perf.util.k a12 = appStartTrace.a();
                com.google.firebase.perf.util.k kVar3 = appStartTrace.f10079r;
                a12.getClass();
                Z2.y(kVar3.f10120b - a12.f10120b);
                arrayList.add(Z2.q());
                if (appStartTrace.f10080s != null) {
                    m.b Z3 = yg.m.Z();
                    Z3.z(com.google.firebase.perf.util.b.ON_START_TRACE_NAME.toString());
                    Z3.x(appStartTrace.f10079r.f10119a);
                    com.google.firebase.perf.util.k kVar4 = appStartTrace.f10079r;
                    com.google.firebase.perf.util.k kVar5 = appStartTrace.f10080s;
                    kVar4.getClass();
                    Z3.y(kVar5.f10120b - kVar4.f10120b);
                    arrayList.add(Z3.q());
                    m.b Z4 = yg.m.Z();
                    Z4.z(com.google.firebase.perf.util.b.ON_RESUME_TRACE_NAME.toString());
                    Z4.x(appStartTrace.f10080s.f10119a);
                    com.google.firebase.perf.util.k kVar6 = appStartTrace.f10080s;
                    com.google.firebase.perf.util.k kVar7 = appStartTrace.f10081t;
                    kVar6.getClass();
                    Z4.y(kVar7.f10120b - kVar6.f10120b);
                    arrayList.add(Z4.q());
                }
                Z.s();
                yg.m.J((yg.m) Z.f10483b, arrayList);
                yg.k a13 = appStartTrace.f10086z.a();
                Z.s();
                yg.m.L((yg.m) Z.f10483b, a13);
                appStartTrace.f10071b.c(Z.q(), yg.d.FOREGROUND_BACKGROUND);
                return;
            case 20:
                i1 this$06 = (i1) this.f2548b;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                this$06.B.s0();
                return;
            case 21:
                po.p this$07 = (po.p) this.f2548b;
                int i18 = po.p.D0;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                io ioVar = this$07.f27825w0;
                if (ioVar != null) {
                    View view3 = ioVar.F.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view3, "getRoot(...)");
                    view3.setVisibility(8);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            case 22:
                np.k kVar8 = (np.k) this.f2548b;
                o0.b bVar3 = kVar8.f24963e;
                if (bVar3 != null) {
                    o0.a aVar2 = bVar3.f23540a;
                    if (aVar2.f23539c || aVar2.f23538b) {
                        i13 = 0;
                    }
                    if (i13 != 0) {
                        bVar3.a();
                    }
                }
                kVar8.f24962d = null;
                return;
        }
    }
}
