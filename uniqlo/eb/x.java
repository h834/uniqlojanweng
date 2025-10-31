package eb;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.internal.cloudmessaging.zze;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: com.google.android.gms:play-services-cloud-messaging@@17.2.0 */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: e, reason: collision with root package name */
    public static x f12758e;

    /* renamed from: a, reason: collision with root package name */
    public final Context f12759a;

    /* renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f12760b;

    /* renamed from: c, reason: collision with root package name */
    public s f12761c = new s(this);

    /* renamed from: d, reason: collision with root package name */
    public int f12762d = 1;

    public x(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f12760b = scheduledExecutorService;
        this.f12759a = context.getApplicationContext();
    }

    public static synchronized x a(Context context) {
        x xVar;
        synchronized (x.class) {
            if (f12758e == null) {
                zze.zza();
                f12758e = new x(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new nb.b("MessengerIpcClient"))));
            }
            xVar = f12758e;
        }
        return xVar;
    }

    public final synchronized Task b(v vVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Queueing ".concat(vVar.toString()));
        }
        if (!this.f12761c.d(vVar)) {
            s sVar = new s(this);
            this.f12761c = sVar;
            sVar.d(vVar);
        }
        return vVar.f12755b.getTask();
    }
}
