package com.google.firebase.perf.metrics;

import ac.g;
import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.activity.e;
import androidx.activity.n;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.d1;
import androidx.lifecycle.a0;
import androidx.lifecycle.k;
import androidx.lifecycle.q;
import androidx.lifecycle.z;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.k;
import fe.f;
import fe.i;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import xg.d;
import yg.m;

/* loaded from: classes2.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks, q {

    @NonNull
    public static final k E = new k();
    public static final long F = TimeUnit.MINUTES.toMicros(1);
    public static volatile AppStartTrace G;
    public static ExecutorService H;

    /* renamed from: b, reason: collision with root package name */
    public final d f10071b;

    /* renamed from: c, reason: collision with root package name */
    public final g f10072c;

    /* renamed from: d, reason: collision with root package name */
    public final pg.a f10073d;

    /* renamed from: e, reason: collision with root package name */
    public final m.b f10074e;

    /* renamed from: f, reason: collision with root package name */
    public Context f10075f;

    /* renamed from: p, reason: collision with root package name */
    public final k f10077p;

    /* renamed from: q, reason: collision with root package name */
    public final k f10078q;

    /* renamed from: z, reason: collision with root package name */
    public vg.a f10086z;

    /* renamed from: a, reason: collision with root package name */
    public boolean f10070a = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f10076i = false;

    /* renamed from: r, reason: collision with root package name */
    public k f10079r = null;

    /* renamed from: s, reason: collision with root package name */
    public k f10080s = null;

    /* renamed from: t, reason: collision with root package name */
    public k f10081t = null;
    public k u = null;

    /* renamed from: v, reason: collision with root package name */
    public k f10082v = null;

    /* renamed from: w, reason: collision with root package name */
    public k f10083w = null;

    /* renamed from: x, reason: collision with root package name */
    public k f10084x = null;

    /* renamed from: y, reason: collision with root package name */
    public k f10085y = null;
    public boolean A = false;
    public int B = 0;
    public final a C = new a();
    public boolean D = false;

    /* loaded from: classes2.dex */
    public final class a implements ViewTreeObserver.OnDrawListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public final void onDraw() {
            AppStartTrace.this.B++;
        }
    }

    /* loaded from: classes2.dex */
    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final AppStartTrace f10088a;

        public b(AppStartTrace appStartTrace) {
            this.f10088a = appStartTrace;
        }

        @Override // java.lang.Runnable
        public final void run() {
            AppStartTrace appStartTrace = this.f10088a;
            if (appStartTrace.f10079r == null) {
                appStartTrace.A = true;
            }
        }
    }

    public AppStartTrace(@NonNull d dVar, @NonNull g gVar, @NonNull pg.a aVar, @NonNull ThreadPoolExecutor threadPoolExecutor) {
        k kVar = null;
        this.f10071b = dVar;
        this.f10072c = gVar;
        this.f10073d = aVar;
        H = threadPoolExecutor;
        m.b Z = m.Z();
        Z.z("_experiment_app_start_ttid");
        this.f10074e = Z;
        long startElapsedRealtime = Process.getStartElapsedRealtime();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long micros = timeUnit.toMicros(startElapsedRealtime);
        long micros2 = timeUnit.toMicros(System.currentTimeMillis());
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        this.f10077p = new k((micros - timeUnit2.toMicros(SystemClock.elapsedRealtimeNanos())) + micros2, micros);
        i iVar = (i) f.d().b(i.class);
        if (iVar != null) {
            long micros3 = timeUnit.toMicros(iVar.a());
            kVar = new k((micros3 - timeUnit2.toMicros(SystemClock.elapsedRealtimeNanos())) + timeUnit.toMicros(System.currentTimeMillis()), micros3);
        }
        this.f10078q = kVar;
    }

    public static boolean e(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return true;
        }
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager.getRunningAppProcesses();
        if (runningAppProcesses != null) {
            String packageName = context.getPackageName();
            String h = a0.f.h(packageName, ":");
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.importance == 100 && (runningAppProcessInfo.processName.equals(packageName) || runningAppProcessInfo.processName.startsWith(h))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @NonNull
    public final k a() {
        k kVar = this.f10078q;
        if (kVar != null) {
            return kVar;
        }
        return E;
    }

    @NonNull
    public final k d() {
        k kVar = this.f10077p;
        if (kVar != null) {
            return kVar;
        }
        return a();
    }

    public final void g(m.b bVar) {
        if (this.f10083w != null && this.f10084x != null && this.f10085y != null) {
            H.execute(new s1.b(10, this, bVar));
            i();
        }
    }

    public final synchronized void i() {
        if (!this.f10070a) {
            return;
        }
        a0.f3683q.f3689f.c(this);
        ((Application) this.f10075f).unregisterActivityLifecycleCallbacks(this);
        this.f10070a = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042 A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:8:0x000a, B:10:0x000f, B:14:0x001b, B:16:0x0042), top: B:2:0x0001 }] */
    @Override // android.app.Application.ActivityLifecycleCallbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        boolean z10;
        k d5;
        k kVar;
        if (!this.A && this.f10079r == null) {
            if (!this.D && !e(this.f10075f)) {
                z10 = false;
                this.D = z10;
                new WeakReference(activity);
                this.f10072c.getClass();
                this.f10079r = new k();
                d5 = d();
                kVar = this.f10079r;
                d5.getClass();
                if (kVar.f10120b - d5.f10120b > F) {
                    this.f10076i = true;
                }
            }
            z10 = true;
            this.D = z10;
            new WeakReference(activity);
            this.f10072c.getClass();
            this.f10079r = new k();
            d5 = d();
            kVar = this.f10079r;
            d5.getClass();
            if (kVar.f10120b - d5.f10120b > F) {
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.A && !this.f10076i && this.f10073d.f()) {
            activity.findViewById(R.id.content).getViewTreeObserver().removeOnDrawListener(this.C);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        if (!this.A && !this.f10076i) {
            boolean f10 = this.f10073d.f();
            if (f10) {
                View findViewById = activity.findViewById(R.id.content);
                findViewById.getViewTreeObserver().addOnDrawListener(this.C);
                findViewById.getViewTreeObserver().addOnDrawListener(new com.google.firebase.perf.util.d(findViewById, new e(this, 17)));
                findViewById.getViewTreeObserver().addOnPreDrawListener(new com.google.firebase.perf.util.g(findViewById, new n(this, 12), new n1.g(this, 18)));
            }
            if (this.f10081t != null) {
                return;
            }
            new WeakReference(activity);
            this.f10072c.getClass();
            this.f10081t = new k();
            this.f10086z = SessionManager.getInstance().perfSession();
            rg.a d5 = rg.a.d();
            StringBuilder sb2 = new StringBuilder("onResume(): ");
            sb2.append(activity.getClass().getName());
            sb2.append(": ");
            k a10 = a();
            k kVar = this.f10081t;
            a10.getClass();
            sb2.append(kVar.f10120b - a10.f10120b);
            sb2.append(" microseconds");
            d5.a(sb2.toString());
            H.execute(new d1(this, 19));
            if (!f10) {
                i();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (!this.A && this.f10080s == null && !this.f10076i) {
            this.f10072c.getClass();
            this.f10080s = new k();
        }
    }

    @z(k.a.ON_STOP)
    @Keep
    public void onAppEnteredBackground() {
        if (!this.A && !this.f10076i && this.f10082v == null) {
            this.f10072c.getClass();
            this.f10082v = new com.google.firebase.perf.util.k();
            m.b Z = m.Z();
            Z.z("_experiment_firstBackgrounding");
            Z.x(d().f10119a);
            com.google.firebase.perf.util.k d5 = d();
            com.google.firebase.perf.util.k kVar = this.f10082v;
            d5.getClass();
            Z.y(kVar.f10120b - d5.f10120b);
            this.f10074e.v(Z.q());
        }
    }

    @z(k.a.ON_START)
    @Keep
    public void onAppEnteredForeground() {
        if (!this.A && !this.f10076i && this.u == null) {
            this.f10072c.getClass();
            this.u = new com.google.firebase.perf.util.k();
            m.b Z = m.Z();
            Z.z("_experiment_firstForegrounding");
            Z.x(d().f10119a);
            com.google.firebase.perf.util.k d5 = d();
            com.google.firebase.perf.util.k kVar = this.u;
            d5.getClass();
            Z.y(kVar.f10120b - d5.f10120b);
            this.f10074e.v(Z.q());
        }
    }

    @Keep
    public static void setLauncherActivityOnCreateTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnResumeTime(String str) {
    }

    @Keep
    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
