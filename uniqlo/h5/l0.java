package h5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import g5.l;
import h2.v0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: WorkManagerImpl.java */
/* loaded from: classes.dex */
public final class l0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: k, reason: collision with root package name */
    public static l0 f15489k;

    /* renamed from: l, reason: collision with root package name */
    public static l0 f15490l;

    /* renamed from: m, reason: collision with root package name */
    public static final Object f15491m;

    /* renamed from: a, reason: collision with root package name */
    public final Context f15492a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.work.a f15493b;

    /* renamed from: c, reason: collision with root package name */
    public final WorkDatabase f15494c;

    /* renamed from: d, reason: collision with root package name */
    public final s5.b f15495d;

    /* renamed from: e, reason: collision with root package name */
    public final List<t> f15496e;

    /* renamed from: f, reason: collision with root package name */
    public final r f15497f;

    /* renamed from: g, reason: collision with root package name */
    public final q5.o f15498g;
    public boolean h = false;

    /* renamed from: i, reason: collision with root package name */
    public BroadcastReceiver.PendingResult f15499i;

    /* renamed from: j, reason: collision with root package name */
    public final n5.l f15500j;

    /* compiled from: WorkManagerImpl.java */
    /* loaded from: classes.dex */
    public static class a {
        public static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    static {
        g5.l.f("WorkManagerImpl");
        f15489k = null;
        f15490l = null;
        f15491m = new Object();
    }

    public l0(@NonNull Context context, @NonNull final androidx.work.a aVar, @NonNull s5.b bVar, @NonNull final WorkDatabase workDatabase, @NonNull final List<t> list, @NonNull r rVar, @NonNull n5.l lVar) {
        Context applicationContext = context.getApplicationContext();
        if (!a.a(applicationContext)) {
            l.a aVar2 = new l.a(aVar.f5983g);
            synchronized (g5.l.f14613a) {
                g5.l.f14614b = aVar2;
            }
            this.f15492a = applicationContext;
            this.f15495d = bVar;
            this.f15494c = workDatabase;
            this.f15497f = rVar;
            this.f15500j = lVar;
            this.f15493b = aVar;
            this.f15496e = list;
            this.f15498g = new q5.o(workDatabase);
            final q5.q c10 = bVar.c();
            String str = v.f15557a;
            rVar.a(new d() { // from class: h5.u
                @Override // h5.d
                public final void e(p5.l lVar2, boolean z10) {
                    c10.execute(new v0(list, lVar2, aVar, workDatabase, 1));
                }
            });
            bVar.d(new ForceStopRunnable(applicationContext, this));
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static l0 c(@NonNull Context context) {
        l0 l0Var;
        Object obj = f15491m;
        synchronized (obj) {
            synchronized (obj) {
                l0Var = f15489k;
                if (l0Var == null) {
                    l0Var = f15490l;
                }
            }
            return l0Var;
        }
        if (l0Var == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext instanceof a.b) {
                d(applicationContext, ((a.b) applicationContext).b());
                l0Var = c(applicationContext);
            } else {
                throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
            }
        }
        return l0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0016, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001c, code lost:
    
        if (h5.l0.f15490l != null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        h5.l0.f15490l = h5.n0.a(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0024, code lost:
    
        h5.l0.f15489k = h5.l0.f15490l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(@NonNull Context context, @NonNull androidx.work.a aVar) {
        synchronized (f15491m) {
            l0 l0Var = f15489k;
            if (l0Var != null && f15490l != null) {
                throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
            }
        }
    }

    @NonNull
    public final g5.p a(@NonNull List<? extends g5.t> list) {
        if (!list.isEmpty()) {
            return new y(this, null, g5.e.KEEP, list).e0();
        }
        throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
    }

    @NonNull
    public final g5.p b(@NonNull String str, @NonNull g5.e eVar, @NonNull List<g5.o> list) {
        return new y(this, str, eVar, list).e0();
    }

    public final void e() {
        synchronized (f15491m) {
            this.h = true;
            BroadcastReceiver.PendingResult pendingResult = this.f15499i;
            if (pendingResult != null) {
                pendingResult.finish();
                this.f15499i = null;
            }
        }
    }

    public final void f() {
        ArrayList e10;
        String str = k5.b.f20595f;
        Context context = this.f15492a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (e10 = k5.b.e(context, jobScheduler)) != null && !e10.isEmpty()) {
            Iterator it = e10.iterator();
            while (it.hasNext()) {
                k5.b.b(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.f15494c;
        workDatabase.u().z();
        v.b(this.f15493b, workDatabase, this.f15496e);
    }
}
