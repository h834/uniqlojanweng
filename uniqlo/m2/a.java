package m2;

import ag.i;
import ag.x;
import an.v;
import android.app.Activity;
import android.app.job.JobParameters;
import android.content.Context;
import android.graphics.drawable.TransitionDrawable;
import android.os.Looper;
import android.util.Log;
import android.widget.ImageView;
import androidx.media3.common.i;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import androidx.work.d;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.firebase.abt.AbtException;
import com.google.firebase.perf.util.k;
import com.uniqlo.sg.catalogue.R;
import d2.y;
import h1.o;
import ij.li;
import ij.s0;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mo.k0;
import mp.t;
import qf.m;
import se.h;
import xe.i0;
import xe.q;
import xe.w;
import xe.z;
import z2.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23048a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23049b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23050c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f23048a = i10;
        this.f23049b = obj;
        this.f23050c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10 = true;
        Activity activity = null;
        int i10 = 0;
        switch (this.f23048a) {
            case 0:
                DefaultDrmSessionManager.c cVar = (DefaultDrmSessionManager.c) this.f23049b;
                i iVar = (i) this.f23050c;
                DefaultDrmSessionManager defaultDrmSessionManager = DefaultDrmSessionManager.this;
                if (defaultDrmSessionManager.f4630p != 0 && !cVar.f4643c) {
                    Looper looper = defaultDrmSessionManager.f4634t;
                    looper.getClass();
                    cVar.f4642b = defaultDrmSessionManager.g(looper, cVar.f4641a, iVar, false);
                    defaultDrmSessionManager.f4628n.add(cVar);
                    return;
                }
                return;
            case 1:
                b.a aVar = (b.a) this.f23049b;
                ((androidx.media3.exoplayer.drm.b) this.f23050c).G(aVar.f4653a, aVar.f4654b);
                return;
            case 2:
                x.k(this.f23049b);
                int i11 = AdsMediaSource.f5001s;
                throw null;
            case 3:
                l.a aVar2 = (l.a) this.f23049b;
                Exception exc = (Exception) this.f23050c;
                aVar2.getClass();
                int i12 = y.f11361a;
                aVar2.f37956b.q(exc);
                return;
            case 4:
                List listenersList = (List) this.f23049b;
                n5.f this$0 = (n5.f) this.f23050c;
                Intrinsics.checkNotNullParameter(listenersList, "$listenersList");
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Iterator it = listenersList.iterator();
                while (it.hasNext()) {
                    ((l5.a) it.next()).a(this$0.f24090e);
                }
                return;
            case 5:
                ConstraintTrackingWorker this$02 = (ConstraintTrackingWorker) this.f23049b;
                ce.e<? extends d.a> innerFuture = (ce.e) this.f23050c;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                Intrinsics.checkNotNullParameter(innerFuture, "$innerFuture");
                synchronized (this$02.f6093f) {
                    if (this$02.f6094i) {
                        r5.c<d.a> future = this$02.f6095p;
                        Intrinsics.checkNotNullExpressionValue(future, "future");
                        String str = t5.a.f31533a;
                        future.i(new d.a.b());
                    } else {
                        this$02.f6095p.k(innerFuture);
                    }
                    Unit unit = Unit.f21786a;
                }
                return;
            case 6:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.f23049b;
                JobParameters jobParameters = (JobParameters) this.f23050c;
                int i13 = JobInfoSchedulerService.f8329a;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 7:
                Callable callable = (Callable) this.f23049b;
                h.b bVar = (h.b) this.f23050c;
                try {
                    se.h.this.o(callable.call());
                    return;
                } catch (Exception e10) {
                    se.h.this.p(e10);
                    return;
                }
            case 8:
                w wVar = (w) this.f23049b;
                Throwable th2 = (Throwable) this.f23050c;
                q qVar = wVar.f35645g;
                Thread currentThread = Thread.currentThread();
                qVar.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                z zVar = qVar.f35621n;
                if (zVar == null || !zVar.f35664e.get()) {
                    z10 = false;
                }
                if (!z10) {
                    long j10 = currentTimeMillis / 1000;
                    String e11 = qVar.e();
                    if (e11 == null) {
                        Log.w("FirebaseCrashlytics", "Tried to write a non-fatal exception while no session was open.", null);
                        return;
                    }
                    i0 i0Var = qVar.f35620m;
                    i0Var.getClass();
                    String concat = "Persisting non-fatal event for session ".concat(e11);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", concat, null);
                    }
                    i0Var.e(th2, currentThread, e11, "error", j10, false);
                    return;
                }
                return;
            case 9:
                ag.a aVar3 = (ag.a) this.f23049b;
                m mVar = (m) this.f23050c;
                aVar3.getClass();
                try {
                    t.z("Updating active experiment: " + mVar.toString());
                    ge.b bVar2 = aVar3.f835a;
                    ge.a aVar4 = new ge.a(mVar.H(), mVar.M(), mVar.K(), new Date(mVar.I()), mVar.L(), mVar.J());
                    bVar2.e();
                    ge.a.d(aVar4.c());
                    ArrayList arrayList = new ArrayList();
                    HashMap c10 = aVar4.c();
                    c10.remove("triggerEvent");
                    arrayList.add(ge.a.a(c10));
                    bVar2.a(arrayList);
                    return;
                } catch (AbtException e12) {
                    Log.e("FIAM.Headless", "Unable to set experiment as active with ABT, missing analytics?\n" + e12.getMessage());
                    return;
                }
            case 10:
                ((i.e) this.f23049b).getClass();
                throw null;
            case 11:
                wg.c cVar2 = (wg.c) this.f23049b;
                k kVar = (k) this.f23050c;
                rg.a aVar5 = wg.c.f34242f;
                yg.b b9 = cVar2.b(kVar);
                if (b9 != null) {
                    cVar2.f34244b.add(b9);
                    return;
                }
                return;
            case 12:
                TransitionDrawable transitionDrawable = (TransitionDrawable) this.f23049b;
                v this$03 = (v) this.f23050c;
                Intrinsics.checkNotNullParameter(transitionDrawable, "$transitionDrawable");
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                this$03.getClass();
                transitionDrawable.startTransition(400);
                return;
            case 13:
                s0 viewBinding = (s0) this.f23049b;
                mo.q this$04 = (mo.q) this.f23050c;
                int i14 = mo.q.f23423f;
                Intrinsics.checkNotNullParameter(viewBinding, "$viewBinding");
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                int height = viewBinding.C.getHeight();
                o<Integer> oVar = this$04.f23425e.Y0;
                Integer num = (Integer) lj.g.a(oVar);
                if (num != null) {
                    i10 = num.intValue() + height;
                }
                oVar.s(Integer.valueOf(i10));
                return;
            default:
                li viewBinding2 = (li) this.f23049b;
                String url = (String) this.f23050c;
                int i15 = k0.f23403i;
                Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                Intrinsics.checkNotNullParameter(url, "$url");
                Context context = viewBinding2.f15082e.getContext();
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                if (activity == null || !activity.isDestroyed()) {
                    z10 = false;
                }
                if (!z10) {
                    ImageView imageView = viewBinding2.C;
                    Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
                    lj.z.d(imageView, url, null, null, null, Integer.valueOf(R.drawable.placeholder_grey_rectangle), false, false, false, null, 4062);
                    return;
                }
                return;
        }
    }
}
