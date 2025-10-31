package k5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import g5.d;
import g5.l;
import g5.m;
import g5.q;
import h5.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import k5.a;
import kotlin.jvm.internal.Intrinsics;
import p5.s;
import p5.v;
import q5.i;

/* compiled from: SystemJobScheduler.java */
/* loaded from: classes.dex */
public final class b implements t {

    /* renamed from: f, reason: collision with root package name */
    public static final String f20595f = l.f("SystemJobScheduler");

    /* renamed from: a, reason: collision with root package name */
    public final Context f20596a;

    /* renamed from: b, reason: collision with root package name */
    public final JobScheduler f20597b;

    /* renamed from: c, reason: collision with root package name */
    public final a f20598c;

    /* renamed from: d, reason: collision with root package name */
    public final WorkDatabase f20599d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.work.a f20600e;

    public b(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull androidx.work.a aVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        a aVar2 = new a(context, aVar.f5979c);
        this.f20596a = context;
        this.f20597b = jobScheduler;
        this.f20598c = aVar2;
        this.f20599d = workDatabase;
        this.f20600e = aVar;
    }

    public static void b(@NonNull JobScheduler jobScheduler, int i10) {
        try {
            jobScheduler.cancel(i10);
        } catch (Throwable th2) {
            l.d().c(f20595f, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i10)), th2);
        }
    }

    public static ArrayList e(@NonNull Context context, @NonNull JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th2) {
            l.d().c(f20595f, "getAllPendingJobs() is not reliable on this device.", th2);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static p5.l f(@NonNull JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras != null) {
            try {
                if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                    return new p5.l(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
                }
                return null;
            } catch (NullPointerException unused) {
                return null;
            }
        }
        return null;
    }

    @Override // h5.t
    public final boolean a() {
        return true;
    }

    @Override // h5.t
    public final void c(@NonNull String str) {
        ArrayList arrayList;
        Context context = this.f20596a;
        JobScheduler jobScheduler = this.f20597b;
        ArrayList e10 = e(context, jobScheduler);
        if (e10 == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                p5.l f10 = f(jobInfo);
                if (f10 != null && str.equals(f10.f27060a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                b(jobScheduler, ((Integer) it2.next()).intValue());
            }
            this.f20599d.r().i(str);
        }
    }

    @Override // h5.t
    public final void d(@NonNull s... sVarArr) {
        int intValue;
        androidx.work.a aVar = this.f20600e;
        WorkDatabase workDatabase = this.f20599d;
        final i iVar = new i(workDatabase);
        for (s sVar : sVarArr) {
            workDatabase.c();
            try {
                s t7 = workDatabase.u().t(sVar.f27069a);
                String str = f20595f;
                String str2 = sVar.f27069a;
                if (t7 == null) {
                    l.d().g(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.n();
                } else if (t7.f27070b != g5.s.ENQUEUED) {
                    l.d().g(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    workDatabase.n();
                } else {
                    p5.l generationalId = v.a(sVar);
                    p5.i h = workDatabase.r().h(generationalId);
                    if (h != null) {
                        intValue = h.f27055c;
                    } else {
                        aVar.getClass();
                        final int i10 = aVar.h;
                        Object m4 = iVar.f28123a.m(new Callable() { // from class: q5.h

                            /* renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ int f28121b = 0;

                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                boolean z10;
                                i this$0 = i.this;
                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                int a10 = j.a(this$0.f28123a, "next_job_scheduler_id");
                                int i11 = this.f28121b;
                                if (i11 <= a10 && a10 <= i10) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (!z10) {
                                    this$0.f28123a.q().b(new p5.d(Long.valueOf(i11 + 1), "next_job_scheduler_id"));
                                    a10 = i11;
                                }
                                return Integer.valueOf(a10);
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(m4, "workDatabase.runInTransa…            id\n        })");
                        intValue = ((Number) m4).intValue();
                    }
                    if (h == null) {
                        Intrinsics.checkNotNullParameter(generationalId, "generationalId");
                        workDatabase.r().d(new p5.i(generationalId.f27060a, generationalId.f27061b, intValue));
                    }
                    g(sVar, intValue);
                    workDatabase.n();
                }
                workDatabase.j();
            } catch (Throwable th2) {
                workDatabase.j();
                throw th2;
            }
        }
    }

    public final void g(@NonNull s sVar, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        JobScheduler jobScheduler = this.f20597b;
        a aVar = this.f20598c;
        aVar.getClass();
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = sVar.f27069a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", sVar.f27087t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", sVar.c());
        JobInfo.Builder builder = new JobInfo.Builder(i10, aVar.f20592a);
        d dVar = sVar.f27077j;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(dVar.f14598b);
        boolean z12 = dVar.f14599c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z12).setExtras(persistableBundle);
        int i14 = Build.VERSION.SDK_INT;
        m mVar = dVar.f14597a;
        if (i14 >= 30 && mVar == m.TEMPORARILY_UNMETERED) {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        } else {
            int i15 = a.C0269a.f20594a[mVar.ordinal()];
            if (i15 != 1) {
                if (i15 != 2) {
                    if (i15 != 3) {
                        if (i15 != 4) {
                            if (i15 != 5) {
                                l.d().a(a.f20591c, "API version too low. Cannot convert network type value " + mVar);
                            } else {
                                i11 = 4;
                            }
                        } else {
                            i11 = 3;
                        }
                    } else {
                        i11 = 2;
                    }
                }
                i11 = 1;
            } else {
                i11 = 0;
            }
            extras.setRequiredNetworkType(i11);
        }
        if (!z12) {
            if (sVar.f27079l == g5.a.LINEAR) {
                i13 = 0;
            } else {
                i13 = 1;
            }
            extras.setBackoffCriteria(sVar.f27080m, i13);
        }
        long max = Math.max(sVar.a() - aVar.f20593b.d(), 0L);
        if (i14 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!sVar.f27084q) {
            extras.setImportantWhileForeground(true);
        }
        if (dVar.a()) {
            for (d.a aVar2 : dVar.h) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(aVar2.f14604a, aVar2.f14605b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(dVar.f14602f);
            extras.setTriggerContentMaxDelay(dVar.f14603g);
        }
        extras.setPersisted(false);
        int i16 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(dVar.f14600d);
        extras.setRequiresStorageNotLow(dVar.f14601e);
        if (sVar.f27078k > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (max > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (i16 >= 31 && sVar.f27084q && !z10 && !z11) {
            extras.setExpedited(true);
        }
        JobInfo build = extras.build();
        String str2 = f20595f;
        l.d().a(str2, "Scheduling work ID " + str + "Job ID " + i10);
        try {
            if (jobScheduler.schedule(build) == 0) {
                l.d().g(str2, "Unable to schedule work ID " + str);
                if (sVar.f27084q && sVar.f27085r == q.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    sVar.f27084q = false;
                    l.d().a(str2, String.format("Scheduling a non-expedited job (work ID %s)", str));
                    g(sVar, i10);
                }
            }
        } catch (IllegalStateException e10) {
            ArrayList e11 = e(this.f20596a, jobScheduler);
            if (e11 != null) {
                i12 = e11.size();
            } else {
                i12 = 0;
            }
            String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(i12), Integer.valueOf(this.f20599d.u().l().size()), Integer.valueOf(this.f20600e.f5985j));
            l.d().b(str2, format);
            throw new IllegalStateException(format, e10);
        } catch (Throwable th2) {
            l.d().c(str2, "Unable to schedule " + sVar, th2);
        }
    }
}
