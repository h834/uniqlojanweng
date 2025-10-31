package qq;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: SchedulerPoolFactory.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f28853a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f28854b;

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicReference<ScheduledExecutorService> f28855c = new AtomicReference<>();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f28856d = new ConcurrentHashMap();

    /* compiled from: SchedulerPoolFactory.java */
    /* loaded from: classes2.dex */
    public static final class a implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = new ArrayList(h.f28856d.keySet()).iterator();
            while (it.hasNext()) {
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) it.next();
                if (scheduledThreadPoolExecutor.isShutdown()) {
                    h.f28856d.remove(scheduledThreadPoolExecutor);
                } else {
                    scheduledThreadPoolExecutor.purge();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003f A[LOOP:0: B:11:0x003f->B:21:0x0075, LOOP_START] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079 A[ORIG_RETURN, RETURN] */
    static {
        boolean z10;
        int i10;
        boolean z11;
        Properties properties = System.getProperties();
        if (properties.containsKey("rx2.purge-enabled")) {
            z10 = Boolean.parseBoolean(properties.getProperty("rx2.purge-enabled"));
        } else {
            z10 = true;
        }
        if (z10 && properties.containsKey("rx2.purge-period-seconds")) {
            try {
                i10 = Integer.parseInt(properties.getProperty("rx2.purge-period-seconds"));
            } catch (NumberFormatException unused) {
            }
            f28853a = z10;
            f28854b = i10;
            if (z10) {
                return;
            }
            while (true) {
                AtomicReference<ScheduledExecutorService> atomicReference = f28855c;
                ScheduledExecutorService scheduledExecutorService = atomicReference.get();
                if (scheduledExecutorService == null) {
                    ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(1, new e("RxSchedulerPurge"));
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
                        long j10 = f28854b;
                        newScheduledThreadPool.scheduleAtFixedRate(aVar, j10, j10, TimeUnit.SECONDS);
                        return;
                    }
                    newScheduledThreadPool.shutdownNow();
                } else {
                    return;
                }
            }
        }
        i10 = 1;
        f28853a = z10;
        f28854b = i10;
        if (z10) {
        }
    }
}
