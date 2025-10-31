package g5;

import ag.x;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.WorkerParameters;

/* compiled from: WorkerFactory.java */
/* loaded from: classes.dex */
public abstract class v {

    /* renamed from: a, reason: collision with root package name */
    public static final String f14626a = l.f("WorkerFactory");

    public abstract androidx.work.d a(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters);

    public final androidx.work.d b(@NonNull Context context, @NonNull String str, @NonNull WorkerParameters workerParameters) {
        Class cls;
        String str2 = f14626a;
        androidx.work.d a10 = a(context, str, workerParameters);
        if (a10 == null) {
            try {
                cls = Class.forName(str).asSubclass(androidx.work.d.class);
            } catch (Throwable th2) {
                l.d().c(str2, "Invalid class: " + str, th2);
                cls = null;
            }
            if (cls != null) {
                try {
                    a10 = (androidx.work.d) cls.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th3) {
                    l.d().c(str2, "Could not instantiate " + str, th3);
                }
            }
        }
        if (a10 != null && a10.f5996d) {
            throw new IllegalStateException(x.i("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        }
        return a10;
    }
}
