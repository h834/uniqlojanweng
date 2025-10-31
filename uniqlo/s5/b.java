package s5;

import androidx.annotation.NonNull;
import q5.q;
import s5.c;
import ws.h1;
import ws.n;

/* compiled from: TaskExecutor.java */
/* loaded from: classes.dex */
public interface b {
    @NonNull
    default h1 a() {
        return n.a(c());
    }

    @NonNull
    c.a b();

    @NonNull
    q c();

    default void d(@NonNull Runnable runnable) {
        c().execute(runnable);
    }
}
