package com.google.android.gms.measurement;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.internal.s1;
import eb.n;
import yb.a5;
import yb.d2;
import yb.d5;
import yb.s5;
import yb.w0;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements d5 {

    /* renamed from: a, reason: collision with root package name */
    public a5<AppMeasurementJobService> f8900a;

    @Override // yb.d5
    public final void b(@NonNull JobParameters jobParameters) {
        jobFinished(jobParameters, false);
    }

    public final a5<AppMeasurementJobService> c() {
        if (this.f8900a == null) {
            this.f8900a = new a5<>(this);
        }
        return this.f8900a;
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

    @Override // android.app.job.JobService
    public final boolean onStartJob(@NonNull JobParameters jobParameters) {
        a5<AppMeasurementJobService> c10 = c();
        w0 w0Var = d2.a(c10.f36773a, null, null).f36894q;
        d2.d(w0Var);
        String string = jobParameters.getExtras().getString("action");
        w0Var.f37411w.b("Local AppMeasurementJobService called. action", string);
        if ("com.google.android.gms.measurement.UPLOAD".equals(string)) {
            s1 s1Var = new s1(c10, w0Var, jobParameters);
            s5 h = s5.h(c10.f36773a);
            h.zzl().r(new n(h, s1Var));
            return true;
        }
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(@NonNull JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public final boolean onUnbind(@NonNull Intent intent) {
        c().c(intent);
        return true;
    }

    @Override // yb.d5
    public final boolean zza(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // yb.d5
    public final void a(@NonNull Intent intent) {
    }
}
