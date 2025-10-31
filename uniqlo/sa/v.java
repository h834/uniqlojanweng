package sa;

import android.content.Context;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzav;
import java.lang.Thread;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class v {

    /* renamed from: f, reason: collision with root package name */
    public static volatile v f30679f;

    /* renamed from: a, reason: collision with root package name */
    public final Context f30680a;

    /* renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f30681b;

    /* renamed from: c, reason: collision with root package name */
    public final s f30682c;

    /* renamed from: d, reason: collision with root package name */
    public volatile zzav f30683d;

    /* renamed from: e, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f30684e;

    @VisibleForTesting
    public v(Context context) {
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.r.j(applicationContext);
        this.f30680a = applicationContext;
        this.f30682c = new s(this);
        this.f30681b = new CopyOnWriteArrayList();
        new m();
    }

    public static void b() {
        if (Thread.currentThread() instanceof u) {
        } else {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    public final <V> Future<V> a(Callable<V> callable) {
        if (Thread.currentThread() instanceof u) {
            FutureTask futureTask = new FutureTask(callable);
            futureTask.run();
            return futureTask;
        }
        return this.f30682c.submit(callable);
    }
}
