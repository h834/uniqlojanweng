package og;

import ac.g;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.util.i;
import com.google.firebase.perf.util.k;
import h0.f;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import yg.m;

/* compiled from: AppStateMonitor.java */
/* loaded from: classes2.dex */
public final class a implements Application.ActivityLifecycleCallbacks {
    public static volatile a A;

    /* renamed from: z, reason: collision with root package name */
    public static final rg.a f25825z = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final WeakHashMap<Activity, Boolean> f25826a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap<Activity, d> f25827b;

    /* renamed from: c, reason: collision with root package name */
    public final WeakHashMap<Activity, c> f25828c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Activity, Trace> f25829d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f25830e;

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f25831f;

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f25832i;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicInteger f25833p;

    /* renamed from: q, reason: collision with root package name */
    public final xg.d f25834q;

    /* renamed from: r, reason: collision with root package name */
    public final pg.a f25835r;

    /* renamed from: s, reason: collision with root package name */
    public final g f25836s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f25837t;
    public k u;

    /* renamed from: v, reason: collision with root package name */
    public k f25838v;

    /* renamed from: w, reason: collision with root package name */
    public yg.d f25839w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f25840x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f25841y;

    /* compiled from: AppStateMonitor.java */
    /* renamed from: og.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public interface InterfaceC0343a {
        void a();
    }

    /* compiled from: AppStateMonitor.java */
    /* loaded from: classes2.dex */
    public interface b {
        void onUpdateAppState(yg.d dVar);
    }

    public a(xg.d dVar, g gVar) {
        pg.a e10 = pg.a.e();
        rg.a aVar = d.f25848e;
        this.f25826a = new WeakHashMap<>();
        this.f25827b = new WeakHashMap<>();
        this.f25828c = new WeakHashMap<>();
        this.f25829d = new WeakHashMap<>();
        this.f25830e = new HashMap();
        this.f25831f = new HashSet();
        this.f25832i = new HashSet();
        this.f25833p = new AtomicInteger(0);
        this.f25839w = yg.d.BACKGROUND;
        this.f25840x = false;
        this.f25841y = true;
        this.f25834q = dVar;
        this.f25836s = gVar;
        this.f25835r = e10;
        this.f25837t = true;
    }

    public static a a() {
        if (A == null) {
            synchronized (a.class) {
                if (A == null) {
                    A = new a(xg.d.A, new g());
                }
            }
        }
        return A;
    }

    public final void b(@NonNull String str) {
        synchronized (this.f25830e) {
            Long l10 = (Long) this.f25830e.get(str);
            if (l10 == null) {
                this.f25830e.put(str, 1L);
            } else {
                this.f25830e.put(str, Long.valueOf(l10.longValue() + 1));
            }
        }
    }

    public final void c(Activity activity) {
        f<sg.b> fVar;
        WeakHashMap<Activity, Trace> weakHashMap = this.f25829d;
        Trace trace = weakHashMap.get(activity);
        if (trace == null) {
            return;
        }
        weakHashMap.remove(activity);
        d dVar = this.f25827b.get(activity);
        h0.f fVar2 = dVar.f25850b;
        boolean z10 = dVar.f25852d;
        rg.a aVar = d.f25848e;
        if (!z10) {
            aVar.a("Cannot stop because no recording was started");
            fVar = new f<>();
        } else {
            Map<Fragment, sg.b> map = dVar.f25851c;
            if (!map.isEmpty()) {
                aVar.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
                map.clear();
            }
            f<sg.b> a10 = dVar.a();
            try {
                fVar2.a(dVar.f25849a);
            } catch (IllegalArgumentException | NullPointerException e10) {
                if ((e10 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                    throw e10;
                }
                aVar.g("View not hardware accelerated. Unable to collect FrameMetrics. %s", e10.toString());
                a10 = new f<>();
            }
            f.a aVar2 = fVar2.f14991a;
            SparseIntArray[] sparseIntArrayArr = aVar2.f14995b;
            aVar2.f14995b = new SparseIntArray[9];
            dVar.f25852d = false;
            fVar = a10;
        }
        if (!fVar.b()) {
            f25825z.g("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        } else {
            i.a(trace, fVar.a());
            trace.stop();
        }
    }

    public final void d(String str, k kVar, k kVar2) {
        if (!this.f25835r.p()) {
            return;
        }
        m.b Z = m.Z();
        Z.z(str);
        Z.x(kVar.f10119a);
        Z.y(kVar2.f10120b - kVar.f10120b);
        yg.k a10 = SessionManager.getInstance().perfSession().a();
        Z.s();
        m.L((m) Z.f10483b, a10);
        int andSet = this.f25833p.getAndSet(0);
        synchronized (this.f25830e) {
            HashMap hashMap = this.f25830e;
            Z.s();
            m.H((m) Z.f10483b).putAll(hashMap);
            if (andSet != 0) {
                Z.w(andSet, com.google.firebase.perf.util.a.TRACE_STARTED_NOT_STOPPED.toString());
            }
            this.f25830e.clear();
        }
        this.f25834q.c(Z.q(), yg.d.FOREGROUND_BACKGROUND);
    }

    public final void e(Activity activity) {
        if (this.f25837t && this.f25835r.p()) {
            d dVar = new d(activity);
            this.f25827b.put(activity, dVar);
            if (activity instanceof v) {
                c cVar = new c(this.f25836s, this.f25834q, this, dVar);
                this.f25828c.put(activity, cVar);
                ((v) activity).getSupportFragmentManager().U(cVar, true);
            }
        }
    }

    public final void f(yg.d dVar) {
        this.f25839w = dVar;
        synchronized (this.f25831f) {
            Iterator it = this.f25831f.iterator();
            while (it.hasNext()) {
                b bVar = (b) ((WeakReference) it.next()).get();
                if (bVar != null) {
                    bVar.onUpdateAppState(this.f25839w);
                } else {
                    it.remove();
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        e(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f25827b.remove(activity);
        WeakHashMap<Activity, c> weakHashMap = this.f25828c;
        if (weakHashMap.containsKey(activity)) {
            ((v) activity).getSupportFragmentManager().j0(weakHashMap.remove(activity));
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        if (this.f25826a.isEmpty()) {
            this.f25836s.getClass();
            this.u = new k();
            this.f25826a.put(activity, Boolean.TRUE);
            if (this.f25841y) {
                f(yg.d.FOREGROUND);
                synchronized (this.f25832i) {
                    Iterator it = this.f25832i.iterator();
                    while (it.hasNext()) {
                        InterfaceC0343a interfaceC0343a = (InterfaceC0343a) it.next();
                        if (interfaceC0343a != null) {
                            interfaceC0343a.a();
                        }
                    }
                }
                this.f25841y = false;
            } else {
                d(com.google.firebase.perf.util.b.BACKGROUND_TRACE_NAME.toString(), this.f25838v, this.u);
                f(yg.d.FOREGROUND);
            }
        } else {
            this.f25826a.put(activity, Boolean.TRUE);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        if (this.f25837t && this.f25835r.p()) {
            if (!this.f25827b.containsKey(activity)) {
                e(activity);
            }
            this.f25827b.get(activity).b();
            Trace trace = new Trace("_st_".concat(activity.getClass().getSimpleName()), this.f25834q, this.f25836s, this);
            trace.start();
            this.f25829d.put(activity, trace);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        if (this.f25837t) {
            c(activity);
        }
        if (this.f25826a.containsKey(activity)) {
            this.f25826a.remove(activity);
            if (this.f25826a.isEmpty()) {
                this.f25836s.getClass();
                this.f25838v = new k();
                d(com.google.firebase.perf.util.b.FOREGROUND_TRACE_NAME.toString(), this.u, this.f25838v);
                f(yg.d.BACKGROUND);
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
