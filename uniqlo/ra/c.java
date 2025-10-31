package ra;

import com.google.android.gms.common.util.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.gms:play-services-ads-identifier@@17.1.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class c extends Thread {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<a> f29604a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29605b;

    /* renamed from: c, reason: collision with root package name */
    public final CountDownLatch f29606c = new CountDownLatch(1);

    /* renamed from: d, reason: collision with root package name */
    public boolean f29607d = false;

    public c(a aVar, long j10) {
        this.f29604a = new WeakReference<>(aVar);
        this.f29605b = j10;
        start();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        a aVar;
        WeakReference<a> weakReference = this.f29604a;
        try {
            if (!this.f29606c.await(this.f29605b, TimeUnit.MILLISECONDS) && (aVar = weakReference.get()) != null) {
                aVar.b();
                this.f29607d = true;
            }
        } catch (InterruptedException unused) {
            a aVar2 = weakReference.get();
            if (aVar2 != null) {
                aVar2.b();
                this.f29607d = true;
            }
        }
    }
}
