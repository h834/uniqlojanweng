package ys;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
/* loaded from: classes2.dex */
public interface s<E> {
    @NotNull
    Object c();

    void cancel(CancellationException cancellationException);

    Object e(@NotNull at.f fVar);

    @NotNull
    h<E> iterator();
}
