package ve;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.stetho.server.http.HttpStatus;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: BlockingAnalyticsEventLogger.java */
/* loaded from: classes2.dex */
public final class c implements b, a {

    /* renamed from: a, reason: collision with root package name */
    public final e f33378a;

    /* renamed from: b, reason: collision with root package name */
    public final TimeUnit f33379b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f33380c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public CountDownLatch f33381d;

    public c(@NonNull e eVar, TimeUnit timeUnit) {
        this.f33378a = eVar;
        this.f33379b = timeUnit;
    }

    @Override // ve.b
    public final void a(@NonNull Bundle bundle, @NonNull String str) {
        CountDownLatch countDownLatch = this.f33381d;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    @Override // ve.a
    public final void c(Bundle bundle) {
        synchronized (this.f33380c) {
            nd.d dVar = nd.d.f24381w;
            dVar.n("Logging event _ae to Firebase Analytics with params " + bundle);
            this.f33381d = new CountDownLatch(1);
            this.f33378a.c(bundle);
            dVar.n("Awaiting app exception callback from Analytics...");
            try {
                if (this.f33381d.await(HttpStatus.HTTP_INTERNAL_SERVER_ERROR, this.f33379b)) {
                    dVar.n("App exception callback received from Analytics listener.");
                } else {
                    dVar.o("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                }
            } catch (InterruptedException unused) {
                Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
            }
            this.f33381d = null;
        }
    }
}
