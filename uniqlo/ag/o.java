package ag;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;

/* compiled from: ForegroundNotifier.java */
/* loaded from: classes2.dex */
public final class o implements Application.ActivityLifecycleCallbacks {

    /* renamed from: d, reason: collision with root package name */
    public androidx.activity.n f935d;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f932a = new Handler();

    /* renamed from: b, reason: collision with root package name */
    public boolean f933b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f934c = true;

    /* renamed from: e, reason: collision with root package name */
    public final vr.a<String> f936e = new vr.a<>();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f934c = true;
        androidx.activity.n nVar = this.f935d;
        Handler handler = this.f932a;
        if (nVar != null) {
            handler.removeCallbacks(nVar);
        }
        androidx.activity.n nVar2 = new androidx.activity.n(this, 11);
        this.f935d = nVar2;
        handler.postDelayed(nVar2, 1000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f934c = false;
        boolean z10 = !this.f933b;
        this.f933b = true;
        androidx.activity.n nVar = this.f935d;
        if (nVar != null) {
            this.f932a.removeCallbacks(nVar);
        }
        if (z10) {
            mp.t.E("went foreground");
            this.f936e.c("ON_FOREGROUND");
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
