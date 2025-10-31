package ye;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import i2.b0;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: CrashlyticsTasks.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final k4.b f37505a = new k4.b(3);

    public static <T> Task<T> a(Task<T> task, Task<T> task2) {
        CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        b0 b0Var = new b0(3, taskCompletionSource, new AtomicBoolean(false), cancellationTokenSource);
        k4.b bVar = f37505a;
        task.continueWithTask(bVar, b0Var);
        task2.continueWithTask(bVar, b0Var);
        return taskCompletionSource.getTask();
    }
}
