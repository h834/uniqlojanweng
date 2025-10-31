package androidx.activity;

import aj.h;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;
import androidx.activity.k;
import androidx.appcompat.widget.e1;
import androidx.lifecycle.a0;
import androidx.lifecycle.k;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.h;
import androidx.work.CoroutineWorker;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.AFd1bSDK;
import com.appsflyer.internal.AFg1cSDK;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.b0;
import com.google.firebase.messaging.m0;
import com.uniqlo.sg.catalogue.R;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import n4.i;
import p9.q0;
import pm.l0;
import r5.a;
import r9.i;
import ws.o1;
import yg.a;
import yg.c;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2043a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2044b;

    public /* synthetic */ l(Object obj, int i10) {
        this.f2043a = i10;
        this.f2044b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01ad, code lost:
    
        if (r3 == null) goto L72;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Object[] objArr;
        Task forException;
        int i10;
        xg.d dVar;
        pg.f fVar;
        String str;
        String str2;
        c.b R;
        a.b M;
        String str3;
        boolean z10 = false;
        i.a aVar = null;
        Animation loadAnimation = null;
        switch (this.f2043a) {
            case 0:
                k.j jVar = (k.j) this.f2044b;
                Runnable runnable = jVar.f2040b;
                if (runnable != null) {
                    runnable.run();
                    jVar.f2040b = null;
                    return;
                }
                return;
            case 1:
                ((e1) this.f2044b).a();
                throw null;
            case 2:
                a0 this$0 = (a0) this.f2044b;
                a0 a0Var = a0.f3683q;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (this$0.f3685b == 0) {
                    this$0.f3686c = true;
                    this$0.f3689f.f(k.a.ON_PAUSE);
                }
                if (this$0.f3684a == 0 && this$0.f3686c) {
                    this$0.f3689f.f(k.a.ON_STOP);
                    this$0.f3687d = true;
                    return;
                }
                return;
            case 3:
                DefaultDrmSessionManager.c cVar = (DefaultDrmSessionManager.c) this.f2044b;
                if (!cVar.f4643c) {
                    DrmSession drmSession = cVar.f4642b;
                    if (drmSession != null) {
                        drmSession.d(cVar.f4641a);
                    }
                    DefaultDrmSessionManager.this.f4628n.remove(cVar);
                    cVar.f4643c = true;
                    return;
                }
                return;
            case 4:
                n2.n nVar = (n2.n) this.f2044b;
                Set<Integer> set = n2.n.g0;
                nVar.D();
                return;
            case 5:
                androidx.media3.exoplayer.source.m mVar = (androidx.media3.exoplayer.source.m) this.f2044b;
                if (!mVar.T) {
                    h.a aVar2 = mVar.f5095y;
                    aVar2.getClass();
                    aVar2.c(mVar);
                    return;
                }
                return;
            case 6:
                n4.i iVar = (n4.i) this.f2044b;
                synchronized (iVar.f24009l) {
                    iVar.f24005g = false;
                    i.b bVar = iVar.f24006i;
                    synchronized (bVar) {
                        Arrays.fill(bVar.f24012b, false);
                        bVar.f24014d = true;
                        Unit unit = Unit.f21786a;
                    }
                }
                return;
            case 7:
                n4.l this$02 = (n4.l) this.f2044b;
                Intrinsics.checkNotNullParameter(this$02, "this$0");
                this$02.getClass();
                throw null;
            case 8:
                CoroutineWorker this$03 = (CoroutineWorker) this.f2044b;
                Intrinsics.checkNotNullParameter(this$03, "this$0");
                if (this$03.f5959f.f29015a instanceof a.b) {
                    this$03.f5958e.cancel((CancellationException) null);
                    return;
                }
                return;
            case 9:
                androidx.work.impl.background.systemalarm.c.d((androidx.work.impl.background.systemalarm.c) this.f2044b);
                return;
            case 10:
                o1 job = (o1) this.f2044b;
                Intrinsics.checkNotNullParameter(job, "$job");
                job.cancel((CancellationException) null);
                return;
            case 11:
                AFLogger.valueOf((AFg1cSDK[]) this.f2044b);
                return;
            case 12:
                AFd1bSDK.d((AFd1bSDK) this.f2044b);
                return;
            case 13:
                q0 this$04 = (q0) this.f2044b;
                Intrinsics.checkNotNullParameter(this$04, "this$0");
                Toast.makeText(this$04.u(), "Error ", 0).show();
                return;
            case 14:
                r9.c this$05 = (r9.c) this.f2044b;
                Intrinsics.checkNotNullParameter(this$05, "this$0");
                int i11 = r9.c.f29495k0;
                Bundle bundle = this$05.f3302i;
                if (bundle != null) {
                    aVar = (i.a) bundle.getParcelable("onAnimationEndListener");
                }
                if (aVar != null) {
                    aVar.n(this$05.t0().getPosition());
                    return;
                }
                throw new IllegalStateException("Required value was null.".toString());
            case 15:
                ((CarouselLayoutManager) this.f2044b).j1();
                return;
            case 16:
                SideSheetBehavior.d dVar2 = (SideSheetBehavior.d) this.f2044b;
                dVar2.f9427b = false;
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                g1.c cVar2 = sideSheetBehavior.f9414q;
                if (cVar2 != null && cVar2.g()) {
                    dVar2.a(dVar2.f9426a);
                    return;
                } else {
                    if (sideSheetBehavior.f9413p == 2) {
                        sideSheetBehavior.z(dVar2.f9426a);
                        return;
                    }
                    return;
                }
            case 17:
                FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f2044b;
                final Context context = firebaseMessaging.f9933c;
                com.google.firebase.messaging.u.a(context);
                final boolean e10 = firebaseMessaging.e();
                if (Build.VERSION.SDK_INT >= 29) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (objArr != false) {
                    SharedPreferences a10 = com.google.firebase.messaging.w.a(context);
                    if (a10.contains("proxy_retention") && a10.getBoolean("proxy_retention", false) == e10) {
                        z10 = true;
                    }
                    if (!z10) {
                        eb.b bVar2 = firebaseMessaging.f9934d.f10047c;
                        if (bVar2.f12713c.a() >= 241100000) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putBoolean("proxy_retention", e10);
                            eb.x a11 = eb.x.a(bVar2.f12712b);
                            synchronized (a11) {
                                i10 = a11.f12762d;
                                a11.f12762d = i10 + 1;
                            }
                            forException = a11.b(new eb.u(i10, 4, bundle2));
                        } else {
                            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
                        }
                        forException.addOnSuccessListener(new o.b(6), new OnSuccessListener() { // from class: com.google.firebase.messaging.v
                            @Override // com.google.android.gms.tasks.OnSuccessListener
                            public final void onSuccess(Object obj) {
                                SharedPreferences.Editor edit = w.a(context).edit();
                                edit.putBoolean("proxy_retention", e10);
                                edit.apply();
                            }
                        });
                    }
                }
                if (firebaseMessaging.e()) {
                    firebaseMessaging.d();
                    return;
                }
                return;
            case 18:
                b0 b0Var = (b0) this.f2044b;
                synchronized (b0Var.f9969d) {
                    try {
                        SharedPreferences.Editor edit = b0Var.f9966a.edit();
                        String str4 = b0Var.f9967b;
                        StringBuilder sb2 = new StringBuilder();
                        Iterator<String> it = b0Var.f9969d.iterator();
                        while (it.hasNext()) {
                            sb2.append(it.next());
                            sb2.append(b0Var.f9968c);
                        }
                        edit.putString(str4, sb2.toString()).commit();
                    } finally {
                    }
                }
                return;
            case 19:
                m0.a aVar3 = (m0.a) this.f2044b;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + aVar3.f10043a.getAction() + " finishing.");
                aVar3.f10044b.trySetResult(null);
                return;
            case 20:
                dVar = (xg.d) this.f2044b;
                fe.f fVar2 = dVar.f35713d;
                fVar2.a();
                Context context2 = fVar2.f13782a;
                dVar.f35719r = context2;
                dVar.f35723w = context2.getPackageName();
                dVar.f35720s = pg.a.e();
                dVar.f35721t = new xg.c(dVar.f35719r, new com.google.firebase.perf.util.h(100L, 1L, TimeUnit.MINUTES));
                dVar.u = og.a.a();
                fg.b<ba.i> bVar3 = dVar.f35716i;
                pg.a aVar4 = dVar.f35720s;
                aVar4.getClass();
                pg.f fVar3 = pg.f.f27472b;
                synchronized (pg.f.class) {
                    try {
                        if (pg.f.f27472b == null) {
                            pg.f.f27472b = new pg.f();
                        }
                        fVar = pg.f.f27472b;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (ng.a.f24416a.booleanValue()) {
                    fVar.getClass();
                    str = "FIREPERF";
                } else {
                    fVar.getClass();
                    long longValue = ((Long) aVar4.f27465a.getRemoteConfigValueOrDefault("fpr_log_source", -1L)).longValue();
                    Map<Long, String> map = pg.f.f27473c;
                    if (map.containsKey(Long.valueOf(longValue)) && (str2 = map.get(Long.valueOf(longValue))) != null) {
                        aVar4.f27467c.e("com.google.firebase.perf.LogSourceName", str2);
                        str = str2;
                    } else {
                        com.google.firebase.perf.util.f<String> d5 = aVar4.d(fVar);
                        if (d5.b()) {
                            str = d5.a();
                        } else {
                            str = "FIREPERF";
                        }
                    }
                }
                dVar.f35717p = new xg.a(bVar3, str);
                og.a aVar5 = dVar.u;
                WeakReference weakReference = new WeakReference(xg.d.A);
                synchronized (aVar5.f25831f) {
                    aVar5.f25831f.add(weakReference);
                }
                R = yg.c.R();
                dVar.f35722v = R;
                fe.f fVar4 = dVar.f35713d;
                fVar4.a();
                String str5 = fVar4.f13784c.f13795b;
                R.s();
                yg.c.G((yg.c) R.f10483b, str5);
                M = yg.a.M();
                String str6 = dVar.f35723w;
                M.s();
                yg.a.G((yg.a) M.f10483b, str6);
                M.s();
                yg.a.H((yg.a) M.f10483b);
                Context context3 = dVar.f35719r;
                try {
                    str3 = context3.getPackageManager().getPackageInfo(context3.getPackageName(), 0).versionName;
                    break;
                } catch (PackageManager.NameNotFoundException unused) {
                    break;
                }
                break;
            case 21:
                vi.a aVar6 = vi.a.this;
                aVar6.f33443b = false;
                aVar6.a();
                return;
            case 22:
                aj.h this$06 = (aj.h) this.f2044b;
                Intrinsics.checkNotNullParameter(this$06, "this$0");
                h.a aVar7 = this$06.f1032b;
                int i12 = aVar7.P;
                if (i12 == Integer.MIN_VALUE) {
                    int i13 = h.c.f1068e[aVar7.O.ordinal()];
                    if (i13 != 1) {
                        if (i13 != 2) {
                            if (i13 == 3) {
                                i12 = R.anim.balloon_fade;
                            }
                            if (loadAnimation == null) {
                                this$06.f1033c.f6829b.startAnimation(loadAnimation);
                                return;
                            }
                            return;
                        }
                        int i14 = h.c.f1064a[aVar7.f1052n.ordinal()];
                        if (i14 != 1) {
                            if (i14 != 2) {
                                if (i14 != 3) {
                                    if (i14 == 4) {
                                        i12 = R.anim.balloon_shake_left;
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    i12 = R.anim.balloon_shake_right;
                                }
                            } else {
                                i12 = R.anim.balloon_shake_bottom;
                            }
                        } else {
                            i12 = R.anim.balloon_shake_top;
                        }
                    } else if (aVar7.h) {
                        int i15 = h.c.f1064a[aVar7.f1052n.ordinal()];
                        if (i15 != 1) {
                            if (i15 != 2) {
                                if (i15 != 3) {
                                    if (i15 == 4) {
                                        i12 = R.anim.balloon_heartbeat_left;
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    i12 = R.anim.balloon_heartbeat_right;
                                }
                            } else {
                                i12 = R.anim.balloon_heartbeat_bottom;
                            }
                        } else {
                            i12 = R.anim.balloon_heartbeat_top;
                        }
                    } else {
                        i12 = R.anim.balloon_heartbeat_center;
                    }
                }
                loadAnimation = AnimationUtils.loadAnimation(this$06.f1031a, i12);
                if (loadAnimation == null) {
                }
            default:
                l0 this$07 = (l0) this.f2044b;
                Intrinsics.checkNotNullParameter(this$07, "this$0");
                this$07.f27664p.U2(this$07.f27662n0.f15069b);
                return;
        }
        str3 = "";
        M.s();
        yg.a.I((yg.a) M.f10483b, str3);
        R.s();
        yg.c.K((yg.c) R.f10483b, M.q());
        dVar.f35712c.set(true);
        while (true) {
            ConcurrentLinkedQueue<xg.b> concurrentLinkedQueue = dVar.f35711b;
            if (!concurrentLinkedQueue.isEmpty()) {
                xg.b poll = concurrentLinkedQueue.poll();
                if (poll != null) {
                    dVar.f35718q.execute(new s1.a(20, dVar, poll));
                }
            } else {
                return;
            }
        }
    }
}
