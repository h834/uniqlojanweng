package ef;

import af.f0;
import android.os.SystemClock;
import android.util.Log;
import ba.e;
import ba.h;
import ba.j;
import com.google.android.gms.tasks.TaskCompletionSource;
import ea.u;
import java.util.Locale;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import l2.o;
import xe.j0;
import xe.y;

/* compiled from: ReportQueue.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final double f12898a;

    /* renamed from: b, reason: collision with root package name */
    public final double f12899b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12900c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12901d;

    /* renamed from: e, reason: collision with root package name */
    public final int f12902e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f12903f;

    /* renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f12904g;
    public final h<f0> h;

    /* renamed from: i, reason: collision with root package name */
    public final o f12905i;

    /* renamed from: j, reason: collision with root package name */
    public int f12906j;

    /* renamed from: k, reason: collision with root package name */
    public long f12907k;

    /* compiled from: ReportQueue.java */
    /* loaded from: classes2.dex */
    public final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final y f12908a;

        /* renamed from: b, reason: collision with root package name */
        public final TaskCompletionSource<y> f12909b;

        public a(y yVar, TaskCompletionSource taskCompletionSource) {
            this.f12908a = yVar;
            this.f12909b = taskCompletionSource;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar = c.this;
            y yVar = this.f12908a;
            cVar.b(yVar, this.f12909b);
            boolean z10 = false;
            ((AtomicInteger) cVar.f12905i.f22142c).set(0);
            double min = Math.min(3600000.0d, Math.pow(cVar.f12899b, cVar.a()) * (60000.0d / cVar.f12898a));
            String str = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(min / 1000.0d)) + " s for report: " + yVar.c();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                z10 = true;
            }
            if (z10) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            try {
                Thread.sleep((long) min);
            } catch (InterruptedException unused) {
            }
        }
    }

    public c(h<f0> hVar, ff.c cVar, o oVar) {
        double d5 = cVar.f13806d;
        this.f12898a = d5;
        this.f12899b = cVar.f13807e;
        this.f12900c = cVar.f13808f * 1000;
        this.h = hVar;
        this.f12905i = oVar;
        this.f12901d = SystemClock.elapsedRealtime();
        int i10 = (int) d5;
        this.f12902e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f12903f = arrayBlockingQueue;
        this.f12904g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f12906j = 0;
        this.f12907k = 0L;
    }

    public final int a() {
        boolean z10;
        int max;
        if (this.f12907k == 0) {
            this.f12907k = System.currentTimeMillis();
        }
        int currentTimeMillis = (int) ((System.currentTimeMillis() - this.f12907k) / this.f12900c);
        if (this.f12903f.size() == this.f12902e) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            max = Math.min(100, this.f12906j + currentTimeMillis);
        } else {
            max = Math.max(0, this.f12906j - currentTimeMillis);
        }
        if (this.f12906j != max) {
            this.f12906j = max;
            this.f12907k = System.currentTimeMillis();
        }
        return max;
    }

    public final void b(final y yVar, final TaskCompletionSource<y> taskCompletionSource) {
        final boolean z10;
        String str = "Sending report through Google DataTransport: " + yVar.c();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
        if (SystemClock.elapsedRealtime() - this.f12901d < 2000) {
            z10 = true;
        } else {
            z10 = false;
        }
        ((u) this.h).a(new ba.a(yVar.a(), e.HIGHEST, null), new j() { // from class: ef.b
            @Override // ba.j
            public final void a(Exception exc) {
                c cVar = c.this;
                cVar.getClass();
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                if (exc != null) {
                    taskCompletionSource2.trySetException(exc);
                    return;
                }
                if (z10) {
                    boolean z11 = true;
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    new Thread(new s1.b(8, cVar, countDownLatch)).start();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    ExecutorService executorService = j0.f35596a;
                    boolean z12 = false;
                    try {
                        long nanos = timeUnit.toNanos(2L);
                        long nanoTime = System.nanoTime() + nanos;
                        while (true) {
                            try {
                                try {
                                    countDownLatch.await(nanos, TimeUnit.NANOSECONDS);
                                    break;
                                } catch (InterruptedException unused) {
                                    nanos = nanoTime - System.nanoTime();
                                    z12 = true;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                if (z11) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z12) {
                            Thread.currentThread().interrupt();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z11 = z12;
                    }
                }
                taskCompletionSource2.trySetResult(yVar);
            }
        });
    }
}
