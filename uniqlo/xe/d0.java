package xe;

import android.util.Log;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* compiled from: ExecutorUtils.java */
/* loaded from: classes2.dex */
public final class d0 extends d {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ExecutorService f35559b;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f35561d;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f35558a = "awaitEvenIfOnMainThread task continuation executor";

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f35560c = 2;

    public d0(ExecutorService executorService, TimeUnit timeUnit) {
        this.f35559b = executorService;
        this.f35561d = timeUnit;
    }

    @Override // xe.d
    public final void a() {
        boolean z10;
        boolean z11;
        String str = this.f35558a;
        ExecutorService executorService = this.f35559b;
        boolean z12 = false;
        try {
            String str2 = "Executing shutdown hook for " + str;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                Log.d("FirebaseCrashlytics", str2, null);
            }
            executorService.shutdown();
            if (!executorService.awaitTermination(this.f35560c, this.f35561d)) {
                String str3 = str + " did not shut down in the allocated time. Requesting immediate shutdown.";
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    Log.d("FirebaseCrashlytics", str3, null);
                }
                executorService.shutdownNow();
            }
        } catch (InterruptedException unused) {
            String format = String.format(Locale.US, "Interrupted while waiting for %s to shut down. Requesting immediate shutdown.", str);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                z12 = true;
            }
            if (z12) {
                Log.d("FirebaseCrashlytics", format, null);
            }
            executorService.shutdownNow();
        }
    }
}
