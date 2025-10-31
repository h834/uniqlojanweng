package androidx.activity;

import android.content.Intent;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.k;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import com.google.firebase.perf.metrics.AppStartTrace;
import fo.o1;
import h2.k1;
import i2.b;
import i2.c0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import n4.i;
import yg.m;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2020a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2021b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f2020a = i10;
        this.f2021b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        boolean z10 = false;
        String str2 = null;
        switch (this.f2020a) {
            case 0:
                ((k) this.f2021b).invalidateMenu();
                return;
            case 1:
                m.a((m) this.f2021b);
                return;
            case 2:
                ((Toolbar) this.f2021b).l();
                return;
            case 3:
                k1 k1Var = (k1) this.f2021b;
                int i10 = k1.b.f15353b;
                k1Var.c();
                return;
            case 4:
                c0 c0Var = (c0) this.f2021b;
                b.a q02 = c0Var.q0();
                c0Var.v0(q02, 1028, new a1.c(q02, 4));
                c0Var.f16783f.d();
                return;
            case 5:
                n2.n nVar = (n2.n) this.f2021b;
                nVar.K = true;
                nVar.D();
                return;
            case 6:
                p2.f fVar = (p2.f) this.f2021b;
                synchronized (fVar.f26994a) {
                    if (!fVar.f27004l) {
                        long j10 = fVar.f27003k - 1;
                        fVar.f27003k = j10;
                        if (j10 <= 0) {
                            if (j10 < 0) {
                                IllegalStateException illegalStateException = new IllegalStateException();
                                synchronized (fVar.f26994a) {
                                    fVar.f27005m = illegalStateException;
                                }
                                return;
                            }
                            fVar.a();
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 7:
                SsMediaSource ssMediaSource = (SsMediaSource) this.f2021b;
                int i11 = SsMediaSource.I;
                ssMediaSource.y();
                return;
            case 8:
                ((androidx.media3.exoplayer.source.m) this.f2021b).N = true;
                return;
            case 9:
                ((f4.q) this.f2021b).f13540m.start();
                return;
            case 10:
                n4.k this$0 = (n4.k) this.f2021b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                try {
                    n4.g gVar = this$0.f24026f;
                    if (gVar != null) {
                        this$0.f24024d = gVar.r(this$0.f24027g, this$0.f24021a);
                        n4.i iVar = this$0.f24022b;
                        i.c cVar = this$0.f24025e;
                        if (cVar != null) {
                            iVar.a(cVar);
                            return;
                        } else {
                            Intrinsics.k("observer");
                            throw null;
                        }
                    }
                    return;
                } catch (RemoteException e10) {
                    Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
                    return;
                }
            case 11:
                n4.l this$02 = (n4.l) this.f2021b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.getClass();
                throw null;
            case 12:
                androidx.work.impl.background.systemalarm.c.d((androidx.work.impl.background.systemalarm.c) this.f2021b);
                return;
            case 13:
                r9.d this$03 = (r9.d) this.f2021b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.f29505q.c(y9.g.f36739a);
                return;
            case 14:
            default:
                xo.k this$04 = (xo.k) this.f2021b;
                int i12 = xo.k.f36348k;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Function0<Unit> function0 = this$04.f36349f;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 15:
                jd.k kVar = (jd.k) this.f2021b;
                boolean isPopupShowing = kVar.h.isPopupShowing();
                kVar.t(isPopupShowing);
                kVar.f17932m = isPopupShowing;
                return;
            case 16:
                ze.l lVar = (ze.l) this.f2021b;
                synchronized (lVar.f38362g) {
                    try {
                        if (lVar.f38362g.isMarked()) {
                            str2 = lVar.f38362g.getReference();
                            lVar.f38362g.set(str2, false);
                            z10 = true;
                        }
                    } finally {
                    }
                }
                if (z10) {
                    lVar.f38356a.i(lVar.f38358c, str2);
                    return;
                }
                return;
            case 17:
                AppStartTrace appStartTrace = (AppStartTrace) this.f2021b;
                if (appStartTrace.f10085y == null) {
                    appStartTrace.f10072c.getClass();
                    appStartTrace.f10085y = new com.google.firebase.perf.util.k();
                    m.b Z = yg.m.Z();
                    Z.z("_experiment_onDrawFoQ");
                    Z.x(appStartTrace.d().f10119a);
                    com.google.firebase.perf.util.k d5 = appStartTrace.d();
                    com.google.firebase.perf.util.k kVar2 = appStartTrace.f10085y;
                    d5.getClass();
                    Z.y(kVar2.f10120b - d5.f10120b);
                    yg.m q10 = Z.q();
                    m.b bVar = appStartTrace.f10074e;
                    bVar.v(q10);
                    if (appStartTrace.f10077p != null) {
                        m.b Z2 = yg.m.Z();
                        Z2.z("_experiment_procStart_to_classLoad");
                        Z2.x(appStartTrace.d().f10119a);
                        com.google.firebase.perf.util.k d10 = appStartTrace.d();
                        com.google.firebase.perf.util.k a10 = appStartTrace.a();
                        d10.getClass();
                        Z2.y(a10.f10120b - d10.f10120b);
                        bVar.v(Z2.q());
                    }
                    if (appStartTrace.D) {
                        str = "true";
                    } else {
                        str = "false";
                    }
                    bVar.s();
                    yg.m.K((yg.m) bVar.f10483b).put("systemDeterminedForeground", str);
                    bVar.w(appStartTrace.B, "onDrawCount");
                    yg.k a11 = appStartTrace.f10086z.a();
                    bVar.s();
                    yg.m.L((yg.m) bVar.f10483b, a11);
                    appStartTrace.g(bVar);
                    return;
                }
                return;
            case 18:
                com.journeyapps.barcodescanner.b bVar2 = (com.journeyapps.barcodescanner.b) this.f2021b;
                bVar2.getClass();
                Intent intent = new Intent("com.google.zxing.client.android.SCAN");
                intent.putExtra("TIMEOUT", true);
                bVar2.f10549a.setResult(0, intent);
                bVar2.a();
                return;
            case 19:
                o1 this$05 = (o1) this.f2021b;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                if (this$05.W.f3764d.isAtLeast(k.b.STARTED)) {
                    o1.a aVar = o1.f14176p0;
                    this$05.s0().G.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
