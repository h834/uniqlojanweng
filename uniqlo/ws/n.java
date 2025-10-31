package ws;

import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuationImpl.kt */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final bt.y f34958a = new bt.y("RESUME_TOKEN");

    @NotNull
    public static final h1 a(@NotNull Executor executor) {
        if (executor instanceof v0) {
        }
        return new h1(executor);
    }
}
