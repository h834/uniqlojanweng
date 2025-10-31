package yb;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class b4 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f36847a;

    public b4(i3 i3Var) {
        this.f36847a = i3Var;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        String str;
        boolean z10;
        i3 i3Var = this.f36847a;
        try {
            i3Var.zzj().f37411w.a("onActivityCreated");
            Intent intent = activity.getIntent();
            if (intent == null) {
                return;
            }
            Uri data = intent.getData();
            if (data == null || !data.isHierarchical()) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String string = extras.getString("com.android.vending.referral_url");
                    if (!TextUtils.isEmpty(string)) {
                        data = Uri.parse(string);
                    }
                }
                data = null;
            }
            Uri uri = data;
            if (uri != null && uri.isHierarchical()) {
                i3Var.h();
                if (e6.Q(intent)) {
                    str = "gs";
                } else {
                    str = "auto";
                }
                String str2 = str;
                String queryParameter = uri.getQueryParameter("referrer");
                if (bundle == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                i3Var.zzl().r(new e4(this, z10, uri, str2, queryParameter));
            }
        } catch (RuntimeException e10) {
            i3Var.zzj().f37404i.b("Throwable caught in onActivityCreated", e10);
        } finally {
            i3Var.m().u(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        j4 m4 = this.f36847a.m();
        synchronized (m4.u) {
            if (activity == m4.f37053p) {
                m4.f37053p = null;
            }
        }
        if (m4.e().y()) {
            m4.f37052i.remove(Integer.valueOf(activity.hashCode()));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        int i10;
        j4 m4 = this.f36847a.m();
        synchronized (m4.u) {
            m4.f37057t = false;
            i10 = 1;
            m4.f37054q = true;
        }
        ((mp.t) m4.zzb()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!m4.e().y()) {
            m4.f37049d = null;
            m4.zzl().r(new g0(m4, elapsedRealtime, i10));
        } else {
            k4 y10 = m4.y(activity);
            m4.f37050e = m4.f37049d;
            m4.f37049d = null;
            m4.zzl().r(new a(m4, y10, elapsedRealtime, 1));
        }
        c5 o10 = this.f36847a.o();
        ((mp.t) o10.zzb()).getClass();
        o10.zzl().r(new e5(o10, SystemClock.elapsedRealtime()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        int i10;
        c5 o10 = this.f36847a.o();
        ((mp.t) o10.zzb()).getClass();
        int i11 = 1;
        o10.zzl().r(new x3(o10, SystemClock.elapsedRealtime(), i11));
        j4 m4 = this.f36847a.m();
        synchronized (m4.u) {
            m4.f37057t = true;
            i10 = 0;
            if (activity != m4.f37053p) {
                synchronized (m4.u) {
                    m4.f37053p = activity;
                    m4.f37054q = false;
                }
                if (m4.e().y()) {
                    m4.f37055r = null;
                    m4.zzl().r(new com.google.android.gms.common.api.internal.x0(m4, i11));
                }
            }
        }
        if (!m4.e().y()) {
            m4.f37049d = m4.f37055r;
            m4.zzl().r(new eb.d(m4, 2));
            return;
        }
        m4.v(activity, m4.y(activity), false);
        t h = ((d2) m4.f15764b).h();
        ((mp.t) h.zzb()).getClass();
        h.zzl().r(new g0(h, SystemClock.elapsedRealtime(), i10));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        k4 k4Var;
        j4 m4 = this.f36847a.m();
        if (m4.e().y() && bundle != null && (k4Var = (k4) m4.f37052i.get(Integer.valueOf(activity.hashCode()))) != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putLong("id", k4Var.f37077c);
            bundle2.putString("name", k4Var.f37075a);
            bundle2.putString("referrer_name", k4Var.f37076b);
            bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
