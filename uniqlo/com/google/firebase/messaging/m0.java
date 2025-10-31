package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: WithinAppServiceConnection.java */
/* loaded from: classes2.dex */
public final class m0 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f10037a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f10038b;

    /* renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f10039c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f10040d;

    /* renamed from: e, reason: collision with root package name */
    public k0 f10041e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f10042f;

    /* compiled from: WithinAppServiceConnection.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Intent f10043a;

        /* renamed from: b, reason: collision with root package name */
        public final TaskCompletionSource<Void> f10044b = new TaskCompletionSource<>();

        public a(Intent intent) {
            this.f10043a = intent;
        }
    }

    public m0(Context context) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(0, new nb.b("Firebase-FirebaseInstanceIdServiceConnection"));
        this.f10040d = new ArrayDeque();
        this.f10042f = false;
        Context applicationContext = context.getApplicationContext();
        this.f10037a = applicationContext;
        this.f10038b = new Intent("com.google.firebase.MESSAGING_EVENT").setPackage(applicationContext.getPackageName());
        this.f10039c = scheduledThreadPoolExecutor;
    }

    public final synchronized void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "flush queue called");
        }
        while (!this.f10040d.isEmpty()) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "found intent to be delivered");
            }
            k0 k0Var = this.f10041e;
            if (k0Var != null && k0Var.isBinderAlive()) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    Log.d("FirebaseMessaging", "binder is alive, sending the intent.");
                }
                this.f10041e.a((a) this.f10040d.poll());
            } else {
                c();
                return;
            }
        }
    }

    public final synchronized Task<Void> b(Intent intent) {
        a aVar;
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "new intent queued in the bind-strategy delivery");
        }
        aVar = new a(intent);
        ScheduledExecutorService scheduledExecutorService = this.f10039c;
        final ScheduledFuture<?> schedule = scheduledExecutorService.schedule(new androidx.activity.l(aVar, 19), 20L, TimeUnit.SECONDS);
        aVar.f10044b.getTask().addOnCompleteListener(scheduledExecutorService, new OnCompleteListener() { // from class: com.google.firebase.messaging.l0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                schedule.cancel(false);
            }
        });
        this.f10040d.add(aVar);
        a();
        return aVar.f10044b.getTask();
    }

    public final void c() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            StringBuilder sb2 = new StringBuilder("binder is dead. start connection? ");
            sb2.append(!this.f10042f);
            Log.d("FirebaseMessaging", sb2.toString());
        }
        if (this.f10042f) {
            return;
        }
        this.f10042f = true;
        try {
        } catch (SecurityException e10) {
            Log.e("FirebaseMessaging", "Exception while binding the service", e10);
        }
        if (lb.a.b().a(this.f10037a, this.f10038b, this, 65)) {
            return;
        }
        Log.e("FirebaseMessaging", "binding to the service failed");
        this.f10042f = false;
        while (true) {
            ArrayDeque arrayDeque = this.f10040d;
            if (!arrayDeque.isEmpty()) {
                ((a) arrayDeque.poll()).f10044b.trySetResult(null);
            } else {
                return;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceConnected: " + componentName);
        }
        this.f10042f = false;
        if (!(iBinder instanceof k0)) {
            Log.e("FirebaseMessaging", "Invalid service connection: " + iBinder);
            while (true) {
                ArrayDeque arrayDeque = this.f10040d;
                if (!arrayDeque.isEmpty()) {
                    ((a) arrayDeque.poll()).f10044b.trySetResult(null);
                } else {
                    return;
                }
            }
        } else {
            this.f10041e = (k0) iBinder;
            a();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "onServiceDisconnected: " + componentName);
        }
        a();
    }
}
