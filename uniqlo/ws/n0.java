package ws;

import org.jetbrains.annotations.NotNull;

/* compiled from: Deferred.kt */
/* loaded from: classes2.dex */
public interface n0<T> extends o1 {
    Object await(@NotNull cs.a<? super T> aVar);

    T getCompleted();

    Throwable getCompletionExceptionOrNull();

    @NotNull
    et.c<T> getOnAwait();
}
