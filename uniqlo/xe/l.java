package xe;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.TimeoutException;
import xe.z;

/* compiled from: CrashlyticsController.java */
/* loaded from: classes2.dex */
public final class l implements z.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f35598a;

    public l(q qVar) {
        this.f35598a = qVar;
    }

    public final void a(@NonNull ff.h hVar, @NonNull Thread thread, @NonNull Throwable th2) {
        Task continueWithTask;
        q qVar = this.f35598a;
        synchronized (qVar) {
            String str = "Handling uncaught exception \"" + th2 + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            long currentTimeMillis = System.currentTimeMillis();
            ye.b bVar = qVar.f35613e.f37513a;
            n nVar = new n(qVar, currentTimeMillis, th2, thread, hVar);
            synchronized (bVar.f37507b) {
                continueWithTask = bVar.f37508c.continueWithTask(bVar.f37506a, new a1.g(nVar, 8));
                bVar.f37508c = continueWithTask;
            }
            try {
                j0.a(continueWithTask);
            } catch (TimeoutException unused) {
                Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
            } catch (Exception e10) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e10);
            }
        }
    }
}
