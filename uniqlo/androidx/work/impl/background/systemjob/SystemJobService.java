package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import g5.l;
import h5.d;
import h5.k0;
import h5.l0;
import h5.r;
import h5.w;
import h5.x;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public class SystemJobService extends JobService implements d {

    /* renamed from: e, reason: collision with root package name */
    public static final String f6058e = l.f("SystemJobService");

    /* renamed from: a, reason: collision with root package name */
    public l0 f6059a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6060b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final x f6061c = new x();

    /* renamed from: d, reason: collision with root package name */
    public k0 f6062d;

    /* loaded from: classes.dex */
    public static class a {
        public static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        public static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public static int a(JobParameters jobParameters) {
            int stopReason;
            stopReason = jobParameters.getStopReason();
            String str = SystemJobService.f6058e;
            switch (stopReason) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    return stopReason;
                default:
                    return -512;
            }
        }
    }

    public static p5.l a(@NonNull JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras != null && extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return new p5.l(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // h5.d
    public final void e(@NonNull p5.l lVar, boolean z10) {
        JobParameters jobParameters;
        l.d().a(f6058e, lVar.f27060a + " executed on JobScheduler");
        synchronized (this.f6060b) {
            jobParameters = (JobParameters) this.f6060b.remove(lVar);
        }
        this.f6061c.b(lVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z10);
        }
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        try {
            l0 c10 = l0.c(getApplicationContext());
            this.f6059a = c10;
            r rVar = c10.f15497f;
            this.f6062d = new k0(rVar, c10.f15495d);
            rVar.a(this);
        } catch (IllegalStateException e10) {
            if (Application.class.equals(getApplication().getClass())) {
                l.d().g(f6058e, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        l0 l0Var = this.f6059a;
        if (l0Var != null) {
            r rVar = l0Var.f15497f;
            synchronized (rVar.f15527k) {
                rVar.f15526j.remove(this);
            }
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(@NonNull JobParameters jobParameters) {
        if (this.f6059a == null) {
            l.d().a(f6058e, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        p5.l a10 = a(jobParameters);
        if (a10 == null) {
            l.d().b(f6058e, "WorkSpec id not found!");
            return false;
        }
        synchronized (this.f6060b) {
            if (this.f6060b.containsKey(a10)) {
                l.d().a(f6058e, "Job is already being executed by SystemJobService: " + a10);
                return false;
            }
            l.d().a(f6058e, "onStartJob for " + a10);
            this.f6060b.put(a10, jobParameters);
            WorkerParameters.a aVar = new WorkerParameters.a();
            if (a.b(jobParameters) != null) {
                aVar.f5976b = Arrays.asList(a.b(jobParameters));
            }
            if (a.a(jobParameters) != null) {
                aVar.f5975a = Arrays.asList(a.a(jobParameters));
            }
            b.a(jobParameters);
            this.f6062d.e(this.f6061c.d(a10), aVar);
            return true;
        }
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(@NonNull JobParameters jobParameters) {
        boolean contains;
        int i10;
        if (this.f6059a == null) {
            l.d().a(f6058e, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        p5.l a10 = a(jobParameters);
        if (a10 == null) {
            l.d().b(f6058e, "WorkSpec id not found!");
            return false;
        }
        l.d().a(f6058e, "onStopJob for " + a10);
        synchronized (this.f6060b) {
            this.f6060b.remove(a10);
        }
        w workSpecId = this.f6061c.b(a10);
        if (workSpecId != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                i10 = c.a(jobParameters);
            } else {
                i10 = -512;
            }
            k0 k0Var = this.f6062d;
            k0Var.getClass();
            Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
            k0Var.d(workSpecId, i10);
        }
        r rVar = this.f6059a.f15497f;
        String str = a10.f27060a;
        synchronized (rVar.f15527k) {
            contains = rVar.f15525i.contains(str);
        }
        return !contains;
    }
}
