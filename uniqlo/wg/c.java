package wg;

import com.google.firebase.perf.util.j;
import com.google.firebase.perf.util.k;
import com.google.firebase.perf.util.l;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import yg.b;

/* compiled from: MemoryGaugeCollector.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: f, reason: collision with root package name */
    public static final rg.a f34242f = rg.a.d();

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f34243a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue<yg.b> f34244b;

    /* renamed from: c, reason: collision with root package name */
    public final Runtime f34245c;

    /* renamed from: d, reason: collision with root package name */
    public ScheduledFuture f34246d;

    /* renamed from: e, reason: collision with root package name */
    public long f34247e;

    public c() {
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        Runtime runtime = Runtime.getRuntime();
        this.f34246d = null;
        this.f34247e = -1L;
        this.f34243a = newSingleThreadScheduledExecutor;
        this.f34244b = new ConcurrentLinkedQueue<>();
        this.f34245c = runtime;
    }

    public final synchronized void a(long j10, k kVar) {
        this.f34247e = j10;
        try {
            this.f34246d = this.f34243a.scheduleAtFixedRate(new m2.a(11, this, kVar), 0L, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            f34242f.f("Unable to start collecting Memory Metrics: " + e10.getMessage());
        }
    }

    public final yg.b b(k kVar) {
        if (kVar == null) {
            return null;
        }
        long a10 = kVar.a() + kVar.f10119a;
        b.C0533b I = yg.b.I();
        I.s();
        yg.b.G((yg.b) I.f10483b, a10);
        j jVar = j.BYTES;
        Runtime runtime = this.f34245c;
        int b9 = l.b(jVar.toKilobytes(runtime.totalMemory() - runtime.freeMemory()));
        I.s();
        yg.b.H((yg.b) I.f10483b, b9);
        return I.q();
    }
}
