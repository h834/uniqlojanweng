package com.google.firebase.perf.session.gauges;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.util.j;
import com.google.firebase.perf.util.k;
import com.google.firebase.perf.util.l;
import h2.p0;
import h2.t0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import pg.n;
import pg.p;
import pg.q;
import re.g;
import re.m;
import re.o;
import se.i;
import wg.b;
import wg.c;
import yg.d;
import yg.e;
import yg.f;
import yg.g;

@Keep
/* loaded from: classes2.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private d applicationProcessState;
    private final pg.a configResolver;
    private final m<wg.a> cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final m<ScheduledExecutorService> gaugeManagerExecutor;
    private b gaugeMetadataManager;
    private final m<c> memoryGaugeCollector;
    private String sessionId;
    private final xg.d transportManager;
    private static final rg.a logger = rg.a.d();
    private static final GaugeManager instance = new GaugeManager();

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10101a;

        static {
            int[] iArr = new int[d.values().length];
            f10101a = iArr;
            try {
                iArr[d.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10101a[d.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private GaugeManager() {
        this(new m(new g(2)), xg.d.A, pg.a.e(), null, new m(new o(1)), new m(new i(1)));
    }

    private static void collectGaugeMetricOnce(wg.a aVar, c cVar, k kVar) {
        synchronized (aVar) {
            try {
                aVar.f34234b.schedule(new s1.b(11, aVar, kVar), 0L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                wg.a.f34232g.f("Unable to collect Cpu Metric: " + e10.getMessage());
            }
        }
        synchronized (cVar) {
            try {
                cVar.f34243a.schedule(new l0.g(13, cVar, kVar), 0L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e11) {
                c.f34242f.f("Unable to collect Memory Metric: " + e11.getMessage());
            }
        }
    }

    private long getCpuGaugeCollectionFrequencyMs(d dVar) {
        pg.m mVar;
        long longValue;
        n nVar;
        int i10 = a.f10101a[dVar.ordinal()];
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                longValue = -1;
            } else {
                pg.a aVar = this.configResolver;
                aVar.getClass();
                synchronized (n.class) {
                    if (n.f27481b == null) {
                        n.f27481b = new n();
                    }
                    nVar = n.f27481b;
                }
                f<Long> j10 = aVar.j(nVar);
                if (j10.b() && pg.a.o(j10.a().longValue())) {
                    longValue = j10.a().longValue();
                } else {
                    f<Long> l10 = aVar.l(nVar);
                    if (l10.b() && pg.a.o(l10.a().longValue())) {
                        aVar.f27467c.c(l10.a().longValue(), "com.google.firebase.perf.SessionsCpuCaptureFrequencyForegroundMs");
                        longValue = l10.a().longValue();
                    } else {
                        f<Long> c10 = aVar.c(nVar);
                        if (c10.b() && pg.a.o(c10.a().longValue())) {
                            longValue = c10.a().longValue();
                        } else if (aVar.f27465a.isLastFetchFailed()) {
                            Long l11 = 100L;
                            longValue = Long.valueOf(l11.longValue() * 3).longValue();
                        } else {
                            Long l12 = 100L;
                            longValue = l12.longValue();
                        }
                    }
                }
            }
        } else {
            pg.a aVar2 = this.configResolver;
            aVar2.getClass();
            synchronized (pg.m.class) {
                if (pg.m.f27480b == null) {
                    pg.m.f27480b = new pg.m();
                }
                mVar = pg.m.f27480b;
            }
            f<Long> j11 = aVar2.j(mVar);
            if (j11.b() && pg.a.o(j11.a().longValue())) {
                longValue = j11.a().longValue();
            } else {
                f<Long> l13 = aVar2.l(mVar);
                if (l13.b() && pg.a.o(l13.a().longValue())) {
                    aVar2.f27467c.c(l13.a().longValue(), "com.google.firebase.perf.SessionsCpuCaptureFrequencyBackgroundMs");
                    longValue = l13.a().longValue();
                } else {
                    f<Long> c11 = aVar2.c(mVar);
                    if (c11.b() && pg.a.o(c11.a().longValue())) {
                        longValue = c11.a().longValue();
                    } else {
                        Long l14 = 0L;
                        longValue = l14.longValue();
                    }
                }
            }
        }
        rg.a aVar3 = wg.a.f34232g;
        if (longValue > 0) {
            z10 = false;
        }
        if (z10) {
            return INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        return longValue;
    }

    private yg.f getGaugeMetadata() {
        f.b L = yg.f.L();
        b bVar = this.gaugeMetadataManager;
        bVar.getClass();
        j jVar = j.BYTES;
        int b9 = l.b(jVar.toKilobytes(bVar.f34241c.totalMem));
        L.s();
        yg.f.I((yg.f) L.f10483b, b9);
        b bVar2 = this.gaugeMetadataManager;
        bVar2.getClass();
        int b10 = l.b(jVar.toKilobytes(bVar2.f34239a.maxMemory()));
        L.s();
        yg.f.G((yg.f) L.f10483b, b10);
        this.gaugeMetadataManager.getClass();
        int b11 = l.b(j.MEGABYTES.toKilobytes(r1.f34240b.getMemoryClass()));
        L.s();
        yg.f.H((yg.f) L.f10483b, b11);
        return L.q();
    }

    public static synchronized GaugeManager getInstance() {
        GaugeManager gaugeManager;
        synchronized (GaugeManager.class) {
            gaugeManager = instance;
        }
        return gaugeManager;
    }

    private long getMemoryGaugeCollectionFrequencyMs(d dVar) {
        p pVar;
        long longValue;
        q qVar;
        int i10 = a.f10101a[dVar.ordinal()];
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                longValue = -1;
            } else {
                pg.a aVar = this.configResolver;
                aVar.getClass();
                synchronized (q.class) {
                    if (q.f27484b == null) {
                        q.f27484b = new q();
                    }
                    qVar = q.f27484b;
                }
                com.google.firebase.perf.util.f<Long> j10 = aVar.j(qVar);
                if (j10.b() && pg.a.o(j10.a().longValue())) {
                    longValue = j10.a().longValue();
                } else {
                    com.google.firebase.perf.util.f<Long> l10 = aVar.l(qVar);
                    if (l10.b() && pg.a.o(l10.a().longValue())) {
                        aVar.f27467c.c(l10.a().longValue(), "com.google.firebase.perf.SessionsMemoryCaptureFrequencyForegroundMs");
                        longValue = l10.a().longValue();
                    } else {
                        com.google.firebase.perf.util.f<Long> c10 = aVar.c(qVar);
                        if (c10.b() && pg.a.o(c10.a().longValue())) {
                            longValue = c10.a().longValue();
                        } else if (aVar.f27465a.isLastFetchFailed()) {
                            Long l11 = 100L;
                            longValue = Long.valueOf(l11.longValue() * 3).longValue();
                        } else {
                            Long l12 = 100L;
                            longValue = l12.longValue();
                        }
                    }
                }
            }
        } else {
            pg.a aVar2 = this.configResolver;
            aVar2.getClass();
            synchronized (p.class) {
                if (p.f27483b == null) {
                    p.f27483b = new p();
                }
                pVar = p.f27483b;
            }
            com.google.firebase.perf.util.f<Long> j11 = aVar2.j(pVar);
            if (j11.b() && pg.a.o(j11.a().longValue())) {
                longValue = j11.a().longValue();
            } else {
                com.google.firebase.perf.util.f<Long> l13 = aVar2.l(pVar);
                if (l13.b() && pg.a.o(l13.a().longValue())) {
                    aVar2.f27467c.c(l13.a().longValue(), "com.google.firebase.perf.SessionsMemoryCaptureFrequencyBackgroundMs");
                    longValue = l13.a().longValue();
                } else {
                    com.google.firebase.perf.util.f<Long> c11 = aVar2.c(pVar);
                    if (c11.b() && pg.a.o(c11.a().longValue())) {
                        longValue = c11.a().longValue();
                    } else {
                        Long l14 = 0L;
                        longValue = l14.longValue();
                    }
                }
            }
        }
        rg.a aVar3 = c.f34242f;
        if (longValue > 0) {
            z10 = false;
        }
        if (z10) {
            return INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        return longValue;
    }

    public static /* synthetic */ wg.a lambda$new$0() {
        return new wg.a();
    }

    public static /* synthetic */ c lambda$new$1() {
        return new c();
    }

    private boolean startCollectingCpuMetrics(long j10, k kVar) {
        boolean z10;
        if (j10 == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        wg.a aVar = this.cpuGaugeCollector.get();
        long j11 = aVar.f34236d;
        if (j11 != INVALID_GAUGE_COLLECTION_FREQUENCY && j11 != 0) {
            if (j10 <= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                ScheduledFuture scheduledFuture = aVar.f34237e;
                if (scheduledFuture != null) {
                    if (aVar.f34238f != j10) {
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                            aVar.f34237e = null;
                            aVar.f34238f = INVALID_GAUGE_COLLECTION_FREQUENCY;
                        }
                        aVar.a(j10, kVar);
                    }
                } else {
                    aVar.a(j10, kVar);
                }
            }
        }
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j10, k kVar) {
        boolean z10;
        if (j10 == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        c cVar = this.memoryGaugeCollector.get();
        rg.a aVar = c.f34242f;
        if (j10 <= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.getClass();
        } else {
            ScheduledFuture scheduledFuture = cVar.f34246d;
            if (scheduledFuture != null) {
                if (cVar.f34247e != j10) {
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        cVar.f34246d = null;
                        cVar.f34247e = INVALID_GAUGE_COLLECTION_FREQUENCY;
                    }
                    cVar.a(j10, kVar);
                }
            } else {
                cVar.a(j10, kVar);
            }
        }
        return true;
    }

    /* renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$stopCollectingGauges$3(String str, d dVar) {
        g.b Q = yg.g.Q();
        while (!this.cpuGaugeCollector.get().f34233a.isEmpty()) {
            e poll = this.cpuGaugeCollector.get().f34233a.poll();
            Q.s();
            yg.g.J((yg.g) Q.f10483b, poll);
        }
        while (!this.memoryGaugeCollector.get().f34244b.isEmpty()) {
            yg.b poll2 = this.memoryGaugeCollector.get().f34244b.poll();
            Q.s();
            yg.g.H((yg.g) Q.f10483b, poll2);
        }
        Q.s();
        yg.g.G((yg.g) Q.f10483b, str);
        xg.d dVar2 = this.transportManager;
        dVar2.f35718q.execute(new t0(6, dVar2, Q.q(), dVar));
    }

    public void initializeGaugeMetadataManager(Context context) {
        this.gaugeMetadataManager = new b(context);
    }

    public boolean logGaugeMetadata(String str, d dVar) {
        if (this.gaugeMetadataManager != null) {
            g.b Q = yg.g.Q();
            Q.s();
            yg.g.G((yg.g) Q.f10483b, str);
            yg.f gaugeMetadata = getGaugeMetadata();
            Q.s();
            yg.g.I((yg.g) Q.f10483b, gaugeMetadata);
            yg.g q10 = Q.q();
            xg.d dVar2 = this.transportManager;
            dVar2.f35718q.execute(new t0(6, dVar2, q10, dVar));
            return true;
        }
        return false;
    }

    public void startCollectingGauges(vg.a aVar, d dVar) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long startCollectingGauges = startCollectingGauges(dVar, aVar.f33430b);
        if (startCollectingGauges == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.f("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        String str = aVar.f33429a;
        this.sessionId = str;
        this.applicationProcessState = dVar;
        try {
            long j10 = startCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = this.gaugeManagerExecutor.get().scheduleAtFixedRate(new n1.d(5, this, str, dVar), j10, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            logger.f("Unable to start collecting Gauges: " + e10.getMessage());
        }
    }

    public void stopCollectingGauges() {
        String str = this.sessionId;
        if (str == null) {
            return;
        }
        d dVar = this.applicationProcessState;
        wg.a aVar = this.cpuGaugeCollector.get();
        ScheduledFuture scheduledFuture = aVar.f34237e;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            aVar.f34237e = null;
            aVar.f34238f = INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        c cVar = this.memoryGaugeCollector.get();
        ScheduledFuture scheduledFuture2 = cVar.f34246d;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
            cVar.f34246d = null;
            cVar.f34247e = INVALID_GAUGE_COLLECTION_FREQUENCY;
        }
        ScheduledFuture scheduledFuture3 = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture3 != null) {
            scheduledFuture3.cancel(false);
        }
        this.gaugeManagerExecutor.get().schedule(new p0(5, this, str, dVar), 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = d.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    public GaugeManager(m<ScheduledExecutorService> mVar, xg.d dVar, pg.a aVar, b bVar, m<wg.a> mVar2, m<c> mVar3) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = d.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = mVar;
        this.transportManager = dVar;
        this.configResolver = aVar;
        this.gaugeMetadataManager = bVar;
        this.cpuGaugeCollector = mVar2;
        this.memoryGaugeCollector = mVar3;
    }

    private long startCollectingGauges(d dVar, k kVar) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(dVar);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, kVar)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(dVar);
        return startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, kVar) ? cpuGaugeCollectionFrequencyMs == INVALID_GAUGE_COLLECTION_FREQUENCY ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs) : cpuGaugeCollectionFrequencyMs;
    }

    public void collectGaugeMetricOnce(k kVar) {
        collectGaugeMetricOnce(this.cpuGaugeCollector.get(), this.memoryGaugeCollector.get(), kVar);
    }
}
