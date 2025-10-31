package com.google.firebase.messaging;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.c0;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public class FirebaseMessaging {

    /* renamed from: l, reason: collision with root package name */
    public static c0 f9928l;

    /* renamed from: n, reason: collision with root package name */
    public static ScheduledThreadPoolExecutor f9930n;

    /* renamed from: a, reason: collision with root package name */
    public final fe.f f9931a;

    /* renamed from: b, reason: collision with root package name */
    public final pf.a f9932b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f9933c;

    /* renamed from: d, reason: collision with root package name */
    public final n f9934d;

    /* renamed from: e, reason: collision with root package name */
    public final z f9935e;

    /* renamed from: f, reason: collision with root package name */
    public final a f9936f;

    /* renamed from: g, reason: collision with root package name */
    public final Executor f9937g;
    public final Executor h;

    /* renamed from: i, reason: collision with root package name */
    public final q f9938i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9939j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f9927k = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: m, reason: collision with root package name */
    public static fg.b<ba.i> f9929m = new se.j(1);

    /* loaded from: classes2.dex */
    public class a {

        /* renamed from: a, reason: collision with root package name */
        public final nf.d f9940a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f9941b;

        /* renamed from: c, reason: collision with root package name */
        public Boolean f9942c;

        public a(nf.d dVar) {
            this.f9940a = dVar;
        }

        public final synchronized void a() {
            if (this.f9941b) {
                return;
            }
            Boolean b9 = b();
            this.f9942c = b9;
            if (b9 == null) {
                this.f9940a.a(new nf.b() { // from class: com.google.firebase.messaging.m
                    @Override // nf.b
                    public final void a(nf.a aVar) {
                        boolean j10;
                        FirebaseMessaging.a aVar2 = FirebaseMessaging.a.this;
                        synchronized (aVar2) {
                            aVar2.a();
                            Boolean bool = aVar2.f9942c;
                            if (bool != null) {
                                j10 = bool.booleanValue();
                            } else {
                                j10 = FirebaseMessaging.this.f9931a.j();
                            }
                        }
                        if (j10) {
                            c0 c0Var = FirebaseMessaging.f9928l;
                            FirebaseMessaging.this.f();
                        }
                    }
                });
            }
            this.f9941b = true;
        }

        public final Boolean b() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            fe.f fVar = FirebaseMessaging.this.f9931a;
            fVar.a();
            Context context = fVar.f13782a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
                }
                return null;
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }
    }

    public FirebaseMessaging() {
        throw null;
    }

    public FirebaseMessaging(fe.f fVar, pf.a aVar, fg.b<zg.g> bVar, fg.b<of.e> bVar2, gg.c cVar, fg.b<ba.i> bVar3, nf.d dVar) {
        fVar.a();
        Context context = fVar.f13782a;
        final q qVar = new q(context);
        final n nVar = new n(fVar, qVar, bVar, bVar2, cVar);
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new nb.b("Firebase-Messaging-Task"));
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new nb.b("Firebase-Messaging-Init"));
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new nb.b("Firebase-Messaging-File-Io"));
        this.f9939j = false;
        f9929m = bVar3;
        this.f9931a = fVar;
        this.f9932b = aVar;
        this.f9936f = new a(dVar);
        fVar.a();
        final Context context2 = fVar.f13782a;
        this.f9933c = context2;
        l lVar = new l();
        this.f9938i = qVar;
        this.f9934d = nVar;
        this.f9935e = new z(newSingleThreadExecutor);
        this.f9937g = scheduledThreadPoolExecutor;
        this.h = threadPoolExecutor;
        fVar.a();
        if (context instanceof Application) {
            ((Application) context).registerActivityLifecycleCallbacks(lVar);
        } else {
            Log.w("FirebaseMessaging", "Context " + context + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.c();
        }
        int i10 = 17;
        scheduledThreadPoolExecutor.execute(new n1.g(this, i10));
        final ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = new ScheduledThreadPoolExecutor(1, new nb.b("Firebase-Messaging-Topics-Io"));
        int i11 = h0.f10003j;
        Tasks.call(scheduledThreadPoolExecutor2, new Callable() { // from class: com.google.firebase.messaging.g0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                f0 f0Var;
                Context context3 = context2;
                ScheduledExecutorService scheduledExecutorService = scheduledThreadPoolExecutor2;
                FirebaseMessaging firebaseMessaging = this;
                q qVar2 = qVar;
                n nVar2 = nVar;
                synchronized (f0.class) {
                    WeakReference<f0> weakReference = f0.f9990b;
                    if (weakReference != null) {
                        f0Var = weakReference.get();
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        SharedPreferences sharedPreferences = context3.getSharedPreferences("com.google.android.gms.appid", 0);
                        f0 f0Var2 = new f0(sharedPreferences, scheduledExecutorService);
                        synchronized (f0Var2) {
                            f0Var2.f9991a = b0.a(sharedPreferences, scheduledExecutorService);
                        }
                        f0.f9990b = new WeakReference<>(f0Var2);
                        f0Var = f0Var2;
                    }
                }
                return new h0(firebaseMessaging, qVar2, f0Var, nVar2, context3, scheduledExecutorService);
            }
        }).addOnSuccessListener(scheduledThreadPoolExecutor, new a1.e(this, 2));
        scheduledThreadPoolExecutor.execute(new androidx.activity.l(this, i10));
    }

    public static void b(d0 d0Var, long j10) {
        synchronized (FirebaseMessaging.class) {
            if (f9930n == null) {
                f9930n = new ScheduledThreadPoolExecutor(1, new nb.b("TAG"));
            }
            f9930n.schedule(d0Var, j10, TimeUnit.SECONDS);
        }
    }

    @NonNull
    @Keep
    public static synchronized FirebaseMessaging getInstance(@NonNull fe.f fVar) {
        FirebaseMessaging firebaseMessaging;
        synchronized (FirebaseMessaging.class) {
            firebaseMessaging = (FirebaseMessaging) fVar.b(FirebaseMessaging.class);
            com.google.android.gms.common.internal.r.k(firebaseMessaging, "Firebase Messaging component is not present");
        }
        return firebaseMessaging;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String a() {
        Task task;
        pf.a aVar = this.f9932b;
        if (aVar != null) {
            try {
                return (String) Tasks.await(aVar.b());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        c0.a c10 = c();
        if (!h(c10)) {
            return c10.f9975a;
        }
        String a10 = q.a(this.f9931a);
        z zVar = this.f9935e;
        synchronized (zVar) {
            task = (Task) zVar.f10069b.getOrDefault(a10, null);
            if (task != null) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Joining ongoing request for: " + a10);
                }
            } else {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "Making new request for: " + a10);
                }
                n nVar = this.f9934d;
                task = nVar.a(nVar.c(q.a(nVar.f10045a), "*", new Bundle())).onSuccessTask(this.h, new i2.q(4, this, a10, c10)).continueWithTask(zVar.f10068a, new i2.g(10, zVar, a10));
                zVar.f10069b.put(a10, task);
            }
        }
        try {
            return (String) Tasks.await(task);
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    public final c0.a c() {
        c0 c0Var;
        String f10;
        c0.a b9;
        Context context = this.f9933c;
        synchronized (FirebaseMessaging.class) {
            if (f9928l == null) {
                f9928l = new c0(context);
            }
            c0Var = f9928l;
        }
        fe.f fVar = this.f9931a;
        fVar.a();
        if ("[DEFAULT]".equals(fVar.f13783b)) {
            f10 = "";
        } else {
            f10 = fVar.f();
        }
        String a10 = q.a(this.f9931a);
        synchronized (c0Var) {
            b9 = c0.a.b(c0Var.f9973a.getString(f10 + "|T|" + a10 + "|*", null));
        }
        return b9;
    }

    public final void d() {
        Task forException;
        int i10;
        eb.b bVar = this.f9934d.f10047c;
        if (bVar.f12713c.a() >= 241100000) {
            eb.x a10 = eb.x.a(bVar.f12712b);
            Bundle bundle = Bundle.EMPTY;
            synchronized (a10) {
                i10 = a10.f12762d;
                a10.f12762d = i10 + 1;
            }
            forException = a10.b(new eb.w(i10, 5, bundle)).continueWith(eb.z.f12766a, aj.t.f1122p);
        } else {
            forException = Tasks.forException(new IOException("SERVICE_NOT_AVAILABLE"));
        }
        forException.addOnSuccessListener(this.f9937g, new a1.f(this, 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x006c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e() {
        boolean z10;
        boolean z11;
        String notificationDelegate;
        boolean z12;
        Context context = this.f9933c;
        u.a(context);
        if (Build.VERSION.SDK_INT >= 29) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Platform doesn't support proxying.");
            }
        } else {
            if (Binder.getCallingUid() == context.getApplicationInfo().uid) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                notificationDelegate = ((NotificationManager) context.getSystemService(NotificationManager.class)).getNotificationDelegate();
                if ("com.google.android.gms".equals(notificationDelegate)) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "GMS core is set for proxying");
                    }
                    z12 = true;
                    if (z12) {
                        return false;
                    }
                    if (this.f9931a.b(je.a.class) != null) {
                        return true;
                    }
                    if (p.a() && f9929m != null) {
                        return true;
                    }
                    return false;
                }
            } else {
                Log.e("FirebaseMessaging", "error retrieving notification delegate for package " + context.getPackageName());
            }
        }
        z12 = false;
        if (z12) {
        }
    }

    public final void f() {
        pf.a aVar = this.f9932b;
        if (aVar != null) {
            aVar.a();
        } else if (h(c())) {
            synchronized (this) {
                if (!this.f9939j) {
                    g(0L);
                }
            }
        }
    }

    public final synchronized void g(long j10) {
        b(new d0(this, Math.min(Math.max(30L, 2 * j10), f9927k)), j10);
        this.f9939j = true;
    }

    public final boolean h(c0.a aVar) {
        String str;
        boolean z10;
        if (aVar == null) {
            return true;
        }
        q qVar = this.f9938i;
        synchronized (qVar) {
            if (qVar.f10055b == null) {
                qVar.d();
            }
            str = qVar.f10055b;
        }
        if (System.currentTimeMillis() <= aVar.f9977c + c0.a.f9974d && str.equals(aVar.f9976b)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return false;
    }
}
