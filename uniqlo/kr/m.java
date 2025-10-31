package kr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SchedulerPoolFactory.java */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f21961a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f21962b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference<ScheduledExecutorService> f21963c = new AtomicReference<>();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f21964d = new ConcurrentHashMap();

    /* compiled from: SchedulerPoolFactory.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = new ArrayList(m.f21964d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    m.f21964d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[LOOP:0: B:12:0x0041->B:22:0x0077, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x002a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        boolean z10;
        String property;
        int parseInt;
        boolean z11;
        String property2;
        try {
            property2 = System.getProperty("rx3.purge-enabled");
        } catch (Throwable th2) {
            fe.b.o(th2);
        }
        if (property2 != null) {
            z10 = "true".equals(property2);
            f21961a = z10;
            if (z10) {
            }
            parseInt = 1;
            f21962b = parseInt;
            if (!f21961a) {
            }
        } else {
            z10 = true;
            f21961a = z10;
            if (z10) {
                try {
                    property = System.getProperty("rx3.purge-period-seconds");
                } catch (Throwable th3) {
                    fe.b.o(th3);
                }
                if (property != null) {
                    parseInt = Integer.parseInt(property);
                    f21962b = parseInt;
                    if (!f21961a) {
                        return;
                    }
                    while (true) {
                        AtomicReference<ScheduledExecutorService> atomicReference = f21963c;
                        ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                        if (scheduledExecutorService == null) {
                            ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new i("RxSchedulerPurge"));
                            while (true) {
                                if (atomicReference.compareAndSet(scheduledExecutorService, newScheduledThreadPool)) {
                                    z11 = true;
                                    break;
                                } else if (atomicReference.get() != scheduledExecutorService) {
                                    z11 = false;
                                    break;
                                }
                            }
                            if (z11) {
                                a aVar = new a();
                                long j10 = f21962b;
                                newScheduledThreadPool.scheduleAtFixedRate(aVar, j10, j10, TimeUnit.SECONDS);
                                return;
                            }
                            newScheduledThreadPool.shutdownNow();
                        } else {
                            return;
                        }
                    }
                }
            }
            parseInt = 1;
            f21962b = parseInt;
            if (!f21961a) {
            }
        }
    }
}
