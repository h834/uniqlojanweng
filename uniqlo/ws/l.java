package ws;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuation.kt */
/* loaded from: classes2.dex */
public interface l<T> extends cs.a<T> {
    bt.y b(Object obj, Function1 function1);

    boolean cancel(Throwable th2);

    bt.y f(@NotNull Throwable th2);

    void k(T t7, Function1<? super Throwable, Unit> function1);

    void n(@NotNull d0 d0Var, Unit unit);

    void o(@NotNull Object obj);
}
