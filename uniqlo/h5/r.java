package h5;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import h5.r0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Callable;
import r5.a;

/* compiled from: Processor.java */
/* loaded from: classes.dex */
public final class r implements o5.a {

    /* renamed from: l, reason: collision with root package name */
    public static final String f15517l = g5.l.f("Processor");

    /* renamed from: b, reason: collision with root package name */
    public final Context f15519b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.work.a f15520c;

    /* renamed from: d, reason: collision with root package name */
    public final s5.b f15521d;

    /* renamed from: e, reason: collision with root package name */
    public final WorkDatabase f15522e;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f15524g = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f15523f = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final HashSet f15525i = new HashSet();

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f15526j = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f15518a = null;

    /* renamed from: k, reason: collision with root package name */
    public final Object f15527k = new Object();
    public final HashMap h = new HashMap();

    public r(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull s5.b bVar, @NonNull WorkDatabase workDatabase) {
        this.f15519b = context;
        this.f15520c = aVar;
        this.f15521d = bVar;
        this.f15522e = workDatabase;
    }

    public static boolean d(@NonNull String str, r0 r0Var, int i10) {
        if (r0Var != null) {
            r0Var.f15544y = i10;
            r0Var.h();
            r0Var.f15543x.cancel(true);
            if (r0Var.f15532d != null && (r0Var.f15543x.f29015a instanceof a.b)) {
                r0Var.f15532d.e(i10);
            } else {
                g5.l.d().a(r0.f15528z, "WorkSpec " + r0Var.f15531c + " is already done. Not interrupting.");
            }
            g5.l.d().a(f15517l, "WorkerWrapper interrupted for " + str);
            return true;
        }
        g5.l.d().a(f15517l, "WorkerWrapper could not be found for " + str);
        return false;
    }

    public final void a(@NonNull d dVar) {
        synchronized (this.f15527k) {
            this.f15526j.add(dVar);
        }
    }

    public final r0 b(@NonNull String str) {
        boolean z10;
        r0 r0Var = (r0) this.f15523f.remove(str);
        if (r0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            r0Var = (r0) this.f15524g.remove(str);
        }
        this.h.remove(str);
        if (z10) {
            synchronized (this.f15527k) {
                if (!(true ^ this.f15523f.isEmpty())) {
                    Context context = this.f15519b;
                    String str2 = androidx.work.impl.foreground.a.f6071r;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.f15519b.startService(intent);
                    } catch (Throwable th2) {
                        g5.l.d().c(f15517l, "Unable to stop foreground service", th2);
                    }
                    PowerManager.WakeLock wakeLock = this.f15518a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f15518a = null;
                    }
                }
            }
        }
        return r0Var;
    }

    public final r0 c(@NonNull String str) {
        r0 r0Var = (r0) this.f15523f.get(str);
        if (r0Var == null) {
            return (r0) this.f15524g.get(str);
        }
        return r0Var;
    }

    public final void e(@NonNull String str, @NonNull g5.f fVar) {
        synchronized (this.f15527k) {
            g5.l.d().e(f15517l, "Moving WorkSpec (" + str + ") to the foreground");
            r0 r0Var = (r0) this.f15524g.remove(str);
            if (r0Var != null) {
                if (this.f15518a == null) {
                    PowerManager.WakeLock a10 = q5.u.a(this.f15519b, "ProcessorForegroundLck");
                    this.f15518a = a10;
                    a10.acquire();
                }
                this.f15523f.put(str, r0Var);
                j0.a.startForegroundService(this.f15519b, androidx.work.impl.foreground.a.c(this.f15519b, p5.v.a(r0Var.f15531c), fVar));
            }
        }
    }

    public final boolean f(@NonNull w wVar, WorkerParameters.a aVar) {
        boolean z10;
        final p5.l lVar = wVar.f15558a;
        final String str = lVar.f27060a;
        final ArrayList arrayList = new ArrayList();
        p5.s sVar = (p5.s) this.f15522e.m(new Callable() { // from class: h5.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = r.this.f15522e;
                p5.x v4 = workDatabase.v();
                String str2 = str;
                arrayList.addAll(v4.a(str2));
                return workDatabase.u().t(str2);
            }
        });
        if (sVar == null) {
            g5.l.d().g(f15517l, "Didn't find WorkSpec for id " + lVar);
            this.f15521d.b().execute(new Runnable() { // from class: h5.q

                /* renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f15514c = false;

                @Override // java.lang.Runnable
                public final void run() {
                    r rVar = r.this;
                    p5.l lVar2 = lVar;
                    boolean z11 = this.f15514c;
                    synchronized (rVar.f15527k) {
                        Iterator it = rVar.f15526j.iterator();
                        while (it.hasNext()) {
                            ((d) it.next()).e(lVar2, z11);
                        }
                    }
                }
            });
            return false;
        }
        synchronized (this.f15527k) {
            try {
                synchronized (this.f15527k) {
                    if (c(str) != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    Set set = (Set) this.h.get(str);
                    if (((w) set.iterator().next()).f15558a.f27061b == lVar.f27061b) {
                        set.add(wVar);
                        g5.l.d().a(f15517l, "Work " + lVar + " is already enqueued for processing");
                    } else {
                        this.f15521d.b().execute(new Runnable() { // from class: h5.q

                            /* renamed from: c, reason: collision with root package name */
                            public final /* synthetic */ boolean f15514c = false;

                            @Override // java.lang.Runnable
                            public final void run() {
                                r rVar = r.this;
                                p5.l lVar2 = lVar;
                                boolean z11 = this.f15514c;
                                synchronized (rVar.f15527k) {
                                    Iterator it = rVar.f15526j.iterator();
                                    while (it.hasNext()) {
                                        ((d) it.next()).e(lVar2, z11);
                                    }
                                }
                            }
                        });
                    }
                    return false;
                }
                if (sVar.f27087t != lVar.f27061b) {
                    this.f15521d.b().execute(new Runnable() { // from class: h5.q

                        /* renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ boolean f15514c = false;

                        @Override // java.lang.Runnable
                        public final void run() {
                            r rVar = r.this;
                            p5.l lVar2 = lVar;
                            boolean z11 = this.f15514c;
                            synchronized (rVar.f15527k) {
                                Iterator it = rVar.f15526j.iterator();
                                while (it.hasNext()) {
                                    ((d) it.next()).e(lVar2, z11);
                                }
                            }
                        }
                    });
                    return false;
                }
                r0.a aVar2 = new r0.a(this.f15519b, this.f15520c, this.f15521d, this, this.f15522e, sVar, arrayList);
                if (aVar != null) {
                    aVar2.h = aVar;
                }
                r0 r0Var = new r0(aVar2);
                r5.c<Boolean> cVar = r0Var.f15542w;
                cVar.d(new n1.d(3, this, cVar, r0Var), this.f15521d.b());
                this.f15524g.put(str, r0Var);
                HashSet hashSet = new HashSet();
                hashSet.add(wVar);
                this.h.put(str, hashSet);
                this.f15521d.c().execute(r0Var);
                g5.l.d().a(f15517l, r.class.getSimpleName() + ": processing " + lVar);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
