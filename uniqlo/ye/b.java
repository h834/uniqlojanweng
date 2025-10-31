package ye;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: CrashlyticsWorker.java */
/* loaded from: classes2.dex */
public final class b implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f37506a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f37507b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public Task<?> f37508c = Tasks.forResult(null);

    public b(ExecutorService executorService) {
        this.f37506a = executorService;
    }

    public final Task<Void> a(Runnable runnable) {
        Task continueWithTask;
        synchronized (this.f37507b) {
            continueWithTask = this.f37508c.continueWithTask(this.f37506a, new a1.d(runnable, 13));
            this.f37508c = continueWithTask;
        }
        return continueWithTask;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f37506a.execute(runnable);
    }
}
