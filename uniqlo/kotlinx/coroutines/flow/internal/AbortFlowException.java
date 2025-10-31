package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import zs.f;

/* compiled from: FlowExceptions.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AbortFlowException extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final transient f<?> f21854a;

    public AbortFlowException(@NotNull f<?> fVar) {
        super("Flow was aborted, no more elements needed");
        this.f21854a = fVar;
    }

    @Override // java.lang.Throwable
    @NotNull
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
