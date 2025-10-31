package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import g5.l;
import h5.j0;
import h5.k0;
import h5.l0;
import h5.r;
import h5.x;
import java.util.ArrayList;
import java.util.Iterator;
import q5.a0;
import q5.q;
import q5.u;
import s5.c;

/* compiled from: SystemAlarmDispatcher.java */
/* loaded from: classes.dex */
public final class d implements h5.d {

    /* renamed from: s, reason: collision with root package name */
    public static final String f6042s = l.f("SystemAlarmDispatcher");

    /* renamed from: a, reason: collision with root package name */
    public final Context f6043a;

    /* renamed from: b, reason: collision with root package name */
    public final s5.b f6044b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f6045c;

    /* renamed from: d, reason: collision with root package name */
    public final r f6046d;

    /* renamed from: e, reason: collision with root package name */
    public final l0 f6047e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.work.impl.background.systemalarm.a f6048f;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f6049i;

    /* renamed from: p, reason: collision with root package name */
    public Intent f6050p;

    /* renamed from: q, reason: collision with root package name */
    public c f6051q;

    /* renamed from: r, reason: collision with root package name */
    public final j0 f6052r;

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.a b9;
            RunnableC0059d runnableC0059d;
            synchronized (d.this.f6049i) {
                d dVar = d.this;
                dVar.f6050p = (Intent) dVar.f6049i.get(0);
            }
            Intent intent = d.this.f6050p;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = d.this.f6050p.getIntExtra("KEY_START_ID", 0);
                l d5 = l.d();
                String str = d.f6042s;
                d5.a(str, "Processing command " + d.this.f6050p + ", " + intExtra);
                PowerManager.WakeLock a10 = u.a(d.this.f6043a, action + " (" + intExtra + ")");
                try {
                    l.d().a(str, "Acquiring operation wake lock (" + action + ") " + a10);
                    a10.acquire();
                    d dVar2 = d.this;
                    dVar2.f6048f.a(intExtra, dVar2.f6050p, dVar2);
                    l.d().a(str, "Releasing operation wake lock (" + action + ") " + a10);
                    a10.release();
                    b9 = d.this.f6044b.b();
                    runnableC0059d = new RunnableC0059d(d.this);
                } catch (Throwable th2) {
                    try {
                        l d10 = l.d();
                        String str2 = d.f6042s;
                        d10.c(str2, "Unexpected error in onHandleIntent", th2);
                        l.d().a(str2, "Releasing operation wake lock (" + action + ") " + a10);
                        a10.release();
                        b9 = d.this.f6044b.b();
                        runnableC0059d = new RunnableC0059d(d.this);
                    } catch (Throwable th3) {
                        l.d().a(d.f6042s, "Releasing operation wake lock (" + action + ") " + a10);
                        a10.release();
                        d.this.f6044b.b().execute(new RunnableC0059d(d.this));
                        throw th3;
                    }
                }
                b9.execute(runnableC0059d);
            }
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final d f6054a;

        /* renamed from: b, reason: collision with root package name */
        public final Intent f6055b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6056c;

        public b(int i10, @NonNull Intent intent, @NonNull d dVar) {
            this.f6054a = dVar;
            this.f6055b = intent;
            this.f6056c = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f6054a.a(this.f6055b, this.f6056c);
        }
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* loaded from: classes.dex */
    public interface c {
    }

    /* compiled from: SystemAlarmDispatcher.java */
    /* renamed from: androidx.work.impl.background.systemalarm.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class RunnableC0059d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final d f6057a;

        public RunnableC0059d(@NonNull d dVar) {
            this.f6057a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            boolean z11;
            d dVar = this.f6057a;
            dVar.getClass();
            l d5 = l.d();
            String str = d.f6042s;
            d5.a(str, "Checking if commands are complete.");
            d.b();
            synchronized (dVar.f6049i) {
                if (dVar.f6050p != null) {
                    l.d().a(str, "Removing command " + dVar.f6050p);
                    if (((Intent) dVar.f6049i.remove(0)).equals(dVar.f6050p)) {
                        dVar.f6050p = null;
                    } else {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                }
                q c10 = dVar.f6044b.c();
                androidx.work.impl.background.systemalarm.a aVar = dVar.f6048f;
                synchronized (aVar.f6020c) {
                    z10 = !aVar.f6019b.isEmpty();
                }
                if (!z10 && dVar.f6049i.isEmpty()) {
                    synchronized (c10.f28129d) {
                        z11 = !c10.f28126a.isEmpty();
                    }
                    if (!z11) {
                        l.d().a(str, "No more commands & intents.");
                        c cVar = dVar.f6051q;
                        if (cVar != null) {
                            ((SystemAlarmService) cVar).a();
                        }
                    }
                }
                if (!dVar.f6049i.isEmpty()) {
                    dVar.c();
                }
            }
        }
    }

    public d(@NonNull Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f6043a = applicationContext;
        x xVar = new x();
        l0 c10 = l0.c(context);
        this.f6047e = c10;
        this.f6048f = new androidx.work.impl.background.systemalarm.a(applicationContext, c10.f15493b.f5979c, xVar);
        this.f6045c = new a0(c10.f15493b.f5982f);
        r rVar = c10.f15497f;
        this.f6046d = rVar;
        s5.b bVar = c10.f15495d;
        this.f6044b = bVar;
        this.f6052r = new k0(rVar, bVar);
        rVar.a(this);
        this.f6049i = new ArrayList();
        this.f6050p = null;
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
        } else {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(@NonNull Intent intent, int i10) {
        boolean z10;
        l d5 = l.d();
        String str = f6042s;
        d5.a(str, "Adding command " + intent + " (" + i10 + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            l.d().g(str, "Unknown command. Ignoring");
            return;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.f6049i) {
                Iterator it = this.f6049i.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10) {
                return;
            }
        }
        intent.putExtra("KEY_START_ID", i10);
        synchronized (this.f6049i) {
            boolean z11 = !this.f6049i.isEmpty();
            this.f6049i.add(intent);
            if (!z11) {
                c();
            }
        }
    }

    public final void c() {
        b();
        PowerManager.WakeLock a10 = u.a(this.f6043a, "ProcessCommand");
        try {
            a10.acquire();
            this.f6047e.f15495d.d(new a());
        } finally {
            a10.release();
        }
    }

    @Override // h5.d
    public final void e(@NonNull p5.l lVar, boolean z10) {
        c.a b9 = this.f6044b.b();
        String str = androidx.work.impl.background.systemalarm.a.f6017f;
        Intent intent = new Intent(this.f6043a, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z10);
        androidx.work.impl.background.systemalarm.a.c(intent, lVar);
        b9.execute(new b(0, intent, this));
    }
}
