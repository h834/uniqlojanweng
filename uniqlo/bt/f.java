package bt;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import ws.g0;

/* compiled from: Scopes.kt */
/* loaded from: classes2.dex */
public final class f implements g0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final CoroutineContext f6970a;

    public f(@NotNull CoroutineContext coroutineContext) {
        this.f6970a = coroutineContext;
    }

    @Override // ws.g0
    @NotNull
    public final CoroutineContext i() {
        return this.f6970a;
    }

    @NotNull
    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f6970a + ')';
    }
}
