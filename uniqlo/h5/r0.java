package h5;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WorkerWrapper.java */
/* loaded from: classes.dex */
public final class r0 implements Runnable {

    /* renamed from: z, reason: collision with root package name */
    public static final String f15528z = g5.l.f("WorkerWrapper");

    /* renamed from: a, reason: collision with root package name */
    public final Context f15529a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15530b;

    /* renamed from: c, reason: collision with root package name */
    public final p5.s f15531c;

    /* renamed from: d, reason: collision with root package name */
    public androidx.work.d f15532d;

    /* renamed from: e, reason: collision with root package name */
    public final s5.b f15533e;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.work.a f15535i;

    /* renamed from: p, reason: collision with root package name */
    public final a7.g f15536p;

    /* renamed from: q, reason: collision with root package name */
    public final o5.a f15537q;

    /* renamed from: r, reason: collision with root package name */
    public final WorkDatabase f15538r;

    /* renamed from: s, reason: collision with root package name */
    public final p5.t f15539s;

    /* renamed from: t, reason: collision with root package name */
    public final p5.b f15540t;
    public final List<String> u;

    /* renamed from: v, reason: collision with root package name */
    public String f15541v;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public d.a f15534f = new d.a.C0058a();

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final r5.c<Boolean> f15542w = new r5.c<>();

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    public final r5.c<d.a> f15543x = new r5.c<>();

    /* renamed from: y, reason: collision with root package name */
    public volatile int f15544y = -256;

    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final Context f15545a;

        /* renamed from: b, reason: collision with root package name */
        @NonNull
        public final o5.a f15546b;

        /* renamed from: c, reason: collision with root package name */
        @NonNull
        public final s5.b f15547c;

        /* renamed from: d, reason: collision with root package name */
        @NonNull
        public final androidx.work.a f15548d;

        /* renamed from: e, reason: collision with root package name */
        @NonNull
        public final WorkDatabase f15549e;

        /* renamed from: f, reason: collision with root package name */
        @NonNull
        public final p5.s f15550f;

        /* renamed from: g, reason: collision with root package name */
        public final List<String> f15551g;

        @NonNull
        public WorkerParameters.a h = new WorkerParameters.a();

        public a(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull s5.b bVar, @NonNull o5.a aVar2, @NonNull WorkDatabase workDatabase, @NonNull p5.s sVar, @NonNull ArrayList arrayList) {
            this.f15545a = context.getApplicationContext();
            this.f15547c = bVar;
            this.f15546b = aVar2;
            this.f15548d = aVar;
            this.f15549e = workDatabase;
            this.f15550f = sVar;
            this.f15551g = arrayList;
        }
    }

    public r0(@NonNull a aVar) {
        this.f15529a = aVar.f15545a;
        this.f15533e = aVar.f15547c;
        this.f15537q = aVar.f15546b;
        p5.s sVar = aVar.f15550f;
        this.f15531c = sVar;
        this.f15530b = sVar.f27069a;
        WorkerParameters.a aVar2 = aVar.h;
        this.f15532d = null;
        androidx.work.a aVar3 = aVar.f15548d;
        this.f15535i = aVar3;
        this.f15536p = aVar3.f5979c;
        WorkDatabase workDatabase = aVar.f15549e;
        this.f15538r = workDatabase;
        this.f15539s = workDatabase.u();
        this.f15540t = workDatabase.p();
        this.u = aVar.f15551g;
    }

    public final void a(d.a aVar) {
        boolean z10 = aVar instanceof d.a.c;
        p5.s sVar = this.f15531c;
        String str = f15528z;
        if (z10) {
            g5.l.d().e(str, "Worker result SUCCESS for " + this.f15541v);
            if (sVar.c()) {
                d();
                return;
            }
            p5.b bVar = this.f15540t;
            String str2 = this.f15530b;
            p5.t tVar = this.f15539s;
            WorkDatabase workDatabase = this.f15538r;
            workDatabase.c();
            try {
                tVar.h(g5.s.SUCCEEDED, str2);
                tVar.m(str2, ((d.a.c) this.f15534f).f5998a);
                this.f15536p.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                for (String str3 : bVar.a(str2)) {
                    if (tVar.s(str3) == g5.s.BLOCKED && bVar.c(str3)) {
                        g5.l.d().e(str, "Setting status to enqueued for " + str3);
                        tVar.h(g5.s.ENQUEUED, str3);
                        tVar.j(currentTimeMillis, str3);
                    }
                }
                workDatabase.n();
                return;
            } finally {
                workDatabase.j();
                e(false);
            }
        }
        if (aVar instanceof d.a.b) {
            g5.l.d().e(str, "Worker result RETRY for " + this.f15541v);
            c();
            return;
        }
        g5.l.d().e(str, "Worker result FAILURE for " + this.f15541v);
        if (sVar.c()) {
            d();
        } else {
            g();
        }
    }

    public final void b() {
        if (!h()) {
            this.f15538r.c();
            try {
                g5.s s10 = this.f15539s.s(this.f15530b);
                this.f15538r.t().a(this.f15530b);
                if (s10 == null) {
                    e(false);
                } else if (s10 == g5.s.RUNNING) {
                    a(this.f15534f);
                } else if (!s10.isFinished()) {
                    this.f15544y = -512;
                    c();
                }
                this.f15538r.n();
            } finally {
                this.f15538r.j();
            }
        }
    }

    public final void c() {
        String str = this.f15530b;
        p5.t tVar = this.f15539s;
        WorkDatabase workDatabase = this.f15538r;
        workDatabase.c();
        try {
            tVar.h(g5.s.ENQUEUED, str);
            this.f15536p.getClass();
            tVar.j(System.currentTimeMillis(), str);
            tVar.k(this.f15531c.f27088v, str);
            tVar.e(-1L, str);
            workDatabase.n();
        } finally {
            workDatabase.j();
            e(true);
        }
    }

    public final void d() {
        String str = this.f15530b;
        p5.t tVar = this.f15539s;
        WorkDatabase workDatabase = this.f15538r;
        workDatabase.c();
        try {
            this.f15536p.getClass();
            tVar.j(System.currentTimeMillis(), str);
            tVar.h(g5.s.ENQUEUED, str);
            tVar.u(str);
            tVar.k(this.f15531c.f27088v, str);
            tVar.d(str);
            tVar.e(-1L, str);
            workDatabase.n();
        } finally {
            workDatabase.j();
            e(false);
        }
    }

    public final void e(boolean z10) {
        this.f15538r.c();
        try {
            if (!this.f15538r.u().p()) {
                q5.n.a(this.f15529a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f15539s.h(g5.s.ENQUEUED, this.f15530b);
                this.f15539s.o(this.f15544y, this.f15530b);
                this.f15539s.e(-1L, this.f15530b);
            }
            this.f15538r.n();
            this.f15538r.j();
            this.f15542w.i(Boolean.valueOf(z10));
        } catch (Throwable th2) {
            this.f15538r.j();
            throw th2;
        }
    }

    public final void f() {
        p5.t tVar = this.f15539s;
        String str = this.f15530b;
        g5.s s10 = tVar.s(str);
        g5.s sVar = g5.s.RUNNING;
        String str2 = f15528z;
        if (s10 == sVar) {
            g5.l.d().a(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        g5.l.d().a(str2, "Status for " + str + " is " + s10 + " ; not doing any work");
        e(false);
    }

    public final void g() {
        String str = this.f15530b;
        WorkDatabase workDatabase = this.f15538r;
        workDatabase.c();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean isEmpty = linkedList.isEmpty();
                p5.t tVar = this.f15539s;
                if (!isEmpty) {
                    String str2 = (String) linkedList.remove();
                    if (tVar.s(str2) != g5.s.CANCELLED) {
                        tVar.h(g5.s.FAILED, str2);
                    }
                    linkedList.addAll(this.f15540t.a(str2));
                } else {
                    androidx.work.c cVar = ((d.a.C0058a) this.f15534f).f5997a;
                    tVar.k(this.f15531c.f27088v, str);
                    tVar.m(str, cVar);
                    workDatabase.n();
                    return;
                }
            }
        } finally {
            workDatabase.j();
            e(false);
        }
    }

    public final boolean h() {
        if (this.f15544y == -256) {
            return false;
        }
        g5.l.d().a(f15528z, "Work interrupted for " + this.f15541v);
        if (this.f15539s.s(this.f15530b) == null) {
            e(false);
        } else {
            e(!r0.isFinished());
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r0 != false) goto L27;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        g5.h hVar;
        androidx.work.c a10;
        boolean z10;
        boolean z11;
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        String str = this.f15530b;
        sb2.append(str);
        sb2.append(", tags={ ");
        List<String> list = this.u;
        boolean z12 = true;
        for (String str2 : list) {
            if (z12) {
                z12 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str2);
        }
        sb2.append(" } ]");
        this.f15541v = sb2.toString();
        p5.s sVar = this.f15531c;
        if (!h()) {
            WorkDatabase workDatabase = this.f15538r;
            workDatabase.c();
            try {
                g5.s sVar2 = sVar.f27070b;
                g5.s sVar3 = g5.s.ENQUEUED;
                String str3 = sVar.f27071c;
                String str4 = f15528z;
                if (sVar2 != sVar3) {
                    f();
                    workDatabase.n();
                    g5.l.d().a(str4, str3 + " is not in ENQUEUED state. Nothing more to do");
                } else {
                    if (!sVar.c()) {
                        if (sVar.f27070b == sVar3 && sVar.f27078k > 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    this.f15536p.getClass();
                    if (System.currentTimeMillis() < sVar.a()) {
                        g5.l.d().a(str4, String.format("Delaying execution for %s because it is being executed before schedule.", str3));
                        e(true);
                        workDatabase.n();
                    }
                    workDatabase.n();
                    workDatabase.j();
                    boolean c10 = sVar.c();
                    p5.t tVar = this.f15539s;
                    androidx.work.a aVar = this.f15535i;
                    if (c10) {
                        a10 = sVar.f27073e;
                    } else {
                        g5.n nVar = aVar.f5981e;
                        nVar.getClass();
                        String className = sVar.f27072d;
                        Intrinsics.checkNotNullParameter(className, "className");
                        nVar.g(className);
                        String str5 = g5.i.f14609a;
                        Intrinsics.checkNotNullParameter(className, "className");
                        try {
                            Object newInstance = Class.forName(className).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            Intrinsics.d(newInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
                            hVar = (g5.h) newInstance;
                        } catch (Exception e10) {
                            g5.l.d().c(g5.i.f14609a, "Trouble instantiating ".concat(className), e10);
                            hVar = null;
                        }
                        if (hVar == null) {
                            g5.l.d().b(str4, "Could not create Input Merger " + className);
                            g();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(sVar.f27073e);
                        arrayList.addAll(tVar.w(str));
                        a10 = hVar.a(arrayList);
                    }
                    androidx.work.c cVar = a10;
                    UUID fromString = UUID.fromString(str);
                    ExecutorService executorService = aVar.f5977a;
                    s5.b bVar = this.f15533e;
                    g5.v vVar = aVar.f5980d;
                    o5.a aVar2 = this.f15537q;
                    s5.b bVar2 = this.f15533e;
                    WorkerParameters workerParameters = new WorkerParameters(fromString, cVar, list, executorService, bVar, vVar, new q5.y(workDatabase, aVar2, bVar2));
                    if (this.f15532d == null) {
                        this.f15532d = aVar.f5980d.b(this.f15529a, str3, workerParameters);
                    }
                    androidx.work.d dVar = this.f15532d;
                    if (dVar == null) {
                        g5.l.d().b(str4, "Could not create Worker " + str3);
                        g();
                        return;
                    }
                    if (dVar.f5996d) {
                        g5.l.d().b(str4, "Received an already-used Worker " + str3 + "; Worker Factory should return new instances");
                        g();
                        return;
                    }
                    dVar.f5996d = true;
                    workDatabase.c();
                    try {
                        if (tVar.s(str) == g5.s.ENQUEUED) {
                            tVar.h(g5.s.RUNNING, str);
                            tVar.x(str);
                            tVar.o(-256, str);
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        workDatabase.n();
                        if (z10) {
                            if (!h()) {
                                q5.w wVar = new q5.w(this.f15529a, this.f15531c, this.f15532d, workerParameters.f5974f, this.f15533e);
                                bVar2.b().execute(wVar);
                                r5.c<Void> cVar2 = wVar.f28143a;
                                i.q qVar = new i.q(11, this, cVar2);
                                q5.t tVar2 = new q5.t();
                                r5.c<d.a> cVar3 = this.f15543x;
                                cVar3.d(qVar, tVar2);
                                cVar2.d(new p0(this, cVar2), bVar2.b());
                                cVar3.d(new q0(this, this.f15541v), bVar2.c());
                                return;
                            }
                            return;
                        }
                        f();
                    } finally {
                    }
                }
            } finally {
            }
        }
    }
}
