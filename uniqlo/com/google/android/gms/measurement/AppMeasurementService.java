package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.legacy.content.WakefulBroadcastReceiver;
import eb.n;
import yb.a5;
import yb.d2;
import yb.d5;
import yb.h2;
import yb.s5;
import yb.w0;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements d5 {

    /* renamed from: a, reason: collision with root package name */
    public a5<AppMeasurementService> f8902a;

    @Override // yb.d5
    public final void a(@NonNull Intent intent) {
        SparseArray<PowerManager.WakeLock> sparseArray = WakefulBroadcastReceiver.f3680a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra != 0) {
            SparseArray<PowerManager.WakeLock> sparseArray2 = WakefulBroadcastReceiver.f3680a;
            synchronized (sparseArray2) {
                PowerManager.WakeLock wakeLock = sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            }
        }
    }

    @Override // yb.d5
    public final void b(@NonNull JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final a5<AppMeasurementService> c() {
        if (this.f8902a == null) {
            this.f8902a = new a5<>(this);
        }
        return this.f8902a;
    }

    @Override // android.app.Service
    public final IBinder onBind(@NonNull Intent intent) {
        a5<AppMeasurementService> c10 = c();
        if (intent == null) {
            c10.b().f37404i.a("onBind called with null intent");
            return null;
        }
        c10.getClass();
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new h2(s5.h(c10.f36773a));
        }
        c10.b().f37407r.b("onBind received unknown action", action);
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        w0 w0Var = d2.a(c().f36773a, null, null).f36894q;
        d2.d(w0Var);
        w0Var.f37411w.a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        w0 w0Var = d2.a(c().f36773a, null, null).f36894q;
        d2.d(w0Var);
        w0Var.f37411w.a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(@NonNull Intent intent) {
        c().a(intent);
    }

    @Override // android.app.Service
    public final int onStartCommand(@NonNull final Intent intent, int i10, final int i11) {
        final a5<AppMeasurementService> c10 = c();
        final w0 w0Var = d2.a(c10.f36773a, null, null).f36894q;
        d2.d(w0Var);
        if (intent == null) {
            w0Var.f37407r.a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        w0Var.f37411w.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Runnable runnable = new Runnable() { // from class: yb.b5
                @Override // java.lang.Runnable
                public final void run() {
                    a5 a5Var = a5.this;
                    d5 d5Var = a5Var.f36773a;
                    int i12 = i11;
                    if (d5Var.zza(i12)) {
                        w0Var.f37411w.b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i12));
                        a5Var.b().f37411w.a("Completed wakeful intent.");
                        d5Var.a(intent);
                    }
                }
            };
            s5 h = s5.h(c10.f36773a);
            h.zzl().r(new n(h, runnable));
            return 2;
        }
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(@NonNull Intent intent) {
        c().c(intent);
        return true;
    }

    @Override // yb.d5
    public final boolean zza(int i10) {
        return stopSelfResult(i10);
    }
}
