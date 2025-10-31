package np;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import mp.o0;
import np.j;
import np.k0;
import np.r2;

/* compiled from: BackoffPolicyRetryScheduler.java */
/* loaded from: classes2.dex */
public final class k implements q2 {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f24958f = Logger.getLogger(k.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f24959a;

    /* renamed from: b, reason: collision with root package name */
    public final mp.o0 f24960b;

    /* renamed from: c, reason: collision with root package name */
    public final j.a f24961c;

    /* renamed from: d, reason: collision with root package name */
    public k0 f24962d;

    /* renamed from: e, reason: collision with root package name */
    public o0.b f24963e;

    public k(k0.a aVar, ScheduledExecutorService scheduledExecutorService, mp.o0 o0Var) {
        this.f24961c = aVar;
        this.f24959a = scheduledExecutorService;
        this.f24960b = o0Var;
    }

    public final void a(r2.a aVar) {
        boolean z10;
        this.f24960b.d();
        if (this.f24962d == null) {
            ((k0.a) this.f24961c).getClass();
            this.f24962d = new k0();
        }
        o0.b bVar = this.f24963e;
        if (bVar != null) {
            o0.a aVar2 = bVar.f23540a;
            if (!aVar2.f23539c && !aVar2.f23538b) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return;
            }
        }
        long a10 = this.f24962d.a();
        this.f24963e = this.f24960b.c(this.f24959a, aVar, a10, TimeUnit.NANOSECONDS);
        f24958f.log(Level.FINE, "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(a10));
    }
}
