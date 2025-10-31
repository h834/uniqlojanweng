package yr;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: Result.kt */
/* loaded from: classes2.dex */
public final class i {
    @NotNull
    public static final h.b a(@NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        return new h.b(exception);
    }

    public static final void b(@NotNull Object obj) {
        if (!(obj instanceof h.b)) {
        } else {
            throw ((h.b) obj).f37739a;
        }
    }
}
