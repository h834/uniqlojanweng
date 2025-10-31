package np;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import np.u;

/* compiled from: KeepAliveManager.java */
/* loaded from: classes2.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f25001a;

    /* renamed from: b, reason: collision with root package name */
    public final wd.q f25002b;

    /* renamed from: c, reason: collision with root package name */
    public final d f25003c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f25004d;

    /* renamed from: e, reason: collision with root package name */
    public e f25005e;

    /* renamed from: f, reason: collision with root package name */
    public ScheduledFuture<?> f25006f;

    /* renamed from: g, reason: collision with root package name */
    public ScheduledFuture<?> f25007g;
    public final n1 h;

    /* renamed from: i, reason: collision with root package name */
    public final n1 f25008i;

    /* renamed from: j, reason: collision with root package name */
    public final long f25009j;

    /* renamed from: k, reason: collision with root package name */
    public final long f25010k;

    /* compiled from: KeepAliveManager.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m1 m1Var;
            boolean z10;
            synchronized (m1.this) {
                m1Var = m1.this;
                e eVar = m1Var.f25005e;
                e eVar2 = e.DISCONNECTED;
                if (eVar != eVar2) {
                    m1Var.f25005e = eVar2;
                    z10 = true;
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                m1Var.f25003c.a();
            }
        }
    }

    /* compiled from: KeepAliveManager.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10;
            synchronized (m1.this) {
                m1 m1Var = m1.this;
                m1Var.f25007g = null;
                e eVar = m1Var.f25005e;
                e eVar2 = e.PING_SCHEDULED;
                if (eVar == eVar2) {
                    m1Var.f25005e = e.PING_SENT;
                    m1Var.f25006f = m1Var.f25001a.schedule(m1Var.h, m1Var.f25010k, TimeUnit.NANOSECONDS);
                    z10 = true;
                } else {
                    if (eVar == e.PING_DELAYED) {
                        ScheduledExecutorService scheduledExecutorService = m1Var.f25001a;
                        n1 n1Var = m1Var.f25008i;
                        long j10 = m1Var.f25009j;
                        wd.q qVar = m1Var.f25002b;
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        m1Var.f25007g = scheduledExecutorService.schedule(n1Var, j10 - qVar.a(timeUnit), timeUnit);
                        m1.this.f25005e = eVar2;
                    }
                    z10 = false;
                }
            }
            if (z10) {
                m1.this.f25003c.b();
            }
        }
    }

    /* compiled from: KeepAliveManager.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a();

        void b();
    }

    /* compiled from: KeepAliveManager.java */
    /* loaded from: classes2.dex */
    public enum e {
        IDLE,
        PING_SCHEDULED,
        PING_DELAYED,
        PING_SENT,
        IDLE_AND_PING_SENT,
        DISCONNECTED
    }

    static {
        TimeUnit.SECONDS.toNanos(10L);
        TimeUnit.MILLISECONDS.toNanos(10L);
    }

    public m1(c cVar, ScheduledExecutorService scheduledExecutorService, long j10, long j11, boolean z10) {
        wd.q qVar = new wd.q();
        this.f25005e = e.IDLE;
        this.h = new n1(new a());
        this.f25008i = new n1(new b());
        this.f25003c = cVar;
        aj.t.t(scheduledExecutorService, "scheduler");
        this.f25001a = scheduledExecutorService;
        this.f25002b = qVar;
        this.f25009j = j10;
        this.f25010k = j11;
        this.f25004d = z10;
        qVar.f34199b = false;
        qVar.b();
    }

    public final synchronized void a() {
        wd.q qVar = this.f25002b;
        boolean z10 = false;
        qVar.f34199b = false;
        qVar.b();
        e eVar = this.f25005e;
        e eVar2 = e.PING_SCHEDULED;
        if (eVar == eVar2) {
            this.f25005e = e.PING_DELAYED;
        } else if (eVar == e.PING_SENT || eVar == e.IDLE_AND_PING_SENT) {
            ScheduledFuture<?> scheduledFuture = this.f25006f;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            if (this.f25005e == e.IDLE_AND_PING_SENT) {
                this.f25005e = e.IDLE;
                return;
            }
            this.f25005e = eVar2;
            if (this.f25007g == null) {
                z10 = true;
            }
            aj.t.D("There should be no outstanding pingFuture", z10);
            this.f25007g = this.f25001a.schedule(this.f25008i, this.f25009j, TimeUnit.NANOSECONDS);
        }
    }

    public final synchronized void b() {
        e eVar = this.f25005e;
        if (eVar == e.IDLE) {
            this.f25005e = e.PING_SCHEDULED;
            if (this.f25007g == null) {
                ScheduledExecutorService scheduledExecutorService = this.f25001a;
                n1 n1Var = this.f25008i;
                long j10 = this.f25009j;
                wd.q qVar = this.f25002b;
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                this.f25007g = scheduledExecutorService.schedule(n1Var, j10 - qVar.a(timeUnit), timeUnit);
            }
        } else if (eVar == e.IDLE_AND_PING_SENT) {
            this.f25005e = e.PING_SENT;
        }
    }

    /* compiled from: KeepAliveManager.java */
    /* loaded from: classes2.dex */
    public static final class c implements d {

        /* renamed from: a, reason: collision with root package name */
        public final x f25013a;

        public c(x xVar) {
            this.f25013a = xVar;
        }

        @Override // np.m1.d
        public final void a() {
            this.f25013a.d(mp.l0.f23508n.h("Keepalive failed. The connection is likely gone"));
        }

        @Override // np.m1.d
        public final void b() {
            this.f25013a.e(new a(), ce.c.INSTANCE);
        }

        /* compiled from: KeepAliveManager.java */
        /* loaded from: classes2.dex */
        public class a implements u.a {
            public a() {
            }

            @Override // np.u.a
            public final void a() {
                c.this.f25013a.d(mp.l0.f23508n.h("Keepalive failed. The connection is likely gone"));
            }

            @Override // np.u.a
            public final void onSuccess() {
            }
        }
    }
}
