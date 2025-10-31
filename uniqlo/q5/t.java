package q5;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* compiled from: SynchronousExecutor.java */
/* loaded from: classes.dex */
public final class t implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        runnable.run();
    }
}
