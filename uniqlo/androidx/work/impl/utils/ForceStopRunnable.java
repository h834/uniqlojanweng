package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import g5.l;
import h5.b0;
import h5.l0;
import h5.v;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k5.b;
import kotlin.jvm.internal.Intrinsics;
import p5.d;
import p5.q;
import p5.s;
import p5.t;
import q5.o;
import q5.p;
import r0.m;

/* loaded from: classes.dex */
public final class ForceStopRunnable implements Runnable {

    /* renamed from: e, reason: collision with root package name */
    public static final String f6085e = l.f("ForceStopRunnable");

    /* renamed from: f, reason: collision with root package name */
    public static final long f6086f = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: a, reason: collision with root package name */
    public final Context f6087a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f6088b;

    /* renamed from: c, reason: collision with root package name */
    public final o f6089c;

    /* renamed from: d, reason: collision with root package name */
    public int f6090d = 0;

    /* loaded from: classes.dex */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {

        /* renamed from: a, reason: collision with root package name */
        public static final String f6091a = l.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public final void onReceive(@NonNull Context context, Intent intent) {
            if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                if (((l.a) l.d()).f14615c <= 2) {
                    Log.v(f6091a, "Rescheduling alarm that keeps track of force-stops.");
                }
                ForceStopRunnable.c(context);
            }
        }
    }

    public ForceStopRunnable(@NonNull Context context, @NonNull l0 l0Var) {
        this.f6087a = context.getApplicationContext();
        this.f6088b = l0Var;
        this.f6089c = l0Var.f15498g;
    }

    public static void c(Context context) {
        int i10;
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        if (Build.VERSION.SDK_INT >= 31) {
            i10 = 167772160;
        } else {
            i10 = 134217728;
        }
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i10);
        long currentTimeMillis = System.currentTimeMillis() + f6086f;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        int i12;
        PendingIntent broadcast;
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        o oVar = this.f6089c;
        l0 l0Var = this.f6088b;
        WorkDatabase workDatabase = l0Var.f15494c;
        String str = b.f20595f;
        Context context = this.f6087a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        ArrayList e10 = b.e(context, jobScheduler);
        ArrayList c10 = workDatabase.r().c();
        if (e10 != null) {
            i10 = e10.size();
        } else {
            i10 = 0;
        }
        HashSet hashSet = new HashSet(i10);
        if (e10 != null && !e10.isEmpty()) {
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                JobInfo jobInfo = (JobInfo) it.next();
                p5.l f10 = b.f(jobInfo);
                if (f10 != null) {
                    hashSet.add(f10.f27060a);
                } else {
                    b.b(jobScheduler, jobInfo.getId());
                }
            }
        }
        Iterator it2 = c10.iterator();
        while (true) {
            if (it2.hasNext()) {
                if (!hashSet.contains((String) it2.next())) {
                    l.d().a(b.f20595f, "Reconciling jobs");
                    z10 = true;
                    break;
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            workDatabase.c();
            try {
                t u = workDatabase.u();
                Iterator it3 = c10.iterator();
                while (it3.hasNext()) {
                    u.e(-1L, (String) it3.next());
                }
                workDatabase.n();
            } finally {
            }
        }
        workDatabase = l0Var.f15494c;
        t u10 = workDatabase.u();
        q t7 = workDatabase.t();
        workDatabase.c();
        try {
            ArrayList<s> n10 = u10.n();
            if (n10 != null && !n10.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                for (s sVar : n10) {
                    g5.s sVar2 = g5.s.ENQUEUED;
                    String str2 = sVar.f27069a;
                    u10.h(sVar2, str2);
                    u10.o(-512, str2);
                    u10.e(-1L, str2);
                }
            }
            t7.b();
            workDatabase.n();
            if (!z11 && !z10) {
                z12 = false;
            } else {
                z12 = true;
            }
            o oVar2 = l0Var.f15498g;
            Long a10 = oVar2.f28125a.q().a("reschedule_needed");
            if (a10 != null && a10.longValue() == 1) {
                z13 = true;
            } else {
                z13 = false;
            }
            long j10 = 0;
            String str3 = f6085e;
            if (z13) {
                l.d().a(str3, "Rescheduling Workers.");
                l0Var.f();
                oVar2.getClass();
                Intrinsics.checkNotNullParameter("reschedule_needed", "key");
                oVar2.f28125a.q().b(new d(0L, "reschedule_needed"));
                return;
            }
            try {
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 31) {
                    i12 = 570425344;
                } else {
                    i12 = 536870912;
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
                intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                broadcast = PendingIntent.getBroadcast(context, -1, intent, i12);
            } catch (IllegalArgumentException | SecurityException e11) {
                if (((l.a) l.d()).f14615c <= 5) {
                    Log.w(str3, "Ignoring exception", e11);
                }
            }
            if (i11 >= 30) {
                if (broadcast != null) {
                    broadcast.cancel();
                }
                historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    Long a11 = oVar.f28125a.q().a("last_force_stop_ms");
                    if (a11 != null) {
                        j10 = a11.longValue();
                    }
                    for (int i13 = 0; i13 < historicalProcessExitReasons.size(); i13++) {
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) historicalProcessExitReasons.get(i13);
                        reason = applicationExitInfo.getReason();
                        if (reason == 10) {
                            timestamp = applicationExitInfo.getTimestamp();
                            if (timestamp >= j10) {
                                z14 = true;
                                break;
                            }
                        }
                    }
                }
            } else if (broadcast == null) {
                c(context);
                z14 = true;
                a aVar = l0Var.f15493b;
                if (!z14) {
                    l.d().a(str3, "Application was force-stopped, rescheduling.");
                    l0Var.f();
                    aVar.f5979c.getClass();
                    long currentTimeMillis = System.currentTimeMillis();
                    oVar.getClass();
                    oVar.f28125a.q().b(new d(Long.valueOf(currentTimeMillis), "last_force_stop_ms"));
                    return;
                }
                if (z12) {
                    l.d().a(str3, "Found unfinished work, scheduling it.");
                    v.b(aVar, workDatabase, l0Var.f15496e);
                    return;
                }
                return;
            }
            z14 = false;
            a aVar2 = l0Var.f15493b;
            if (!z14) {
            }
        } finally {
        }
    }

    public final boolean b() {
        a aVar = this.f6088b.f15493b;
        aVar.getClass();
        boolean isEmpty = TextUtils.isEmpty(null);
        String str = f6085e;
        if (isEmpty) {
            l.d().a(str, "The default process name was not specified.");
            return true;
        }
        boolean a10 = p.a(this.f6087a, aVar);
        l.d().a(str, "Is default app process = " + a10);
        return a10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Context context = this.f6087a;
        String str2 = f6085e;
        l0 l0Var = this.f6088b;
        try {
            if (!b()) {
                return;
            }
            while (true) {
                try {
                    b0.a(context);
                    l.d().a(str2, "Performing cleanup operations.");
                    try {
                        a();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e10) {
                        int i10 = this.f6090d + 1;
                        this.f6090d = i10;
                        if (i10 >= 3) {
                            if (m.a(context)) {
                                str = "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.";
                            } else {
                                str = "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            }
                            l.d().c(str2, str, e10);
                            IllegalStateException illegalStateException = new IllegalStateException(str, e10);
                            l0Var.f15493b.getClass();
                            throw illegalStateException;
                        }
                        long j10 = i10 * 300;
                        String str3 = "Retrying after " + j10;
                        if (((l.a) l.d()).f14615c <= 3) {
                            Log.d(str2, str3, e10);
                        }
                        try {
                            Thread.sleep(this.f6090d * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e11) {
                    l.d().b(str2, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e11);
                    l0Var.f15493b.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            l0Var.e();
        }
    }
}
