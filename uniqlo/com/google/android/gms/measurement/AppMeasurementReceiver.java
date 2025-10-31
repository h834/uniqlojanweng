package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.legacy.content.WakefulBroadcastReceiver;
import yb.d2;
import yb.p1;
import yb.w0;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class AppMeasurementReceiver extends WakefulBroadcastReceiver implements p1.a {

    /* renamed from: c, reason: collision with root package name */
    public p1 f8901c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(@NonNull Context context, @NonNull Intent intent) {
        if (this.f8901c == null) {
            this.f8901c = new p1(this);
        }
        p1 p1Var = this.f8901c;
        p1Var.getClass();
        w0 w0Var = d2.a(context, null, null).f36894q;
        d2.d(w0Var);
        if (intent == null) {
            w0Var.f37407r.a("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        w0Var.f37411w.b("Local receiver got", action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
            className.setAction("com.google.android.gms.measurement.UPLOAD");
            w0Var.f37411w.a("Starting wakeful intent.");
            ((AppMeasurementReceiver) p1Var.f37193a).getClass();
            SparseArray<PowerManager.WakeLock> sparseArray = WakefulBroadcastReceiver.f3680a;
            synchronized (sparseArray) {
                int i10 = WakefulBroadcastReceiver.f3681b;
                int i11 = i10 + 1;
                WakefulBroadcastReceiver.f3681b = i11;
                if (i11 <= 0) {
                    WakefulBroadcastReceiver.f3681b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i10);
                ComponentName startService = context.startService(className);
                if (startService != null) {
                    PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                    newWakeLock.setReferenceCounted(false);
                    newWakeLock.acquire(60000L);
                    sparseArray.put(i10, newWakeLock);
                    return;
                }
                return;
            }
        }
        if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
            w0Var.f37407r.a("Install Referrer Broadcasts are deprecated");
        }
    }
}
