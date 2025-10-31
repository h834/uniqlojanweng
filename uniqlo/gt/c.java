package gt;

import com.google.android.gms.tasks.Task;
import fh.p;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws.m;

/* compiled from: Tasks.kt */
/* loaded from: classes2.dex */
public final class c {
    public static final Object a(@NotNull Task task, @NotNull p.a.C0184a frame) {
        if (task.isComplete()) {
            Exception exception = task.getException();
            if (exception == null) {
                if (!task.isCanceled()) {
                    return task.getResult();
                }
                throw new CancellationException("Task " + task + " was cancelled normally.");
            }
            throw exception;
        }
        m mVar = new m(1, ds.b.c(frame));
        mVar.t();
        task.addOnCompleteListener(a.f14988a, new b(mVar));
        Object s10 = mVar.s();
        if (s10 == ds.a.COROUTINE_SUSPENDED) {
            Intrinsics.checkNotNullParameter(frame, "frame");
            return s10;
        }
        return s10;
    }
}
