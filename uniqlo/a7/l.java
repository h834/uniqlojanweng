package a7;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: RequestManagerRetriever.java */
/* loaded from: classes.dex */
public final class l implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final a f367p = new a();

    /* renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.j f368a;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f371d;

    /* renamed from: e, reason: collision with root package name */
    public final b f372e;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f369b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f370c = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final w.b<View, Fragment> f373f = new w.b<>();

    /* renamed from: i, reason: collision with root package name */
    public final w.b<View, android.app.Fragment> f374i = new w.b<>();

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    public class a implements b {
        @Override // a7.l.b
        @NonNull
        public final com.bumptech.glide.j a(@NonNull com.bumptech.glide.c cVar, @NonNull h hVar, @NonNull m mVar, @NonNull Context context) {
            return new com.bumptech.glide.j(cVar, hVar, mVar, context);
        }
    }

    /* compiled from: RequestManagerRetriever.java */
    /* loaded from: classes.dex */
    public interface b {
        @NonNull
        com.bumptech.glide.j a(@NonNull com.bumptech.glide.c cVar, @NonNull h hVar, @NonNull m mVar, @NonNull Context context);
    }

    public l(b bVar) {
        new Bundle();
        this.f372e = bVar == null ? f367p : bVar;
        this.f371d = new Handler(Looper.getMainLooper(), this);
    }

    public static Activity a(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Deprecated
    public static void b(@NonNull FragmentManager fragmentManager, @NonNull w.b bVar) {
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                bVar.put(fragment.getView(), fragment);
                b(fragment.getChildFragmentManager(), bVar);
            }
        }
    }

    public static void c(List list, @NonNull w.b bVar) {
        View view;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && (view = fragment.O) != null) {
                bVar.put(view, fragment);
                c(fragment.t().E(), bVar);
            }
        }
    }

    public static boolean i(Context context) {
        Activity a10 = a(context);
        if (a10 != null && a10.isFinishing()) {
            return false;
        }
        return true;
    }

    @NonNull
    public final com.bumptech.glide.j d(@NonNull Activity activity) {
        if (h7.k.f()) {
            return e(activity.getApplicationContext());
        }
        if (!activity.isDestroyed()) {
            k g4 = g(activity.getFragmentManager(), null, i(activity));
            com.bumptech.glide.j jVar = g4.f363d;
            if (jVar == null) {
                com.bumptech.glide.j a10 = this.f372e.a(com.bumptech.glide.c.b(activity), g4.f360a, g4.f361b, activity);
                g4.f363d = a10;
                return a10;
            }
            return jVar;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    @NonNull
    public final com.bumptech.glide.j e(@NonNull Context context) {
        boolean z10;
        if (context != null) {
            char[] cArr = h7.k.f15616a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && !(context instanceof Application)) {
                if (context instanceof v) {
                    return f((v) context);
                }
                if (context instanceof Activity) {
                    return d((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return e(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.f368a == null) {
                synchronized (this) {
                    if (this.f368a == null) {
                        this.f368a = this.f372e.a(com.bumptech.glide.c.b(context.getApplicationContext()), new a7.b(), new g(), context.getApplicationContext());
                    }
                }
            }
            return this.f368a;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    public final com.bumptech.glide.j f(@NonNull v vVar) {
        if (h7.k.f()) {
            return e(vVar.getApplicationContext());
        }
        if (!vVar.isDestroyed()) {
            o h = h(vVar.getSupportFragmentManager(), null, i(vVar));
            com.bumptech.glide.j jVar = h.f381j0;
            if (jVar == null) {
                com.bumptech.glide.j a10 = this.f372e.a(com.bumptech.glide.c.b(vVar), h.f378f0, h.g0, vVar);
                h.f381j0 = a10;
                return a10;
            }
            return jVar;
        }
        throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
    }

    @NonNull
    public final k g(@NonNull FragmentManager fragmentManager, android.app.Fragment fragment, boolean z10) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar == null) {
            HashMap hashMap = this.f369b;
            k kVar2 = (k) hashMap.get(fragmentManager);
            if (kVar2 == null) {
                kVar2 = new k();
                kVar2.f365f = fragment;
                if (fragment != null && fragment.getActivity() != null) {
                    kVar2.a(fragment.getActivity());
                }
                if (z10) {
                    kVar2.f360a.d();
                }
                hashMap.put(fragmentManager, kVar2);
                fragmentManager.beginTransaction().add(kVar2, "com.bumptech.glide.manager").commitAllowingStateLoss();
                this.f371d.obtainMessage(1, fragmentManager).sendToTarget();
            }
            return kVar2;
        }
        return kVar;
    }

    @NonNull
    public final o h(@NonNull h0 h0Var, Fragment fragment, boolean z10) {
        o oVar = (o) h0Var.z("com.bumptech.glide.manager");
        if (oVar == null) {
            HashMap hashMap = this.f370c;
            o oVar2 = (o) hashMap.get(h0Var);
            if (oVar2 == null) {
                oVar2 = new o();
                oVar2.f382k0 = fragment;
                if (fragment != null && fragment.u() != null) {
                    Fragment fragment2 = fragment;
                    while (true) {
                        Fragment fragment3 = fragment2.D;
                        if (fragment3 == null) {
                            break;
                        }
                        fragment2 = fragment3;
                    }
                    h0 h0Var2 = fragment2.A;
                    if (h0Var2 != null) {
                        oVar2.s0(fragment.u(), h0Var2);
                    }
                }
                if (z10) {
                    oVar2.f378f0.d();
                }
                hashMap.put(h0Var, oVar2);
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(h0Var);
                aVar.d(0, oVar2, "com.bumptech.glide.manager", 1);
                aVar.h();
                this.f371d.obtainMessage(2, h0Var).sendToTarget();
            }
            return oVar2;
        }
        return oVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object remove;
        Object obj2;
        Object obj3;
        int i10 = message.what;
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                obj3 = null;
                z10 = false;
                obj2 = null;
                if (z10 && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z10;
            }
            obj = (h0) message.obj;
            remove = this.f370c.remove(obj);
        } else {
            obj = (FragmentManager) message.obj;
            remove = this.f369b.remove(obj);
        }
        Object obj4 = remove;
        obj2 = obj;
        obj3 = obj4;
        if (z10) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z10;
    }
}
