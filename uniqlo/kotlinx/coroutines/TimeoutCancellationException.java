package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws.o1;

/* compiled from: Timeout.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TimeoutCancellationException extends CancellationException {

    /* renamed from: a, reason: collision with root package name */
    public final transient o1 f21853a;

    public TimeoutCancellationException(@NotNull String str, o1 o1Var) {
        super(str);
        this.f21853a = o1Var;
    }
}
