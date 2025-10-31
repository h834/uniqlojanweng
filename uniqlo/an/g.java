package an;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: LifecycleCallbacks.kt */
/* loaded from: classes2.dex */
public final class g implements Application.ActivityLifecycleCallbacks {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1491a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Function2<Activity, Bundle, Unit> f1492b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function1<Activity, Unit> f1493c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Function1<Activity, Unit> f1494d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function1<Activity, Unit> f1495e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Function1<Activity, Unit> f1496f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Function2<Activity, Bundle, Unit> f1497i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final Function1<Activity, Unit> f1498p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f1499q;

    public g(jj.d onCreated) {
        a onStarted = a.f1271a;
        b onResumed = b.f1310a;
        c onPaused = c.f1369a;
        d onStopped = d.f1420a;
        e onSaveInstanceState = e.f1484a;
        f onDestroyed = f.f1486a;
        Intrinsics.checkNotNullParameter("lifecycle", "tag");
        Intrinsics.checkNotNullParameter(onCreated, "onCreated");
        Intrinsics.checkNotNullParameter(onStarted, "onStarted");
        Intrinsics.checkNotNullParameter(onResumed, "onResumed");
        Intrinsics.checkNotNullParameter(onPaused, "onPaused");
        Intrinsics.checkNotNullParameter(onStopped, "onStopped");
        Intrinsics.checkNotNullParameter(onSaveInstanceState, "onSaveInstanceState");
        Intrinsics.checkNotNullParameter(onDestroyed, "onDestroyed");
        this.f1491a = "lifecycle";
        this.f1492b = onCreated;
        this.f1493c = onStarted;
        this.f1494d = onResumed;
        this.f1495e = onPaused;
        this.f1496f = onStopped;
        this.f1497i = onSaveInstanceState;
        this.f1498p = onDestroyed;
        this.f1499q = true;
    }

    public final void a(Activity activity, String str) {
        if (this.f1499q) {
            a.C0488a c0488a = vt.a.f33658a;
            c0488a.j(this.f1491a);
            c0488a.f(str + ": " + activity, new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NotNull Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, "A/Created");
        this.f1492b.invoke(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, "A/Destroyed");
        this.f1498p.invoke(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, "A/Paused");
        this.f1495e.invoke(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, "A/Resumed");
        this.f1494d.invoke(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        a(activity, "A/SaveInstanceState");
        this.f1497i.invoke(activity, outState);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, "A/Started");
        this.f1493c.invoke(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        a(activity, "A/Stopped");
        this.f1496f.invoke(activity);
    }
}
