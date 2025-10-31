package np;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import np.p1;

/* compiled from: Rescheduler.java */
/* loaded from: classes2.dex */
public final class m2 {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f25015a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f25016b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f25017c;

    /* renamed from: d, reason: collision with root package name */
    public final wd.q f25018d;

    /* renamed from: e, reason: collision with root package name */
    public long f25019e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f25020f;

    /* renamed from: g, reason: collision with root package name */
    public ScheduledFuture<?> f25021g;

    /* compiled from: Rescheduler.java */
    /* loaded from: classes2.dex */
    public final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m2 m2Var = m2.this;
            if (!m2Var.f25020f) {
                m2Var.f25021g = null;
                return;
            }
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long a10 = m2Var.f25019e - m2Var.f25018d.a(timeUnit);
            if (a10 > 0) {
                m2Var.f25021g = m2Var.f25015a.schedule(new b(), a10, timeUnit);
            } else {
                m2Var.f25020f = false;
                m2Var.f25021g = null;
                m2Var.f25017c.run();
            }
        }
    }

    /* compiled from: Rescheduler.java */
    /* loaded from: classes2.dex */
    public final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m2 m2Var = m2.this;
            m2Var.f25016b.execute(new a());
        }
    }

    public m2(p1.i iVar, mp.o0 o0Var, ScheduledExecutorService scheduledExecutorService, wd.q qVar) {
        this.f25017c = iVar;
        this.f25016b = o0Var;
        this.f25015a = scheduledExecutorService;
        this.f25018d = qVar;
        qVar.b();
    }
}
