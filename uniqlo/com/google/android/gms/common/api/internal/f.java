package com.google.android.gms.common.api.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.internal.base.zau;
import com.google.android.gms.internal.common.zzd;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import w.g;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class f implements Handler.Callback {
    public static f A;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public static final Status f8529x = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: y, reason: collision with root package name */
    public static final Status f8530y = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: z, reason: collision with root package name */
    public static final Object f8531z = new Object();

    /* renamed from: c, reason: collision with root package name */
    public com.google.android.gms.common.internal.v f8534c;

    /* renamed from: d, reason: collision with root package name */
    public hb.d f8535d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f8536e;

    /* renamed from: f, reason: collision with root package name */
    public final fb.e f8537f;

    /* renamed from: i, reason: collision with root package name */
    public final com.google.android.gms.common.internal.g0 f8538i;

    /* renamed from: v, reason: collision with root package name */
    public final zau f8544v;

    /* renamed from: w, reason: collision with root package name */
    public volatile boolean f8545w;

    /* renamed from: a, reason: collision with root package name */
    public long f8532a = 10000;

    /* renamed from: b, reason: collision with root package name */
    public boolean f8533b = false;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicInteger f8539p = new AtomicInteger(1);

    /* renamed from: q, reason: collision with root package name */
    public final AtomicInteger f8540q = new AtomicInteger(0);

    /* renamed from: r, reason: collision with root package name */
    public final ConcurrentHashMap f8541r = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: s, reason: collision with root package name */
    public y f8542s = null;

    /* renamed from: t, reason: collision with root package name */
    public final w.d f8543t = new w.d();
    public final w.d u = new w.d();

    public f(Context context, Looper looper, fb.e eVar) {
        this.f8545w = true;
        this.f8536e = context;
        zau zauVar = new zau(looper, this);
        this.f8544v = zauVar;
        this.f8537f = eVar;
        this.f8538i = new com.google.android.gms.common.internal.g0(eVar);
        PackageManager packageManager = context.getPackageManager();
        if (mb.d.f23150d == null) {
            mb.d.f23150d = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (mb.d.f23150d.booleanValue()) {
            this.f8545w = false;
        }
        zauVar.sendMessage(zauVar.obtainMessage(6));
    }

    public static Status d(a aVar, fb.b bVar) {
        return new Status(17, a0.a.l("API: ", aVar.f8504b.f8497c, " is not available on this device. Connection failed with: ", String.valueOf(bVar)), bVar.f13670c, bVar);
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    public static f g(@NonNull Context context) {
        f fVar;
        HandlerThread handlerThread;
        synchronized (f8531z) {
            try {
                if (A == null) {
                    synchronized (com.google.android.gms.common.internal.i.f8736a) {
                        handlerThread = com.google.android.gms.common.internal.i.f8738c;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            com.google.android.gms.common.internal.i.f8738c = handlerThread2;
                            handlerThread2.start();
                            handlerThread = com.google.android.gms.common.internal.i.f8738c;
                        }
                    }
                    A = new f(context.getApplicationContext(), handlerThread.getLooper(), fb.e.f13684d);
                }
                fVar = A;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public final void a(@NonNull y yVar) {
        synchronized (f8531z) {
            if (this.f8542s != yVar) {
                this.f8542s = yVar;
                this.f8543t.clear();
            }
            this.f8543t.addAll(yVar.f8662e);
        }
    }

    public final boolean b() {
        if (this.f8533b) {
            return false;
        }
        com.google.android.gms.common.internal.t tVar = com.google.android.gms.common.internal.s.a().f8786a;
        if (tVar != null && !tVar.f8789b) {
            return false;
        }
        int i10 = this.f8538i.f8723a.get(203400000, -1);
        if (i10 != -1 && i10 != 0) {
            return false;
        }
        return true;
    }

    @ResultIgnorabilityUnspecified
    public final boolean c(fb.b bVar, int i10) {
        boolean z10;
        PendingIntent pendingIntent;
        fb.e eVar = this.f8537f;
        eVar.getClass();
        Context context = this.f8536e;
        if (ob.a.a(context)) {
            return false;
        }
        int i11 = bVar.f13669b;
        if (i11 != 0 && bVar.f13670c != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            pendingIntent = bVar.f13670c;
        } else {
            pendingIntent = null;
            Intent a10 = eVar.a(i11, context, null);
            if (a10 != null) {
                pendingIntent = PendingIntent.getActivity(context, 0, a10, zzd.zza | 134217728);
            }
        }
        if (pendingIntent == null) {
            return false;
        }
        int i12 = GoogleApiActivity.f8481b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntent);
        intent.putExtra("failing_client_id", i10);
        intent.putExtra("notify_manager", true);
        eVar.g(context, i11, PendingIntent.getActivity(context, 0, intent, zap.zaa | 134217728));
        return true;
    }

    @ResultIgnorabilityUnspecified
    public final g0 e(com.google.android.gms.common.api.c cVar) {
        ConcurrentHashMap concurrentHashMap = this.f8541r;
        a apiKey = cVar.getApiKey();
        g0 g0Var = (g0) concurrentHashMap.get(apiKey);
        if (g0Var == null) {
            g0Var = new g0(this, cVar);
            concurrentHashMap.put(apiKey, g0Var);
        }
        if (g0Var.f8555b.requiresSignIn()) {
            this.u.add(apiKey);
        }
        g0Var.n();
        return g0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(TaskCompletionSource taskCompletionSource, int i10, com.google.android.gms.common.api.c cVar) {
        n0 n0Var;
        long j10;
        long j11;
        if (i10 != 0) {
            a apiKey = cVar.getApiKey();
            if (b()) {
                com.google.android.gms.common.internal.t tVar = com.google.android.gms.common.internal.s.a().f8786a;
                boolean z10 = true;
                if (tVar != null) {
                    if (tVar.f8789b) {
                        g0 g0Var = (g0) this.f8541r.get(apiKey);
                        if (g0Var != null) {
                            Object obj = g0Var.f8555b;
                            if (obj instanceof com.google.android.gms.common.internal.c) {
                                com.google.android.gms.common.internal.c cVar2 = (com.google.android.gms.common.internal.c) obj;
                                if (cVar2.hasConnectionInfo() && !cVar2.isConnecting()) {
                                    com.google.android.gms.common.internal.f a10 = n0.a(g0Var, cVar2, i10);
                                    if (a10 != null) {
                                        g0Var.f8564l++;
                                        z10 = a10.f8703c;
                                    }
                                }
                            }
                        }
                        z10 = tVar.f8790c;
                    }
                }
                if (z10) {
                    j10 = System.currentTimeMillis();
                } else {
                    j10 = 0;
                }
                if (z10) {
                    j11 = SystemClock.elapsedRealtime();
                } else {
                    j11 = 0;
                }
                n0Var = new n0(this, i10, apiKey, j10, j11);
                if (n0Var == null) {
                    Task task = taskCompletionSource.getTask();
                    final zau zauVar = this.f8544v;
                    zauVar.getClass();
                    task.addOnCompleteListener(new Executor() { // from class: com.google.android.gms.common.api.internal.b0
                        @Override // java.util.concurrent.Executor
                        public final void execute(Runnable runnable) {
                            zauVar.post(runnable);
                        }
                    }, n0Var);
                    return;
                }
                return;
            }
            n0Var = null;
            if (n0Var == null) {
            }
        }
    }

    @NonNull
    public final Task h(@NonNull com.google.android.gms.common.api.c cVar, @NonNull n nVar, @NonNull u uVar, @NonNull Runnable runnable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        f(taskCompletionSource, nVar.f8593d, cVar);
        q0 q0Var = new q0(new i1(new r0(nVar, uVar, runnable), taskCompletionSource), this.f8540q.get(), cVar);
        zau zauVar = this.f8544v;
        zauVar.sendMessage(zauVar.obtainMessage(8, q0Var));
        return taskCompletionSource.getTask();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(@NonNull Message message) {
        g0 g0Var;
        Status status;
        fb.d[] g4;
        boolean z10;
        int i10 = message.what;
        zau zauVar = this.f8544v;
        ConcurrentHashMap concurrentHashMap = this.f8541r;
        Context context = this.f8536e;
        long j10 = 300000;
        switch (i10) {
            case 1:
                if (true == ((Boolean) message.obj).booleanValue()) {
                    j10 = 10000;
                }
                this.f8532a = j10;
                zauVar.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    zauVar.sendMessageDelayed(zauVar.obtainMessage(12, (a) it.next()), this.f8532a);
                }
                return true;
            case 2:
                ((m1) message.obj).getClass();
                throw null;
            case 3:
                for (g0 g0Var2 : concurrentHashMap.values()) {
                    com.google.android.gms.common.internal.r.d(g0Var2.f8565m.f8544v);
                    g0Var2.f8563k = null;
                    g0Var2.n();
                }
                return true;
            case 4:
            case 8:
            case 13:
                q0 q0Var = (q0) message.obj;
                g0 g0Var3 = (g0) concurrentHashMap.get(q0Var.f8622c.getApiKey());
                if (g0Var3 == null) {
                    g0Var3 = e(q0Var.f8622c);
                }
                boolean requiresSignIn = g0Var3.f8555b.requiresSignIn();
                l1 l1Var = q0Var.f8620a;
                if (requiresSignIn && this.f8540q.get() != q0Var.f8621b) {
                    l1Var.a(f8529x);
                    g0Var3.r();
                } else {
                    g0Var3.o(l1Var);
                }
                return true;
            case 5:
                int i11 = message.arg1;
                fb.b bVar = (fb.b) message.obj;
                Iterator it2 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        g0Var = (g0) it2.next();
                        if (g0Var.f8560g == i11) {
                        }
                    } else {
                        g0Var = null;
                    }
                }
                if (g0Var != null) {
                    if (bVar.f13669b == 13) {
                        this.f8537f.getClass();
                        AtomicBoolean atomicBoolean = fb.h.f13692a;
                        StringBuilder o10 = a0.f.o("Error resolution was canceled by the user, original error message: ", fb.b.X(bVar.f13669b), ": ");
                        o10.append(bVar.f13671d);
                        g0Var.e(new Status(17, o10.toString(), null, null));
                    } else {
                        g0Var.e(d(g0Var.f8556c, bVar));
                    }
                } else {
                    Log.wtf("GoogleApiManager", androidx.activity.b.c("Could not find API instance ", i11, " while trying to fail enqueued calls."), new Exception());
                }
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    b.b((Application) context.getApplicationContext());
                    b bVar2 = b.f8514e;
                    bVar2.a(new c0(this));
                    AtomicBoolean atomicBoolean2 = bVar2.f8516b;
                    boolean z11 = atomicBoolean2.get();
                    AtomicBoolean atomicBoolean3 = bVar2.f8515a;
                    if (!z11) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!atomicBoolean2.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            atomicBoolean3.set(true);
                        }
                    }
                    if (!atomicBoolean3.get()) {
                        this.f8532a = 300000L;
                    }
                }
                return true;
            case 7:
                e((com.google.android.gms.common.api.c) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    g0 g0Var4 = (g0) concurrentHashMap.get(message.obj);
                    com.google.android.gms.common.internal.r.d(g0Var4.f8565m.f8544v);
                    if (g0Var4.f8561i) {
                        g0Var4.n();
                    }
                }
                return true;
            case 10:
                w.d dVar = this.u;
                Iterator it3 = dVar.iterator();
                while (true) {
                    g.a aVar = (g.a) it3;
                    if (aVar.hasNext()) {
                        g0 g0Var5 = (g0) concurrentHashMap.remove((a) aVar.next());
                        if (g0Var5 != null) {
                            g0Var5.r();
                        }
                    } else {
                        dVar.clear();
                        return true;
                    }
                }
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    g0 g0Var6 = (g0) concurrentHashMap.get(message.obj);
                    f fVar = g0Var6.f8565m;
                    com.google.android.gms.common.internal.r.d(fVar.f8544v);
                    boolean z12 = g0Var6.f8561i;
                    if (z12) {
                        if (z12) {
                            f fVar2 = g0Var6.f8565m;
                            zau zauVar2 = fVar2.f8544v;
                            a aVar2 = g0Var6.f8556c;
                            zauVar2.removeMessages(11, aVar2);
                            fVar2.f8544v.removeMessages(9, aVar2);
                            g0Var6.f8561i = false;
                        }
                        if (fVar.f8537f.b(fVar.f8536e) == 18) {
                            status = new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null);
                        } else {
                            status = new Status(22, "API failed to connect while resuming due to an unknown error.", null, null);
                        }
                        g0Var6.e(status);
                        g0Var6.f8555b.disconnect("Timing out connection while resuming.");
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ((g0) concurrentHashMap.get(message.obj)).m(true);
                }
                return true;
            case 14:
                z zVar = (z) message.obj;
                a aVar3 = zVar.f8666a;
                boolean containsKey = concurrentHashMap.containsKey(aVar3);
                TaskCompletionSource taskCompletionSource = zVar.f8667b;
                if (!containsKey) {
                    taskCompletionSource.setResult(Boolean.FALSE);
                } else {
                    taskCompletionSource.setResult(Boolean.valueOf(((g0) concurrentHashMap.get(aVar3)).m(false)));
                }
                return true;
            case 15:
                h0 h0Var = (h0) message.obj;
                if (concurrentHashMap.containsKey(h0Var.f8567a)) {
                    g0 g0Var7 = (g0) concurrentHashMap.get(h0Var.f8567a);
                    if (g0Var7.f8562j.contains(h0Var) && !g0Var7.f8561i) {
                        if (!g0Var7.f8555b.isConnected()) {
                            g0Var7.n();
                        } else {
                            g0Var7.g();
                        }
                    }
                }
                return true;
            case 16:
                h0 h0Var2 = (h0) message.obj;
                if (concurrentHashMap.containsKey(h0Var2.f8567a)) {
                    g0 g0Var8 = (g0) concurrentHashMap.get(h0Var2.f8567a);
                    if (g0Var8.f8562j.remove(h0Var2)) {
                        f fVar3 = g0Var8.f8565m;
                        fVar3.f8544v.removeMessages(15, h0Var2);
                        fVar3.f8544v.removeMessages(16, h0Var2);
                        LinkedList linkedList = g0Var8.f8554a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        Iterator it4 = linkedList.iterator();
                        while (true) {
                            boolean hasNext = it4.hasNext();
                            fb.d dVar2 = h0Var2.f8568b;
                            if (hasNext) {
                                l1 l1Var2 = (l1) it4.next();
                                if ((l1Var2 instanceof m0) && (g4 = ((m0) l1Var2).g(g0Var8)) != null) {
                                    int length = g4.length;
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 < length) {
                                            if (com.google.android.gms.common.internal.p.a(g4[i12], dVar2)) {
                                                if (i12 >= 0) {
                                                    z10 = true;
                                                }
                                            } else {
                                                i12++;
                                            }
                                        }
                                    }
                                    z10 = false;
                                    if (z10) {
                                        arrayList.add(l1Var2);
                                    }
                                }
                            } else {
                                int size = arrayList.size();
                                for (int i13 = 0; i13 < size; i13++) {
                                    l1 l1Var3 = (l1) arrayList.get(i13);
                                    linkedList.remove(l1Var3);
                                    l1Var3.b(new UnsupportedApiCallException(dVar2));
                                }
                            }
                        }
                    }
                }
                return true;
            case 17:
                com.google.android.gms.common.internal.v vVar = this.f8534c;
                if (vVar != null) {
                    if (vVar.f8798a > 0 || b()) {
                        if (this.f8535d == null) {
                            this.f8535d = new hb.d(context, com.google.android.gms.common.internal.w.f8800b);
                        }
                        this.f8535d.a(vVar);
                    }
                    this.f8534c = null;
                }
                return true;
            case 18:
                o0 o0Var = (o0) message.obj;
                long j11 = o0Var.f8609c;
                com.google.android.gms.common.internal.o oVar = o0Var.f8607a;
                int i14 = o0Var.f8608b;
                if (j11 == 0) {
                    com.google.android.gms.common.internal.v vVar2 = new com.google.android.gms.common.internal.v(i14, Arrays.asList(oVar));
                    if (this.f8535d == null) {
                        this.f8535d = new hb.d(context, com.google.android.gms.common.internal.w.f8800b);
                    }
                    this.f8535d.a(vVar2);
                } else {
                    com.google.android.gms.common.internal.v vVar3 = this.f8534c;
                    if (vVar3 != null) {
                        List list = vVar3.f8799b;
                        if (vVar3.f8798a == i14 && (list == null || list.size() < o0Var.f8610d)) {
                            com.google.android.gms.common.internal.v vVar4 = this.f8534c;
                            if (vVar4.f8799b == null) {
                                vVar4.f8799b = new ArrayList();
                            }
                            vVar4.f8799b.add(oVar);
                        } else {
                            zauVar.removeMessages(17);
                            com.google.android.gms.common.internal.v vVar5 = this.f8534c;
                            if (vVar5 != null) {
                                if (vVar5.f8798a > 0 || b()) {
                                    if (this.f8535d == null) {
                                        this.f8535d = new hb.d(context, com.google.android.gms.common.internal.w.f8800b);
                                    }
                                    this.f8535d.a(vVar5);
                                }
                                this.f8534c = null;
                            }
                        }
                    }
                    if (this.f8534c == null) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(oVar);
                        this.f8534c = new com.google.android.gms.common.internal.v(i14, arrayList2);
                        zauVar.sendMessageDelayed(zauVar.obtainMessage(17), o0Var.f8609c);
                    }
                }
                return true;
            case 19:
                this.f8533b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i10);
                return false;
        }
    }

    public final void i(@NonNull fb.b bVar, int i10) {
        if (!c(bVar, i10)) {
            zau zauVar = this.f8544v;
            zauVar.sendMessage(zauVar.obtainMessage(5, i10, 0, bVar));
        }
    }
}
