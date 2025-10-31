package yb;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.zzcw;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class n5 extends o5 {

    /* renamed from: e, reason: collision with root package name */
    public final AlarmManager f37165e;

    /* renamed from: f, reason: collision with root package name */
    public p3 f37166f;

    /* renamed from: i, reason: collision with root package name */
    public Integer f37167i;

    public n5(s5 s5Var) {
        super(s5Var);
        this.f37165e = (AlarmManager) zza().getSystemService("alarm");
    }

    @Override // yb.o5
    public final boolean o() {
        AlarmManager alarmManager = this.f37165e;
        if (alarmManager != null) {
            alarmManager.cancel(r());
        }
        JobScheduler jobScheduler = (JobScheduler) zza().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(q());
            return false;
        }
        return false;
    }

    public final void p() {
        m();
        zzj().f37411w.a("Unscheduling upload");
        AlarmManager alarmManager = this.f37165e;
        if (alarmManager != null) {
            alarmManager.cancel(r());
        }
        s().a();
        JobScheduler jobScheduler = (JobScheduler) zza().getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(q());
        }
    }

    public final int q() {
        if (this.f37167i == null) {
            this.f37167i = Integer.valueOf(("measurement" + zza().getPackageName()).hashCode());
        }
        return this.f37167i.intValue();
    }

    public final PendingIntent r() {
        Context zza = zza();
        return zzcw.zza(zza, 0, new Intent().setClassName(zza, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), zzcw.zza);
    }

    public final p s() {
        if (this.f37166f == null) {
            this.f37166f = new p3(this, this.f37204c.f37288t, 2);
        }
        return this.f37166f;
    }
}
