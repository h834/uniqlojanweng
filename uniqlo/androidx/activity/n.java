package androidx.activity;

import android.webkit.WebView;
import androidx.appcompat.widget.Toolbar;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.drm.DefaultDrmSession;
import androidx.recyclerview.widget.RecyclerView;
import com.appsflyer.internal.AFb1rSDK;
import com.appsflyer.internal.AFd1bSDK;
import com.appsflyer.internal.AFd1fSDK;
import com.appsflyer.internal.AFj1vSDK;
import com.fastretailing.design.paging.PagingAdapter;
import com.google.firebase.perf.metrics.AppStartTrace;
import ij.lf;
import java.util.Arrays;
import ko.j;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n4.i;
import r8.o0;
import wl.i1;
import xg.c;
import yg.m;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2048a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2049b;

    public /* synthetic */ n(Object obj, int i10) {
        this.f2048a = i10;
        this.f2049b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebView webView;
        i.d i10;
        boolean z10;
        com.google.firebase.perf.util.h hVar;
        long j10;
        com.google.firebase.perf.util.h hVar2;
        long j11;
        int i11 = 0;
        r1 = false;
        boolean z11 = false;
        androidx.appcompat.view.menu.h hVar3 = null;
        PagingAdapter.ScrollControlLayoutManager scrollControlLayoutManager = null;
        switch (this.f2048a) {
            case 1:
                Toolbar.f fVar = ((Toolbar) this.f2049b).U;
                if (fVar != null) {
                    hVar3 = fVar.f2482b;
                }
                if (hVar3 != null) {
                    hVar3.collapseActionView();
                    return;
                }
                return;
            case 2:
                DashMediaSource dashMediaSource = (DashMediaSource) this.f2049b;
                int i12 = DashMediaSource.X;
                dashMediaSource.B();
                return;
            case 3:
                ((DefaultDrmSession) this.f2049b).d(null);
                return;
            case 4:
                n4.k this$0 = (n4.k) this.f2049b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                n4.i iVar = this$0.f24022b;
                i.c observer = this$0.f24025e;
                if (observer != null) {
                    iVar.getClass();
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    synchronized (iVar.f24007j) {
                        i10 = iVar.f24007j.i(observer);
                    }
                    if (i10 != null) {
                        i.b bVar = iVar.f24006i;
                        int[] iArr = i10.f24017b;
                        int[] tableIds = Arrays.copyOf(iArr, iArr.length);
                        bVar.getClass();
                        Intrinsics.checkNotNullParameter(tableIds, "tableIds");
                        synchronized (bVar) {
                            int length = tableIds.length;
                            z10 = false;
                            while (i11 < length) {
                                int i13 = tableIds[i11];
                                long[] jArr = bVar.f24011a;
                                long j12 = jArr[i13];
                                jArr[i13] = j12 - 1;
                                if (j12 == 1) {
                                    bVar.f24014d = true;
                                    z10 = true;
                                }
                                i11++;
                                z10 = z10;
                            }
                            Unit unit = Unit.f21786a;
                        }
                        if (z10) {
                            n4.o oVar = iVar.f23999a;
                            if (oVar.k()) {
                                iVar.d(oVar.g().S());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Intrinsics.k("observer");
                throw null;
            case 5:
                androidx.work.impl.background.systemalarm.c.c((androidx.work.impl.background.systemalarm.c) this.f2049b);
                return;
            case 6:
                AFb1rSDK.AFInAppEventType((AFd1fSDK) this.f2049b);
                return;
            case 7:
                AFd1bSDK.c((AFd1bSDK) this.f2049b);
                return;
            case 8:
                ((AFj1vSDK) this.f2049b).e();
                return;
            case 9:
                o0 this$02 = (o0) this.f2049b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.f29354a.m();
                this$02.f29355b.m();
                return;
            case 10:
                ((jd.d) this.f2049b).t(true);
                return;
            case 11:
                ag.o oVar2 = (ag.o) this.f2049b;
                boolean z12 = oVar2.f933b;
                if ((!z12 || !oVar2.f934c) && z12) {
                    z11 = true;
                }
                oVar2.f933b = z11;
                return;
            case 12:
                AppStartTrace appStartTrace = (AppStartTrace) this.f2049b;
                if (appStartTrace.f10083w == null) {
                    appStartTrace.f10072c.getClass();
                    appStartTrace.f10083w = new com.google.firebase.perf.util.k();
                    long j13 = appStartTrace.d().f10119a;
                    m.b bVar2 = appStartTrace.f10074e;
                    bVar2.x(j13);
                    com.google.firebase.perf.util.k d5 = appStartTrace.d();
                    com.google.firebase.perf.util.k kVar = appStartTrace.f10083w;
                    d5.getClass();
                    bVar2.y(kVar.f10120b - d5.f10120b);
                    appStartTrace.g(bVar2);
                    return;
                }
                return;
            case 13:
                xg.d dVar = (xg.d) this.f2049b;
                xg.c cVar = dVar.f35721t;
                boolean z13 = dVar.f35725y;
                c.a aVar = cVar.f35696d;
                synchronized (aVar) {
                    if (z13) {
                        hVar = aVar.f35706g;
                    } else {
                        hVar = aVar.h;
                    }
                    aVar.f35703d = hVar;
                    if (z13) {
                        j10 = aVar.f35707i;
                    } else {
                        j10 = aVar.f35708j;
                    }
                    aVar.f35704e = j10;
                }
                c.a aVar2 = cVar.f35697e;
                synchronized (aVar2) {
                    if (z13) {
                        hVar2 = aVar2.f35706g;
                    } else {
                        hVar2 = aVar2.h;
                    }
                    aVar2.f35703d = hVar2;
                    if (z13) {
                        j11 = aVar2.f35707i;
                    } else {
                        j11 = aVar2.f35708j;
                    }
                    aVar2.f35704e = j11;
                }
                return;
            case 14:
                com.journeyapps.barcodescanner.a.a(com.journeyapps.barcodescanner.a.this);
                return;
            case 15:
                i1 this$03 = (i1) this.f2049b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.G1();
                return;
            case 16:
                fn.a this$04 = (fn.a) this.f2049b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                h9.q qVar = this$04.f14021f.f14693a;
                qVar.J.c(Boolean.valueOf(qVar.f15695e));
                return;
            case 17:
                ko.j this$05 = (ko.j) this.f2049b;
                j.b bVar3 = ko.j.f21586h1;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                if (this$05.D() && this$05.O != null) {
                    RecyclerView.n layoutManager = this$05.t0().E.getLayoutManager();
                    if (layoutManager instanceof PagingAdapter.ScrollControlLayoutManager) {
                        scrollControlLayoutManager = (PagingAdapter.ScrollControlLayoutManager) layoutManager;
                    }
                    if (scrollControlLayoutManager != null) {
                        scrollControlLayoutManager.p1(this$05.f21590c1, this$05.f21591d1);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                wo.b this$06 = (wo.b) this.f2049b;
                int i14 = wo.b.h;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                lf lfVar = this$06.f34846g;
                if (lfVar != null) {
                    lfVar.E.requestLayout();
                    return;
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            default:
                com.uniqlo.ja.catalogue.view.mobile.web.a this$07 = (com.uniqlo.ja.catalogue.view.mobile.web.a) this.f2049b;
                int i15 = com.uniqlo.ja.catalogue.view.mobile.web.a.T0;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                if (this$07.D() && this$07.O != null && (webView = this$07.Q0) != null) {
                    webView.scrollTo(this$07.R0, this$07.S0);
                    return;
                }
                return;
        }
    }
}
