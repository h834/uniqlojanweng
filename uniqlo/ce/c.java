package ce;

import java.util.concurrent.Executor;

/* compiled from: DirectExecutor.java */
/* loaded from: classes2.dex */
public enum c implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
