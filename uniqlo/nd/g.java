package nd;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import od.r;
import od.x;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes2.dex */
public final class g implements b {

    /* renamed from: a, reason: collision with root package name */
    public final m f24384a;

    /* renamed from: b, reason: collision with root package name */
    public final e f24385b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f24386c;

    public g(m mVar, e eVar, Context context) {
        new Handler(Looper.getMainLooper());
        this.f24384a = mVar;
        this.f24385b = eVar;
        this.f24386c = context;
    }

    @Override // nd.b
    public final boolean a(a aVar, i.c cVar) {
        boolean z10;
        o c10 = c.c();
        if (aVar == null) {
            return false;
        }
        if (aVar.a(c10) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || aVar.f24367k) {
            return false;
        }
        aVar.f24367k = true;
        cVar.startIntentSenderForResult(aVar.a(c10).getIntentSender(), 1, null, 0, 0, 0, null);
        return true;
    }

    @Override // nd.b
    public final synchronized void b(pd.a aVar) {
        e eVar = this.f24385b;
        synchronized (eVar) {
            eVar.f25785a.c("unregisterListener", new Object[0]);
            if (aVar != null) {
                eVar.f25788d.remove(aVar);
                eVar.a();
            } else {
                throw new NullPointerException("Unregistered Play Core listener should not be null.");
            }
        }
    }

    @Override // nd.b
    public final Task<Void> c() {
        String packageName = this.f24386c.getPackageName();
        m mVar = this.f24384a;
        x xVar = mVar.f24397a;
        if (xVar == null) {
            return m.c();
        }
        m.f24395e.c("completeUpdate(%s)", packageName);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        xVar.a().post(new r(xVar, taskCompletionSource, taskCompletionSource, new r(mVar, taskCompletionSource, taskCompletionSource, packageName, 1), 0));
        return taskCompletionSource.getTask();
    }

    @Override // nd.b
    public final Task<a> d() {
        String packageName = this.f24386c.getPackageName();
        m mVar = this.f24384a;
        x xVar = mVar.f24397a;
        if (xVar == null) {
            return m.c();
        }
        m.f24395e.c("requestUpdateInfo(%s)", packageName);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        xVar.a().post(new r(xVar, taskCompletionSource, taskCompletionSource, new i(mVar, taskCompletionSource, packageName, taskCompletionSource), 0));
        return taskCompletionSource.getTask();
    }

    @Override // nd.b
    public final synchronized void e(pd.a aVar) {
        e eVar = this.f24385b;
        synchronized (eVar) {
            eVar.f25785a.c("registerListener", new Object[0]);
            if (aVar != null) {
                eVar.f25788d.add(aVar);
                eVar.a();
            } else {
                throw new NullPointerException("Registered Play Core listener should not be null.");
            }
        }
    }
}
